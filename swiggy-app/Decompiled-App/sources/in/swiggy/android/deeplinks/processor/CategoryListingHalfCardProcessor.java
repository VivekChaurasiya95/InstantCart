package in.swiggy.android.deeplinks.processor;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.deeplinks.resolver.interfaces.ICategoryListingHalfCardResolver;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/deeplinks/processor/CategoryListingHalfCardProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/ICategoryListingHalfCardResolver;", "Landroid/app/Application;", "mApp", "categoryListingHalfCardResolver", "Ldagger/a;", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "<init>", "(Landroid/app/Application;Lin/swiggy/android/deeplinks/resolver/interfaces/ICategoryListingHalfCardResolver;Ldagger/a;)V", "", "deeplink", "Landroid/os/Bundle;", "getBundleFromDeeplink", "(Ljava/lang/String;)Landroid/os/Bundle;", "Landroid/content/Intent;", "intent", "getBundleFromIntent", "(Landroid/content/Intent;)Landroid/os/Bundle;", Labels.HyperSdk.PROCESS, "(Landroid/content/Intent;)Landroid/content/Intent;", "Ldagger/a;", "getFeatureFlags", "()Ldagger/a;", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CategoryListingHalfCardProcessor extends BaseLinkProcessor<ICategoryListingHalfCardResolver> {
    public static final int $stable = 8;

    @NotNull
    private final dagger.a featureFlags;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryListingHalfCardProcessor(@NotNull Application application, @NotNull ICategoryListingHalfCardResolver iCategoryListingHalfCardResolver, @NotNull dagger.a aVar) {
        super(application, iCategoryListingHalfCardResolver);
        application.getClass();
        iCategoryListingHalfCardResolver.getClass();
        aVar.getClass();
        this.featureFlags = aVar;
    }

    private final Bundle getBundleFromDeeplink(String deeplink) {
        Uri uri = Uri.parse(deeplink);
        Bundle bundleB = com.airbnb.lottie.compose.a.b("type", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.ACTION_TYPE);
        if (Intrinsics.e(uri.getHost(), "contextual_discovery")) {
            bundleB.putString("page_type", "contextual_discovery");
        }
        String queryParameter = uri.getQueryParameter("theme_id");
        if (queryParameter != null) {
            bundleB.putString("theme_id", queryParameter);
        }
        String queryParameter2 = uri.getQueryParameter("query");
        if (queryParameter2 != null) {
            bundleB.putString("query", queryParameter2);
        }
        String queryParameter3 = uri.getQueryParameter("selected_category_id");
        if (queryParameter3 != null) {
            bundleB.putString("selected_category_id", queryParameter3);
        }
        return bundleB;
    }

    private final Bundle getBundleFromIntent(Intent intent) {
        Bundle bundle = new Bundle();
        Bundle extras = intent.getExtras();
        Serializable serializable = extras != null ? extras.getSerializable("parentData") : null;
        ArrayList arrayList = serializable instanceof ArrayList ? (ArrayList) serializable : null;
        if (arrayList != null) {
            bundle.putSerializable("parentData", arrayList);
        }
        return bundle;
    }

    @NotNull
    public final dagger.a getFeatureFlags() {
        return this.featureFlags;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        Activity activityM;
        intent.getClass();
        String dataString = intent.getDataString();
        if (dataString == null) {
            return new Intent();
        }
        Application mApp = getMApp();
        CommonAppApplication commonAppApplication = mApp instanceof CommonAppApplication ? (CommonAppApplication) mApp : null;
        if (commonAppApplication == null || (activityM = commonAppApplication.m()) == null) {
            return new Intent();
        }
        Intent intent2 = new Intent(getMApp(), activityM.getClass());
        intent2.setAction(intent.getAction());
        intent2.setData(intent.getData());
        intent2.setFlags(536870912);
        intent2.putExtras(getBundleFromDeeplink(dataString));
        intent2.putExtras(getBundleFromIntent(intent));
        return intent2;
    }
}
