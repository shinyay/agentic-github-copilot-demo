#!/usr/bin/env bash
set -euo pipefail

REPO="${1:-.}"
cd "$REPO"

fail=0

echo "== OrderGuard compliance check =="
echo "-- 1) mvn test"
if mvn -q test; then
  echo "   OK"
else
  echo "   FAIL: tests failed"
  fail=1
fi

echo "-- 2) required strings in implementation (policy-driven)"
required=(
  "X-ACME-Correlation-Id"
  "X-ACME-Client-Id"
  "ACME-ORD-VAL-001"
  "ACME-ORD-VAL-002"
  "ACME-ORD-VAL-201"
  "ACME-ORD-VAL-301"
  "order.validation"
  "orderguard"
)

for s in "${required[@]}"; do
  if ! grep -R --line-number --fixed-strings "$s" src/main/java >/dev/null 2>&1; then
    echo "   MISSING: $s"
    fail=1
  fi
done

echo "-- 3) forbid System.out in src/main/java"
if grep -R --line-number "System\.out" src/main/java >/dev/null 2>&1; then
  echo "   FOUND: System.out usage (not allowed)"
  fail=1
else
  echo "   OK"
fi

echo "-- 4) check that docs/orderguard-policy.md exists"
if [[ ! -f "docs/orderguard-policy.md" ]]; then
  echo "   MISSING: docs/orderguard-policy.md"
  fail=1
fi

echo
if [[ "$fail" -eq 0 ]]; then
  echo "PASS"
  exit 0
else
  echo "FAIL"
  exit 1
fi
