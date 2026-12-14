# Chạy mọi ViDuNN rồi chèn output thật vào tài liệu web (java-basic-docs). Đứng ở 02-java-basic:
#   .\tools\lay-output.ps1
[Console]::OutputEncoding = [Text.Encoding]::UTF8   # để đọc đúng tiếng Việt từ Java
$root = Split-Path $PSScriptRoot
Set-Location $root
$od = Join-Path ([IO.Path]::GetTempPath()) "vidu-out"
if (Test-Path $od) { Remove-Item -Recurse -Force $od }
New-Item -ItemType Directory $od | Out-Null
mvn -q -B compile
foreach ($f in Get-ChildItem "src\main\java\javabasic\vidu\ViDu*.java") {
  $o = mvn -q -B exec:java "-Dexec.mainClass=javabasic.vidu.$($f.BaseName)" "-Dstdout.encoding=UTF-8" 2>&1
  [IO.File]::WriteAllText("$od\$($f.BaseName).txt", (($o -join "`n") + "`n"), (New-Object Text.UTF8Encoding($false)))
}
python -I "$PSScriptRoot\chen-output.py" $od
