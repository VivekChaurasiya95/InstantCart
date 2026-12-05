package coil3.disk;

import androidx.compose.foundation.lazy.layout.r1;
import androidx.concurrent.futures.q;
import com.facebook.internal.x;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import defpackage.w;
import java.io.EOFException;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.z;
import okio.e0;
import okio.i0;
import okio.k0;
import okio.o;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements AutoCloseable {
    public static final Regex r = new Regex("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f13575a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0 f13576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e0 f13577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e0 f13578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f13579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f13580g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f13581h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f13582i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f13583j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public i0 f13584k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f13585l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f13586m;
    public boolean n;
    public boolean o;
    public boolean p;
    public final d q;

    public e(o oVar, e0 e0Var, CoroutineContext coroutineContext, long j2) {
        this.f13575a = e0Var;
        this.b = j2;
        if (j2 <= 0) {
            com.google.gson.internal.c.t("maxSize <= 0");
            throw null;
        }
        this.f13576c = e0Var.e("journal");
        this.f13577d = e0Var.e("journal.tmp");
        this.f13578e = e0Var.e("journal.bkp");
        this.f13579f = new LinkedHashMap(0, 0.75f, true);
        CoroutineContext coroutineContextPlus = coroutineContext.plus(n.d());
        CoroutineContext.Element element = coroutineContext.get(kotlin.coroutines.f.i1);
        z zVar = element instanceof z ? (z) element : null;
        if (zVar == null) {
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            zVar = kotlinx.coroutines.scheduling.d.f88225a;
        }
        this.f13580g = n.a(coroutineContextPlus.plus(z.limitedParallelism$default(zVar, 1, null, 2, null)));
        this.f13581h = new Object();
        this.q = new d(oVar);
    }

    public static void G(String str) {
        if (r.f(str)) {
            return;
        }
        kotlinx.io.a.q(w.D("keys must match regex [a-z0-9_-]{1,120}: \"", str, "\""));
    }

    /* JADX WARN: Code duplicated, block: B:58:0x010f A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:8:0x0013, B:12:0x001a, B:14:0x0022, B:16:0x0032, B:24:0x0040, B:27:0x005a, B:29:0x0069, B:31:0x0077, B:33:0x007e, B:28:0x005e, B:37:0x009e, B:39:0x00a5, B:42:0x00aa, B:44:0x00bb, B:47:0x00c0, B:52:0x00fb, B:54:0x0106, B:58:0x010f, B:48:0x00d8, B:50:0x00ed, B:51:0x00f8, B:36:0x008e, B:61:0x0114, B:62:0x011b), top: B:65:0x0003 }] */
    public static final void a(e eVar, r1 r1Var, boolean z) {
        synchronized (eVar.f13581h) {
            b bVar = (b) r1Var.f4069c;
            if (!Intrinsics.e(bVar.f13570g, r1Var)) {
                throw new IllegalStateException("Check failed.");
            }
            if (!z || bVar.f13569f) {
                for (int i2 = 0; i2 < 2; i2++) {
                    eVar.q.delete((e0) bVar.f13567d.get(i2));
                }
            } else {
                for (int i3 = 0; i3 < 2; i3++) {
                    if (((boolean[]) r1Var.f4070d)[i3] && !eVar.q.exists((e0) bVar.f13567d.get(i3))) {
                        r1Var.i(false);
                        return;
                    }
                }
                for (int i4 = 0; i4 < 2; i4++) {
                    e0 e0Var = (e0) bVar.f13567d.get(i4);
                    e0 e0Var2 = (e0) bVar.f13566c.get(i4);
                    boolean zExists = eVar.q.exists(e0Var);
                    d dVar = eVar.q;
                    if (zExists) {
                        dVar.atomicMove(e0Var, e0Var2);
                    } else {
                        coil3.util.d.a(dVar, (e0) bVar.f13566c.get(i4));
                    }
                    long j2 = bVar.b[i4];
                    Long l2 = eVar.q.metadata(e0Var2).f88885d;
                    long jLongValue = l2 != null ? l2.longValue() : 0L;
                    bVar.b[i4] = jLongValue;
                    eVar.f13582i = (eVar.f13582i - j2) + jLongValue;
                }
            }
            bVar.f13570g = null;
            if (bVar.f13569f) {
                eVar.v(bVar);
                return;
            }
            eVar.f13583j++;
            i0 i0Var = eVar.f13584k;
            i0Var.getClass();
            if (z || bVar.f13568e) {
                bVar.f13568e = true;
                i0Var.L("CLEAN");
                i0Var.writeByte(32);
                i0Var.L(bVar.f13565a);
                for (long j3 : bVar.b) {
                    i0Var.writeByte(32);
                    i0Var.e0(j3);
                }
                i0Var.writeByte(10);
            } else {
                eVar.f13579f.remove(bVar.f13565a);
                i0Var.L("REMOVE");
                i0Var.writeByte(32);
                i0Var.L(bVar.f13565a);
                i0Var.writeByte(10);
            }
            i0Var.flush();
            if (eVar.f13582i > eVar.b) {
                eVar.q();
            } else if (eVar.f13583j >= 2000) {
                eVar.q();
            }
        }
    }

    public final void E() {
        while (this.f13582i > this.b) {
            for (b bVar : this.f13579f.values()) {
                if (!bVar.f13569f) {
                    v(bVar);
                }
            }
            return;
        }
        this.o = false;
    }

    public final void H() {
        Throwable th;
        synchronized (this.f13581h) {
            try {
                i0 i0Var = this.f13584k;
                if (i0Var != null) {
                    i0Var.close();
                }
                int i2 = 0;
                i0 i0VarR = x.r(this.q.sink(this.f13577d, false));
                try {
                    i0VarR.L("libcore.io.DiskLruCache");
                    i0VarR.writeByte(10);
                    i0VarR.L("1");
                    i0VarR.writeByte(10);
                    i0VarR.e0(3L);
                    i0VarR.writeByte(10);
                    i0VarR.e0(2L);
                    i0VarR.writeByte(10);
                    i0VarR.writeByte(10);
                    for (b bVar : this.f13579f.values()) {
                        if (bVar.f13570g != null) {
                            i0VarR.L("DIRTY");
                            i0VarR.writeByte(32);
                            i0VarR.L(bVar.f13565a);
                            i0VarR.writeByte(10);
                        } else {
                            i0VarR.L("CLEAN");
                            i0VarR.writeByte(32);
                            i0VarR.L(bVar.f13565a);
                            for (long j2 : bVar.b) {
                                i0VarR.writeByte(32);
                                i0VarR.e0(j2);
                            }
                            i0VarR.writeByte(10);
                        }
                    }
                    try {
                        i0VarR.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    try {
                        i0VarR.close();
                    } catch (Throwable th4) {
                        kotlin.e.a(th3, th4);
                    }
                    th = th3;
                }
                if (th != null) {
                    throw th;
                }
                boolean zExists = this.q.exists(this.f13576c);
                d dVar = this.q;
                if (zExists) {
                    dVar.atomicMove(this.f13576c, this.f13578e);
                    this.q.atomicMove(this.f13577d, this.f13576c);
                    this.q.delete(this.f13578e);
                } else {
                    dVar.atomicMove(this.f13577d, this.f13576c);
                }
                this.f13584k = new i0(new f(this.q.appendingSink(this.f13576c), new a(this, i2)));
                this.f13583j = 0;
                this.f13585l = false;
                this.p = false;
            } catch (Throwable th5) {
                throw th5;
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f13581h) {
            try {
                if (this.f13586m && !this.n) {
                    for (b bVar : (b[]) this.f13579f.values().toArray(new b[0])) {
                        r1 r1Var = bVar.f13570g;
                        if (r1Var != null) {
                            b bVar2 = (b) r1Var.f4069c;
                            if (Intrinsics.e(bVar2.f13570g, r1Var)) {
                                bVar2.f13569f = true;
                            }
                        }
                    }
                    E();
                    n.h(this.f13580g, null);
                    i0 i0Var = this.f13584k;
                    i0Var.getClass();
                    i0Var.close();
                    this.f13584k = null;
                    this.n = true;
                    return;
                }
                this.n = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final r1 d(String str) {
        synchronized (this.f13581h) {
            if (this.n) {
                throw new IllegalStateException("cache is closed");
            }
            G(str);
            k();
            b bVar = (b) this.f13579f.get(str);
            if ((bVar != null ? bVar.f13570g : null) != null) {
                return null;
            }
            if (bVar != null && bVar.f13571h != 0) {
                return null;
            }
            if (!this.o && !this.p) {
                i0 i0Var = this.f13584k;
                i0Var.getClass();
                i0Var.L("DIRTY");
                i0Var.writeByte(32);
                i0Var.L(str);
                i0Var.writeByte(10);
                i0Var.flush();
                if (this.f13585l) {
                    return null;
                }
                if (bVar == null) {
                    bVar = new b(this, str);
                    this.f13579f.put(str, bVar);
                }
                r1 r1Var = new r1(this, bVar);
                bVar.f13570g = r1Var;
                return r1Var;
            }
            q();
            return null;
        }
    }

    public final c e(String str) {
        c cVarA;
        synchronized (this.f13581h) {
            if (this.n) {
                throw new IllegalStateException("cache is closed");
            }
            G(str);
            k();
            b bVar = (b) this.f13579f.get(str);
            if (bVar != null && (cVarA = bVar.a()) != null) {
                boolean z = true;
                this.f13583j++;
                i0 i0Var = this.f13584k;
                i0Var.getClass();
                i0Var.L("READ");
                i0Var.writeByte(32);
                i0Var.L(str);
                i0Var.writeByte(10);
                i0Var.flush();
                if (this.f13583j < 2000) {
                    z = false;
                }
                if (z) {
                    q();
                }
                return cVarA;
            }
            return null;
        }
    }

    public final void k() {
        synchronized (this.f13581h) {
            try {
                if (this.f13586m) {
                    return;
                }
                this.q.delete(this.f13577d);
                if (this.q.exists(this.f13578e)) {
                    boolean zExists = this.q.exists(this.f13576c);
                    d dVar = this.q;
                    e0 e0Var = this.f13578e;
                    if (zExists) {
                        dVar.delete(e0Var);
                    } else {
                        dVar.atomicMove(e0Var, this.f13576c);
                    }
                }
                if (this.q.exists(this.f13576c)) {
                    try {
                        s();
                        r();
                        this.f13586m = true;
                        return;
                    } catch (IOException unused) {
                        try {
                            close();
                            coil3.util.d.b(this.q, this.f13575a);
                            this.n = false;
                            H();
                            this.f13586m = true;
                        } catch (Throwable th) {
                            this.n = false;
                            throw th;
                        }
                    }
                }
                H();
                this.f13586m = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void q() {
        n.w(this.f13580g, null, null, new DiskLruCache$launchCleanup$1(this, null), 3);
    }

    public final void r() throws IOException {
        Iterator it = this.f13579f.values().iterator();
        long j2 = 0;
        while (it.hasNext()) {
            b bVar = (b) it.next();
            int i2 = 0;
            if (bVar.f13570g == null) {
                while (i2 < 2) {
                    j2 += bVar.b[i2];
                    i2++;
                }
            } else {
                bVar.f13570g = null;
                while (i2 < 2) {
                    e0 e0Var = (e0) bVar.f13566c.get(i2);
                    d dVar = this.q;
                    dVar.delete(e0Var);
                    dVar.delete((e0) bVar.f13567d.get(i2));
                    i2++;
                }
                it.remove();
            }
        }
        this.f13582i = j2;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00cb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00cc  */
    public final void s() throws Throwable {
        d dVar = this.q;
        e0 e0Var = this.f13576c;
        k0 k0VarS = x.s(dVar.source(e0Var));
        try {
            String strZ = k0VarS.z(Long.MAX_VALUE);
            String strZ2 = k0VarS.z(Long.MAX_VALUE);
            String strZ3 = k0VarS.z(Long.MAX_VALUE);
            String strZ4 = k0VarS.z(Long.MAX_VALUE);
            String strZ5 = k0VarS.z(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(strZ) || !"1".equals(strZ2) || !Intrinsics.e(String.valueOf(3), strZ3) || !Intrinsics.e(String.valueOf(2), strZ4) || strZ5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strZ + ", " + strZ2 + ", " + strZ3 + ", " + strZ4 + ", " + strZ5 + "]");
            }
            int i2 = 0;
            int i3 = 0;
            while (true) {
                try {
                    u(k0VarS.z(Long.MAX_VALUE));
                    i3++;
                } catch (EOFException unused) {
                    this.f13583j = i3 - this.f13579f.size();
                    if (k0VarS.g()) {
                        this.f13584k = new i0(new f(dVar.appendingSink(e0Var), new a(this, i2)));
                    } else {
                        H();
                    }
                    try {
                        k0VarS.close();
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                    if (th == null) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                k0VarS.close();
            } catch (Throwable th3) {
                kotlin.e.a(th, th3);
            }
            if (th == null) {
                throw th;
            }
        }
    }

    public final void u(String str) throws IOException {
        String strSubstring;
        int iQ = StringsKt.Q(str, SafeJsonPrimitive.NULL_CHAR, 0, 6);
        if (iQ == -1) {
            kotlinx.io.a.B("unexpected journal line: ".concat(str));
            return;
        }
        int i2 = iQ + 1;
        int iQ2 = StringsKt.Q(str, SafeJsonPrimitive.NULL_CHAR, i2, 4);
        LinkedHashMap linkedHashMap = this.f13579f;
        if (iQ2 == -1) {
            strSubstring = str.substring(i2);
            if (iQ == 6 && kotlin.text.x.x(str, "REMOVE", false)) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i2, iQ2);
        }
        Object bVar = linkedHashMap.get(strSubstring);
        if (bVar == null) {
            bVar = new b(this, strSubstring);
            linkedHashMap.put(strSubstring, bVar);
        }
        b bVar2 = (b) bVar;
        if (iQ2 == -1 || iQ != 5 || !kotlin.text.x.x(str, "CLEAN", false)) {
            if (iQ2 == -1 && iQ == 5 && kotlin.text.x.x(str, "DIRTY", false)) {
                bVar2.f13570g = new r1(this, bVar2);
                return;
            } else {
                if (iQ2 == -1 && iQ == 4 && kotlin.text.x.x(str, "READ", false)) {
                    return;
                }
                kotlinx.io.a.B("unexpected journal line: ".concat(str));
                return;
            }
        }
        List listD0 = StringsKt.d0(str.substring(iQ2 + 1), new char[]{SafeJsonPrimitive.NULL_CHAR});
        bVar2.f13568e = true;
        bVar2.f13570g = null;
        if (listD0.size() != 2) {
            kotlinx.io.a.A(listD0, "unexpected journal line: ");
            return;
        }
        try {
            int size = listD0.size();
            for (int i3 = 0; i3 < size; i3++) {
                bVar2.b[i3] = Long.parseLong((String) listD0.get(i3));
            }
        } catch (NumberFormatException unused) {
            kotlinx.io.a.A(listD0, "unexpected journal line: ");
        }
    }

    public final void v(b bVar) {
        i0 i0Var;
        int i2 = bVar.f13571h;
        String str = bVar.f13565a;
        if (i2 > 0 && (i0Var = this.f13584k) != null) {
            i0Var.L("DIRTY");
            i0Var.writeByte(32);
            i0Var.L(str);
            i0Var.writeByte(10);
            i0Var.flush();
        }
        if (bVar.f13571h > 0 || bVar.f13570g != null) {
            bVar.f13569f = true;
            return;
        }
        for (int i3 = 0; i3 < 2; i3++) {
            this.q.delete((e0) bVar.f13566c.get(i3));
            long j2 = this.f13582i;
            long[] jArr = bVar.b;
            this.f13582i = j2 - jArr[i3];
            jArr[i3] = 0;
        }
        this.f13583j++;
        i0 i0Var2 = this.f13584k;
        if (i0Var2 != null) {
            i0Var2.L("REMOVE");
            i0Var2.writeByte(32);
            i0Var2.L(str);
            i0Var2.writeByte(10);
            i0Var2.flush();
        }
        this.f13579f.remove(str);
        if (this.f13583j >= 2000) {
            q();
        }
    }
}
