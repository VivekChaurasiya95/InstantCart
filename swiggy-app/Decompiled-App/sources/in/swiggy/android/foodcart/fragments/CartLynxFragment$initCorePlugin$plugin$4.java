package in.swiggy.android.foodcart.fragments;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CartLynxFragment$initCorePlugin$plugin$4 extends FunctionReferenceImpl implements Function1<String, String> {
    public CartLynxFragment$initCorePlugin$plugin$4(in.swiggy.android.foodcart.service.b bVar) {
        super(1, bVar, in.swiggy.android.foodcart.service.b.class, "getHeaderKeyValue", "getHeaderKeyValue(Ljava/lang/String;)Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        in.swiggy.android.foodcart.service.b bVar = (in.swiggy.android.foodcart.service.b) this.receiver;
        bVar.getClass();
        return (String) bVar.f51247a.F1().get(str);
    }
}
