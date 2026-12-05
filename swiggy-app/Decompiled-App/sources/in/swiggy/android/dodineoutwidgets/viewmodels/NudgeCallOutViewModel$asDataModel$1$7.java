package in.swiggy.android.dodineoutwidgets.viewmodels;

import android.net.Uri;
import com.facebook.appevents.j;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class NudgeCallOutViewModel$asDataModel$1$7 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String screenName;
        String clickObjectName;
        String value;
        String str = (String) obj;
        str.getClass();
        f fVar = (f) this.receiver;
        fVar.getClass();
        if (j.O(Uri.parse(str).getQueryParameter("disableLiteMode"), false)) {
            in.swiggy.android.mndutils.litemode.a.f57155a.c();
        }
        k kVar = fVar.f46761k;
        if (kVar == null) {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
        k.v(kVar, "deeplink", str, null, 4);
        AnalyticsData analyticsData = fVar.f46752a.getAnalyticsData();
        in.swiggy.android.analytics.interfaces.a aVar = fVar.f46755e;
        if (aVar == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = fVar.b;
        }
        if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
            clickObjectName = "offer_panel_dinecash_offer_callout_faq";
        }
        if (analyticsData == null || (value = analyticsData.getValue()) == null) {
            value = "dinecash_plus_callout";
        }
        in.swiggy.android.analytics.gtm.c cVarS = aVar.s(screenName, clickObjectName, value, 9999, analyticsData != null ? analyticsData.getContext() : null, analyticsData != null ? analyticsData.getExtraData() : null);
        in.swiggy.android.analytics.interfaces.a aVar2 = fVar.f46755e;
        if (aVar2 != null) {
            aVar2.d(cVarS);
            return Unit.f87273a;
        }
        Intrinsics.l("swiggyEventHandler");
        throw null;
    }
}
