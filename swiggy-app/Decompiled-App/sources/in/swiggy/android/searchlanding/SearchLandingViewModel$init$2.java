package in.swiggy.android.searchlanding;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchLandingViewModel$init$2 extends FunctionReferenceImpl implements Function1<in.swiggy.android.tejas.feature.listing.l, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.tejas.feature.home.model.m mVarG;
        in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) obj;
        lVar.getClass();
        y yVar = (y) this.receiver;
        if ((((Boolean) yVar.O.getF87262a()).booleanValue() || !yVar.p1) && (mVarG = lVar.g()) != null) {
            yVar.T.d(mVarG, lVar.i(), true);
        }
        return Unit.f87273a;
    }
}
