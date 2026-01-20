---
applyTo: "src/main/java/**/*.java"
---

# Backend (Java/Spring) Instructions

## コーディング規約（最優先）
- `System.out` 禁止。ログは SLF4J（`LoggerFactory.getLogger(...)`）を使う
- 例外/エラーは Controller 内に散らさず、可能なら共通化（Advice/ヘルパ）する
- 小さなクラスに分割して読みやすくする（ヘッダー検証 / ルール検証 / レスポンス生成 / ログ）

## API の期待
- 400: 必須ヘッダー不足、ヘッダー形式不正、リクエストの基本バリデーション不正
- 422: ポリシー違反（通貨 / 金額上限など）
- エラーは必ず `ErrorEnvelope` 形式で返す

## “社内の正”
- 仕様は `docs/orderguard-policy.md` を必ず参照する
- エラーコードは **文字列一致**（例: `ACME-ORD-VAL-201`）で返すこと

## ログ
- JSON 1行（文字列を組み立てても良いが、必須キーを欠かさない）
- `event` は `order.validation` 固定
- `service` は `orderguard` 固定
