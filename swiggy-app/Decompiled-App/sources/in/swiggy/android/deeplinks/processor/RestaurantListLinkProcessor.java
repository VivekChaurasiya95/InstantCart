package in.swiggy.android.deeplinks.processor;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.SwiggyApplication;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.deeplinks.resolver.interfaces.IRestaurantListLinkResolver;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/deeplinks/processor/RestaurantListLinkProcessor;", "Lin/swiggy/android/deeplinks/processor/HomeTabBaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IRestaurantListLinkResolver;", "Lin/swiggy/android/SwiggyApplication;", "mApp", "restaurantListLinkResolver", "<init>", "(Lin/swiggy/android/SwiggyApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IRestaurantListLinkResolver;)V", "Landroid/content/Intent;", "intent", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Landroid/os/Bundle;", "getIntentForHomeActivity", "(Landroid/content/Intent;Landroidx/appcompat/app/AppCompatActivity;)Landroid/os/Bundle;", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestaurantListLinkProcessor extends HomeTabBaseLinkProcessor<IRestaurantListLinkResolver> {
    public static final int $stable = HomeTabBaseLinkProcessor.$stable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestaurantListLinkProcessor(@NotNull SwiggyApplication swiggyApplication, @NotNull IRestaurantListLinkResolver iRestaurantListLinkResolver) {
        super(swiggyApplication, iRestaurantListLinkResolver);
        swiggyApplication.getClass();
        iRestaurantListLinkResolver.getClass();
    }

    @Override // in.swiggy.android.deeplinks.processor.HomeTabBaseLinkProcessor
    @NotNull
    public Bundle getIntentForHomeActivity(@NotNull Intent intent, @NotNull AppCompatActivity activity) {
        intent.getClass();
        activity.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("landingActivity", intent.getStringExtra("landingActivity"));
        bundle.putString("launchReferrer", intent.getStringExtra("launchReferrer"));
        bundle.putDouble("lat", intent.getDoubleExtra("lat", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
        bundle.putDouble("lng", intent.getDoubleExtra("lng", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
        return bundle;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        Double dF;
        Double dF2;
        intent.getClass();
        Uri uri = Uri.parse(intent.getDataString());
        Intent intent2 = new Intent(getMApp(), (Class<?>) HomeActivity.class);
        intent2.setAction(intent.getAction());
        intent2.setData(intent.getData());
        intent2.putExtra("landingActivity", "restaurantList");
        intent2.putExtra("launchReferrer", intent.getDataString());
        String queryParameter = uri.getQueryParameter("lat");
        double dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        intent2.putExtra("lat", (queryParameter == null || (dF2 = kotlin.text.w.f(queryParameter)) == null) ? 0.0d : dF2.doubleValue());
        String queryParameter2 = uri.getQueryParameter("lng");
        if (queryParameter2 != null && (dF = kotlin.text.w.f(queryParameter2)) != null) {
            dDoubleValue = dF.doubleValue();
        }
        intent2.putExtra("lng", dDoubleValue);
        intent2.putExtra("deeplink", intent.getDataString());
        return intent2;
    }
}
