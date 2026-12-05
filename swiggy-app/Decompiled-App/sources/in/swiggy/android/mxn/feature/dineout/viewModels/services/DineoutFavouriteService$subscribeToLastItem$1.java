package in.swiggy.android.mxn.feature.dineout.viewModels.services;

import androidx.work.impl.model.p;
import in.swiggy.android.apputils.models.d;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class DineoutFavouriteService$subscribeToLastItem$1 extends FunctionReferenceImpl implements Function1<f, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        f fVar = (f) obj;
        fVar.getClass();
        ((c) this.receiver).getClass();
        if (fVar instanceof h) {
        } else {
            if (!(fVar instanceof g)) {
                p.j();
                return null;
            }
            g gVar = (g) fVar;
            if (gVar.d() instanceof d) {
                Object objD = gVar.d();
                objD.getClass();
            }
        }
        return Unit.f87273a;
    }
}
