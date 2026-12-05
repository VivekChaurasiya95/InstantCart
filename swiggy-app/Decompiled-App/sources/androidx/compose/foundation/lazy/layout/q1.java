package androidx.compose.foundation.lazy.layout;

import android.os.Trace;
import androidx.compose.ui.layout.a2;
import androidx.compose.ui.layout.z1;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class q1 implements b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4053a;
    public final org.jose4j.jwa.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f4054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.compose.ui.unit.b f4055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public z1 f4056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public androidx.compose.ui.layout.y1 f4057f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4058g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4059h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4060i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object f4061j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4062k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p1 f4063l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f4064m;
    public long n;
    public long o;
    public long p;
    public boolean q;
    public final /* synthetic */ r1 r;

    public q1(r1 r1Var, int i2, org.jose4j.jwa.e eVar, Function1 function1) {
        this.r = r1Var;
        this.f4053a = i2;
        this.b = eVar;
        this.f4054c = function1;
        kotlin.time.t.f87594a.getClass();
        kotlin.time.r.f87592a.getClass();
        this.p = kotlin.time.r.b();
    }

    @Override // androidx.compose.foundation.lazy.layout.b1
    public final void a() {
        this.f4064m = true;
    }

    public final void b() {
        androidx.compose.ui.layout.y1 y1Var = this.f4057f;
        if (y1Var != null) {
            y1Var.cancel();
        }
        this.f4057f = null;
        z1 z1Var = this.f4056e;
        if (z1Var != null) {
            z1Var.dispose();
        }
        this.f4056e = null;
        this.f4063l = null;
    }

    public final boolean c(androidx.appcompat.app.w0 w0Var) {
        boolean zD;
        if (!this.r.b) {
            return false;
        }
        if (this.f4064m) {
            Trace.beginSection("compose:lazy:prefetch:execute:urgent");
            try {
                zD = d(w0Var);
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } else {
            zD = d(w0Var);
        }
        androidx.camera.camera2.internal.compat.a.v(-1L, "compose:lazy:prefetch:execute:item");
        return zD;
    }

    @Override // androidx.compose.foundation.lazy.layout.b1
    public final void cancel() {
        if (this.f4059h) {
            return;
        }
        this.f4059h = true;
        b();
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:72:0x0153  */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v6 */
    public final boolean d(androidx.appcompat.app.w0 w0Var) {
        ?? r10;
        List list;
        int i2 = this.f4053a;
        long j2 = i2;
        androidx.camera.camera2.internal.compat.a.v(j2, "compose:lazy:prefetch:execute:item");
        o0 o0Var = (o0) ((n0) this.r.f4069c).b.invoke();
        if (!this.f4059h) {
            int iB = o0Var.b();
            if (i2 >= 0 && i2 < iB) {
                Object objD = o0Var.d(i2);
                Object obj = this.f4061j;
                if (obj != null && !objD.equals(obj)) {
                    b();
                    return false;
                }
                Object objA = o0Var.a(i2);
                org.jose4j.jwa.e eVar = this.b;
                b bVar = (b) eVar.f90187d;
                if (eVar.f90186c != objA || bVar == null) {
                    androidx.collection.p0 p0Var = (androidx.collection.p0) eVar.b;
                    Object objG = p0Var.g(objA);
                    Object obj2 = objG;
                    if (objG == null) {
                        b bVar2 = new b();
                        bVar2.f3944e = -1;
                        p0Var.m(objA, bVar2);
                        obj2 = bVar2;
                    }
                    bVar = (b) obj2;
                    eVar.f90186c = objA;
                    eVar.f90187d = bVar;
                }
                e();
                long jA = w0Var.a();
                this.n = jA;
                kotlin.time.t.f87594a.getClass();
                kotlin.time.r.f87592a.getClass();
                this.p = kotlin.time.r.b();
                this.o = 0L;
                androidx.camera.camera2.internal.compat.a.v(jA, "compose:lazy:prefetch:available_time_nanos");
                if (!e()) {
                    if (g(this.n, bVar.f3941a + bVar.b)) {
                        Trace.beginSection("compose:lazy:prefetch:compose");
                        try {
                            f(objD, objA, bVar);
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    }
                    if (!e()) {
                        return true;
                    }
                }
                if (this.f4057f != null) {
                    if (!g(this.n, bVar.f3942c)) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:apply");
                    try {
                        androidx.compose.ui.layout.y1 y1Var = this.f4057f;
                        if (y1Var == null) {
                            throw new IllegalArgumentException("Nothing to apply!");
                        }
                        this.f4056e = y1Var.apply();
                        this.f4057f = null;
                        this.f4060i = true;
                        Trace.endSection();
                        h();
                        bVar.f3942c = b.a(this.o, bVar.f3942c);
                    } catch (Throwable th2) {
                        Trace.endSection();
                        throw th2;
                    }
                }
                int i3 = 4;
                if (!this.f4062k) {
                    if (this.n <= r13) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                    try {
                        z1 z1Var = this.f4056e;
                        if (z1Var == null) {
                            throw defpackage.w.x("Should precompose before resolving nested prefetch states");
                        }
                        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                        z1Var.c(new s(ref$ObjectRef, i3));
                        List list2 = (List) ref$ObjectRef.f87429a;
                        this.f4063l = list2 != null ? new p1(this, list2) : null;
                        this.f4062k = true;
                        Trace.endSection();
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                }
                p1 p1Var = this.f4063l;
                if (p1Var != null) {
                    int i4 = bVar.f3944e;
                    boolean z = this.f4064m;
                    List[] listArr = (List[]) p1Var.f4046e;
                    int i5 = p1Var.f4043a;
                    List list3 = (List) p1Var.f4045d;
                    if (i5 < list3.size()) {
                        if (((q1) p1Var.f4047f).f4059h) {
                            androidx.compose.foundation.internal.a.c("Should not execute nested prefetch on canceled request");
                        }
                        Trace.beginSection("compose:lazy:prefetch:update_nested_prefetch_count");
                        try {
                            int size = list3.size();
                            for (int i6 = 0; i6 < size; i6++) {
                                ((c1) list3.get(i6)).f3951d = i4;
                            }
                            Trace.endSection();
                            Trace.beginSection("compose:lazy:prefetch:nested");
                            while (p1Var.f4043a < list3.size()) {
                                try {
                                    if (listArr[p1Var.f4043a] != null) {
                                        i3 = i3;
                                    } else {
                                        if (w0Var.a() <= r13) {
                                            Trace.endSection();
                                            return true;
                                        }
                                        int i7 = p1Var.f4043a;
                                        c1 c1Var = (c1) list3.get(i7);
                                        Function1 function1 = c1Var.f3949a;
                                        if (function1 == null) {
                                            list = EmptyList.f87280a;
                                        } else {
                                            a1 a1Var = new a1(c1Var, c1Var.f3951d);
                                            function1.invoke(a1Var);
                                            ArrayList arrayList = a1Var.b;
                                            c1Var.f3953f = arrayList.size();
                                            list = arrayList;
                                        }
                                        listArr[i7] = list;
                                    }
                                    List list4 = listArr[p1Var.f4043a];
                                    list4.getClass();
                                    while (p1Var.b < list4.size()) {
                                        q1 q1Var = (q1) list4.get(p1Var.b);
                                        if (z) {
                                            q1 q1Var2 = q1Var != null ? q1Var : null;
                                            if (q1Var2 != null) {
                                                r10 = 1;
                                                q1Var2.f4064m = true;
                                            } else {
                                                r10 = 1;
                                            }
                                        } else {
                                            r10 = 1;
                                        }
                                        p1Var.f4044c = r10;
                                        if (q1Var.c(w0Var)) {
                                            Trace.endSection();
                                            return r10;
                                        }
                                        p1Var.b += r10;
                                    }
                                    p1Var.b = 0;
                                    p1Var.f4043a++;
                                    i3 = i3;
                                } catch (Throwable th4) {
                                    Trace.endSection();
                                    throw th4;
                                }
                            }
                            Trace.endSection();
                        } catch (Throwable th5) {
                            Trace.endSection();
                            throw th5;
                        }
                    }
                }
                p1 p1Var2 = this.f4063l;
                if (p1Var2 != null && p1Var2.f4044c) {
                    h();
                    androidx.camera.camera2.internal.compat.a.v(j2, "compose:lazy:prefetch:execute:item");
                    p1 p1Var3 = this.f4063l;
                    if (p1Var3 != null) {
                        p1Var3.f4044c = false;
                    }
                }
                androidx.compose.ui.unit.b bVar3 = this.f4055d;
                if (!this.f4058g && bVar3 != null) {
                    if (!g(this.n, bVar.f3943d)) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:measure");
                    try {
                        long j3 = bVar3.f8722a;
                        if (this.f4059h) {
                            androidx.compose.foundation.internal.a.a("Callers should check whether the request is still valid before calling performMeasure()");
                        }
                        if (this.f4058g) {
                            androidx.compose.foundation.internal.a.a("Request was already measured!");
                        }
                        this.f4058g = true;
                        z1 z1Var2 = this.f4056e;
                        if (z1Var2 == null) {
                            throw defpackage.w.x("performComposition() must be called before performMeasure()");
                        }
                        int iA = z1Var2.a();
                        for (int i8 = 0; i8 < iA; i8++) {
                            z1Var2.d(i8, j3);
                        }
                        Trace.endSection();
                        h();
                        bVar.f3943d = b.a(this.o, bVar.f3943d);
                        Function1 function2 = this.f4054c;
                        if (function2 != null) {
                            function2.invoke(this);
                        }
                    } catch (Throwable th6) {
                        Trace.endSection();
                        throw th6;
                    }
                }
                p1 p1Var4 = this.f4063l;
                if (this.f4058g && this.f4062k && p1Var4 != null) {
                    List list5 = (List) p1Var4.f4045d;
                    List list6 = list5;
                    int size2 = list6.size();
                    int iMin = Integer.MAX_VALUE;
                    for (int i9 = 0; i9 < size2; i9++) {
                        iMin = Math.min(iMin, ((c1) list5.get(i9)).f3952e);
                    }
                    if (iMin == Integer.MAX_VALUE) {
                        iMin = 0;
                    }
                    int i10 = bVar.f3944e;
                    bVar.f3944e = i10 == -1 ? iMin : ((i10 * 3) + iMin) / 4;
                    int size3 = list6.size();
                    int iMin2 = Integer.MAX_VALUE;
                    for (int i11 = 0; i11 < size3; i11++) {
                        iMin2 = Math.min(iMin2, ((c1) list5.get(i11)).f3953f);
                    }
                    if (iMin2 == Integer.MAX_VALUE) {
                        iMin2 = 0;
                    }
                    if (iMin2 < iMin) {
                        bVar.f3943d = 0L;
                    }
                }
                return false;
            }
        }
        b();
        return false;
    }

    public final boolean e() {
        androidx.compose.ui.layout.y1 y1Var;
        return this.f4060i || ((y1Var = this.f4057f) != null && y1Var.b());
    }

    public final void f(Object obj, Object obj2, b bVar) {
        androidx.compose.ui.layout.y1 bVar2;
        androidx.compose.ui.layout.y1 y1Var = this.f4057f;
        if (y1Var == null) {
            r1 r1Var = this.r;
            Function2 function2A = ((n0) r1Var.f4069c).a(this.f4053a, obj, obj2);
            androidx.compose.ui.layout.t0 t0VarA = ((a2) r1Var.f4070d).a();
            int i2 = 3;
            if (t0VarA.f7699a.H()) {
                t0VarA.k(obj, function2A, true);
                bVar2 = new in.swiggy.android.web.intentChooser.b(i2, t0VarA, obj);
            } else {
                bVar2 = new in.swiggy.android.web.intentChooser.a(i2, t0VarA, obj);
            }
            y1Var = bVar2;
            this.f4057f = y1Var;
            this.f4061j = obj;
        }
        this.q = false;
        while (!y1Var.b() && !this.q) {
            y1Var.m(new androidx.camera.camera2.interop.d(7, this, bVar));
        }
        h();
        boolean z = this.q;
        long j2 = this.o;
        if (z) {
            bVar.b = b.a(j2, bVar.b);
        } else {
            bVar.f3941a = b.a(j2, bVar.f3941a);
        }
    }

    public final boolean g(long j2, long j3) {
        if (this.f4064m) {
            j3 = 0;
        }
        return j2 > j3;
    }

    public final void h() {
        long jD;
        kotlin.time.t.f87594a.getClass();
        kotlin.time.r rVar = kotlin.time.r.f87592a;
        rVar.getClass();
        long jB = kotlin.time.r.b();
        long j2 = this.p;
        rVar.getClass();
        DurationUnit durationUnit = DurationUnit.NANOSECONDS;
        durationUnit.getClass();
        if (((j2 - 1) | 1) != Long.MAX_VALUE) {
            jD = (1 | (jB - 1)) == Long.MAX_VALUE ? kotlin.time.m.d(jB) : kotlin.time.m.h(jB, j2, durationUnit);
        } else if (jB == j2) {
            kotlin.time.f.b.getClass();
            jD = 0;
        } else {
            jD = kotlin.time.f.l(kotlin.time.m.d(j2));
        }
        long jF = kotlin.time.f.f(jD);
        this.o = jF;
        long j3 = this.n - jF;
        this.n = j3;
        this.p = jB;
        androidx.camera.camera2.internal.compat.a.v(j3, "compose:lazy:prefetch:available_time_nanos");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HandleAndRequestImpl { index = ");
        sb.append(this.f4053a);
        sb.append(", constraints = ");
        sb.append(this.f4055d);
        sb.append(", isComposed = ");
        sb.append(e());
        sb.append(", isMeasured = ");
        sb.append(this.f4058g);
        sb.append(", isCanceled = ");
        return defpackage.w.q(sb, this.f4059h, " }");
    }
}
