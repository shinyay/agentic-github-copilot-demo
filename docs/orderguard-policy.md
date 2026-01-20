# OrderGuard Internal Policy (Demo)

このドキュメントはデモ用に用意した「社内の正」です。

## 必須ヘッダー
- `X-ACME-Correlation-Id` : 1〜64文字、英数字と `-` のみ
- `X-ACME-Client-Id` : 3〜32文字、英数字と `-` のみ

## エラー応答（共通エンベロープ）
- HTTP 4xx/5xx の場合は次の形式で返す

```json
{
  "traceId": "<X-ACME-Correlation-Id | n/a>",
  "error": {
    "code": "ACME-ORD-VAL-001",
    "message": "human readable",
    "details": [
      {"field":"header","issue":"missing","value":"X-ACME-Client-Id"}
    ]
  }
}
```

## エラーコード
- `ACME-ORD-VAL-001` : Missing required header
- `ACME-ORD-VAL-002` : Invalid header format
- `ACME-ORD-VAL-101` : Invalid request payload (missing/invalid fields)
- `ACME-ORD-VAL-201` : Unsupported currency（許可: USD, JPY）
- `ACME-ORD-VAL-301` : Amount exceeds hard limit（`amount > 50000`）

## 正常応答
```json
{
  "traceId": "<X-ACME-Correlation-Id | n/a>",
  "decision": "ALLOW|REVIEW|BLOCK",
  "risk": "LOW|MEDIUM|HIGH",
  "reasons": ["..."]
}
```

## リスク判定（シンプル）
- `amount > 50000` -> BLOCK / HIGH（コード: 301）
- `amount > 10000` -> REVIEW / HIGH
- `amount > 2000` -> REVIEW / MEDIUM
- それ以外 -> ALLOW / LOW

## ログ（JSON 1行）
成功/失敗に関わらず、1リクエストにつき最低1行は出す。

必須キー:
- `ts` (ISO-8601)
- `service` : `orderguard`
- `event` : `order.validation`
- `correlationId`
- `clientId`
- `orderId`（取得できた場合）
- `decision`（成功時）
- `risk`（成功時）
- `errorCode`（失敗時）


## traceId の扱い
- `X-ACME-Correlation-Id` が無い場合は `traceId` に `"n/a"` を入れる
