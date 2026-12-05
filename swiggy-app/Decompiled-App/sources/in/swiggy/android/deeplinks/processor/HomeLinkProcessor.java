package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.deeplinks.resolver.HomeLinkResolver;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/deeplinks/processor/HomeLinkProcessor;", "Lin/swiggy/android/deeplinks/processor/HomeTabBaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/HomeLinkResolver;", "mApp", "Lin/swiggy/android/CommonAppApplication;", "homeLinkResolver", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/deeplinks/resolver/HomeLinkResolver;)V", "renderTarget", "", "childIntent", "Landroid/content/Intent;", "activity", "Landroidx/appcompat/app/AppCompatActivity;", Labels.HyperSdk.PROCESS, "intent", "getIntentForHomeActivity", "Landroid/os/Bundle;", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class HomeLinkProcessor extends HomeTabBaseLinkProcessor<HomeLinkResolver> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeLinkProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull HomeLinkResolver homeLinkResolver) {
        super(commonAppApplication, homeLinkResolver);
        commonAppApplication.getClass();
        homeLinkResolver.getClass();
    }

    @Override // in.swiggy.android.deeplinks.processor.HomeTabBaseLinkProcessor
    @NotNull
    public Bundle getIntentForHomeActivity(@NotNull Intent intent, @NotNull AppCompatActivity activity) {
        intent.getClass();
        activity.getClass();
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        extras.putString("launchActivity", activity.getClass().getSimpleName());
        extras.putString("landingActivity", "home");
        return extras;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        Intent intent2 = new Intent(getMApp(), (Class<?>) HomeActivity.class);
        intent2.setAction(intent.getAction());
        intent2.setData(intent.getData());
        intent2.putExtra("landingActivity", "home");
        return intent2;
    }

    @Override // in.swiggy.android.deeplinks.processor.HomeTabBaseLinkProcessor, in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor, in.swiggy.android.deeplink.IDeepLinkProcessor
    public void renderTarget(@NotNull Intent childIntent, @NotNull AppCompatActivity activity) {
        childIntent.getClass();
        activity.getClass();
        childIntent.putExtra("fromWebCart", true);
        super.renderTarget(childIntent, activity);
    }
}
