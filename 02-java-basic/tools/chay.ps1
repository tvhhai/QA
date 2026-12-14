# Chạy 1 chương hoặc 1 ví dụ cho nhanh. Đứng ở 02-java-basic:
#   .\tools\chay.ps1 ch05        # chạy thử bài tập chương 5 (Ch05MethodChay)
#   .\tools\chay.ps1 vidu05      # chạy ví dụ chương 5 (ViDu05)
param([Parameter(Mandatory)][string]$ten)
[Console]::OutputEncoding = [Text.Encoding]::UTF8   # để đọc đúng tiếng Việt từ Java
$root = Split-Path $PSScriptRoot
Set-Location $root
if ($ten -match '^vidu(\d+)$') { $main = "javabasic.vidu.ViDu$($Matches[1])" }
elseif ($ten -match '^ch(\d+)$') {
  $f = Get-ChildItem "src\main\java\javabasic\ch$($Matches[1])\*Chay.java" | Select-Object -First 1
  if (-not $f) { throw "Không thấy runner của $ten" }
  $main = "javabasic.ch$($Matches[1]).$($f.BaseName)"
} else { throw "Dùng: chay.ps1 ch05  hoặc  chay.ps1 vidu05" }
mvn -q -B compile exec:java "-Dexec.mainClass=$main" "-Dstdout.encoding=UTF-8"
