package com.google.android.exoplayer2.upstream.cache;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.os.ConditionVariable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.camera.camera2.internal.f2;
import com.google.android.exoplayer2.audio.w;
import com.google.android.exoplayer2.database.DatabaseIOException;
import com.google.android.exoplayer2.util.x;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.t1;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes3.dex */
public final class p {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final HashSet f19543k = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f19544a;
    public final n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f2 f19545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f19546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f19547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Random f19548f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f19549g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f19550h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f19551i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Cache$CacheException f19552j;

    public p(File file, n nVar, com.google.android.exoplayer2.database.b bVar, boolean z) {
        boolean zAdd;
        f2 f2Var = new f2();
        f2Var.f1067a = new HashMap();
        f2Var.b = new SparseArray();
        f2Var.f1068c = new SparseBooleanArray();
        f2Var.f1069d = new SparseBooleanArray();
        d dVar = null;
        i iVar = bVar != null ? new i(bVar) : null;
        androidx.browser.customtabs.d dVar2 = new androidx.browser.customtabs.d(new File(file, "cached_content_index.exi"));
        if (iVar == null || z) {
            int i2 = x.f19759a;
            f2Var.f1070e = dVar2;
            f2Var.f1071f = iVar;
        } else {
            f2Var.f1070e = iVar;
            f2Var.f1071f = dVar2;
        }
        if (bVar != null && !z) {
            dVar = new d(bVar);
        }
        synchronized (p.class) {
            zAdd = f19543k.add(file.getAbsoluteFile());
        }
        if (!zAdd) {
            String strValueOf = String.valueOf(file);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 46);
            sb.append("Another SimpleCache instance uses the folder: ");
            sb.append(strValueOf);
            throw new IllegalStateException(sb.toString());
        }
        this.f19544a = file;
        this.b = nVar;
        this.f19545c = f2Var;
        this.f19546d = dVar;
        this.f19547e = new HashMap();
        this.f19548f = new Random();
        this.f19549g = true;
        this.f19550h = -1L;
        ConditionVariable conditionVariable = new ConditionVariable();
        new w(this, conditionVariable).start();
        conditionVariable.block();
    }

    public static void a(p pVar) {
        long j2;
        d dVar = pVar.f19546d;
        f2 f2Var = pVar.f19545c;
        File file = pVar.f19544a;
        if (!file.exists()) {
            try {
                e(file);
            } catch (Cache$CacheException e2) {
                pVar.f19552j = e2;
                return;
            }
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            String strValueOf = String.valueOf(file);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 38);
            sb.append("Failed to list cache directory files: ");
            sb.append(strValueOf);
            String string = sb.toString();
            LogInstrumentation.e("SimpleCache", string);
            pVar.f19552j = new Cache$CacheException(string);
            return;
        }
        int length = fileArrListFiles.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                j2 = -1;
                break;
            }
            File file2 = fileArrListFiles[i2];
            String name = file2.getName();
            if (name.endsWith(".uid")) {
                try {
                    j2 = Long.parseLong(name.substring(0, name.indexOf(46)), 16);
                    break;
                } catch (NumberFormatException unused) {
                    String strValueOf2 = String.valueOf(file2);
                    StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 20);
                    sb2.append("Malformed UID file: ");
                    sb2.append(strValueOf2);
                    LogInstrumentation.e("SimpleCache", sb2.toString());
                    file2.delete();
                }
            }
            i2++;
        }
        pVar.f19550h = j2;
        if (j2 == -1) {
            try {
                pVar.f19550h = f(file);
            } catch (IOException e3) {
                String strValueOf3 = String.valueOf(file);
                StringBuilder sb3 = new StringBuilder(strValueOf3.length() + 28);
                sb3.append("Failed to create cache UID: ");
                sb3.append(strValueOf3);
                String string2 = sb3.toString();
                com.google.android.exoplayer2.util.b.d("SimpleCache", string2, e3);
                pVar.f19552j = new Cache$CacheException(string2, e3);
                return;
            }
        }
        try {
            f2Var.U(pVar.f19550h);
            if (dVar != null) {
                dVar.c(pVar.f19550h);
                HashMap mapB = dVar.b();
                pVar.j(file, true, fileArrListFiles, mapB);
                dVar.d(mapB.keySet());
            } else {
                pVar.j(file, true, fileArrListFiles, null);
            }
            t1 it = ImmutableSet.l(((HashMap) f2Var.f1067a).keySet()).iterator();
            while (it.hasNext()) {
                f2Var.b0((String) it.next());
            }
            try {
                f2Var.k0();
            } catch (IOException e4) {
                com.google.android.exoplayer2.util.b.d("SimpleCache", "Storing index file failed", e4);
            }
        } catch (IOException e5) {
            String strValueOf4 = String.valueOf(file);
            StringBuilder sb4 = new StringBuilder(strValueOf4.length() + 36);
            sb4.append("Failed to initialize cache indices: ");
            sb4.append(strValueOf4);
            String string3 = sb4.toString();
            com.google.android.exoplayer2.util.b.d("SimpleCache", string3, e5);
            pVar.f19552j = new Cache$CacheException(string3, e5);
        }
    }

    public static void e(File file) throws Cache$CacheException {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String strValueOf = String.valueOf(file);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 34);
        sb.append("Failed to create cache directory: ");
        sb.append(strValueOf);
        String string = sb.toString();
        LogInstrumentation.e("SimpleCache", string);
        throw new Cache$CacheException(string);
    }

    public static long f(File file) throws IOException {
        long jNextLong = new SecureRandom().nextLong();
        long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
        String strValueOf = String.valueOf(Long.toString(jAbs, 16));
        File file2 = new File(file, ".uid".length() != 0 ? strValueOf.concat(".uid") : new String(strValueOf));
        if (file2.createNewFile()) {
            return jAbs;
        }
        String strValueOf2 = String.valueOf(file2);
        StringBuilder sb = new StringBuilder(strValueOf2.length() + 27);
        sb.append("Failed to create UID file: ");
        sb.append(strValueOf2);
        throw new IOException(sb.toString());
    }

    public static synchronized void s(File file) {
        f19543k.remove(file.getAbsoluteFile());
    }

    public final void b(q qVar) {
        String str = qVar.f19556a;
        this.f19545c.R(str).f19531c.add(qVar);
        ArrayList arrayList = (ArrayList) this.f19547e.get(str);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((n) arrayList.get(size)).b(this, qVar);
            }
        }
        this.b.b(this, qVar);
    }

    public final synchronized void c(String str, d dVar) {
        com.google.android.exoplayer2.util.c.i(!this.f19551i);
        d();
        f2 f2Var = this.f19545c;
        h hVarR = f2Var.R(str);
        l lVar = hVarR.f19533e;
        l lVarB = lVar.b(dVar);
        hVarR.f19533e = lVarB;
        if (!lVarB.equals(lVar)) {
            ((j) f2Var.f1070e).f(hVarR);
        }
        try {
            this.f19545c.k0();
        } catch (IOException e2) {
            throw new Cache$CacheException(e2);
        }
    }

    public final synchronized void d() {
        Cache$CacheException cache$CacheException = this.f19552j;
        if (cache$CacheException != null) {
            throw cache$CacheException;
        }
    }

    public final synchronized long g(long j2, long j3, String str) {
        h hVarK;
        com.google.android.exoplayer2.util.c.i(!this.f19551i);
        if (j3 == -1) {
            j3 = Long.MAX_VALUE;
        }
        hVarK = this.f19545c.K(str);
        return hVarK != null ? hVarK.a(j2, j3) : -j3;
    }

    public final synchronized TreeSet h(String str) {
        h hVarK;
        try {
            com.google.android.exoplayer2.util.c.i(!this.f19551i);
            hVarK = this.f19545c.K(str);
        } catch (Throwable th) {
            throw th;
        }
        return (hVarK == null || hVarK.f19531c.isEmpty()) ? new TreeSet() : new TreeSet((Collection) hVarK.f19531c);
    }

    public final synchronized l i(String str) {
        h hVarK;
        com.google.android.exoplayer2.util.c.i(!this.f19551i);
        hVarK = this.f19545c.K(str);
        return hVarK != null ? hVarK.f19533e : l.f19538c;
    }

    public final void j(File file, boolean z, File[] fileArr, Map map) {
        long j2;
        long j3;
        if (fileArr == null || fileArr.length == 0) {
            if (z) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            String name = file2.getName();
            if (z && name.indexOf(46) == -1) {
                j(file2, false, file2.listFiles(), map);
            } else if (!z || (!name.startsWith("cached_content_index.exi") && !name.endsWith(".uid"))) {
                c cVar = map != null ? (c) map.remove(name) : null;
                if (cVar != null) {
                    j2 = cVar.f19519a;
                    j3 = cVar.b;
                } else {
                    j2 = -1;
                    j3 = -9223372036854775807L;
                }
                q qVarB = q.b(file2, j2, j3, this.f19545c);
                if (qVarB != null) {
                    b(qVarB);
                } else {
                    file2.delete();
                }
            }
        }
    }

    public final synchronized void k() {
        File file;
        if (this.f19551i) {
            return;
        }
        this.f19547e.clear();
        o();
        try {
            try {
                this.f19545c.k0();
                file = this.f19544a;
            } catch (IOException e2) {
                com.google.android.exoplayer2.util.b.d("SimpleCache", "Storing index file failed", e2);
                file = this.f19544a;
            }
            s(file);
            this.f19551i = true;
        } catch (Throwable th) {
            s(this.f19544a);
            this.f19551i = true;
            throw th;
        }
    }

    public final synchronized void l(q qVar) {
        com.google.android.exoplayer2.util.c.i(!this.f19551i);
        h hVarK = this.f19545c.K(qVar.f19556a);
        hVarK.getClass();
        long j2 = qVar.b;
        ArrayList arrayList = hVarK.f19532d;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (((g) arrayList.get(i2)).f19529a == j2) {
                arrayList.remove(i2);
                this.f19545c.b0(hVarK.b);
                notifyAll();
            }
        }
        throw new IllegalStateException();
    }

    public final synchronized void m(String str) {
        com.google.android.exoplayer2.util.c.i(!this.f19551i);
        Iterator it = h(str).iterator();
        while (it.hasNext()) {
            n((q) it.next());
        }
    }

    public final void n(q qVar) {
        String str = qVar.f19556a;
        long j2 = qVar.f19557c;
        File file = qVar.f19559e;
        f2 f2Var = this.f19545c;
        h hVarK = f2Var.K(str);
        if (hVarK == null || !hVarK.f19531c.remove(qVar)) {
            return;
        }
        if (file != null) {
            file.delete();
        }
        d dVar = this.f19546d;
        if (dVar != null) {
            String name = file.getName();
            try {
                ((String) dVar.b).getClass();
                try {
                    SQLiteDatabase writableDatabase = ((com.google.android.exoplayer2.database.b) dVar.f19521a).getWritableDatabase();
                    String str2 = (String) dVar.b;
                    String[] strArr = {name};
                    if (writableDatabase == null) {
                        writableDatabase.delete(str2, "name = ?", strArr);
                    } else {
                        SQLiteInstrumentation.delete(writableDatabase, str2, "name = ?", strArr);
                    }
                } catch (SQLException e2) {
                    throw new DatabaseIOException(e2);
                }
            } catch (IOException unused) {
                String strValueOf = String.valueOf(name);
                LogInstrumentation.w("SimpleCache", strValueOf.length() != 0 ? "Failed to remove file index entry for: ".concat(strValueOf) : new String("Failed to remove file index entry for: "));
            }
        }
        f2Var.b0(hVarK.b);
        ArrayList arrayList = (ArrayList) this.f19547e.get(qVar.f19556a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                n nVar = (n) arrayList.get(size);
                nVar.b.remove(qVar);
                nVar.f19541c -= j2;
            }
        }
        n nVar2 = this.b;
        nVar2.b.remove(qVar);
        nVar2.f19541c -= j2;
    }

    public final void o() {
        ArrayList arrayList = new ArrayList();
        Iterator it = Collections.unmodifiableCollection(((HashMap) this.f19545c.f1067a).values()).iterator();
        while (it.hasNext()) {
            for (q qVar : ((h) it.next()).f19531c) {
                if (qVar.f19559e.length() != qVar.f19557c) {
                    arrayList.add(qVar);
                }
            }
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            n((q) arrayList.get(i2));
        }
    }

    public final synchronized q p(long j2, long j3, String str) {
        q qVarQ;
        com.google.android.exoplayer2.util.c.i(!this.f19551i);
        d();
        while (true) {
            qVarQ = q(j2, j3, str);
            if (qVarQ == null) {
                wait();
            }
        }
        return qVarQ;
    }

    public final synchronized q q(long j2, long j3, String str) {
        long j4;
        q qVarB;
        com.google.android.exoplayer2.util.c.i(!this.f19551i);
        d();
        h hVarK = this.f19545c.K(str);
        if (hVarK == null) {
            j4 = j2;
            qVarB = new q(str, j4, j3, -9223372036854775807L, null);
        } else {
            j4 = j2;
            while (true) {
                qVarB = hVarK.b(j4, j3);
                if (!qVarB.f19558d || qVarB.f19559e.length() == qVarB.f19557c) {
                    break;
                }
                o();
            }
        }
        if (qVarB.f19558d) {
            return r(str, qVarB);
        }
        h hVarR = this.f19545c.R(str);
        long j5 = qVarB.f19557c;
        ArrayList arrayList = hVarR.f19532d;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            g gVar = (g) arrayList.get(i2);
            long j6 = gVar.f19529a;
            if (j6 <= j4) {
                long j7 = gVar.b;
                if (j7 == -1 || j6 + j7 > j4) {
                    return null;
                }
            } else {
                if (j5 == -1 || j4 + j5 > j6) {
                    return null;
                }
            }
        }
        arrayList.add(new g(j4, j5));
        return qVarB;
    }

    public final q r(String str, q qVar) {
        boolean z;
        File file;
        long j2 = qVar.f19557c;
        File file2 = qVar.f19559e;
        if (!this.f19549g) {
            return qVar;
        }
        file2.getClass();
        String name = file2.getName();
        long j3 = qVar.f19557c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        d dVar = this.f19546d;
        if (dVar != null) {
            try {
                dVar.e(j3, jCurrentTimeMillis, name);
            } catch (IOException unused) {
                jCurrentTimeMillis = jCurrentTimeMillis;
                LogInstrumentation.w("SimpleCache", "Failed to update index with new touch timestamp.");
            }
            z = false;
        } else {
            z = true;
        }
        h hVarK = this.f19545c.K(str);
        TreeSet treeSet = hVarK.f19531c;
        com.google.android.exoplayer2.util.c.i(treeSet.remove(qVar));
        file2.getClass();
        if (z) {
            File parentFile = file2.getParentFile();
            parentFile.getClass();
            File fileC = q.c(parentFile, hVarK.f19530a, qVar.b, jCurrentTimeMillis);
            if (file2.renameTo(fileC)) {
                file = fileC;
            } else {
                String strValueOf = String.valueOf(file2);
                String strValueOf2 = String.valueOf(fileC);
                StringBuilder sb = new StringBuilder(strValueOf2.length() + strValueOf.length() + 21);
                sb.append("Failed to rename ");
                sb.append(strValueOf);
                sb.append(" to ");
                sb.append(strValueOf2);
                LogInstrumentation.w("CachedContent", sb.toString());
                file = file2;
            }
        } else {
            file = file2;
        }
        com.google.android.exoplayer2.util.c.i(qVar.f19558d);
        q qVar2 = new q(qVar.f19556a, qVar.b, qVar.f19557c, jCurrentTimeMillis, file);
        treeSet.add(qVar2);
        ArrayList arrayList = (ArrayList) this.f19547e.get(qVar.f19556a);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                n nVar = (n) arrayList.get(size);
                nVar.b.remove(qVar);
                nVar.f19541c -= j2;
                nVar.b(this, qVar2);
            }
        }
        n nVar2 = this.b;
        nVar2.b.remove(qVar);
        nVar2.f19541c -= j2;
        nVar2.b(this, qVar2);
        return qVar2;
    }
}
