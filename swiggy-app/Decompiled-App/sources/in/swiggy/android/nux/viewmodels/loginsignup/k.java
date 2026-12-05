package in.swiggy.android.nux.viewmodels.loginsignup;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61068a;
    public final /* synthetic */ n b;

    public /* synthetic */ k(n nVar, int i2) {
        this.f61068a = i2;
        this.b = nVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) throws Throwable {
        int i2 = this.f61068a;
        n nVar = this.b;
        switch (i2) {
            case 0:
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                Object objD = kotlinx.coroutines.n.D(kotlinx.coroutines.internal.m.f88127a, new ForgotPasswordOTPViewModel$sendAccountDeleteRequest$1$1$1$1(nVar, (in.swiggy.android.tejas.f) obj, null), dVar);
                return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
            default:
                kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                Object objD2 = kotlinx.coroutines.n.D(kotlinx.coroutines.internal.m.f88127a, new ForgotPasswordOTPViewModel$sendAccountDeletionOtp$1$1$1(nVar, (in.swiggy.android.tejas.f) obj, null), dVar);
                return objD2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objD2 : Unit.f87273a;
        }
    }
}
