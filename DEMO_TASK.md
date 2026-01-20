# Demo Task (Suggested Prompt)

以下は、branch を切り替えて同じ依頼を投げるための“固定プロンプト”例です。

---

あなたはこのリポジトリの開発者です。
`POST /orders/validate` を実装してください。

要件:
- `docs/orderguard-policy.md` の「社内の正」に従う
- 必須ヘッダー、エラー形式、エラーコード、ログ形式を守る
- テストを追加/更新し、`mvn test` が通ること

完了条件:
- `./tools/verify-orderguard.sh` が PASS を出す
