package app.k9mail.feature.account.setup.ui.autodiscovery.fake

import app.k9mail.autodiscovery.api.AuthenticationType
import app.k9mail.autodiscovery.api.AutoDiscoveryResult
import app.k9mail.autodiscovery.api.ConnectionSecurity
import app.k9mail.autodiscovery.api.DefaultIncomingServerSettings
import app.k9mail.autodiscovery.api.DefaultOutgoingServerSettings
import net.thunderbird.core.common.net.toHostname
import net.thunderbird.core.common.net.toPort

internal fun fakeAutoDiscoveryResultSettings(isTrusted: Boolean) =
    AutoDiscoveryResult.Settings(
        incomingServerSettings = DefaultIncomingServerSettings(
            hostname = "imap.example.com".toHostname(),
            port = 993.toPort(),
            connectionSecurity = ConnectionSecurity.TLS,
            authenticationTypes = listOf(AuthenticationType.PasswordEncrypted),
            username = "",
        ),
        outgoingServerSettings = DefaultOutgoingServerSettings(
            hostname = "smtp.example.com".toHostname(),
            port = 465.toPort(),
            connectionSecurity = ConnectionSecurity.TLS,
            authenticationTypes = listOf(AuthenticationType.PasswordEncrypted),
            username = "",
        ),
        isTrusted = isTrusted,
        source = "preview",
    )
