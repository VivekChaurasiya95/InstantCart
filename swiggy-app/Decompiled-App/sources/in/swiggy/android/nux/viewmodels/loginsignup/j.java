package in.swiggy.android.nux.viewmodels.loginsignup;

import in.swiggy.android.commons.utils.w;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.b0;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends kotlin.coroutines.a implements b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61067a;
    public final /* synthetic */ n b;

    /* JADX WARN: Illegal instructions before constructor call */
    public j(n nVar, int i2) {
        this.f61067a = i2;
        switch (i2) {
            case 1:
                a0 a0Var = a0.f87708a;
                this.b = nVar;
                super(a0Var);
                break;
            default:
                a0 a0Var2 = a0.f87708a;
                this.b = nVar;
                super(a0Var2);
                break;
        }
    }

    @Override // kotlinx.coroutines.b0
    public final void I(Throwable th, CoroutineContext coroutineContext) {
        int i2 = this.f61067a;
        n nVar = this.b;
        switch (i2) {
            case 0:
                w.l("n", th);
                nVar.u4();
                break;
            default:
                w.l("n", th);
                nVar.u4();
                break;
        }
    }
}
