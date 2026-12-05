package coil.disk;

import androidx.compose.foundation.lazy.layout.r1;
import androidx.concurrent.futures.q;
import coil.util.h;
import com.facebook.internal.x;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import defpackage.w;
import in.swiggy.android.dish.dishviewmodels.s;
import java.io.Closeable;
import java.io.EOFException;
import java.io.Flushable;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;
import kotlinx.coroutines.z;
import okio.e0;
import okio.i0;
import okio.k0;
import okio.o;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements Closeable, Flushable {
    public static final Regex q = new Regex("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f13156a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0 f13157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e0 f13158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e0 f13159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f13160f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q f13161g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f13162h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f13163i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public i0 f13164j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f13165k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f13166l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f13167m;
    public boolean n;
    public boolean o;
    public final c p;

    public d(long j2, z zVar, o oVar, e0 e0Var) {
        this.f13156a = e0Var;
        this.b = j2;
        if (j2 <= 0) {
            com.google.gson.internal.c.t("maxSize <= 0");
            throw null;
        }
        this.f13157c = e0Var.e("journal");
        this.f13158d = e0Var.e("journal.tmp");
        this.f13159e = e0Var.e("journal.bkp");
        this.f13160f = new LinkedHashMap(0, 0.75f, true);
        this.f13161g = n.a(kotlin.coroutines.g.c(n.d(), zVar.limitedParallelism(1)));
        this.p = new c(oVar);
    }

    public static void G(String str) {
        if (q.f(str)) {
            return;
        }
        kotlinx.io.a.q(w.e('\"', "keys must match regex [a-z0-9_-]{1,120}: \"", str));
    }

    /* JADX WARN: Code duplicated, block: B:60:0x011a A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x0011, B:11:0x0018, B:13:0x0022, B:15:0x0032, B:24:0x0041, B:27:0x005b, B:31:0x0074, B:35:0x0089, B:34:0x0085, B:28:0x005f, B:30:0x006d, B:39:0x00a9, B:41:0x00b0, B:44:0x00b5, B:46:0x00c6, B:49:0x00cb, B:54:0x0106, B:56:0x0111, B:60:0x011a, B:50:0x00e3, B:52:0x00f8, B:53:0x0103, B:38:0x0098, B:63:0x011f, B:64:0x0126), top: B:67:0x0001 }] */
    public static final void a(d dVar, r1 r1Var, boolean z) {
        synchronized (dVar) {
            a aVar = (a) r1Var.f4069c;
            if (!Intrinsics.e(aVar.f13151g, r1Var)) {
                throw new IllegalStateException("Check failed.");
            }
            if (!z || aVar.f13150f) {
                for (int i2 = 0; i2 < 2; i2++) {
                    dVar.p.delete((e0) aVar.f13148d.get(i2));
                }
            } else {
                int i3 = 0;
                while (i3 < 2) {
                    int i4 = i3 + 1;
                    if (((boolean[]) r1Var.f4070d)[i3] && !dVar.p.exists((e0) aVar.f13148d.get(i3))) {
                        r1Var.i(false);
                        return;
                    }
                    i3 = i4;
                }
                int i5 = 0;
                while (i5 < 2) {
                    int i6 = i5 + 1;
                    e0 e0Var = (e0) aVar.f13148d.get(i5);
                    e0 e0Var2 = (e0) aVar.f13147c.get(i5);
                    boolean zExists = dVar.p.exists(e0Var);
                    c cVar = dVar.p;
                    if (zExists) {
                        cVar.atomicMove(e0Var, e0Var2);
                    } else {
                        e0 e0Var3 = (e0) aVar.f13147c.get(i5);
                        if (!cVar.exists(e0Var3)) {
                            h.a(cVar.sink(e0Var3));
                        }
                    }
                    long j2 = aVar.b[i5];
                    Long l2 = dVar.p.metadata(e0Var2).f88885d;
                    long jLongValue = l2 == null ? 0L : l2.longValue();
                    aVar.b[i5] = jLongValue;
                    dVar.f13162h = (dVar.f13162h - j2) + jLongValue;
                    i5 = i6;
                }
            }
            aVar.f13151g = null;
            if (aVar.f13150f) {
                dVar.v(aVar);
                return;
            }
            dVar.f13163i++;
            i0 i0Var = dVar.f13164j;
            i0Var.getClass();
            if (z || aVar.f13149e) {
                aVar.f13149e = true;
                i0Var.L("CLEAN");
                i0Var.writeByte(32);
                i0Var.L(aVar.f13146a);
                long[] jArr = aVar.b;
                int length = jArr.length;
                int i7 = 0;
                while (i7 < length) {
                    long j3 = jArr[i7];
                    i7++;
                    i0Var.writeByte(32);
                    i0Var.e0(j3);
                }
                i0Var.writeByte(10);
            } else {
                dVar.f13160f.remove(aVar.f13146a);
                i0Var.L("REMOVE");
                i0Var.writeByte(32);
                i0Var.L(aVar.f13146a);
                i0Var.writeByte(10);
            }
            i0Var.flush();
            if (dVar.f13162h > dVar.b) {
                dVar.q();
            } else if (dVar.f13163i >= 2000) {
                dVar.q();
            }
        }
    }

    public final void E() throws IOException {
        while (this.f13162h > this.b) {
            for (a aVar : this.f13160f.values()) {
                if (!aVar.f13150f) {
                    v(aVar);
                }
            }
            return;
        }
        this.n = false;
    }

    public final synchronized void H() {
        Unit unit;
        try {
            i0 i0Var = this.f13164j;
            if (i0Var != null) {
                i0Var.close();
            }
            i0 i0VarR = x.r(this.p.sink(this.f13158d, false));
            Throwable th = null;
            try {
                i0VarR.L("libcore.io.DiskLruCache");
                i0VarR.writeByte(10);
                i0VarR.L("1");
                i0VarR.writeByte(10);
                i0VarR.e0(1L);
                i0VarR.writeByte(10);
                i0VarR.e0(2L);
                i0VarR.writeByte(10);
                i0VarR.writeByte(10);
                for (a aVar : this.f13160f.values()) {
                    if (aVar.f13151g != null) {
                        i0VarR.L("DIRTY");
                        i0VarR.writeByte(32);
                        i0VarR.L(aVar.f13146a);
                        i0VarR.writeByte(10);
                    } else {
                        i0VarR.L("CLEAN");
                        i0VarR.writeByte(32);
                        i0VarR.L(aVar.f13146a);
                        long[] jArr = aVar.b;
                        int length = jArr.length;
                        int i2 = 0;
                        while (i2 < length) {
                            long j2 = jArr[i2];
                            i2++;
                            i0VarR.writeByte(32);
                            i0VarR.e0(j2);
                        }
                        i0VarR.writeByte(10);
                    }
                }
                unit = Unit.f87273a;
            } catch (Throwable th2) {
                unit = null;
                th = th2;
            }
            try {
                i0VarR.close();
            } catch (Throwable th3) {
                if (th == null) {
                    th = th3;
                } else {
                    kotlin.e.a(th, th3);
                }
            }
            if (th != null) {
                throw th;
            }
            unit.getClass();
            boolean zExists = this.p.exists(this.f13157c);
            c cVar = this.p;
            if (zExists) {
                cVar.atomicMove(this.f13157c, this.f13159e);
                this.p.atomicMove(this.f13158d, this.f13157c);
                this.p.delete(this.f13159e);
            } else {
                cVar.atomicMove(this.f13158d, this.f13157c);
            }
            this.f13164j = new i0(new e(this.p.appendingSink(this.f13157c), new DiskLruCache$newJournalWriter$faultHidingSink$1(this)));
            this.f13163i = 0;
            this.f13165k = false;
            this.o = false;
        } catch (Throwable th4) {
            throw th4;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f13166l && !this.f13167m) {
                int i2 = 0;
                Object[] array = this.f13160f.values().toArray(new a[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
                a[] aVarArr = (a[]) array;
                int length = aVarArr.length;
                while (i2 < length) {
                    a aVar = aVarArr[i2];
                    i2++;
                    r1 r1Var = aVar.f13151g;
                    if (r1Var != null) {
                        a aVar2 = (a) r1Var.f4069c;
                        if (Intrinsics.e(aVar2.f13151g, r1Var)) {
                            aVar2.f13150f = true;
                        }
                    }
                }
                E();
                n.h(this.f13161g, null);
                i0 i0Var = this.f13164j;
                i0Var.getClass();
                i0Var.close();
                this.f13164j = null;
                this.f13167m = true;
                return;
            }
            this.f13167m = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized r1 d(String str) {
        if (this.f13167m) {
            throw new IllegalStateException("cache is closed");
        }
        G(str);
        k();
        a aVar = (a) this.f13160f.get(str);
        if ((aVar == null ? null : aVar.f13151g) != null) {
            return null;
        }
        if (aVar != null && aVar.f13152h != 0) {
            return null;
        }
        if (!this.n && !this.o) {
            i0 i0Var = this.f13164j;
            i0Var.getClass();
            i0Var.L("DIRTY");
            i0Var.writeByte(32);
            i0Var.L(str);
            i0Var.writeByte(10);
            i0Var.flush();
            if (this.f13165k) {
                return null;
            }
            if (aVar == null) {
                aVar = new a(this, str);
                this.f13160f.put(str, aVar);
            }
            r1 r1Var = new r1(this, aVar);
            aVar.f13151g = r1Var;
            return r1Var;
        }
        q();
        return null;
    }

    public final synchronized b e(String str) {
        if (this.f13167m) {
            throw new IllegalStateException("cache is closed");
        }
        G(str);
        k();
        a aVar = (a) this.f13160f.get(str);
        b bVarA = aVar == null ? null : aVar.a();
        if (bVarA == null) {
            return null;
        }
        boolean z = true;
        this.f13163i++;
        i0 i0Var = this.f13164j;
        i0Var.getClass();
        i0Var.L("READ");
        i0Var.writeByte(32);
        i0Var.L(str);
        i0Var.writeByte(10);
        if (this.f13163i < 2000) {
            z = false;
        }
        if (z) {
            q();
        }
        return bVarA;
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
        if (this.f13166l) {
            if (this.f13167m) {
                throw new IllegalStateException("cache is closed");
            }
            E();
            i0 i0Var = this.f13164j;
            i0Var.getClass();
            i0Var.flush();
        }
    }

    public final synchronized void k() {
        try {
            if (this.f13166l) {
                return;
            }
            this.p.delete(this.f13158d);
            if (this.p.exists(this.f13159e)) {
                boolean zExists = this.p.exists(this.f13157c);
                c cVar = this.p;
                e0 e0Var = this.f13159e;
                if (zExists) {
                    cVar.delete(e0Var);
                } else {
                    cVar.atomicMove(e0Var, this.f13157c);
                }
            }
            if (this.p.exists(this.f13157c)) {
                try {
                    s();
                    r();
                    this.f13166l = true;
                    return;
                } catch (IOException unused) {
                    try {
                        close();
                        s.o(this.p, this.f13156a);
                        this.f13167m = false;
                        H();
                        this.f13166l = true;
                    } catch (Throwable th) {
                        this.f13167m = false;
                        throw th;
                    }
                }
            }
            H();
            this.f13166l = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void q() {
        n.w(this.f13161g, null, null, new DiskLruCache$launchCleanup$1(this, null), 3);
    }

    public final void r() throws IOException {
        Iterator it = this.f13160f.values().iterator();
        long j2 = 0;
        while (it.hasNext()) {
            a aVar = (a) it.next();
            int i2 = 0;
            if (aVar.f13151g == null) {
                while (i2 < 2) {
                    j2 += aVar.b[i2];
                    i2++;
                }
            } else {
                aVar.f13151g = null;
                while (i2 < 2) {
                    e0 e0Var = (e0) aVar.f13147c.get(i2);
                    c cVar = this.p;
                    cVar.delete(e0Var);
                    cVar.delete((e0) aVar.f13148d.get(i2));
                    i2++;
                }
                it.remove();
            }
        }
        this.f13162h = j2;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d2  */
    public final void s() throws Throwable {
        Unit unit;
        c cVar = this.p;
        e0 e0Var = this.f13157c;
        k0 k0VarS = x.s(cVar.source(e0Var));
        Throwable th = null;
        try {
            String strZ = k0VarS.z(Long.MAX_VALUE);
            String strZ2 = k0VarS.z(Long.MAX_VALUE);
            String strZ3 = k0VarS.z(Long.MAX_VALUE);
            String strZ4 = k0VarS.z(Long.MAX_VALUE);
            String strZ5 = k0VarS.z(Long.MAX_VALUE);
            if (!"libcore.io.DiskLruCache".equals(strZ) || !"1".equals(strZ2) || !Intrinsics.e(String.valueOf(1), strZ3) || !Intrinsics.e(String.valueOf(2), strZ4) || strZ5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strZ + ", " + strZ2 + ", " + strZ3 + ", " + strZ4 + ", " + strZ5 + ']');
            }
            int i2 = 0;
            while (true) {
                try {
                    u(k0VarS.z(Long.MAX_VALUE));
                    i2++;
                } catch (EOFException unused) {
                    this.f13163i = i2 - this.f13160f.size();
                    if (k0VarS.g()) {
                        this.f13164j = new i0(new e(cVar.appendingSink(e0Var), new DiskLruCache$newJournalWriter$faultHidingSink$1(this)));
                    } else {
                        H();
                    }
                    unit = Unit.f87273a;
                    try {
                        k0VarS.close();
                    } catch (Throwable th2) {
                        if (th == null) {
                            th = th2;
                        } else {
                            kotlin.e.a(th, th2);
                        }
                    }
                    if (th == null) {
                        throw th;
                    }
                    unit.getClass();
                }
            }
        } catch (Throwable th3) {
            th = th3;
            unit = null;
            k0VarS.close();
            if (th == null) {
                throw th;
            }
            unit.getClass();
        }
    }

    public final void u(String str) throws IOException {
        String strSubstring;
        int i2 = 0;
        int iQ = StringsKt.Q(str, SafeJsonPrimitive.NULL_CHAR, 0, 6);
        if (iQ == -1) {
            kotlinx.io.a.B(Intrinsics.i(str, "unexpected journal line: "));
            return;
        }
        int i3 = iQ + 1;
        int iQ2 = StringsKt.Q(str, SafeJsonPrimitive.NULL_CHAR, i3, 4);
        LinkedHashMap linkedHashMap = this.f13160f;
        if (iQ2 == -1) {
            strSubstring = str.substring(i3);
            if (iQ == 6 && kotlin.text.x.x(str, "REMOVE", false)) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i3, iQ2);
        }
        Object aVar = linkedHashMap.get(strSubstring);
        if (aVar == null) {
            aVar = new a(this, strSubstring);
            linkedHashMap.put(strSubstring, aVar);
        }
        a aVar2 = (a) aVar;
        if (iQ2 == -1 || iQ != 5 || !kotlin.text.x.x(str, "CLEAN", false)) {
            if (iQ2 == -1 && iQ == 5 && kotlin.text.x.x(str, "DIRTY", false)) {
                aVar2.f13151g = new r1(this, aVar2);
                return;
            } else {
                if (iQ2 == -1 && iQ == 4 && kotlin.text.x.x(str, "READ", false)) {
                    return;
                }
                kotlinx.io.a.B(Intrinsics.i(str, "unexpected journal line: "));
                return;
            }
        }
        List listD0 = StringsKt.d0(str.substring(iQ2 + 1), new char[]{SafeJsonPrimitive.NULL_CHAR});
        aVar2.f13149e = true;
        aVar2.f13151g = null;
        if (listD0.size() != 2) {
            kotlinx.io.a.B(Intrinsics.i(listD0, "unexpected journal line: "));
            return;
        }
        try {
            int size = listD0.size();
            while (i2 < size) {
                int i4 = i2 + 1;
                aVar2.b[i2] = Long.parseLong((String) listD0.get(i2));
                i2 = i4;
            }
        } catch (NumberFormatException unused) {
            kotlinx.io.a.B(Intrinsics.i(listD0, "unexpected journal line: "));
        }
    }

    public final void v(a aVar) throws IOException {
        r1 r1Var;
        i0 i0Var;
        int i2 = aVar.f13152h;
        String str = aVar.f13146a;
        if (i2 > 0 && (i0Var = this.f13164j) != null) {
            i0Var.L("DIRTY");
            i0Var.writeByte(32);
            i0Var.L(str);
            i0Var.writeByte(10);
            i0Var.flush();
        }
        if (aVar.f13152h > 0 || (r1Var = aVar.f13151g) != null) {
            aVar.f13150f = true;
            return;
        }
        if (r1Var != null) {
            a aVar2 = (a) r1Var.f4069c;
            if (Intrinsics.e(aVar2.f13151g, r1Var)) {
                aVar2.f13150f = true;
            }
        }
        for (int i3 = 0; i3 < 2; i3++) {
            this.p.delete((e0) aVar.f13147c.get(i3));
            long j2 = this.f13162h;
            long[] jArr = aVar.b;
            this.f13162h = j2 - jArr[i3];
            jArr[i3] = 0;
        }
        this.f13163i++;
        i0 i0Var2 = this.f13164j;
        if (i0Var2 != null) {
            i0Var2.L("REMOVE");
            i0Var2.writeByte(32);
            i0Var2.L(str);
            i0Var2.writeByte(10);
        }
        this.f13160f.remove(str);
        if (this.f13163i >= 2000) {
            q();
        }
    }
}
