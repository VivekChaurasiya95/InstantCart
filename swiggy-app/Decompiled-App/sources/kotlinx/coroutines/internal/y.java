package kotlinx.coroutines.internal;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.x1;

/* JADX INFO: loaded from: classes8.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CoroutineContext f88143a;
    public final Object[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x1[] f88144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f88145d;

    public y(int i2, CoroutineContext coroutineContext) {
        this.f88143a = coroutineContext;
        this.b = new Object[i2];
        this.f88144c = new x1[i2];
    }

    public final void a(x1 x1Var, Object obj) {
        int i2 = this.f88145d;
        this.b[i2] = obj;
        this.f88145d = i2 + 1;
        x1Var.getClass();
        this.f88144c[i2] = x1Var;
    }

    public final void b(CoroutineContext coroutineContext) {
        x1[] x1VarArr = this.f88144c;
        int length = x1VarArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i2 = length - 1;
            x1 x1Var = x1VarArr[length];
            x1Var.getClass();
            x1Var.H(this.b[length]);
            if (i2 < 0) {
                return;
            } else {
                length = i2;
            }
        }
    }
}
