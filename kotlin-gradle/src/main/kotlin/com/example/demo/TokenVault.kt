package com.example.demo

import java.util.Base64
import javax.crypto.Cipher
import javax.crypto.spec.SecretKeySpec

/** Encrypts saved API tokens. The key is 16, 24 or 32 bytes. */
class TokenVault(key: ByteArray) {
    private val secret = SecretKeySpec(key, "AES")

    fun encrypt(token: String): String {
        val cipher = Cipher.getInstance("AES/ECB/PKCS5Padding")
        cipher.init(Cipher.ENCRYPT_MODE, secret)
        return Base64.getEncoder().encodeToString(cipher.doFinal(token.toByteArray()))
    }

    fun decrypt(encrypted: String): String {
        val cipher = Cipher.getInstance("AES/ECB/PKCS5Padding")
        cipher.init(Cipher.DECRYPT_MODE, secret)
        return String(cipher.doFinal(Base64.getDecoder().decode(encrypted)))
    }
}
