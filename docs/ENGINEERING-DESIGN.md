# SIMSIM AI — Engineering Design Specification

Version: 0.1 | Status: Approved architecture baseline | Date: 2027-01-01

## 1. Product scope
SIMSIM AI is a new, independent Android application for business messaging, account management, workflow automation, and AI-assisted customer conversations. It is inspired by the product category and interaction patterns of BizPromo Pro; it does not copy proprietary source code, assets, branding, or private protocols.

## 2. Approved decisions
- Product name: SIMSIM AI.
- Android application: new repository and independent application ID `com.simsim.ai`.
- Connection modes: WhatsApp Cloud API and Linked Device, selected per account.
- Deployment: hybrid Android + VPS.
- AI: integrate the existing Smart Advisor through a documented API boundary; do not embed or fork its internal business logic.
- Android stack: Kotlin, Jetpack Compose, coroutines/Flow, Room (introduced when persistence phase begins), Android Keystore for local secrets.

## 3. Architecture
### 3.1 Android client
Presentation (Compose) -> feature ViewModels/use cases -> domain contracts -> repositories -> transport adapters.
Responsibilities: user interaction, local cache, account configuration, notification permissions where explicitly enabled, secure token storage, and live status display.

### 3.2 SIMSIM Gateway (VPS)
Responsibilities: authenticated device API, account-to-provider routing, webhook intake for Cloud API, linked-device provider lifecycle, event normalization, job scheduling, observability, and AI proxying. Provider credentials and linked-device session material must never be sent to analytics or ordinary application logs.

### 3.3 Provider isolation
Each account has exactly one active `connectionType`: `CLOUD_API` or `LINKED_DEVICE`. Providers implement a shared minimum contract, while provider-specific capabilities (pairing, templates, media limits, webhook acknowledgements) remain explicit extensions. No silent fallback between providers.

### 3.4 AI boundary
Android/Gateway calls Smart Advisor through a versioned API adapter. The adapter supplies only authorized conversation context and required identifiers. Smart Advisor remains the source of truth for its prompt policy and WooCommerce knowledge. AI output is not sent until policy checks and delivery eligibility pass.

## 4. Message lifecycle
1. Provider receives an event.
2. Provider adapter verifies authenticity and normalizes the event.
3. Inbound processor deduplicates using provider + account + provider message ID.
4. Event coordinator persists the event and updates conversation state.
5. Automation coordinator evaluates opt-in, quiet hours, handoff/pause, and rule precedence.
6. If AI is required, AI adapter requests a response from Smart Advisor.
7. Outbound dispatcher validates account/provider capability and creates an idempotent outbox record.
8. Provider sends the message; delivery tracker records accepted/sent/delivered/read/failed/unknown where supported.
9. `DELIVERY_UNKNOWN` is never automatically resent. Reconciliation must occur before any retry.

## 5. Data model (logical)
- Account(id, ownerId, displayName, connectionType, status, createdAt, updatedAt)
- ProviderSession(accountId, providerSessionRef, encryptedSecretRef, status, lastConnectedAt)
- Conversation(id, accountId, externalChatId, title, kind, handoffState, updatedAt)
- Message(id, accountId, conversationId, providerMessageId, direction, kind, bodyRef, status, createdAt)
- Outbox(id, accountId, conversationId, idempotencyKey, payloadRef, state, attemptCount, createdAt)
- AutomationRule(id, accountId, enabled, priority, triggerType, actionType, configVersion)
- ConsentRecord(id, accountId, contactRef, purpose, state, capturedAt, revokedAt)
- AuditEvent(id, accountId, actor, action, result, occurredAt)

Secrets are stored separately from ordinary relational records. Sensitive message bodies should have a defined retention policy and access controls.

## 6. Security requirements
- TLS for all network traffic; authenticated API requests and short-lived access tokens.
- Android Keystore-backed encryption for local credentials and refresh tokens.
- Server-side encryption for provider session material; strict file/tenant permissions.
- Never log access tokens, pairing codes, QR payloads, session keys, or full message bodies by default.
- Webhook signature verification and replay protection for Cloud API.
- Per-account authorization on every API and event subscription.
- Explicit consent, opt-out, rate limits, suppression lists, and audit trails for outbound campaigns.
- No bypass of WhatsApp controls, anti-abuse mechanisms, or user privacy settings.

## 7. Reliability and correctness
- Idempotent inbound processing and outbox dispatch.
- Unique constraint for `(accountId, providerMessageId)` where provider IDs exist.
- Explicit `UNKNOWN` delivery state; never infer success from a timeout.
- Per-account serial ordering where conversation semantics require it.
- Backoff with jitter for safe reconnect operations; no blind resend of uncertain messages.
- Health checks and structured metrics without personal message content.

## 8. Phase 1 scope
Included: new Android project, Gradle multi-module baseline, Compose theme, launcher activity, initial dashboard shell, core model types, and connection API contract.
Excluded: real WhatsApp connectivity, pairing flow, VPS deployment, Smart Advisor calls, production database, campaigns, and sending messages.

## 9. Phase 1 acceptance criteria
- Project is isolated in its own directory/repository.
- Android application ID is `com.simsim.ai`.
- App launches to a branded Arabic-first dashboard.
- Core model and connection contract compile in Android Studio with the declared toolchain.
- No credentials or provider session data are present in source control.
- No existing project files are changed.

## 10. Known validation limitation
This starter was generated without an installed Android SDK or Gradle executable in the current environment. It has not been built or instrumented here. Import into Android Studio, install the compatible SDK/JDK, sync Gradle, then run unit and emulator checks before treating Phase 1 as build-verified.
