package app.k9mail.feature.onboarding.main.navigation

import androidx.navigation.NavGraphBuilder
import app.k9mail.feature.onboarding.main.navigation.OnboardingRoute.ThundermailOnboardingRoute
import net.thunderbird.core.ui.navigation.deepLinkComposable

class DefaultOnboardingNavigation : OnboardingNavigation {
    override fun registerRoutes(
        navGraphBuilder: NavGraphBuilder,
        onBack: () -> Unit,
        onFinish: (OnboardingRoute) -> Unit,
    ) {
        with(navGraphBuilder) {
            deepLinkComposable<ThundermailOnboardingRoute>(ThundermailOnboardingRoute.BASE_PATH) {
                OnboardingNavHost(
                    onFinish = onFinish,
                )
            }
        }
    }
}
