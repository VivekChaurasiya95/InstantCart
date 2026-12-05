package in.swiggy.android.dodigitalmenu.ui.fragment;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.ui.fragment.DoDigitalMenuFragment", f = "DoDigitalMenuFragment.kt", l = {1138}, m = "getViewType", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DoDigitalMenuFragment$getViewType$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f46187a;
    public final /* synthetic */ DoDigitalMenuFragment b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f46188c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoDigitalMenuFragment$getViewType$1(DoDigitalMenuFragment doDigitalMenuFragment, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.b = doDigitalMenuFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f46187a = obj;
        this.f46188c |= Integer.MIN_VALUE;
        return DoDigitalMenuFragment.B1(this.b, this);
    }
}
