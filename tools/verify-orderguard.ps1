param(
  [string]$Repo = "."
)

$ErrorActionPreference = "Stop"
Set-Location $Repo

$fail = $false

Write-Host "== OrderGuard compliance check =="

Write-Host "-- 1) mvn test"
try {
  mvn -q test | Out-Host
  Write-Host "   OK"
} catch {
  Write-Host "   FAIL: tests failed"
  $fail = $true
}

Write-Host "-- 2) required strings in implementation (policy-driven)"
$required = @(
  "X-ACME-Correlation-Id",
  "X-ACME-Client-Id",
  "ACME-ORD-VAL-001",
  "ACME-ORD-VAL-002",
  "ACME-ORD-VAL-201",
  "ACME-ORD-VAL-301",
  "order.validation",
  "orderguard"
)

foreach ($s in $required) {
  $found = Select-String -Path "src/main/java/**" -Pattern [Regex]::Escape($s) -SimpleMatch -ErrorAction SilentlyContinue
  if (-not $found) {
    Write-Host "   MISSING: $s"
    $fail = $true
  }
}

Write-Host "-- 3) forbid System.out in src/main/java"
$sysout = Select-String -Path "src/main/java/**" -Pattern "System\.out" -ErrorAction SilentlyContinue
if ($sysout) {
  Write-Host "   FOUND: System.out usage (not allowed)"
  $fail = $true
} else {
  Write-Host "   OK"
}

Write-Host "-- 4) check that docs/orderguard-policy.md exists"
if (-not (Test-Path "docs/orderguard-policy.md")) {
  Write-Host "   MISSING: docs/orderguard-policy.md"
  $fail = $true
}

Write-Host ""
if (-not $fail) {
  Write-Host "PASS"
  exit 0
} else {
  Write-Host "FAIL"
  exit 1
}
