package in.swiggy.android.widget.menu.header.compose.factory;

import androidx.work.impl.model.p;
import in.swiggy.android.widget.menu.header.compose.kit.v0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuHeaderComposeViewModel$init$3 extends FunctionReferenceImpl implements Function1<in.swiggy.android.tejas.f, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.apputils.models.d dVar;
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
        fVar.getClass();
        f fVar2 = (f) this.receiver;
        fVar2.getClass();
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
        if (dVar != null && Intrinsics.e(dVar.f30364a, fVar2.u.mId)) {
            fVar2.F(dVar.b);
            if ((fVar instanceof in.swiggy.android.tejas.g) && (((in.swiggy.android.tejas.g) fVar).a() instanceof in.swiggy.android.tejas.commons.error.d)) {
                fVar2.f75422d.p.invoke(v0.f75610a);
            }
        }
        return Unit.f87273a;
    }
}
