package androidx.room;

import android.os.Looper;
import androidx.compose.foundation.text.selection.y0;
import androidx.compose.runtime.t0;
import androidx.recyclerview.widget.n0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.concurrent.futures.q f11857a;
    public CoroutineContext b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Executor f11858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b0 f11859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public s f11860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i f11861f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11863h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.facebook.applinks.c f11862g = new com.facebook.applinks.c(new RoomDatabase$closeBarrier$1(0, this, u.class, "onClosed", "onClosed()V", 0));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ThreadLocal f11864i = new ThreadLocal();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashMap f11865j = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f11866k = true;

    public final void a() {
        if (this.f11863h) {
            return;
        }
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            defpackage.e.f("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public final void b() {
        if (!p() || q() || this.f11864i.get() == null) {
            return;
        }
        defpackage.e.f("Cannot access database on a different coroutine context inherited from a suspending transaction.");
    }

    public final void c() {
        a();
        a();
        androidx.sqlite.db.framework.b bVarI0 = k().I0();
        if (!bVarI0.s()) {
            androidx.room.coroutines.o.a(new InvalidationTracker$syncBlocking$1(j(), null));
        }
        if (bVarI0.f12000a.isWriteAheadLoggingEnabled()) {
            bVarI0.d();
        } else {
            bVarI0.a();
        }
    }

    public List d(LinkedHashMap linkedHashMap) {
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(o0.a(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            linkedHashMap2.put(com.facebook.appevents.internal.e.u((kotlin.reflect.c) entry.getKey()), entry.getValue());
        }
        return h(linkedHashMap2);
    }

    public abstract i e();

    public n0 f() {
        throw new NotImplementedError(null, 1, null);
    }

    public androidx.sqlite.db.d g(c cVar) {
        cVar.getClass();
        throw new NotImplementedError(null, 1, null);
    }

    public List h(LinkedHashMap linkedHashMap) {
        return EmptyList.f87280a;
    }

    public final kotlinx.coroutines.d0 i() {
        androidx.concurrent.futures.q qVar = this.f11857a;
        if (qVar != null) {
            return qVar;
        }
        Intrinsics.l("coroutineScope");
        throw null;
    }

    public final i j() {
        i iVar = this.f11861f;
        if (iVar != null) {
            return iVar;
        }
        Intrinsics.l("internalTracker");
        throw null;
    }

    public final androidx.sqlite.db.d k() {
        s sVar = this.f11860e;
        if (sVar == null) {
            Intrinsics.l("connectionManager");
            throw null;
        }
        androidx.sqlite.db.d dVarC = sVar.c();
        if (dVarC != null) {
            return dVarC;
        }
        defpackage.e.f("Cannot return a SupportSQLiteOpenHelper since no SupportSQLiteOpenHelper.Factory was configured with Room.");
        return null;
    }

    public Set l() {
        Set setM = m();
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(setM, 10));
        Iterator it = setM.iterator();
        while (it.hasNext()) {
            arrayList.add(com.facebook.appevents.internal.e.w((Class) it.next()));
        }
        return CollectionsKt.I0(arrayList);
    }

    public Set m() {
        return EmptySet.f87282a;
    }

    public LinkedHashMap n() {
        Set<Map.Entry> setEntrySet = o().entrySet();
        int iA = o0.a(kotlin.collections.b0.q(setEntrySet, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Map.Entry entry : setEntrySet) {
            Class cls = (Class) entry.getKey();
            List list = (List) entry.getValue();
            kotlin.jvm.internal.f fVarW = com.facebook.appevents.internal.e.w(cls);
            List list2 = list;
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(com.facebook.appevents.internal.e.w((Class) it.next()));
            }
            linkedHashMap.put(fVarW, arrayList);
        }
        return linkedHashMap;
    }

    public Map o() {
        return p0.c();
    }

    public final boolean p() {
        s sVar = this.f11860e;
        if (sVar != null) {
            return sVar.c() != null;
        }
        Intrinsics.l("connectionManager");
        throw null;
    }

    public final boolean q() {
        return t() && k().I0().s();
    }

    public final void r() {
        k().I0().k();
        if (q()) {
            return;
        }
        i iVarJ = j();
        iVarJ.b.e(iVarJ.f11820e, iVarJ.f11821f);
    }

    public final void s(androidx.sqlite.a aVar) {
        aVar.getClass();
        i iVarJ = j();
        g0 g0Var = iVarJ.b;
        g0Var.getClass();
        androidx.sqlite.c cVarU1 = aVar.u1("PRAGMA query_only");
        try {
            cVarU1.s1();
            boolean z = cVarU1.getLong(0) != 0;
            com.google.android.gms.dynamite.f.S(cVarU1, null);
            if (!z) {
                in.swiggy.android.network.interceptors.v.k(aVar, "PRAGMA temp_store = MEMORY");
                in.swiggy.android.network.interceptors.v.k(aVar, "PRAGMA recursive_triggers = 1");
                in.swiggy.android.network.interceptors.v.k(aVar, "DROP TABLE IF EXISTS room_table_modification_log");
                if (g0Var.f11807d) {
                    in.swiggy.android.network.interceptors.v.k(aVar, "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                } else {
                    in.swiggy.android.network.interceptors.v.k(aVar, kotlin.text.x.t("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", "", false));
                }
                t0 t0Var = g0Var.f11811h;
                ReentrantLock reentrantLock = (ReentrantLock) t0Var.b;
                reentrantLock.lock();
                try {
                    t0Var.f6798a = true;
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            synchronized (iVarJ.f11823h) {
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                com.google.android.gms.dynamite.f.S(cVarU1, th2);
                throw th3;
            }
        }
    }

    public final boolean t() {
        s sVar = this.f11860e;
        if (sVar == null) {
            Intrinsics.l("connectionManager");
            throw null;
        }
        androidx.sqlite.db.framework.b bVar = sVar.f11844g;
        if (bVar != null) {
            return bVar.f12000a.isOpen();
        }
        return false;
    }

    public final Object u(Function0 function0) {
        if (!p()) {
            return androidx.room.util.a.e(this, false, true, new y0(1, function0));
        }
        c();
        try {
            Object objInvoke = function0.invoke();
            v();
            return objInvoke;
        } finally {
            r();
        }
    }

    public final void v() {
        k().I0().v();
    }

    public final Object w(boolean z, Function2 function2, ContinuationImpl continuationImpl) {
        s sVar = this.f11860e;
        if (sVar != null) {
            return sVar.f11843f.N0(z, function2, continuationImpl);
        }
        Intrinsics.l("connectionManager");
        throw null;
    }
}
