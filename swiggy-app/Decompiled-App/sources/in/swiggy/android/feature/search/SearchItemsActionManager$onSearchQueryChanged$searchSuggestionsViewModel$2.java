package in.swiggy.android.feature.search;

import android.content.SharedPreferences;
import in.swiggy.android.searchutils.SRPSourceScreen;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchItemsActionManager$onSearchQueryChanged$searchSuggestionsViewModel$2 extends FunctionReferenceImpl implements kotlin.jvm.functions.d {
    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        SRPSourceScreen sRPSourceScreen;
        String link;
        String link2;
        in.swiggy.android.tejas.feature.search.models.network.response.suggestions.a aVar = (in.swiggy.android.tejas.feature.search.models.network.response.suggestions.a) obj;
        String str = (String) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        String str2 = (String) obj4;
        aVar.getClass();
        str.getClass();
        e0 e0Var = (e0) this.receiver;
        e0Var.getClass();
        if (zBooleanValue) {
            sRPSourceScreen = SRPSourceScreen.DEFAULT_SUGGESTION;
        } else {
            sRPSourceScreen = Intrinsics.e(str2, "secondary") ? SRPSourceScreen.DEEPLINK_SECONDARY : SRPSourceScreen.SUGGESTION;
        }
        Object obj5 = e0Var.N().get();
        obj5.getClass();
        SharedPreferences sharedPreferences = (SharedPreferences) obj5;
        String strC = aVar.c();
        if (strC == null) {
            strC = "NULL";
        }
        com.facebook.appevents.internal.e.P(sharedPreferences, "SEARCH_TYPE", strC);
        CTA ctaA = aVar.a();
        String link3 = ctaA != null ? ctaA.getLink() : null;
        if ((link3 != null && !StringsKt.T(link3)) || !e0Var.f0() || !in.swiggy.android.mndutils.litemode.a.b) {
            CTA ctaA2 = aVar.a();
            if (ctaA2 != null) {
                String link4 = ctaA2.getLink();
                if (link4 == null) {
                    link4 = "";
                }
                String link5 = ctaA2.getLink();
                if (link5 == null) {
                    link5 = "";
                }
                if (StringsKt.K(link5, "swiggy://stores/instamart?v=1", false)) {
                    String link6 = ctaA2.getLink();
                    link4 = e0.a(link6 != null ? link6 : "", "entryId", str);
                } else {
                    String strY = e0Var.y();
                    if ((strY.equals("explore") || strY.equals("presearch")) && (((link = ctaA2.getLink()) != null && StringsKt.K(link, "swiggy://search", false)) || ((link2 = ctaA2.getLink()) != null && StringsKt.K(link2, "swiggy://explore", false)))) {
                        String link7 = ctaA2.getLink();
                        link4 = e0.a(link7 != null ? link7 : "", "randomTrackingId", str);
                    }
                }
                if (Intrinsics.e(str2, "secondary")) {
                    link4 = e0.a(link4, "submitAction", "DEEPLINK_SECONDARY");
                }
                in.swiggy.android.feature.search.instamart.f.g(e0Var.v(), null, 3);
                in.swiggy.android.listingkit.interfaces.k.v(e0Var.p, ctaA2.getType(), link4, null, 4);
            } else {
                String strD = aVar.d();
                if (strD == null) {
                    strD = "";
                }
                e0.b(e0Var, strD, null, str, sRPSourceScreen.name(), aVar.b(), null, false, null, null, null, null, null, null, null, null, false, null, false, false, 1048530);
            }
        }
        return Unit.f87273a;
    }
}
