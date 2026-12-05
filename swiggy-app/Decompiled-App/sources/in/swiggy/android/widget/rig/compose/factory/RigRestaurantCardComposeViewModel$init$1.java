package in.swiggy.android.widget.rig.compose.factory;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class RigRestaurantCardComposeViewModel$init$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        b0 b0Var = (b0) this.receiver;
        in.swiggy.android.widget.restaurant.commons.services.i iVar = b0Var.f77459g;
        if (!b0Var.B) {
            if (zBooleanValue && ((Boolean) b0Var.o.invoke()).booleanValue() && Intrinsics.e(iVar.f77252l, b0Var.p.mId)) {
                b0Var.s();
                iVar.f77252l = "0";
            } else if (!zBooleanValue) {
                iVar.f77246f.onNext(in.swiggy.android.tejas.f.a.b(in.swiggy.android.tejas.f.Companion, new in.swiggy.android.apputils.models.d("0", 4, false, false), null, 6));
                b0Var.y = new d0(false, false, b0Var.y.f77476a);
                b0Var.z = c0.a(b0Var.z, false, false, false, null, null, 30);
                b0Var.h();
            }
        }
        return Unit.f87273a;
    }
}
