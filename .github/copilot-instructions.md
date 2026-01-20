# Copilot Instructions (Repo-wide)

このリポジトリで作業する Copilot は、**必ず**次を守ってください。

## Source of truth (“社内の正”)
- 仕様・ルールは `docs/orderguard-policy.md` が唯一の正です。
- 実装前に必ず読んで、要件（必須ヘッダー / エラー形式 / エラーコード / リスク判定 / ログ）を抜け漏れなく満たしてください。

## 実装方針
- `POST /orders/validate` を実装する
- **Header validation**
  - `X-ACME-Correlation-Id`, `X-ACME-Client-Id` を検証し、違反時はエラーエンベロープで返す
- **Payload validation**
  - Bean Validation（@Valid）を前提に、追加の業務チェックを入れる
- **Policy checks**
  - currency（USD, JPY）以外は 422 + `ACME-ORD-VAL-201`
  - amount > 50000 は 422 + `ACME-ORD-VAL-301`
  - リスク判定（LOW/MEDIUM/HIGH）と decision（ALLOW/REVIEW/BLOCK）を `docs/orderguard-policy.md` に従って返す
- **Logging**
  - 1リクエスト最低1行、JSON 1行ログ（必須キーを満たす）
  - `System.out` は禁止、SLF4J を使う

## DoD（完了条件）
- `mvn test` が成功する
- `./tools/verify-orderguard.sh` が **PASS** を出す（Windows は `./tools/verify-orderguard.ps1`）
- 変更理由と検証結果を、最後に箇条書きでまとめる（下のテンプレ）

### 完了報告テンプレ
- ✅ What changed:
- ✅ Why:
- ✅ Tests:
  - `mvn test`:
  - `./tools/verify-orderguard.sh`:
- ✅ Notes / trade-offs:
