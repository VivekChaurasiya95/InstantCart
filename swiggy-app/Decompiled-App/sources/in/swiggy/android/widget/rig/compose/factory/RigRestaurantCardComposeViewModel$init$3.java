package in.swiggy.android.widget.rig.compose.factory;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class RigRestaurantCardComposeViewModel$init$3 extends FunctionReferenceImpl implements Function1<in.swiggy.android.tejas.f, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.apputils.models.d dVar;
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
        fVar.getClass();
        b0 b0Var = (b0) this.receiver;
        if (!b0Var.B) {
            if (fVar instanceof in.swiggy.android.tejas.h) {
                dVar = (in.swiggy.android.apputils.models.d) ((in.swiggy.android.tejas.h) fVar).c();
            } else {
                if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                Object objD = ((in.swiggy.android.tejas.g) fVar).d();
                dVar = objD instanceof in.swiggy.android.apputils.models.d ? (in.swiggy.android.apputils.models.d) objD : null;
            }
            if (dVar != null && Intrinsics.e(dVar.f30364a, b0Var.p.mId)) {
                boolean z = dVar.b;
                d0 d0Var = b0Var.y;
                boolean z2 = d0Var.f77476a;
                b0Var.y = z != z2 ? new d0(z, false, z2) : new d0(z2, false, d0Var.f77477c);
                b0Var.z = c0.a(b0Var.z, false, false, false, null, null, 30);
                b0Var.h();
                if ((fVar instanceof in.swiggy.android.tejas.g) && (((in.swiggy.android.tejas.g) fVar).a() instanceof in.swiggy.android.tejas.commons.error.d) && ((Boolean) b0Var.o.invoke()).booleanValue()) {
                    in.swiggy.android.listingkit.interfaces.k.v(b0Var.f77462j, "login", null, null, 6);
                }
            }
        }
        return Unit.f87273a;
    }
}
