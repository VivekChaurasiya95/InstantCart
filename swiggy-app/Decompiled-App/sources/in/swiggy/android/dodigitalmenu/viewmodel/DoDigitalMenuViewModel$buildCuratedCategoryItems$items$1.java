package in.swiggy.android.dodigitalmenu.viewmodel;

import in.swiggy.android.dodigitalmenu.analytics.CurationAnalyticsSurface;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DoDigitalMenuViewModel$buildCuratedCategoryItems$items$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Boolean bool = (Boolean) obj;
        boolean zBooleanValue = bool.booleanValue();
        e0 e0Var = (e0) this.receiver;
        if (!e0Var.V) {
            e0Var.V = true;
            String str = zBooleanValue ? "click-usefull" : "click-not-useful";
            in.swiggy.android.analytics.interfaces.a aVarP4 = e0Var.p4();
            String strC4 = e0Var.c4();
            CurationAnalyticsSurface curationAnalyticsSurface = CurationAnalyticsSurface.FEEDBACK;
            e0Var.p4().d(aVarP4.i("DO-QR-Menu-Page", str, "Just for you", "0", in.swiggy.android.dodigitalmenu.analytics.a.a(strC4, null, curationAnalyticsSurface, null, null, bool, 90), kotlin.collections.p0.k(e0Var.d4(), kotlin.collections.p0.g(new Pair("source_section", "dm_curated_for_you"), new Pair("analytics_surface", curationAnalyticsSurface.getValue()), new Pair("feedback_helpful", String.valueOf(zBooleanValue))))));
        }
        return Unit.f87273a;
    }
}
