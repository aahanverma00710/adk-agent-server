package com.avCoding.security

class JwtConfig(private val secret: String) {
    // TODO: configure JWT signing algorithm, audience, issuer, and expiry
    // TODO: expose verifier for Application.module() authentication block
    // TODO: expose token generator for login endpoint
}
