package in.swiggy.android.deeplinks.processor;

import android.app.Application;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.resolver.interfaces.IEdmLinkResolver;
import in.swiggy.android.feature.rating.ui.InstamartRatingActivity;
import in.swiggy.android.swiggylynx.model.DeliveryRatingClickEventNavArgs;
import in.swiggy.android.swiggylynx.plugin.SwiggyLynxPluginData;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.tejas.feature.edm.model.EdmRatingType;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.x0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B3\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/deeplinks/processor/EdmLinkProcessor;", "Lin/swiggy/android/commonapp_kit/deeplink/BaseLinkProcessor;", "Lin/swiggy/android/deeplinks/resolver/interfaces/IEdmLinkResolver;", "Lin/swiggy/android/CommonAppApplication;", "mApp", "edmLinkResolver", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "featureFlags", "Lin/swiggy/android/commoninterfaces/a;", "kClassProvider", "<init>", "(Lin/swiggy/android/CommonAppApplication;Lin/swiggy/android/deeplinks/resolver/interfaces/IEdmLinkResolver;Landroid/content/SharedPreferences;Lin/swiggy/android/commons/featureFlags/IFeatureFlags;Lin/swiggy/android/commoninterfaces/a;)V", "Landroid/content/Intent;", "intent", "openInstamartRating", "(Landroid/content/Intent;)Landroid/content/Intent;", Labels.HyperSdk.PROCESS, "Landroid/content/SharedPreferences;", "Lin/swiggy/android/commons/featureFlags/IFeatureFlags;", "Lin/swiggy/android/commoninterfaces/a;", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EdmLinkProcessor extends BaseLinkProcessor<IEdmLinkResolver> {
    public static final int $stable = 8;

    @NotNull
    private final IFeatureFlags featureFlags;

    @NotNull
    private final in.swiggy.android.commoninterfaces.a kClassProvider;

    @NotNull
    private final SharedPreferences sharedPreferences;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EdmLinkProcessor(@NotNull CommonAppApplication commonAppApplication, @NotNull IEdmLinkResolver iEdmLinkResolver, @NotNull SharedPreferences sharedPreferences, @NotNull IFeatureFlags iFeatureFlags, @NotNull in.swiggy.android.commoninterfaces.a aVar) {
        super(commonAppApplication, iEdmLinkResolver);
        commonAppApplication.getClass();
        iEdmLinkResolver.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        aVar.getClass();
        this.sharedPreferences = sharedPreferences;
        this.featureFlags = iFeatureFlags;
        this.kClassProvider = aVar;
    }

    private final Intent openInstamartRating(Intent intent) {
        Uri uri = Uri.parse(intent.getDataString());
        String queryParameter = uri.getQueryParameter("order_id");
        String queryParameter2 = uri.getQueryParameter("rate_subtype");
        String queryParameter3 = uri.getQueryParameter("rate_source");
        Intent intentI = in.swiggy.android.widget.instamart.item.kit.marker.c.i(getMApp(), this.featureFlags, this.kClassProvider, queryParameter == null ? "" : queryParameter, kotlin.collections.a0.k(queryParameter2), queryParameter3);
        if (intentI != null) {
            intentI.addFlags(getIntentFlags());
            return intentI;
        }
        Intent intent2 = new Intent(getMApp(), (Class<?>) InstamartRatingActivity.class);
        intent2.putExtra("order_id", queryParameter);
        intent2.putExtra("rating_type", new String[]{queryParameter2});
        intent2.putExtra("rate_source", queryParameter3);
        intent2.addFlags(getIntentFlags());
        return intent2;
    }

    @Override // in.swiggy.android.deeplink.IDeepLinkProcessor
    @NotNull
    public Intent process(@NotNull Intent intent) {
        EdmRatingType edmRatingTypeA;
        Object failure;
        intent.getClass();
        Uri uri = Uri.parse(intent.getDataString());
        String queryParameter = uri.getQueryParameter("order_id");
        if (queryParameter == null) {
            queryParameter = "";
        }
        String str = queryParameter;
        String queryParameter2 = uri.getQueryParameter("rating_type");
        if (queryParameter2 == null || (edmRatingTypeA = in.swiggy.android.feature.rating.a.a(queryParameter2)) == null) {
            edmRatingTypeA = EdmRatingType.restaurant;
        }
        EdmRatingType edmRatingType = edmRatingTypeA;
        if (edmRatingType == EdmRatingType.instamart) {
            return openInstamartRating(intent);
        }
        try {
            kotlin.k kVar = Result.b;
            String queryParameter3 = uri.getQueryParameter("pre_rating");
            failure = Integer.valueOf(queryParameter3 != null ? Integer.parseInt(queryParameter3) : 0);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (Result.a(failure) != null) {
            failure = 0;
        }
        int iIntValue = ((Number) failure).intValue();
        boolean zO = com.facebook.appevents.j.O(uri.getQueryParameter("rate_all"), false);
        String queryParameter4 = uri.getQueryParameter("rating_source");
        String strB = in.swiggy.android.feature.rating.a.b(this.sharedPreferences, str, edmRatingType, iIntValue, zO, queryParameter4, null, null, 96);
        Set setB = x0.b(new SwiggyLynxPluginData.PaymentLynxPluginData());
        DeliveryRatingClickEventNavArgs deliveryRatingClickEventNavArgs = new DeliveryRatingClickEventNavArgs(queryParameter4, null, str);
        Application mApp = getMApp();
        LynxData lynxData = new LynxData(strB, false, 22, null, setB, null, false, null, 234, null);
        Intent intent2 = new Intent(mApp, (Class<?>) LynxActivity.class);
        intent2.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, deliveryRatingClickEventNavArgs, null, null, null, null, ModuleDescriptor.MODULE_VERSION).b());
        return intent2;
    }
}
