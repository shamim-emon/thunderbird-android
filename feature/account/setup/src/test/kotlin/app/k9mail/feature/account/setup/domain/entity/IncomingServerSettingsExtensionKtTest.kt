package app.k9mail.feature.account.setup.domain.entity

import app.k9mail.autodiscovery.api.AuthenticationType
import app.k9mail.autodiscovery.api.DefaultIncomingServerSettings
import app.k9mail.feature.account.common.domain.entity.IncomingProtocolType
import assertk.assertThat
import assertk.assertions.isEqualTo
import net.thunderbird.core.common.net.toHostname
import net.thunderbird.core.common.net.toPort
import org.junit.Test

class IncomingServerSettingsExtensionKtTest {

    @Test
    fun `should map all DefaultServerSettings to IncomingProtocolType IMAP`() {
        val defaultIncomingServerSettings = DefaultIncomingServerSettings(
            hostname = "example.com".toHostname(),
            port = 993.toPort(),
            connectionSecurity = AutoDiscoveryConnectionSecurity.TLS,
            authenticationTypes = listOf(AuthenticationType.PasswordCleartext),
            username = "username",
        )

        assertThat(defaultIncomingServerSettings.toIncomingProtocolType()).isEqualTo(IncomingProtocolType.IMAP)
    }
}
