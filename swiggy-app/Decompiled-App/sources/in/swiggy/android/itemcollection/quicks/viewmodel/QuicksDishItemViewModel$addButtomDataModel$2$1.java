package in.swiggy.android.itemcollection.quicks.viewmodel;

import in.swiggy.android.listingkit.interfaces.k;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class QuicksDishItemViewModel$addButtomDataModel$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        d dVar = (d) this.receiver;
        dVar.getClass();
        HashMap mapE = p0.e(new Pair("cartSource", "Quicks"), new Pair("cartEntry", "Quicks"));
        dagger.a aVar = dVar.q;
        if (aVar == null) {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        k.v((k) obj, "web_cart", null, mapE, 2);
        return Unit.f87273a;
    }
}
