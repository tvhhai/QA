# Chạy một bài luyện có main trong package qa.starter.practice (hoặc bản đáp án).
#   .\run-practice.ps1 Bai1Java            chạy bài của bạn
#   .\run-practice.ps1 Bai1Java -DapAn     chạy bản đáp án để so
# Lần đầu sẽ tự lấy classpath của Maven (mất vài giây), các lần sau nhanh hơn.
param(
    [Parameter(Mandatory = $true)][string]$Name,
    [switch]$DapAn
)

$ErrorActionPreference = 'Stop'
Set-Location $PSScriptRoot

# Ép console sang UTF-8 để tiếng Việt và ✓/✗ không bị vỡ chữ
chcp 65001 | Out-Null
[Console]::OutputEncoding = [System.Text.Encoding]::UTF8
$OutputEncoding = [System.Text.Encoding]::UTF8

mvn -o -q test-compile
if ($LASTEXITCODE -ne 0) { Write-Host 'Biên dịch lỗi, xem dòng lỗi ở trên.' -ForegroundColor Red; exit 1 }

if (-not (Test-Path 'target/cp.txt')) {
    mvn -o -q dependency:build-classpath '-Dmdep.outputFile=target/cp.txt' '-Dmdep.includeScope=test'
}

$package = if ($DapAn) { 'qa.starter.practice.dapan' } else { 'qa.starter.practice' }
$classpath = 'target/test-classes;' + (Get-Content 'target/cp.txt' -Raw).Trim()
java '-Dstdout.encoding=UTF-8' -cp $classpath "$package.$Name"
