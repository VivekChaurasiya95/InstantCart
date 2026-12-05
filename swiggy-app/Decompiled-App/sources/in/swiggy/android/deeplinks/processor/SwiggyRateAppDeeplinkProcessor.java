package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.SwiggyRateAppDeeplinkResolver;
import in.swiggy.android.deeplinks.resolver.interfaces.ISwiggyRateAppDeeplinkResolver;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B!\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/deeplinks/processor/SwiggyRateAppDeeplinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/ISwiggyRateAppDeeplinkResolver;", "Lin/swiggy/android/CommonAppApplication;", "mApp", "Lin/swiggy/android/deeplinks/resolver/SwiggyRateAppDeeplinkResolver;", "swiggyRateAppDeeplinkResolver", "Lin/swiggy/android/differentialapps/b;", "differentialAppExperienceProvider", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/deeplinks/resolver/SwiggyRateAppDeeplinkResolver;Lin/swiggy/android/differentialapps/b;)V", "Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "childIntent", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "", "renderTarget", "(Landroid/content/Intent;Landroidx/appcompat/app/AppCompatActivity;)V", "Lin/swiggy/android/differentialapps/b;", "getDifferentialAppExperienceProvider", "()Lin/swiggy/android/differentialapps/b;", "Companion", "in/swiggy/android/deeplinks/processor/k0", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SwiggyRateAppDeeplinkProcessor extends BaseLinkProcessor<ISwiggyRateAppDeeplinkResolver> {
    public static final int $stable = 8;

    @NotNull
    public static final k0 Companion = new k0();

    @NotNull
    private static final String PLAY_STORE_PACKAGE = "com.android.vending";

    @NotNull
    private final in.swiggy.android.differentialapps.b differentialAppExperienceProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwiggyRateAppDeeplinkProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull SwiggyRateAppDeeplinkResolver swiggyRateAppDeeplinkResolver, @NotNull in.swiggy.android.differentialapps.b bVar) {
        super(commonAppApplication, swiggyRateAppDeeplinkResolver);
        commonAppApplication.getClass();
        swiggyRateAppDeeplinkResolver.getClass();
        bVar.getClass();
        this.differentialAppExperienceProvider = bVar;
    }

    @NotNull
    public final in.swiggy.android.differentialapps.b getDifferentialAppExperienceProvider() {
        return this.differentialAppExperienceProvider;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        this.differentialAppExperienceProvider.getClass();
        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=in.swiggy.android"));
        intent2.setPackage(PLAY_STORE_PACKAGE);
        return intent2;
    }

    @Override // in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor, in.swiggy.android.deeplink.IDeepLinkProcessor
    public void renderTarget(@NotNull Intent childIntent, @NotNull AppCompatActivity activity) {
        childIntent.getClass();
        activity.getClass();
        try {
            activity.startActivity(childIntent);
        } catch (Exception unused) {
            this.differentialAppExperienceProvider.getClass();
            activity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://play.google.com/store/apps/details?id=in.swiggy.android")));
        }
    }
}
