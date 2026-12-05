package in.swiggy.android.accounts.fragment;

import in.swiggy.android.accounts.viewmodel.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class AccountFragment$ComposeAccountScreen$1$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        AccountFragment accountFragment = (AccountFragment) this.receiver;
        int i2 = AccountFragment.U1;
        ((m) accountFragment.u1()).p0.B.invoke(Boolean.valueOf(!zBooleanValue));
        return Unit.f87273a;
    }
}
