---
applyTo: "src/test/java/**/*.java"
---

# Tests Instructions

- JUnit 5 を使う（JUnit 4 へ戻さない）
- 重要パスをカバーするテストを追加する
  - missing headers -> 400
  - unsupported currency -> 422
  - high amount -> 200（または 422/ BLOCK の境界も）
- 期待値は `docs/orderguard-policy.md` に合わせる（“テスト都合の仕様”は作らない）
