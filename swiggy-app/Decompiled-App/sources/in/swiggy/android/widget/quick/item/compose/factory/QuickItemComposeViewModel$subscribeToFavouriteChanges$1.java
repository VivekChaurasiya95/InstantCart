package in.swiggy.android.widget.quick.item.compose.factory;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class QuickItemComposeViewModel$subscribeToFavouriteChanges$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        c cVar = (c) this.receiver;
        in.swiggy.android.widget.restaurant.commons.services.i iVar = (in.swiggy.android.widget.restaurant.commons.services.i) cVar.f76508k.f35725e;
        if (zBooleanValue && Intrinsics.e(iVar.f77252l, cVar.f76509l.mId)) {
            iVar.getClass();
            iVar.f77252l = "0";
            cVar.o();
        } else if (!zBooleanValue) {
            cVar.t(false);
        }
        return Unit.f87273a;
    }
}
