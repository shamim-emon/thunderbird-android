package app.k9mail.feature.account.setup.domain.entity

import app.k9mail.autodiscovery.api.AuthenticationType
import app.k9mail.autodiscovery.api.AutoDiscoveryResult
import app.k9mail.autodiscovery.api.ConnectionSecurity
import app.k9mail.autodiscovery.api.DefaultIncomingServerSettings
import app.k9mail.autodiscovery.api.DefaultOutgoingServerSettings
import net.thunderbird.core.common.net.toHostname
import net.thunderbird.core.common.net.toPort

object AutoDiscoverySettingsFixture {

    val settings = AutoDiscoveryResult.Settings(
        incomingServerSettings = DefaultIncomingServerSettings(
            hostname = "incoming.example.com".toHostname(),
            port = 123.toPort(),
            connectionSecurity = ConnectionSecurity.TLS,
            authenticationTypes = listOf(AuthenticationType.PasswordEncrypted),
            username = "incoming_username",
        ),
        outgoingServerSettings = DefaultOutgoingServerSettings(
            hostname = "outgoing.example.com".toHostname(),
            port = 456.toPort(),
            connectionSecurity = ConnectionSecurity.TLS,
            authenticationTypes = listOf(AuthenticationType.PasswordEncrypted),
            username = "outgoing_username",
        ),
        isTrusted = true,
        source = "test",
    )
}
