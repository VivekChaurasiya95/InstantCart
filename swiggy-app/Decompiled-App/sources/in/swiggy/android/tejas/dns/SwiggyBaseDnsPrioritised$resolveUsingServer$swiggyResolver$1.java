package in.swiggy.android.tejas.dns;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SwiggyBaseDnsPrioritised$resolveUsingServer$swiggyResolver$1 extends FunctionReferenceImpl implements kotlin.jvm.functions.c {
    public SwiggyBaseDnsPrioritised$resolveUsingServer$swiggyResolver$1(n nVar) {
        super(3, nVar, n.class, "onDnsResolved", "onDnsResolved(ILjava/lang/String;I)V", 0);
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj).intValue();
        String str = (String) obj2;
        int iIntValue2 = ((Number) obj3).intValue();
        str.getClass();
        ((n) this.receiver).c(iIntValue, iIntValue2, str);
        return Unit.f87273a;
    }
}
