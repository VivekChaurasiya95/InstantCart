package androidx.compose.runtime.snapshots;

import androidx.compose.foundation.layout.b3;
import androidx.compose.runtime.s1;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f6778a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6779c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.activity.f0 f6784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public u f6785i;
    public final AtomicReference b = new AtomicReference(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b3 f6780d = new b3(this, 8);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.compose.foundation.w f6781e = new androidx.compose.foundation.w(this, 9);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.runtime.collection.c f6782f = new androidx.compose.runtime.collection.c(new u[16]);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f6783g = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f6786j = -1;

    public v(Function1 function1) {
        this.f6778a = function1;
    }

    public final void a() {
        synchronized (this.f6783g) {
            androidx.compose.runtime.collection.c cVar = this.f6782f;
            Object[] objArr = cVar.f6310a;
            int i2 = cVar.f6311c;
            for (int i3 = 0; i3 < i2; i3++) {
                u uVar = (u) objArr[i3];
                uVar.f6769e.a();
                uVar.f6770f.a();
                uVar.f6776l.a();
                uVar.f6777m.clear();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0074 A[Catch: all -> 0x008e, LOOP:1: B:14:0x002d->B:26:0x0074, LOOP_END, TryCatch #0 {all -> 0x008e, blocks: (B:4:0x0007, B:8:0x0011, B:27:0x0078, B:29:0x0080, B:34:0x0090, B:31:0x0085, B:11:0x0021, B:14:0x002d, B:16:0x0041, B:18:0x004f, B:20:0x0059, B:22:0x0069, B:26:0x0074, B:35:0x0094), top: B:40:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0078 A[EDGE_INSN: B:47:0x0078->B:27:0x0078 BREAK  A[LOOP:1: B:14:0x002d->B:26:0x0074], SYNTHETIC] */
    public final void b(Object obj) {
        int i2;
        synchronized (this.f6783g) {
            try {
                androidx.compose.runtime.collection.c cVar = this.f6782f;
                int i3 = cVar.f6311c;
                int i4 = 0;
                int i5 = 0;
                while (true) {
                    Object[] objArr = cVar.f6310a;
                    if (i4 < i3) {
                        u uVar = (u) objArr[i4];
                        androidx.collection.h0 h0Var = (androidx.collection.h0) uVar.f6770f.k(obj);
                        if (h0Var == null) {
                            i2 = i4;
                        } else {
                            Object[] objArr2 = h0Var.b;
                            int[] iArr = h0Var.f2141c;
                            long[] jArr = h0Var.f2140a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i6 = 0;
                                while (true) {
                                    long j2 = jArr[i6];
                                    i2 = i4;
                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                                        for (int i8 = 0; i8 < i7; i8++) {
                                            if ((j2 & 255) < 128) {
                                                int i9 = (i6 << 3) + i8;
                                                Object obj2 = objArr2[i9];
                                                int i10 = iArr[i9];
                                                uVar.c(obj, obj2);
                                            }
                                            j2 >>= 8;
                                        }
                                        if (i7 != 8) {
                                            break;
                                        }
                                        if (i6 != length) {
                                            break;
                                        }
                                        i6++;
                                        i4 = i2;
                                    } else if (i6 != length) {
                                        break;
                                        break;
                                    } else {
                                        i6++;
                                        i4 = i2;
                                    }
                                }
                            } else {
                                i2 = i4;
                            }
                        }
                        if (!uVar.f6770f.j()) {
                            i5++;
                        } else if (i5 > 0) {
                            Object[] objArr3 = cVar.f6310a;
                            objArr3[i2 - i5] = objArr3[i2];
                        }
                        i4 = i2 + 1;
                    } else {
                        int i11 = i3 - i5;
                        Arrays.fill(objArr, i11, i3, (Object) null);
                        cVar.f6311c = i11;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        boolean z;
        Set set;
        Set set2;
        synchronized (this.f6783g) {
            z = this.f6779c;
        }
        if (z) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            AtomicReference atomicReference = this.b;
            while (true) {
                Object obj = atomicReference.get();
                set = null;
                Object obj2 = null;
                Object objSubList = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof Set) {
                    set2 = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        androidx.compose.runtime.o.b("Unexpected notification");
                        androidx.work.impl.model.p.e();
                        return false;
                    }
                    List list = (List) obj;
                    Set set3 = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                    set2 = set3;
                    obj2 = objSubList;
                }
                do {
                    if (atomicReference.compareAndSet(obj, obj2)) {
                        set = set2;
                        break;
                    }
                } while (atomicReference.get() == obj);
            }
            if (set == null) {
                return z2;
            }
            synchronized (this.f6783g) {
                androidx.compose.runtime.collection.c cVar = this.f6782f;
                Object[] objArr = cVar.f6310a;
                int i2 = cVar.f6311c;
                for (int i3 = 0; i3 < i2; i3++) {
                    z2 = ((u) objArr[i3]).a(set) || z2;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:134:0x021c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x01d9  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void d(Function0 function0, Object obj, Function1 function1) {
        androidx.compose.runtime.collection.c cVar;
        Object obj2;
        u uVar;
        boolean z;
        u uVar2;
        long j2;
        long j3;
        u uVar3;
        f j0Var;
        long j4;
        androidx.collection.h0 h0Var;
        int i2;
        long j5;
        androidx.collection.h0 h0Var2;
        long jC = androidx.compose.runtime.internal.g.c();
        synchronized (this.f6783g) {
            cVar = this.f6782f;
            Object[] objArr = cVar.f6310a;
            int i3 = cVar.f6311c;
            int i4 = 0;
            while (true) {
                if (i4 >= i3) {
                    obj2 = null;
                    break;
                }
                obj2 = objArr[i4];
                if (((u) obj2).f6766a == function1) {
                    break;
                } else {
                    i4++;
                }
            }
            uVar = (u) obj2;
            z = true;
            if (uVar == null) {
                function1.getClass();
                kotlin.jvm.internal.u.m(1, function1);
                uVar = new u(function1);
                cVar.b(uVar);
            }
            uVar2 = this.f6785i;
            j2 = this.f6786j;
        }
        Object obj3 = cVar;
        if (j2 != -1) {
            obj3 = cVar;
            if (j2 != jC) {
                StringBuilder sbS = defpackage.w.s(j2, "Detected multithreaded access to SnapshotStateObserver: previousThreadId=", "), currentThread={id=");
                sbS.append(jC);
                sbS.append(", name=");
                sbS.append(Thread.currentThread().getName());
                sbS.append("}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
                s1.a(sbS.toString());
                obj3 = "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.";
            }
        }
        try {
            synchronized (this.f6783g) {
                try {
                    this.f6785i = uVar;
                    this.f6786j = jC;
                } catch (Throwable th) {
                    th = th;
                    j3 = obj3;
                }
            }
            androidx.compose.foundation.w wVar = this.f6781e;
            Object obj4 = uVar.b;
            androidx.collection.h0 h0Var3 = uVar.f6767c;
            int i5 = uVar.f6768d;
            uVar.b = obj;
            uVar.f6767c = (androidx.collection.h0) uVar.f6770f.g(obj);
            if (uVar.f6768d == -1) {
                uVar.f6768d = Long.hashCode(m.j().g());
            }
            androidx.compose.runtime.h0 h0Var4 = uVar.f6773i;
            androidx.compose.runtime.collection.c cVarF = androidx.compose.runtime.t.f();
            try {
                cVarF.b(h0Var4);
                if (wVar == null) {
                    function0.invoke();
                    uVar3 = uVar;
                } else {
                    f fVar = (f) m.b.j();
                    if (fVar instanceof j0) {
                        uVar3 = uVar;
                        if (((j0) fVar).t == androidx.compose.runtime.internal.g.c()) {
                            Function1 function2 = ((j0) fVar).r;
                            Function1 function3 = ((j0) fVar).s;
                            try {
                                ((j0) fVar).r = m.k(wVar, function2, true);
                                ((j0) fVar).s = function3;
                                function0.invoke();
                                ((j0) fVar).r = function2;
                                ((j0) fVar).s = function3;
                            } catch (Throwable th2) {
                                ((j0) fVar).r = function2;
                                ((j0) fVar).s = function3;
                                throw th2;
                            }
                        }
                    } else {
                        uVar3 = uVar;
                    }
                    if (fVar == null || (fVar instanceof b)) {
                        j0Var = new j0(fVar instanceof b ? (b) fVar : null, wVar, null, true, false);
                    } else {
                        j0Var = fVar.u(wVar);
                    }
                    try {
                        f fVarJ = j0Var.j();
                        try {
                            function0.invoke();
                            f.q(fVarJ);
                            j0Var.c();
                        } catch (Throwable th3) {
                            try {
                                f.q(fVarJ);
                                throw th3;
                            } catch (Throwable th4) {
                                th = th4;
                                try {
                                    j0Var.c();
                                    throw th;
                                } catch (Throwable th5) {
                                    th = th5;
                                    cVarF.k(cVarF.f6311c - 1);
                                    throw th;
                                }
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                }
                cVarF.k(cVarF.f6311c - 1);
                u uVar4 = uVar3;
                Object obj5 = uVar4.b;
                obj5.getClass();
                int i6 = uVar4.f6768d;
                androidx.collection.h0 h0Var5 = uVar4.f6767c;
                if (h0Var5 != null) {
                    try {
                        long[] jArr = h0Var5.f2140a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i7 = 0;
                            while (true) {
                                long j6 = jArr[i7];
                                boolean z2 = z;
                                androidx.collection.h0 h0Var6 = h0Var5;
                                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i8 = 8 - ((~(i7 - length)) >>> 31);
                                    int i9 = 0;
                                    while (i9 < i8) {
                                        if ((j6 & 255) < 128) {
                                            i2 = i9;
                                            int i10 = (i7 << 3) + i2;
                                            j5 = j6;
                                            h0Var2 = h0Var6;
                                            Object obj6 = h0Var2.b[i10];
                                            j4 = j2;
                                            try {
                                                boolean z3 = h0Var2.f2141c[i10] != i6 ? z2 : false;
                                                if (z3) {
                                                    uVar4.c(obj5, obj6);
                                                }
                                                if (z3) {
                                                    h0Var2.g(i10);
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                j3 = j4;
                                                synchronized (this.f6783g) {
                                                    this.f6785i = uVar2;
                                                    this.f6786j = j3;
                                                }
                                                throw th;
                                            }
                                        } else {
                                            i2 = i9;
                                            j5 = j6;
                                            h0Var2 = h0Var6;
                                            j4 = j2;
                                        }
                                        i9 = i2 + 1;
                                        long j7 = j4;
                                        h0Var6 = h0Var2;
                                        j6 = j5 >> 8;
                                        j2 = j7;
                                    }
                                    h0Var = h0Var6;
                                    j4 = j2;
                                    if (i8 != 8) {
                                        break;
                                    }
                                } else {
                                    h0Var = h0Var6;
                                    j4 = j2;
                                }
                                if (i7 == length) {
                                    break;
                                }
                                i7++;
                                h0Var5 = h0Var;
                                z = z2;
                                j2 = j4;
                            }
                        } else {
                            j4 = j2;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        j4 = j2;
                        j3 = j4;
                        synchronized (this.f6783g) {
                            this.f6785i = uVar2;
                            this.f6786j = j3;
                            throw th;
                        }
                    }
                } else {
                    j4 = j2;
                }
                uVar4.b = obj4;
                uVar4.f6767c = h0Var3;
                uVar4.f6768d = i5;
                synchronized (this.f6783g) {
                    this.f6785i = uVar2;
                    this.f6786j = j4;
                }
            } catch (Throwable th9) {
                th = th9;
            }
        } catch (Throwable th10) {
            th = th10;
            j3 = j2;
        }
    }

    public final void e() {
        b3 b3Var = this.f6780d;
        m.e(m.f6748a);
        synchronized (m.f6749c) {
            m.f6754h = CollectionsKt.k0(b3Var, m.f6754h);
        }
        this.f6784h = new androidx.activity.f0(b3Var, 1);
    }
}
