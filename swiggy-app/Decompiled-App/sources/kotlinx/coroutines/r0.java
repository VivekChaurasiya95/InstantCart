package kotlinx.coroutines;

import kotlin.Result;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class r0 extends i1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f88182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f88183f;

    public /* synthetic */ r0(Object obj, int i2) {
        this.f88182e = i2;
        this.f88183f = obj;
    }

    @Override // kotlinx.coroutines.i1
    public final boolean j() {
        switch (this.f88182e) {
        }
        return false;
    }

    @Override // kotlinx.coroutines.i1
    public final void k(Throwable th) {
        int i2 = this.f88182e;
        Object obj = this.f88183f;
        switch (i2) {
            case 0:
                ((q0) obj).dispose();
                break;
            case 1:
                ((Function1) obj).invoke(th);
                break;
            default:
                Object obj2 = m1.f88162a.get(i());
                j1 j1Var = (j1) obj;
                if (!(obj2 instanceof v)) {
                    kotlin.k kVar = Result.b;
                    j1Var.resumeWith(n.C(obj2));
                } else {
                    kotlin.k kVar2 = Result.b;
                    j1Var.resumeWith(kotlin.l.a(((v) obj2).f88286a));
                }
                break;
        }
    }
}
