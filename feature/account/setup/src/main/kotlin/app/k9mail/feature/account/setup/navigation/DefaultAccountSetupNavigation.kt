package app.k9mail.feature.account.setup.navigation

import androidx.navigation.NavGraphBuilder
import app.k9mail.feature.account.setup.navigation.AccountSetupRoute.AccountSetupRoute
import net.thunderbird.core.ui.navigation.deepLinkComposable

class DefaultAccountSetupNavigation : AccountSetupNavigation {

    override fun registerRoutes(
        navGraphBuilder: NavGraphBuilder,
        onBack: () -> Unit,
        onFinish: (app.k9mail.feature.account.setup.navigation.AccountSetupRoute) -> Unit,
    ) {
        with(navGraphBuilder) {
            deepLinkComposable<AccountSetupRoute>(
                basePath = AccountSetupRoute.BASE_PATH,
            ) {
                AccountSetupNavHost(
                    onBack = onBack,
                    onFinish = onFinish,
                )
            }
        }
    }
}
