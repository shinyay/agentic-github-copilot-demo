---
name: orderguard-compliance
description: OrderGuard の実装を社内ポリシー（docs/orderguard-policy.md）に照らして点検し、verify script が PASS になるまで修正を促すための技能。
license: MIT
---

# OrderGuard Compliance Skill

## いつ使う？
- `/orders/validate` の実装や変更を行った後
- PR を作る前の最終確認
- “動くけどルール違反かも” を潰したい時

## 参照（社内の正）
- `docs/orderguard-policy.md`

## 手順（標準）
1. 仕様を読む（5分）
   - 必須ヘッダー、エラー形式、エラーコード、リスク判定、ログ必須キー
2. 自動チェックを実行する
   - `./tools/verify-orderguard.sh`
3. FAIL の場合は **最短** で直す
   - 余計なリファクタ禁止
   - 変更は小さく、テストを追加/更新して根拠を残す
4. PASS になったら、完了報告に次を入れる
   - `mvn test` の結果
   - `verify-orderguard` の結果
   - 変更点の要約

## よくある落とし穴
- traceId の扱い（ヘッダー無し -> `n/a`）
- currency 判定（USD/JPY 以外は 422 + 201）
- amount 上限（> 50000 は 422 + 301）
- ログ必須キー不足（event/service/correlationId など）
