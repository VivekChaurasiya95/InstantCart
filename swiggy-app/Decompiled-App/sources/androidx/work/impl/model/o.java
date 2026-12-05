package androidx.work.impl.model;

import android.R;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Handler;
import androidx.compose.foundation.lazy.layout.r1;
import androidx.core.view.x0;
import androidx.viewpager2.widget.ViewPager2;
import androidx.work.impl.WorkDatabase_Impl;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.builders.ListBuilder;
import okio.n0;
import okio.o0;
import okio.p0;

/* JADX INFO: loaded from: classes.dex */
public final class o implements com.bumptech.glide.load.engine.cache.b, com.moengage.core.internal.repository.local.a, o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12636a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f12637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f12638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f12639e;

    public o(WorkDatabase_Impl workDatabase_Impl) {
        this.f12636a = 0;
        this.b = workDatabase_Impl;
        this.f12637c = new b(workDatabase_Impl, 4);
        this.f12638d = new i(workDatabase_Impl, 2);
        this.f12639e = new i(workDatabase_Impl, 3);
    }

    public void a(androidx.work.impl.k kVar) {
        Runnable runnable;
        kVar.getClass();
        synchronized (this.f12638d) {
            runnable = (Runnable) ((LinkedHashMap) this.f12639e).remove(kVar);
        }
        if (runnable != null) {
            ((Handler) ((androidx.appcompat.app.v) this.b).b).removeCallbacks(runnable);
        }
    }

    @Override // com.moengage.core.internal.repository.local.a
    public boolean b(String str) {
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.f12637c;
        str.getClass();
        boolean z = false;
        Cursor cursorB = null;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.b(this, 0), 7);
            cursorB = ((com.moengage.core.internal.storage.database.g) this.f12639e).b("SYNCED_CRASHES", new com.google.android.gms.cloudmessaging.l(com.moengage.core.internal.storage.database.contract.d.b, new e(12, "trace = ?", new String[]{str.toString()}), null, 0, 60));
            if (cursorB != null && cursorB.getCount() != 0) {
                z = true;
            }
            if (cursorB != null) {
                cursorB.close();
            }
            return z;
        } catch (Throwable th) {
            try {
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.repository.local.b(this, 3), 4);
                return false;
            } finally {
                if (cursorB != null) {
                    cursorB.close();
                }
            }
        }
    }

    @Override // com.moengage.core.internal.repository.local.a
    public boolean c(com.moengage.core.internal.model.database.entity.h hVar) {
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.f12637c;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.b(this, 10), 7);
            com.moengage.core.internal.storage.database.g gVar = (com.moengage.core.internal.storage.database.g) this.f12639e;
            ((com.moengage.core.internal.repository.local.j) this.f12638d).getClass();
            ContentValues contentValues = new ContentValues();
            if (hVar.b() != -1) {
                contentValues.put("_id", Integer.valueOf(hVar.b()));
            }
            contentValues.put("trace", hVar.a());
            contentValues.put("synced_time", Long.valueOf(hVar.c()));
            return gVar.a("SYNCED_CRASHES", contentValues) != -1;
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.repository.local.b(this, 10), 4);
            return false;
        }
    }

    @Override // okio.o0
    public void cancel() throws IOException {
        ((Socket) this.b).close();
    }

    @Override // com.moengage.core.internal.repository.local.a
    public boolean d() {
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.f12637c;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.b(this, 1), 7);
            com.moengage.core.internal.storage.database.g gVar = (com.moengage.core.internal.storage.database.g) this.f12639e;
            gVar.getClass();
            return gVar.f24592a.i("SYNCED_CRASHES") != -1;
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.repository.local.b(this, 1), 4);
            return false;
        }
    }

    @Override // com.moengage.core.internal.repository.local.a
    public boolean e(String str) {
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.f12637c;
        str.getClass();
        boolean z = false;
        Cursor cursorB = null;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.b(this, 4), 7);
            cursorB = ((com.moengage.core.internal.storage.database.g) this.f12639e).b("CRASH_DATA", new com.google.android.gms.cloudmessaging.l(com.moengage.core.internal.storage.database.contract.d.f24587a, new e(12, "trace = ?", new String[]{str}), null, 0, 60));
            if (cursorB != null && cursorB.getCount() != 0) {
                z = true;
            }
            if (cursorB != null) {
                cursorB.close();
            }
            return z;
        } catch (Throwable th) {
            try {
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.repository.local.b(this, 5), 4);
                return false;
            } finally {
                if (cursorB != null) {
                    cursorB.close();
                }
            }
        }
    }

    public void f(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.b;
        workDatabase_Impl.b();
        i iVar = (i) this.f12638d;
        androidx.sqlite.db.framework.h hVarG = iVar.g();
        hVarG.n0(1, str);
        try {
            workDatabase_Impl.c();
            try {
                hVarG.a();
                workDatabase_Impl.v();
                workDatabase_Impl.r();
                iVar.p(hVarG);
            } catch (Throwable th) {
                workDatabase_Impl.r();
                throw th;
            }
        } catch (Throwable th2) {
            iVar.p(hVarG);
            throw th2;
        }
    }

    public synchronized com.bumptech.glide.disklrucache.d g(com.bumptech.glide.load.engine.f fVar) {
        com.bumptech.glide.load.d dVar = fVar.f15232c;
        if (!(dVar instanceof com.bumptech.glide.load.engine.d)) {
            return (com.bumptech.glide.disklrucache.d) ((Map.Entry) h().entrySet().iterator().next()).getValue();
        }
        return (com.bumptech.glide.disklrucache.d) h().get(((com.bumptech.glide.load.engine.d) dVar).b);
    }

    @Override // okio.o0
    public n0 getSink() {
        return (okio.internal.d) this.f12639e;
    }

    @Override // okio.o0
    public p0 getSource() {
        return (okio.internal.e) this.f12638d;
    }

    public synchronized HashMap h() {
        try {
            if (((HashMap) this.f12637c).isEmpty()) {
                for (Map.Entry entry : ((Map) this.f12638d).entrySet()) {
                    BucketKey$BucketKeyValue bucketKey$BucketKeyValue = (BucketKey$BucketKeyValue) entry.getKey();
                    com.bumptech.glide.load.engine.n nVar = (com.bumptech.glide.load.engine.n) entry.getValue();
                    ((HashMap) this.f12637c).put(bucketKey$BucketKeyValue, com.bumptech.glide.disklrucache.d.u(nVar.b, nVar.f15273a));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return (HashMap) this.f12637c;
    }

    @Override // com.moengage.core.internal.repository.local.a
    public boolean i() {
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.f12637c;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.b(this, 2), 7);
            com.moengage.core.internal.storage.database.g gVar = (com.moengage.core.internal.storage.database.g) this.f12639e;
            gVar.getClass();
            return gVar.f24592a.i("CRASH_DATA") != -1;
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.repository.local.b(this, 2), 4);
            return false;
        }
    }

    @Override // com.moengage.core.internal.repository.local.a
    public int j(ArrayList arrayList) {
        int iDelete;
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.f12637c;
        int i2 = 0;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.b(this, 11), 7);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                com.moengage.core.internal.model.database.entity.c cVar = (com.moengage.core.internal.model.database.entity.c) it.next();
                com.moengage.core.internal.storage.database.g gVar = (com.moengage.core.internal.storage.database.g) this.f12639e;
                String[] strArr = {String.valueOf(cVar.b())};
                gVar.getClass();
                androidx.appcompat.app.v vVar = gVar.f24592a;
                vVar.getClass();
                try {
                    SQLiteDatabase writableDatabase = ((com.moengage.core.internal.storage.database.f) vVar.b).getWritableDatabase();
                    iDelete = writableDatabase == null ? writableDatabase.delete("CRASH_DATA", "_id = ?", strArr) : SQLiteInstrumentation.delete(writableDatabase, "CRASH_DATA", "_id = ?", strArr);
                } catch (Throwable th) {
                    Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                    com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.database.a(vVar, 2), 4);
                    iDelete = -1;
                }
                if (iDelete != -1) {
                    i2 += iDelete;
                }
            }
            return i2;
        } catch (Throwable th2) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th2, null, new com.moengage.core.internal.repository.local.b(this, 11), 4);
            return i2;
        }
    }

    public void k(androidx.work.impl.k kVar) {
        kVar.getClass();
        androidx.activity.d dVar = new androidx.activity.d(3, this, kVar);
        synchronized (this.f12638d) {
        }
        ((Handler) ((androidx.appcompat.app.v) this.b).b).postDelayed(dVar, 5400000L);
    }

    @Override // com.bumptech.glide.load.engine.cache.b
    public File l(com.bumptech.glide.load.d dVar) {
        com.google.android.gms.auth.api.signin.internal.h hVarR;
        String strJ = ((e) this.b).j(dVar);
        try {
            if (!(dVar instanceof com.bumptech.glide.load.engine.f) || (hVarR = g((com.bumptech.glide.load.engine.f) dVar).r(strJ)) == null) {
                return null;
            }
            return hVarR.M();
        } catch (IOException e2) {
            in.swiggy.android.commons.utils.w.p("DiskLruCacheWrapper", "Unable to get from disk cache", e2);
            return null;
        }
    }

    public void m() {
        int iE;
        androidx.appcompat.app.w wVar = (androidx.appcompat.app.w) this.f12637c;
        androidx.appcompat.app.v vVar = (androidx.appcompat.app.v) this.b;
        ViewPager2 viewPager2 = (ViewPager2) this.f12639e;
        int i2 = R.id.accessibilityActionPageLeft;
        x0.l(viewPager2, R.id.accessibilityActionPageLeft);
        x0.i(viewPager2, 0);
        x0.l(viewPager2, R.id.accessibilityActionPageRight);
        x0.i(viewPager2, 0);
        x0.l(viewPager2, R.id.accessibilityActionPageUp);
        x0.i(viewPager2, 0);
        x0.l(viewPager2, R.id.accessibilityActionPageDown);
        x0.i(viewPager2, 0);
        if (viewPager2.getAdapter() == null || (iE = viewPager2.getAdapter().e()) == 0 || !viewPager2.r) {
            return;
        }
        if (viewPager2.getOrientation() != 0) {
            if (viewPager2.f12278d < iE - 1) {
                x0.m(viewPager2, new androidx.core.view.accessibility.b(R.id.accessibilityActionPageDown, (CharSequence) null), null, vVar);
            }
            if (viewPager2.f12278d > 0) {
                x0.m(viewPager2, new androidx.core.view.accessibility.b(R.id.accessibilityActionPageUp, (CharSequence) null), null, wVar);
                return;
            }
            return;
        }
        boolean z = viewPager2.f12281g.R() == 1;
        int i3 = z ? 16908360 : 16908361;
        if (z) {
            i2 = 16908361;
        }
        if (viewPager2.f12278d < iE - 1) {
            x0.m(viewPager2, new androidx.core.view.accessibility.b(i3, (CharSequence) null), null, vVar);
        }
        if (viewPager2.f12278d > 0) {
            x0.m(viewPager2, new androidx.core.view.accessibility.b(i2, (CharSequence) null), null, wVar);
        }
    }

    @Override // com.moengage.core.internal.repository.local.a
    public boolean n(com.moengage.core.internal.model.database.entity.c cVar) {
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.f12637c;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.b(this, 6), 7);
            com.moengage.core.internal.storage.database.g gVar = (com.moengage.core.internal.storage.database.g) this.f12639e;
            ((com.moengage.core.internal.repository.local.j) this.f12638d).getClass();
            return gVar.a("CRASH_DATA", com.moengage.core.internal.repository.local.j.e(cVar)) != -1;
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.repository.local.b(this, 6), 4);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [androidx.work.impl.model.o, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    @Override // com.moengage.core.internal.repository.local.a
    public boolean o(long j2) {
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.f12637c;
        int i2 = 1;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.d(this, i2), 7);
            com.moengage.core.internal.storage.database.g gVar = ((com.moengage.core.internal.model.database.a) this.b).b;
            String[] strArr = {String.valueOf(j2 - tVar.b().f24503k.b)};
            androidx.appcompat.app.v vVar = gVar.f24592a;
            vVar.getClass();
            try {
                SQLiteDatabase writableDatabase = ((com.moengage.core.internal.storage.database.f) vVar.b).getWritableDatabase();
                this = writableDatabase == null ? writableDatabase.delete("SYNCED_CRASHES", "synced_time <= ? ", strArr) : SQLiteInstrumentation.delete(writableDatabase, "SYNCED_CRASHES", "synced_time <= ? ", strArr);
            } catch (Throwable th) {
                Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
                com.moengage.firebase.a.q(1, th, null, new com.moengage.core.internal.storage.database.a(vVar, 2), 4);
                this = -1;
            }
            return this != -1;
        } catch (Throwable th2) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th2, null, new com.moengage.core.internal.repository.d(this, i2), 4);
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v4, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.List] */
    @Override // com.moengage.core.internal.repository.local.a
    public List p() {
        ?? arrayList;
        com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) this.f12637c;
        Cursor cursor = null;
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.b(this, 7), 7);
            Cursor cursorB = ((com.moengage.core.internal.storage.database.g) this.f12639e).b("CRASH_DATA", new com.google.android.gms.cloudmessaging.l(com.moengage.core.internal.storage.database.contract.d.f24587a, null, "crash_time ASC", 30, 12));
            if (cursorB != null && cursorB.moveToFirst()) {
                ListBuilder listBuilderB = kotlin.collections.z.b();
                do {
                    ((com.moengage.core.internal.repository.local.j) this.f12638d).getClass();
                    listBuilderB.add(com.moengage.core.internal.repository.local.j.j(cursorB));
                } while (cursorB.moveToNext());
                ListBuilder listBuilderA = kotlin.collections.z.a(listBuilderB);
                arrayList = new ArrayList(b0.q(listBuilderA, 10));
                ListIterator listIterator = listBuilderA.listIterator(0);
                while (true) {
                    kotlin.collections.builders.d dVar = (kotlin.collections.builders.d) listIterator;
                    if (!dVar.hasNext()) {
                        break;
                    }
                    com.moengage.core.internal.model.database.entity.c cVar = (com.moengage.core.internal.model.database.entity.c) dVar.next();
                    int iB = cVar.b();
                    arrayList.add(new com.moengage.core.internal.model.crashtracker.a(cVar.d(), cVar.a(), iB, cVar.c()));
                }
            } else {
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.b(this, 8), 7);
                arrayList = EmptyList.f87280a;
            }
            if (cursorB != null) {
                cursorB.close();
            }
            return arrayList;
        } catch (Throwable th) {
            try {
                com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.repository.local.b(this, 9), 4);
                return EmptyList.f87280a;
            } finally {
                if (0 != 0) {
                    cursor.close();
                }
            }
        }
    }

    @Override // com.bumptech.glide.load.engine.cache.b
    public void q(com.bumptech.glide.load.d dVar, com.facebook.applinks.c cVar) {
        String strJ = ((e) this.b).j(dVar);
        c cVar2 = (c) this.f12639e;
        cVar2.b(strJ);
        try {
            try {
                if (dVar instanceof com.bumptech.glide.load.engine.f) {
                    com.bumptech.glide.disklrucache.d dVarG = g((com.bumptech.glide.load.engine.f) dVar);
                    if (dVarG.r(strJ) != null) {
                        cVar2.k(strJ);
                        return;
                    }
                    r1 r1VarK = dVarG.k(strJ);
                    if (r1VarK == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: ".concat(strJ));
                    }
                    try {
                        if (((com.bumptech.glide.load.a) cVar.b).n(cVar.f16241c, r1VarK.n(), (com.bumptech.glide.load.g) cVar.f16242d)) {
                            r1VarK.h();
                        }
                        r1VarK.b();
                    } catch (Throwable th) {
                        r1VarK.b();
                        throw th;
                    }
                }
            } catch (IOException e2) {
                in.swiggy.android.commons.utils.w.p("DiskLruCacheWrapper", "Unable to put to disk cache", e2);
            }
            cVar2.k(strJ);
        } catch (Throwable th2) {
            cVar2.k(strJ);
            throw th2;
        }
    }

    public String toString() {
        switch (this.f12636a) {
            case 7:
                String string = ((Socket) this.b).toString();
                string.getClass();
                return string;
            default:
                return super.toString();
        }
    }

    public o(com.moengage.core.internal.model.t tVar, e eVar) {
        this.f12636a = 6;
        tVar.getClass();
        this.b = tVar;
        this.f12637c = eVar;
        this.f12638d = new com.moengage.core.internal.b(tVar, 4);
        this.f12639e = "PushAmp_6.3.0_RemoteRepository";
    }

    public o(androidx.appcompat.app.v vVar, m mVar) {
        this.f12636a = 2;
        vVar.getClass();
        this.b = vVar;
        this.f12637c = mVar;
        this.f12638d = new Object();
        this.f12639e = new LinkedHashMap();
    }

    public o(Socket socket) {
        this.f12636a = 7;
        this.b = socket;
        this.f12637c = new AtomicInteger();
        this.f12638d = new okio.internal.e(this);
        this.f12639e = new okio.internal.d(this);
    }

    public o(Context context, com.moengage.core.internal.model.database.a aVar, com.moengage.core.internal.model.t tVar) {
        this.f12636a = 5;
        tVar.getClass();
        this.b = aVar;
        this.f12637c = tVar;
        this.f12638d = new com.moengage.core.internal.repository.local.j(context, tVar, 0);
        this.f12639e = aVar.b;
    }

    public o(Executor executor, com.google.android.datatransport.runtime.scheduling.persistence.j jVar, z zVar, com.google.android.datatransport.runtime.scheduling.persistence.j jVar2) {
        this.f12636a = 4;
        this.b = executor;
        this.f12637c = jVar;
        this.f12638d = zVar;
        this.f12639e = jVar2;
    }

    public o(Map map) {
        this.f12636a = 3;
        this.f12637c = new HashMap();
        this.f12639e = new c(6);
        this.f12638d = map;
        this.b = new e(6);
    }

    public o(ViewPager2 viewPager2) {
        this.f12636a = 1;
        this.f12639e = viewPager2;
        this.b = new androidx.appcompat.app.v(this, 12);
        this.f12637c = new androidx.appcompat.app.w(this);
    }
}
