package in.swiggy.android.suggesterpage.viewmodel;

import defpackage.w;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SuggesterFragmentViewModel$onSearchQueryChanged$2 extends FunctionReferenceImpl implements kotlin.jvm.functions.d {
    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        in.swiggy.android.tejas.feature.search.models.network.response.suggestions.a aVar = (in.swiggy.android.tejas.feature.search.models.network.response.suggestions.a) obj;
        String str = (String) obj2;
        ((Boolean) obj3).getClass();
        String str2 = (String) obj4;
        aVar.getClass();
        str.getClass();
        d dVar = (d) this.receiver;
        in.swiggy.android.suggesterpage.services.a aVar2 = dVar.f64693d;
        CTA ctaA = aVar.a();
        if (com.google.android.play.core.appupdate.b.v0(ctaA != null ? ctaA.getLink() : null)) {
            CTA ctaA2 = aVar.a();
            String strN = com.airbnb.lottie.compose.a.n(ctaA2 != null ? ctaA2.getLink() : null, dVar.S3(), "&screenSource=FOOD", d.T3(str), dVar.R3());
            if (Intrinsics.e(str2, "secondary")) {
                strN = strN.concat("&submitAction=DEEPLINK_SECONDARY");
            }
            aVar2.a(dVar.V3(), strN);
        } else {
            String strD = aVar.d();
            if (strD == null) {
                strD = "";
            }
            String strConcat = "query=".concat(strD);
            String strS3 = dVar.S3();
            String strT3 = d.T3(str);
            String strR3 = dVar.R3();
            StringBuilder sbW = w.w("swiggy://explore?", strConcat, strS3, "&screenSource=FOOD", strT3);
            sbW.append(strR3);
            String string = sbW.toString();
            if (Intrinsics.e(str2, "secondary")) {
                string = string.concat("&submitAction=DEEPLINK_SECONDARY");
            }
            aVar2.a(dVar.V3(), string);
        }
        return Unit.f87273a;
    }
}
