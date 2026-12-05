package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activities.DeepLinkActivity;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.IRatingSampleResolver;
import in.swiggy.android.feature.rating.sampling.ui.RatingSampleHalfCardFragment;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u001a\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/deeplinks/processor/RatingSampleDeeplinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IRatingSampleResolver;", "mApp", "Lin/swiggy/android/CommonAppApplication;", "ratingSampleResolver", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IRatingSampleResolver;)V", Labels.HyperSdk.PROCESS, "Landroid/content/Intent;", "intent", "renderTarget", "", "childIntent", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "startHomeActivityWithExtras", "data", "Landroid/net/Uri;", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RatingSampleDeeplinkProcessor extends BaseLinkProcessor<IRatingSampleResolver> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RatingSampleDeeplinkProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull IRatingSampleResolver iRatingSampleResolver) {
        super(commonAppApplication, iRatingSampleResolver);
        commonAppApplication.getClass();
        iRatingSampleResolver.getClass();
    }

    private final void startHomeActivityWithExtras(AppCompatActivity activity, Uri data) {
        Intent intent = new Intent(getMApp(), (Class<?>) HomeActivity.class);
        intent.putExtra("landingActivity", "externalWidget");
        intent.setData(data);
        activity.startActivity(intent);
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        intent.getClass();
        String dataString = intent.getDataString();
        if (dataString == null) {
            dataString = "";
        }
        Uri uri = Uri.parse(dataString);
        String queryParameter = uri.getQueryParameter("source");
        if (queryParameter != null) {
            intent.putExtra("source", queryParameter);
        }
        String queryParameter2 = uri.getQueryParameter("refresh_type");
        if (queryParameter2 != null) {
            intent.putExtra("refresh_type", queryParameter2);
        }
        return intent;
    }

    @Override // in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor, in.swiggy.android.deeplink.IDeepLinkProcessor
    public void renderTarget(@NotNull Intent childIntent, @NotNull AppCompatActivity activity) {
        childIntent.getClass();
        activity.getClass();
        if (activity instanceof DeepLinkActivity) {
            startHomeActivityWithExtras(activity, childIntent.getData());
        } else {
            if (activity.getSupportFragmentManager().isDestroyed()) {
                return;
            }
            int i2 = RatingSampleHalfCardFragment.g2;
            in.swiggy.android.dodineoutwidgets.di.a.M(in.swiggy.android.widget.multisizemxn.item.n.D(childIntent.getExtras()), activity.getSupportFragmentManager(), "RatingSampleHalfCardFragment", false);
        }
    }
}
