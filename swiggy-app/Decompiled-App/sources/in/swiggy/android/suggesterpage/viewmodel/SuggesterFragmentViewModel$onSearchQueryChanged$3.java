package in.swiggy.android.suggesterpage.viewmodel;

import defpackage.w;
import in.swiggy.android.searchutils.SRPSourceScreen;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SuggesterFragmentViewModel$onSearchQueryChanged$3 extends FunctionReferenceImpl implements kotlin.jvm.functions.d {
    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        in.swiggy.android.tejas.feature.search.suggestions.model.b bVar = (in.swiggy.android.tejas.feature.search.suggestions.model.b) obj;
        String str = (String) obj2;
        bVar.getClass();
        str.getClass();
        ((SRPSourceScreen) obj4).getClass();
        d dVar = (d) this.receiver;
        in.swiggy.android.suggesterpage.services.a aVar = dVar.f64693d;
        CTA ctaP = bVar.p();
        if (com.google.android.play.core.appupdate.b.v0(ctaP != null ? ctaP.getLink() : null)) {
            CTA ctaP2 = bVar.p();
            aVar.a(dVar.V3(), com.airbnb.lottie.compose.a.n(ctaP2 != null ? ctaP2.getLink() : null, dVar.S3(), "&screenSource=FOOD", d.T3(str), dVar.R3()));
        } else {
            String strS = bVar.S();
            if (strS == null) {
                strS = "";
            }
            String strConcat = "query=".concat(strS);
            String strS3 = dVar.S3();
            String strT3 = d.T3(str);
            String strR3 = dVar.R3();
            StringBuilder sbW = w.w("swiggy://explore?", strConcat, strS3, "&screenSource=FOOD", strT3);
            sbW.append(strR3);
            aVar.a(dVar.V3(), sbW.toString());
        }
        return Unit.f87273a;
    }
}
