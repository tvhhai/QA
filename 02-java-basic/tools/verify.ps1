# Kiểm tra bộ bài: phủ dap-an/ lên bản sao của src, chạy mọi runner, báo chương nào còn "chưa đúng".
# Đứng ở 02-java-basic:  .\tools\verify.ps1   (cần JDK 21 + Maven; không đụng vào bài làm của bạn)
[Console]::OutputEncoding = [Text.Encoding]::UTF8   # để đọc đúng tiếng Việt từ Java
$root = Split-Path $PSScriptRoot
$tmp = Join-Path ([IO.Path]::GetTempPath()) ("jb-verify-" + [guid]::NewGuid().ToString('N'))
New-Item -ItemType Directory $tmp | Out-Null
Copy-Item "$root\pom.xml" $tmp
Copy-Item "$root\src" $tmp -Recurse
foreach ($d in Get-ChildItem "$root\dap-an" -Directory) { Copy-Item "$($d.FullName)\*.java" "$tmp\src\main\java\javabasic\$($d.Name)\" -Force }
Push-Location $tmp
mvn -q -B compile
$loi = 0
foreach ($r in Get-ChildItem "src\main\java\javabasic\ch[0-9]*\*Chay.java") {
  $main = "javabasic.$($r.Directory.Name).$($r.BaseName)"
  $o = mvn -q -B exec:java "-Dexec.mainClass=$main" "-Dstdout.encoding=UTF-8" 2>&1
  $cuoi = ($o | Select-Object -Last 1)
  Write-Host "$($r.BaseName): $cuoi"
  if ($cuoi -notmatch ' 0 ch.*, 0 b.* ===') { $loi++ }
}
Pop-Location
Remove-Item -Recurse -Force $tmp
if ($loi) { Write-Host "CÓ $loi chương chưa đạt" -ForegroundColor Red; exit 1 } else { Write-Host "TẤT CẢ ĐÁP ÁN ĐỀU ĐÚNG" -ForegroundColor Green }
