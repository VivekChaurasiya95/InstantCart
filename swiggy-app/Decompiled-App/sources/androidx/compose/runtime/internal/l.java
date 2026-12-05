package androidx.compose.runtime.internal;

import android.os.Trace;
import androidx.collection.p0;
import androidx.collection.q0;
import androidx.collection.x0;
import androidx.compose.runtime.f2;
import androidx.compose.runtime.n0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Set f6579a;
    public androidx.compose.runtime.tooling.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.runtime.collection.c f6580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q0 f6581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.compose.runtime.collection.c f6582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.runtime.collection.c f6583f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.runtime.collection.c f6584g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public q0 f6585h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p0 f6586i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ArrayList f6587j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public q0 f6588k;

    public l() {
        androidx.compose.runtime.collection.c cVar = new androidx.compose.runtime.collection.c(new n0[16]);
        this.f6580c = cVar;
        q0 q0Var = x0.f2207a;
        this.f6581d = new q0();
        this.f6582e = cVar;
        this.f6583f = new androidx.compose.runtime.collection.c(new Object[16]);
        this.f6584g = new androidx.compose.runtime.collection.c(new Function0[16]);
    }

    public static final boolean f(n0 n0Var, androidx.compose.runtime.collection.c cVar) {
        Object[] objArr = cVar.f6310a;
        int i2 = cVar.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            f2 f2Var = ((n0) objArr[i3]).f6617a;
            if (f2Var instanceof i) {
                androidx.compose.runtime.collection.c cVarA = ((i) f2Var).a();
                if (cVarA.j(n0Var) || f(n0Var, cVarA)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void a() {
        this.f6579a = null;
        this.b = null;
        androidx.compose.runtime.collection.c cVar = this.f6580c;
        cVar.g();
        this.f6581d.b();
        this.f6582e = cVar;
        this.f6583f.g();
        this.f6584g.g();
        this.f6585h = null;
        this.f6586i = null;
        this.f6587j = null;
    }

    public final void b() {
        Set set = this.f6579a;
        if (set == null || set.isEmpty()) {
            return;
        }
        Trace.beginSection("Compose:abandons");
        try {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                f2 f2Var = (f2) it.next();
                it.remove();
                f2Var.f();
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final void c() {
        Set set = this.f6579a;
        if (set == null) {
            return;
        }
        this.f6588k = null;
        androidx.compose.runtime.collection.c cVar = this.f6583f;
        int i2 = 10;
        if (cVar.f6311c != 0) {
            Trace.beginSection("Compose:onForgotten");
            try {
                q0 q0Var = this.f6585h;
                int i3 = cVar.f6311c;
                while (true) {
                    i3--;
                    if (-1 >= i3) {
                        break;
                    }
                    Object obj = cVar.f6310a[i3];
                    try {
                        if (obj instanceof n0) {
                            f2 f2Var = ((n0) obj).f6617a;
                            set.remove(f2Var);
                            f2Var.g();
                        }
                        if (obj instanceof androidx.compose.runtime.k) {
                            if (q0Var == null || !q0Var.c(obj)) {
                                ((androidx.compose.runtime.k) obj).a();
                            } else {
                                ((androidx.compose.runtime.k) obj).onRelease();
                            }
                        }
                    } catch (Throwable th) {
                        androidx.compose.runtime.tooling.d dVar = this.b;
                        if (dVar != null) {
                            in.swiggy.android.instamart_widgets.di.b.g0(th, new androidx.activity.compose.g(i2, (androidx.compose.runtime.tooling.e) dVar, obj));
                        }
                        throw th;
                    }
                }
                Trace.endSection();
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        }
        androidx.compose.runtime.collection.c cVar2 = this.f6580c;
        if (cVar2.f6311c != 0) {
            Trace.beginSection("Compose:onRemembered");
            try {
                Set set2 = this.f6579a;
                if (set2 != null) {
                    Object[] objArr = cVar2.f6310a;
                    int i4 = cVar2.f6311c;
                    for (int i5 = 0; i5 < i4; i5++) {
                        n0 n0Var = (n0) objArr[i5];
                        f2 f2Var2 = n0Var.f6617a;
                        set2.remove(f2Var2);
                        try {
                            f2Var2.b();
                        } catch (Throwable th3) {
                            androidx.compose.runtime.tooling.d dVar2 = this.b;
                            if (dVar2 != null) {
                                in.swiggy.android.instamart_widgets.di.b.g0(th3, new androidx.activity.compose.g(i2, (androidx.compose.runtime.tooling.e) dVar2, n0Var));
                            }
                            throw th3;
                        }
                    }
                }
                Trace.endSection();
            } catch (Throwable th4) {
                Trace.endSection();
                throw th4;
            }
        }
    }

    public final void d() {
        androidx.compose.runtime.collection.c cVar = this.f6584g;
        if (cVar.f6311c != 0) {
            Trace.beginSection("Compose:sideeffects");
            try {
                Object[] objArr = cVar.f6310a;
                int i2 = cVar.f6311c;
                for (int i3 = 0; i3 < i2; i3++) {
                    ((Function0) objArr[i3]).invoke();
                }
                cVar.g();
            } finally {
                Trace.endSection();
            }
        }
    }

    public final void e(n0 n0Var) {
        if (!this.f6581d.c(n0Var)) {
            q0 q0Var = this.f6588k;
            if (q0Var == null || !q0Var.c(n0Var)) {
                this.f6583f.b(n0Var);
                return;
            }
            return;
        }
        this.f6581d.l(n0Var);
        if (!this.f6582e.j(n0Var)) {
            androidx.compose.runtime.collection.c cVar = this.f6580c;
            if (!cVar.j(n0Var)) {
                f(n0Var, cVar);
            }
        }
        Set set = this.f6579a;
        if (set == null) {
            return;
        }
        set.add(n0Var.f6617a);
    }

    public final void g(Set set, androidx.compose.runtime.tooling.e eVar) {
        a();
        this.f6579a = set;
        this.b = eVar;
    }
}
