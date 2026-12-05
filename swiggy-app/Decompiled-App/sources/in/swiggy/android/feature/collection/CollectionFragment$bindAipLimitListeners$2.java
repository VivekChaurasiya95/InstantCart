package in.swiggy.android.feature.collection;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class CollectionFragment$bindAipLimitListeners$2 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public CollectionFragment$bindAipLimitListeners$2(in.swiggy.android.mvvm.aarch.a aVar) {
        super(1, aVar, k0.class, "onAipItemLimitExceeded", "onAipItemLimitExceeded(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        k0 k0Var = (k0) this.receiver;
        k0Var.getClass();
        if (!StringsKt.T(str)) {
            k0Var.U7(str);
        }
        return Unit.f87273a;
    }
}
