package kotlinx.coroutines.internal;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.x0;

/* JADX INFO: loaded from: classes3.dex */
public class x {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(x.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w0[] f88142a;

    public final void a(w0 w0Var) {
        w0Var.c((x0) this);
        w0[] w0VarArr = this.f88142a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b;
        if (w0VarArr == null) {
            w0VarArr = new w0[4];
            this.f88142a = w0VarArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= w0VarArr.length) {
            w0VarArr = (w0[]) Arrays.copyOf(w0VarArr, atomicIntegerFieldUpdater.get(this) * 2);
            this.f88142a = w0VarArr;
        }
        int i2 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i2 + 1);
        w0VarArr[i2] = w0Var;
        w0Var.b = i2;
        c(i2);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x0075 A[LOOP:0: B:9:0x003a->B:21:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x007a A[EDGE_INSN: B:24:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007a A[EDGE_INSN: B:25:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    public final w0 b(int i2) {
        int i3;
        int i4;
        Object[] objArr;
        int i5;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.f88142a;
        objArr2.getClass();
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i2 < atomicIntegerFieldUpdater.get(this)) {
            d(i2, atomicIntegerFieldUpdater.get(this));
            int i6 = (i2 - 1) / 2;
            if (i2 > 0) {
                w0 w0Var = objArr2[i2];
                w0Var.getClass();
                Object obj2 = objArr2[i6];
                obj2.getClass();
                if (w0Var.compareTo(obj2) < 0) {
                    d(i2, i6);
                    c(i6);
                } else {
                    while (true) {
                        i3 = i2 * 2;
                        i4 = i3 + 1;
                        if (i4 >= atomicIntegerFieldUpdater.get(this)) {
                            break;
                        }
                        objArr = this.f88142a;
                        objArr.getClass();
                        i5 = i3 + 2;
                        if (i5 < atomicIntegerFieldUpdater.get(this)) {
                            comparable3 = objArr[i5];
                            comparable3.getClass();
                            obj = objArr[i4];
                            obj.getClass();
                            if (comparable3.compareTo(obj) >= 0) {
                                i5 = i4;
                            }
                        } else {
                            i5 = i4;
                        }
                        comparable = objArr[i2];
                        comparable.getClass();
                        comparable2 = objArr[i5];
                        comparable2.getClass();
                        if (comparable.compareTo(comparable2) <= 0) {
                            break;
                        }
                        d(i2, i5);
                        i2 = i5;
                    }
                }
            } else {
                while (true) {
                    i3 = i2 * 2;
                    i4 = i3 + 1;
                    if (i4 >= atomicIntegerFieldUpdater.get(this)) {
                        break;
                        break;
                    }
                    objArr = this.f88142a;
                    objArr.getClass();
                    i5 = i3 + 2;
                    if (i5 < atomicIntegerFieldUpdater.get(this)) {
                        comparable3 = objArr[i5];
                        comparable3.getClass();
                        obj = objArr[i4];
                        obj.getClass();
                        if (comparable3.compareTo(obj) >= 0) {
                            i5 = i4;
                        }
                    } else {
                        i5 = i4;
                    }
                    comparable = objArr[i2];
                    comparable.getClass();
                    comparable2 = objArr[i5];
                    comparable2.getClass();
                    if (comparable.compareTo(comparable2) <= 0) {
                        break;
                        break;
                    }
                    d(i2, i5);
                    i2 = i5;
                }
            }
        }
        w0 w0Var2 = objArr2[atomicIntegerFieldUpdater.get(this)];
        w0Var2.getClass();
        w0Var2.c(null);
        w0Var2.b = -1;
        objArr2[atomicIntegerFieldUpdater.get(this)] = null;
        return w0Var2;
    }

    public final void c(int i2) {
        while (i2 > 0) {
            w0[] w0VarArr = this.f88142a;
            w0VarArr.getClass();
            int i3 = (i2 - 1) / 2;
            w0 w0Var = w0VarArr[i3];
            w0Var.getClass();
            w0 w0Var2 = w0VarArr[i2];
            w0Var2.getClass();
            if (w0Var.compareTo(w0Var2) <= 0) {
                return;
            }
            d(i2, i3);
            i2 = i3;
        }
    }

    public final void d(int i2, int i3) {
        w0[] w0VarArr = this.f88142a;
        w0VarArr.getClass();
        w0 w0Var = w0VarArr[i3];
        w0Var.getClass();
        w0 w0Var2 = w0VarArr[i2];
        w0Var2.getClass();
        w0VarArr[i2] = w0Var;
        w0VarArr[i3] = w0Var2;
        w0Var.b = i2;
        w0Var2.b = i3;
    }
}
