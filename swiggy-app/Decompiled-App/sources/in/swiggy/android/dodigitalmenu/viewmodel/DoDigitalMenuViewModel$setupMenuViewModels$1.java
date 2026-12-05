package in.swiggy.android.dodigitalmenu.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.viewmodel.DoDigitalMenuViewModel", f = "DoDigitalMenuViewModel.kt", l = {823}, m = "setupMenuViewModels", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class DoDigitalMenuViewModel$setupMenuViewModels$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f46369a;
    public final /* synthetic */ e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f46370c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoDigitalMenuViewModel$setupMenuViewModels$1(e0 e0Var, kotlin.coroutines.d dVar) {
        super(dVar);
        this.b = e0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f46369a = obj;
        this.f46370c |= Integer.MIN_VALUE;
        return this.b.V4(this);
    }
}
