package app.k9mail.feature.account.setup.domain

import app.k9mail.autodiscovery.api.DefaultIncomingServerSettings
import app.k9mail.autodiscovery.api.IncomingServerSettings
import app.k9mail.autodiscovery.api.OutgoingServerSettings
import app.k9mail.autodiscovery.api.DefaultOutgoingServerSettings
import app.k9mail.autodiscovery.demo.DemoServerSettings
import app.k9mail.feature.account.common.domain.entity.toAuthType
import app.k9mail.feature.account.common.domain.entity.toMailConnectionSecurity
import app.k9mail.feature.account.setup.domain.entity.toAuthenticationType
import app.k9mail.feature.account.setup.domain.entity.toConnectionSecurity
import com.fsck.k9.mail.ServerSettings
import com.fsck.k9.mail.store.imap.ImapStoreSettings

fun IncomingServerSettings.toServerSettings(password: String?): ServerSettings {
    return when (this) {
        is DefaultIncomingServerSettings -> this.toImapServerSettings(password)
        is DemoServerSettings -> this.serverSettings
        else -> throw IllegalArgumentException("Unknown server settings type: $this")
    }
}

private fun DefaultIncomingServerSettings.toImapServerSettings(password: String?): ServerSettings {
    return ServerSettings(
        type = "imap",
        host = hostname.value,
        port = port.value,
        connectionSecurity = connectionSecurity.toConnectionSecurity().toMailConnectionSecurity(),
        authenticationType = authenticationTypes.first().toAuthenticationType().toAuthType(),
        username = username,
        password = password,
        clientCertificateAlias = null,
        extra = ImapStoreSettings.createExtra(
            autoDetectNamespace = true,
            pathPrefix = null,
            useCompression = true,
            sendClientInfo = true,
        ),
    )
}

/**
 * Convert [OutgoingServerSettings] to [ServerSettings].
 *
 * @throws IllegalArgumentException if the server settings type is unknown.
 */
fun OutgoingServerSettings.toServerSettings(password: String?): ServerSettings {
    return when (this) {
        is DefaultOutgoingServerSettings -> this.toSmtpServerSettings(password)
        is DemoServerSettings -> this.serverSettings
        else -> throw IllegalArgumentException("Unknown server settings type: $this")
    }
}

private fun DefaultOutgoingServerSettings.toSmtpServerSettings(password: String?): ServerSettings {
    return ServerSettings(
        type = "smtp",
        host = hostname.value,
        port = port.value,
        connectionSecurity = connectionSecurity.toConnectionSecurity().toMailConnectionSecurity(),
        authenticationType = authenticationTypes.first().toAuthenticationType().toAuthType(),
        username = username,
        password = password,
        clientCertificateAlias = null,
        extra = emptyMap(),
    )
}
