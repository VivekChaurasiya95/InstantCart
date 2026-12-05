package kotlinx.coroutines.flow.internal;

import java.util.Arrays;
import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c[] f88019a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f88020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public v f88021d;

    public final c d() {
        c cVarF;
        v vVar;
        synchronized (this) {
            try {
                c[] cVarArrG = this.f88019a;
                if (cVarArrG == null) {
                    cVarArrG = g();
                    this.f88019a = cVarArrG;
                } else if (this.b >= cVarArrG.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(cVarArrG, cVarArrG.length * 2);
                    this.f88019a = (c[]) objArrCopyOf;
                    cVarArrG = (c[]) objArrCopyOf;
                }
                int i2 = this.f88020c;
                do {
                    cVarF = cVarArrG[i2];
                    if (cVarF == null) {
                        cVarF = f();
                        cVarArrG[i2] = cVarF;
                    }
                    i2++;
                    if (i2 >= cVarArrG.length) {
                        i2 = 0;
                    }
                } while (!cVarF.a(this));
                this.f88020c = i2;
                this.b++;
                vVar = this.f88021d;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (vVar != null) {
            vVar.w(1);
        }
        return cVarF;
    }

    public abstract c f();

    public abstract c[] g();

    public final void h(c cVar) {
        v vVar;
        int i2;
        kotlin.coroutines.d[] dVarArrB;
        synchronized (this) {
            try {
                int i3 = this.b - 1;
                this.b = i3;
                vVar = this.f88021d;
                if (i3 == 0) {
                    this.f88020c = 0;
                }
                cVar.getClass();
                dVarArrB = cVar.b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (kotlin.coroutines.d dVar : dVarArrB) {
            if (dVar != null) {
                kotlin.k kVar = Result.b;
                dVar.resumeWith(Unit.f87273a);
            }
        }
        if (vVar != null) {
            vVar.w(-1);
        }
    }

    public final v i() {
        v vVar;
        synchronized (this) {
            vVar = this.f88021d;
            if (vVar == null) {
                vVar = new v(this.b);
                this.f88021d = vVar;
            }
        }
        return vVar;
    }
}
