# MicroGPT E2EE Messenger MVP

## Ограничения криптографии
- Используются только стандартные примитивы WebCrypto (ECDH/AES-GCM).
- Это **X3DH-style** упрощение: без полноценной Double Ratchet и без post-compromise security.
- Симметрический ratchet реализуется счетчиком IV на сообщение; для production нужен HKDF-chain key ratchet.
- Сервер хранит только ciphertext envelopes и публичные prekey bundle, никогда не получает plaintext и private key.
