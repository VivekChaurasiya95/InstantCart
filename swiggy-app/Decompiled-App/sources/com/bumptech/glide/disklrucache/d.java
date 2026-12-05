package com.bumptech.glide.disklrucache;

import android.os.Build;
import android.os.StrictMode;
import androidx.compose.foundation.lazy.layout.r1;
import com.google.android.gms.auth.api.signin.internal.h;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f15001a;
    public final File b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f15002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final File f15003d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f15005f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BufferedWriter f15008i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f15010k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f15007h = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashMap f15009j = new LinkedHashMap(0, 0.75f, true);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f15011l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ThreadPoolExecutor f15012m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b());
    public final a n = new a(this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f15004e = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f15006g = 1;

    public d(File file, long j2) {
        this.f15001a = file;
        this.b = new File(file, "journal");
        this.f15002c = new File(file, "journal.tmp");
        this.f15003d = new File(file, "journal.bkp");
        this.f15005f = j2;
    }

    public static void I(File file, File file2, boolean z) throws IOException {
        if (z) {
            e(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public static void a(d dVar, r1 r1Var, boolean z) {
        synchronized (dVar) {
            c cVarC = r1.c(r1Var);
            if (cVarC.f14999f != r1Var) {
                throw new IllegalStateException();
            }
            if (z && !cVarC.f14998e) {
                for (int i2 = 0; i2 < dVar.f15006g; i2++) {
                    if (!r1.d(r1Var)[i2]) {
                        r1Var.a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i2);
                    }
                    if (!cVarC.f14997d[i2].exists()) {
                        r1Var.a();
                        return;
                    }
                }
            }
            for (int i3 = 0; i3 < dVar.f15006g; i3++) {
                File file = cVarC.f14997d[i3];
                if (!z) {
                    e(file);
                } else if (file.exists()) {
                    File file2 = cVarC.f14996c[i3];
                    file.renameTo(file2);
                    long j2 = cVarC.b[i3];
                    long length = file2.length();
                    cVarC.b[i3] = length;
                    dVar.f15007h = (dVar.f15007h - j2) + length;
                }
            }
            dVar.f15010k++;
            cVarC.f14999f = null;
            if (cVarC.f14998e || z) {
                cVarC.f14998e = true;
                dVar.f15008i.append((CharSequence) "CLEAN");
                dVar.f15008i.append(SafeJsonPrimitive.NULL_CHAR);
                dVar.f15008i.append((CharSequence) cVarC.f14995a);
                dVar.f15008i.append((CharSequence) cVarC.a());
                dVar.f15008i.append('\n');
                if (z) {
                    dVar.f15011l++;
                }
            } else {
                dVar.f15009j.remove(cVarC.f14995a);
                dVar.f15008i.append((CharSequence) "REMOVE");
                dVar.f15008i.append(SafeJsonPrimitive.NULL_CHAR);
                dVar.f15008i.append((CharSequence) cVarC.f14995a);
                dVar.f15008i.append('\n');
            }
            q(dVar.f15008i);
            if (dVar.f15007h > dVar.f15005f || dVar.s()) {
                dVar.f15012m.submit(dVar.n);
            }
        }
    }

    public static void d(BufferedWriter bufferedWriter) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            bufferedWriter.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void e(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static void q(BufferedWriter bufferedWriter) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            bufferedWriter.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static d u(long j2, File file) throws IOException {
        if (j2 <= 0) {
            com.google.gson.internal.c.t("maxSize <= 0");
            return null;
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                I(file2, file3, false);
            }
        }
        d dVar = new d(file, j2);
        if (dVar.b.exists()) {
            try {
                dVar.E();
                dVar.v();
                return dVar;
            } catch (IOException e2) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e2.getMessage() + ", removing");
                dVar.close();
                f.a(dVar.f15001a);
            }
        }
        file.mkdirs();
        d dVar2 = new d(file, j2);
        dVar2.H();
        return dVar2;
    }

    public final void E() {
        File file = this.b;
        e eVar = new e(new FileInputStream(file), f.f15017a);
        try {
            String strA = eVar.a();
            String strA2 = eVar.a();
            String strA3 = eVar.a();
            String strA4 = eVar.a();
            String strA5 = eVar.a();
            if (!"libcore.io.DiskLruCache".equals(strA) || !"1".equals(strA2) || !Integer.toString(this.f15004e).equals(strA3) || !Integer.toString(this.f15006g).equals(strA4) || !"".equals(strA5)) {
                throw new IOException("unexpected journal header: [" + strA + ", " + strA2 + ", " + strA4 + ", " + strA5 + "]");
            }
            int i2 = 0;
            while (true) {
                try {
                    G(eVar.a());
                    i2++;
                } catch (EOFException unused) {
                    this.f15010k = i2 - this.f15009j.size();
                    if (eVar.f15016e == -1) {
                        H();
                    } else {
                        this.f15008i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true), f.f15017a));
                    }
                    try {
                        eVar.close();
                        return;
                    } catch (RuntimeException e2) {
                        throw e2;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                eVar.close();
            } catch (RuntimeException e3) {
                throw e3;
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    public final void G(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            kotlinx.io.a.B("unexpected journal line: ".concat(str));
            return;
        }
        int i2 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i2);
        LinkedHashMap linkedHashMap = this.f15009j;
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i2);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i2, iIndexOf2);
        }
        c cVar = (c) linkedHashMap.get(strSubstring);
        if (cVar == null) {
            cVar = new c(this, strSubstring);
            linkedHashMap.put(strSubstring, cVar);
        }
        if (iIndexOf2 == -1 || iIndexOf != 5 || !str.startsWith("CLEAN")) {
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                cVar.f14999f = new r1(this, cVar);
                return;
            } else {
                if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
                    return;
                }
                kotlinx.io.a.B("unexpected journal line: ".concat(str));
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
        cVar.f14998e = true;
        cVar.f14999f = null;
        if (strArrSplit.length != cVar.f15000g.f15006g) {
            kotlinx.io.a.r(Arrays.toString(strArrSplit), "unexpected journal line: ");
            return;
        }
        for (int i3 = 0; i3 < strArrSplit.length; i3++) {
            try {
                cVar.b[i3] = Long.parseLong(strArrSplit[i3]);
            } catch (NumberFormatException unused) {
                kotlinx.io.a.r(Arrays.toString(strArrSplit), "unexpected journal line: ");
                return;
            }
        }
    }

    public final synchronized void H() {
        try {
            BufferedWriter bufferedWriter = this.f15008i;
            if (bufferedWriter != null) {
                d(bufferedWriter);
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f15002c), f.f15017a));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write("\n");
                bufferedWriter2.write("1");
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f15004e));
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f15006g));
                bufferedWriter2.write("\n");
                bufferedWriter2.write("\n");
                for (c cVar : this.f15009j.values()) {
                    if (cVar.f14999f != null) {
                        bufferedWriter2.write("DIRTY " + cVar.f14995a + '\n');
                    } else {
                        bufferedWriter2.write("CLEAN " + cVar.f14995a + cVar.a() + '\n');
                    }
                }
                d(bufferedWriter2);
                if (this.b.exists()) {
                    I(this.b, this.f15003d, true);
                }
                I(this.f15002c, this.b, false);
                this.f15003d.delete();
                this.f15008i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.b, true), f.f15017a));
            } catch (Throwable th) {
                d(bufferedWriter2);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void M() {
        while (this.f15007h > this.f15005f) {
            String str = (String) ((Map.Entry) this.f15009j.entrySet().iterator().next()).getKey();
            synchronized (this) {
                try {
                    if (this.f15008i == null) {
                        throw new IllegalStateException("cache is closed");
                    }
                    c cVar = (c) this.f15009j.get(str);
                    if (cVar != null && cVar.f14999f == null) {
                        for (int i2 = 0; i2 < this.f15006g; i2++) {
                            File file = cVar.f14996c[i2];
                            if (file.exists() && !file.delete()) {
                                throw new IOException("failed to delete " + file);
                            }
                            long j2 = this.f15007h;
                            long[] jArr = cVar.b;
                            this.f15007h = j2 - jArr[i2];
                            jArr[i2] = 0;
                        }
                        this.f15010k++;
                        this.f15008i.append((CharSequence) "REMOVE");
                        this.f15008i.append(SafeJsonPrimitive.NULL_CHAR);
                        this.f15008i.append((CharSequence) str);
                        this.f15008i.append('\n');
                        this.f15009j.remove(str);
                        if (s()) {
                            this.f15012m.submit(this.n);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f15008i == null) {
                return;
            }
            Iterator it = new ArrayList(this.f15009j.values()).iterator();
            while (it.hasNext()) {
                r1 r1Var = ((c) it.next()).f14999f;
                if (r1Var != null) {
                    r1Var.a();
                }
            }
            M();
            d(this.f15008i);
            this.f15008i = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final r1 k(String str) {
        synchronized (this) {
            try {
                if (this.f15008i == null) {
                    throw new IllegalStateException("cache is closed");
                }
                c cVar = (c) this.f15009j.get(str);
                if (cVar == null) {
                    cVar = new c(this, str);
                    this.f15009j.put(str, cVar);
                } else if (cVar.f14999f != null) {
                    return null;
                }
                r1 r1Var = new r1(this, cVar);
                cVar.f14999f = r1Var;
                this.f15008i.append((CharSequence) "DIRTY");
                this.f15008i.append(SafeJsonPrimitive.NULL_CHAR);
                this.f15008i.append((CharSequence) str);
                this.f15008i.append('\n');
                q(this.f15008i);
                return r1Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized h r(String str) {
        if (this.f15008i == null) {
            throw new IllegalStateException("cache is closed");
        }
        c cVar = (c) this.f15009j.get(str);
        if (cVar == null) {
            return null;
        }
        if (!cVar.f14998e) {
            return null;
        }
        for (File file : cVar.f14996c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f15010k++;
        this.f15008i.append((CharSequence) "READ");
        this.f15008i.append(SafeJsonPrimitive.NULL_CHAR);
        this.f15008i.append((CharSequence) str);
        this.f15008i.append('\n');
        if (s()) {
            this.f15012m.submit(this.n);
        }
        return new h(cVar.f14996c, 22);
    }

    public final boolean s() {
        int i2 = this.f15010k;
        return i2 >= 2000 && i2 >= this.f15009j.size();
    }

    public final void v() throws IOException {
        e(this.f15002c);
        Iterator it = this.f15009j.values().iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            r1 r1Var = cVar.f14999f;
            int i2 = this.f15006g;
            int i3 = 0;
            if (r1Var == null) {
                while (i3 < i2) {
                    this.f15007h += cVar.b[i3];
                    i3++;
                }
            } else {
                cVar.f14999f = null;
                while (i3 < i2) {
                    e(cVar.f14996c[i3]);
                    e(cVar.f14997d[i3]);
                    i3++;
                }
                it.remove();
            }
        }
    }
}
