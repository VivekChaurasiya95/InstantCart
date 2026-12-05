package in.swiggy.android.foodcart.fragments;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CartLynxFragment$initCartPlugin$plugin$2 extends FunctionReferenceImpl implements Function1<ArrayList<String>, Unit> {
    public CartLynxFragment$initCartPlugin$plugin$2(in.swiggy.android.foodcart.service.b bVar) {
        super(1, bVar, in.swiggy.android.foodcart.service.b.class, "removeHeaders", "removeHeaders(Ljava/util/ArrayList;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ArrayList arrayList = (ArrayList) obj;
        arrayList.getClass();
        in.swiggy.android.foodcart.service.b bVar = (in.swiggy.android.foodcart.service.b) this.receiver;
        bVar.getClass();
        bVar.f51247a.W2 = arrayList;
        return Unit.f87273a;
    }
}
