package kotlinx.coroutines;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88146a;
    public final Object b;

    public /* synthetic */ j(Object obj, int i2) {
        this.f88146a = i2;
        this.b = obj;
    }

    @Override // kotlinx.coroutines.k
    public final void b(Throwable th) {
        int i2 = this.f88146a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((Function1) obj).invoke(th);
                break;
            default:
                ((q0) obj).dispose();
                break;
        }
    }

    public final String toString() {
        int i2 = this.f88146a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return "CancelHandler.UserSupplied[" + ((Function1) obj).getClass().getSimpleName() + '@' + f0.a(this) + ']';
            default:
                return "DisposeOnCancel[" + ((q0) obj) + ']';
        }
    }
}
