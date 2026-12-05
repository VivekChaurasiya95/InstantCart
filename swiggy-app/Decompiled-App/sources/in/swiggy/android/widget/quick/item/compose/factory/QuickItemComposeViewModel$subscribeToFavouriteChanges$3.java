package in.swiggy.android.widget.quick.item.compose.factory;

import androidx.work.impl.model.p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class QuickItemComposeViewModel$subscribeToFavouriteChanges$3 extends FunctionReferenceImpl implements Function1<in.swiggy.android.tejas.f, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.apputils.models.d dVar;
        boolean z;
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
        fVar.getClass();
        c cVar = (c) this.receiver;
        cVar.getClass();
        if (fVar instanceof in.swiggy.android.tejas.h) {
            dVar = (in.swiggy.android.apputils.models.d) ((in.swiggy.android.tejas.h) fVar).c();
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                p.j();
                return null;
            }
            Object objD = ((in.swiggy.android.tejas.g) fVar).d();
            dVar = objD instanceof in.swiggy.android.apputils.models.d ? (in.swiggy.android.apputils.models.d) objD : null;
        }
        if (dVar != null && Intrinsics.e(dVar.f30364a, cVar.f76509l.mId) && (z = dVar.b) != cVar.s) {
            cVar.t(z);
        }
        return Unit.f87273a;
    }
}
