package in.swiggy.android.widget.menu.header.compose.factory;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuHeaderComposeViewModel$init$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        f fVar = (f) this.receiver;
        in.swiggy.android.widget.restaurant.commons.services.i iVar = fVar.f75430l;
        if (zBooleanValue && Intrinsics.e(iVar.f77252l, fVar.u.mId)) {
            fVar.p();
            iVar.f77252l = "0";
        } else if (!zBooleanValue) {
            fVar.F(false);
        }
        return Unit.f87273a;
    }
}
