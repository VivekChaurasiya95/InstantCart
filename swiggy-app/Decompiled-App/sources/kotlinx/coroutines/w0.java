package kotlinx.coroutines;

/* JADX INFO: loaded from: classes3.dex */
public abstract class w0 implements Runnable, Comparable, q0 {
    private volatile Object _heap;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f88288a;
    public int b = -1;

    public w0(long j2) {
        this.f88288a = j2;
    }

    public final int a(long j2, x0 x0Var, y0 y0Var) {
        synchronized (this) {
            if (this._heap == n.b) {
                return 2;
            }
            synchronized (x0Var) {
                try {
                    w0[] w0VarArr = x0Var.f88142a;
                    w0 w0Var = w0VarArr != null ? w0VarArr[0] : null;
                    if (y0.f88292g.get(y0Var) == 1) {
                        return 1;
                    }
                    if (w0Var == null) {
                        x0Var.f88289c = j2;
                    } else {
                        long j3 = w0Var.f88288a;
                        if (j3 - j2 < 0) {
                            j2 = j3;
                        }
                        if (j2 - x0Var.f88289c > 0) {
                            x0Var.f88289c = j2;
                        }
                    }
                    long j4 = this.f88288a;
                    long j5 = x0Var.f88289c;
                    if (j4 - j5 < 0) {
                        this.f88288a = j5;
                    }
                    x0Var.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void c(x0 x0Var) {
        if (this._heap != n.b) {
            this._heap = x0Var;
        } else {
            com.google.gson.internal.c.t("Failed requirement.");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j2 = this.f88288a - ((w0) obj).f88288a;
        if (j2 > 0) {
            return 1;
        }
        return j2 < 0 ? -1 : 0;
    }

    @Override // kotlinx.coroutines.q0
    public final void dispose() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                com.google.android.play.core.appupdate.internal.l lVar = n.b;
                if (obj == lVar) {
                    return;
                }
                x0 x0Var = obj instanceof x0 ? (x0) obj : null;
                if (x0Var != null) {
                    synchronized (x0Var) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof kotlinx.coroutines.internal.x ? (kotlinx.coroutines.internal.x) obj2 : null) != null) {
                            x0Var.b(this.b);
                        }
                    }
                }
                this._heap = lVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String toString() {
        return androidx.activity.a.n(new StringBuilder("Delayed[nanos="), this.f88288a, ']');
    }
}
