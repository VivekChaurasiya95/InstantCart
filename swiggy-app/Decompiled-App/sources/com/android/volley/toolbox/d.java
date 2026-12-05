package com.android.volley.toolbox;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.camera.camera2.internal.compat.g;
import androidx.camera.camera2.internal.l;
import com.android.volley.p;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.source.c0;
import com.google.android.exoplayer2.source.h0;
import com.google.android.exoplayer2.source.k0;
import com.google.android.exoplayer2.source.l0;
import com.google.android.exoplayer2.source.m0;
import com.google.android.exoplayer2.source.u;
import com.google.android.exoplayer2.util.x;
import defpackage.w;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14933a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f14934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f14935d;

    public d(com.airbnb.lottie.network.f fVar) {
        this.f14934c = new LinkedHashMap(16, 0.75f, true);
        this.b = 0L;
        this.f14935d = fVar;
        this.f14933a = 5242880;
    }

    public static void A(BufferedOutputStream bufferedOutputStream, int i2) throws IOException {
        bufferedOutputStream.write(i2 & 255);
        bufferedOutputStream.write((i2 >> 8) & 255);
        bufferedOutputStream.write((i2 >> 16) & 255);
        bufferedOutputStream.write((i2 >> 24) & 255);
    }

    public static void B(BufferedOutputStream bufferedOutputStream, long j2) throws IOException {
        bufferedOutputStream.write((byte) j2);
        bufferedOutputStream.write((byte) (j2 >>> 8));
        bufferedOutputStream.write((byte) (j2 >>> 16));
        bufferedOutputStream.write((byte) (j2 >>> 24));
        bufferedOutputStream.write((byte) (j2 >>> 32));
        bufferedOutputStream.write((byte) (j2 >>> 40));
        bufferedOutputStream.write((byte) (j2 >>> 48));
        bufferedOutputStream.write((byte) (j2 >>> 56));
    }

    public static void C(BufferedOutputStream bufferedOutputStream, String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        B(bufferedOutputStream, bytes.length);
        bufferedOutputStream.write(bytes, 0, bytes.length);
    }

    public static String f(String str) {
        int length = str.length() / 2;
        StringBuilder sbY = l.y(String.valueOf(str.substring(0, length).hashCode()));
        sbY.append(String.valueOf(str.substring(length).hashCode()));
        return sbY.toString();
    }

    public static int u(c cVar) throws IOException {
        int i2 = cVar.read();
        if (i2 != -1) {
            return i2;
        }
        kotlinx.io.a.o();
        return 0;
    }

    public static int v(c cVar) {
        return (u(cVar) << 24) | u(cVar) | (u(cVar) << 8) | (u(cVar) << 16);
    }

    public static long w(c cVar) {
        return (((long) u(cVar)) & 255) | ((((long) u(cVar)) & 255) << 8) | ((((long) u(cVar)) & 255) << 16) | ((((long) u(cVar)) & 255) << 24) | ((((long) u(cVar)) & 255) << 32) | ((((long) u(cVar)) & 255) << 40) | ((((long) u(cVar)) & 255) << 48) | ((255 & ((long) u(cVar))) << 56);
    }

    public static String x(c cVar) {
        return new String(y(cVar, w(cVar)), "UTF-8");
    }

    public static byte[] y(c cVar, long j2) throws IOException {
        long j3 = cVar.f14932a - cVar.b;
        if (j2 >= 0 && j2 <= j3) {
            int i2 = (int) j2;
            if (i2 == j2) {
                byte[] bArr = new byte[i2];
                new DataInputStream(cVar).readFully(bArr);
                return bArr;
            }
        }
        StringBuilder sbS = w.s(j2, "streamToBytes length=", ", maxLength=");
        sbS.append(j3);
        throw new IOException(sbS.toString());
    }

    public long a(long j2) {
        long jO = x.O(j2);
        if (jO == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return this.b + jO;
    }

    public void b(int i2, o0 o0Var, int i3, Object obj, long j2) {
        c(new c0(1, i2, o0Var, i3, obj, a(j2), -9223372036854775807L));
    }

    public void c(c0 c0Var) {
        for (m0 m0Var : (CopyOnWriteArrayList) this.f14935d) {
            x.H(m0Var.f18637a, new g(21, this, m0Var.b, c0Var));
        }
    }

    public synchronized com.android.volley.a d(String str) {
        b bVar = (b) ((LinkedHashMap) this.f14934c).get(str);
        if (bVar == null) {
            return null;
        }
        File fileE = e(str);
        try {
            c cVar = new c(new BufferedInputStream(new FileInputStream(fileE)), fileE.length());
            try {
                b bVarA = b.a(cVar);
                if (TextUtils.equals(str, bVarA.b)) {
                    com.android.volley.a aVarB = bVar.b(y(cVar, cVar.f14932a - cVar.b));
                    cVar.close();
                    return aVarB;
                }
                p.b("%s: key=%s, found=%s", fileE.getAbsolutePath(), str, bVarA.b);
                b bVar2 = (b) ((LinkedHashMap) this.f14934c).remove(str);
                if (bVar2 != null) {
                    this.b -= bVar2.f14925a;
                }
                cVar.close();
                return null;
            } catch (Throwable th) {
                cVar.close();
                throw th;
            }
        } catch (IOException e2) {
            p.b("%s: %s", fileE.getAbsolutePath(), e2.toString());
            synchronized (this) {
                boolean zDelete = e(str).delete();
                b bVar3 = (b) ((LinkedHashMap) this.f14934c).remove(str);
                if (bVar3 != null) {
                    this.b -= bVar3.f14925a;
                }
                if (!zDelete) {
                    p.b("Could not delete cache entry for key=%s, filename=%s", str, f(str));
                }
                return null;
            }
        }
    }

    public File e(String str) {
        return new File(((com.airbnb.lottie.network.f) this.f14935d).w(), f(str));
    }

    public synchronized void g() {
        File fileW = ((com.airbnb.lottie.network.f) this.f14935d).w();
        if (!fileW.exists()) {
            if (!fileW.mkdirs()) {
                p.c("Unable to create cache dir %s", fileW.getAbsolutePath());
            }
            return;
        }
        File[] fileArrListFiles = fileW.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            try {
                long length = file.length();
                c cVar = new c(new BufferedInputStream(new FileInputStream(file)), length);
                try {
                    b bVarA = b.a(cVar);
                    bVarA.f14925a = length;
                    t(bVarA.b, bVarA);
                    cVar.close();
                } catch (Throwable th) {
                    cVar.close();
                    throw th;
                }
            } catch (IOException unused) {
                file.delete();
            }
        }
    }

    public void h(u uVar, int i2, int i3, o0 o0Var, int i4, Object obj, long j2, long j3) {
        i(uVar, new c0(i2, i3, o0Var, i4, obj, a(j2), a(j3)));
    }

    public void i(u uVar, c0 c0Var) {
        for (m0 m0Var : (CopyOnWriteArrayList) this.f14935d) {
            x.H(m0Var.f18637a, new k0(this, m0Var.b, uVar, c0Var, 2));
        }
    }

    public void j(u uVar, int i2) {
        k(uVar, i2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public void k(u uVar, int i2, int i3, o0 o0Var, int i4, Object obj, long j2, long j3) {
        l(uVar, new c0(i2, i3, o0Var, i4, obj, a(j2), a(j3)));
    }

    public void l(u uVar, c0 c0Var) {
        for (m0 m0Var : (CopyOnWriteArrayList) this.f14935d) {
            x.H(m0Var.f18637a, new k0(this, m0Var.b, uVar, c0Var, 1));
        }
    }

    public void m(u uVar, int i2, int i3, o0 o0Var, int i4, Object obj, long j2, long j3, IOException iOException, boolean z) {
        o(uVar, new c0(i2, i3, o0Var, i4, obj, a(j2), a(j3)), iOException, z);
    }

    public void n(u uVar, int i2, IOException iOException, boolean z) {
        m(uVar, i2, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    public void o(u uVar, c0 c0Var, IOException iOException, boolean z) {
        for (m0 m0Var : (CopyOnWriteArrayList) this.f14935d) {
            x.H(m0Var.f18637a, new l0(this, m0Var.b, uVar, c0Var, iOException, z));
        }
    }

    public void p(u uVar, int i2, int i3, o0 o0Var, int i4, Object obj, long j2, long j3) {
        q(uVar, new c0(i2, i3, o0Var, i4, obj, a(j2), a(j3)));
    }

    public void q(u uVar, c0 c0Var) {
        for (m0 m0Var : (CopyOnWriteArrayList) this.f14935d) {
            x.H(m0Var.f18637a, new k0(this, m0Var.b, uVar, c0Var, 0));
        }
    }

    public void r() {
        long j2 = this.b;
        int i2 = this.f14933a;
        if (j2 < i2) {
            return;
        }
        int i3 = 0;
        if (p.f14920a) {
            p.d("Pruning old cache entries.", new Object[0]);
        }
        long j3 = this.b;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Iterator it = ((LinkedHashMap) this.f14934c).entrySet().iterator();
        while (it.hasNext()) {
            b bVar = (b) ((Map.Entry) it.next()).getValue();
            if (e(bVar.b).delete()) {
                this.b -= bVar.f14925a;
            } else {
                String str = bVar.b;
                p.b("Could not delete cache entry for key=%s, filename=%s", str, f(str));
            }
            it.remove();
            i3++;
            if (this.b < i2 * 0.9f) {
                break;
            }
        }
        if (p.f14920a) {
            p.d("pruned %d files, %d bytes, %d ms", Integer.valueOf(i3), Long.valueOf(this.b - j3), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
    }

    public synchronized void s(String str, com.android.volley.a aVar) {
        long j2 = this.b;
        byte[] bArr = aVar.f14879a;
        long length = j2 + ((long) bArr.length);
        int i2 = this.f14933a;
        if (length > i2 && bArr.length > i2 * 0.9f) {
            return;
        }
        File fileE = e(str);
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(fileE));
            b bVar = new b(str, aVar);
            if (!bVar.c(bufferedOutputStream)) {
                bufferedOutputStream.close();
                p.b("Failed to write header for %s", fileE.getAbsolutePath());
                throw new IOException();
            }
            bufferedOutputStream.write(aVar.f14879a);
            bufferedOutputStream.close();
            bVar.f14925a = fileE.length();
            t(str, bVar);
            r();
        } catch (IOException unused) {
            if (!fileE.delete()) {
                p.b("Could not clean up file %s", fileE.getAbsolutePath());
            }
            if (!((com.airbnb.lottie.network.f) this.f14935d).w().exists()) {
                p.b("Re-initializing cache after external clearing.", new Object[0]);
                ((LinkedHashMap) this.f14934c).clear();
                this.b = 0L;
                g();
            }
        }
    }

    public void t(String str, b bVar) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f14934c;
        if (linkedHashMap.containsKey(str)) {
            this.b = (bVar.f14925a - ((b) linkedHashMap.get(str)).f14925a) + this.b;
        } else {
            this.b += bVar.f14925a;
        }
        linkedHashMap.put(str, bVar);
    }

    public void z(c0 c0Var) {
        h0 h0Var = (h0) this.f14934c;
        h0Var.getClass();
        for (m0 m0Var : (CopyOnWriteArrayList) this.f14935d) {
            x.H(m0Var.f18637a, new androidx.camera.camera2.internal.compat.c(this, m0Var.b, h0Var, c0Var, 9));
        }
    }

    public d() {
        this(new CopyOnWriteArrayList(), 0, null, 0L);
    }

    public d(CopyOnWriteArrayList copyOnWriteArrayList, int i2, h0 h0Var, long j2) {
        this.f14935d = copyOnWriteArrayList;
        this.f14933a = i2;
        this.f14934c = h0Var;
        this.b = j2;
    }
}
