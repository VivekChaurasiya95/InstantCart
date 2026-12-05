package androidx.room;

import android.content.Context;
import android.content.Intent;
import androidx.core.view.d2;
import androidx.recyclerview.widget.n0;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.NotImplementedError;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11839a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f11840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n0 f11841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f11842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.room.coroutines.b f11843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.sqlite.db.framework.b f11844g;

    public s(c cVar, n0 n0Var) {
        int i2;
        androidx.room.coroutines.d dVarH;
        this.f11840c = cVar;
        this.f11841d = n0Var;
        List list = cVar.f11683e;
        RoomDatabase$JournalMode roomDatabase$JournalMode = cVar.f11685g;
        androidx.sqlite.db.c cVar2 = cVar.f11681c;
        String str = cVar.b;
        this.f11842e = list == null ? EmptyList.f87280a : list;
        androidx.sqlite.b bVar = cVar.t;
        if (bVar != null) {
            if (str == null) {
                dVarH = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.I(new in.swiggy.android.web.intentChooser.a(this, bVar));
            } else {
                in.swiggy.android.web.intentChooser.a aVar = new in.swiggy.android.web.intentChooser.a(this, bVar);
                roomDatabase$JournalMode.getClass();
                int[] iArr = a.f11675a;
                int i3 = iArr[roomDatabase$JournalMode.ordinal()];
                if (i3 == 1) {
                    i2 = 1;
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException(("Can't get max number of reader for journal mode '" + roomDatabase$JournalMode + '\'').toString());
                    }
                    i2 = 4;
                }
                int i4 = iArr[roomDatabase$JournalMode.ordinal()];
                if (i4 != 1 && i4 != 2) {
                    throw new IllegalStateException(("Can't get max number of writers for journal mode '" + roomDatabase$JournalMode + '\'').toString());
                }
                dVarH = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.H(aVar, str, i2);
            }
            this.f11843f = dVarH;
        } else {
            if (cVar2 == null) {
                com.google.gson.internal.c.t("SQLiteManager was constructed with both null driver and open helper factory!");
                throw null;
            }
            Context context = cVar.f11680a;
            context.getClass();
            this.f11843f = new androidx.room.driver.b(new androidx.room.driver.c(cVar2.j(new androidx.sqlite.db.b(context, str, new q(this, n0Var.f11519a), false, false))));
        }
        boolean z = roomDatabase$JournalMode == RoomDatabase$JournalMode.WRITE_AHEAD_LOGGING;
        androidx.sqlite.db.d dVarC = c();
        if (dVarC != null) {
            dVarC.setWriteAheadLoggingEnabled(z);
        }
    }

    public static final void a(s sVar, androidx.sqlite.a aVar) throws Throwable {
        Object failure;
        n0 n0Var = sVar.f11841d;
        c cVar = sVar.f11840c;
        RoomDatabase$JournalMode roomDatabase$JournalMode = cVar.f11685g;
        RoomDatabase$JournalMode roomDatabase$JournalMode2 = RoomDatabase$JournalMode.WRITE_AHEAD_LOGGING;
        if (roomDatabase$JournalMode == roomDatabase$JournalMode2) {
            in.swiggy.android.network.interceptors.v.k(aVar, "PRAGMA journal_mode = WAL");
        } else {
            in.swiggy.android.network.interceptors.v.k(aVar, "PRAGMA journal_mode = TRUNCATE");
        }
        if (cVar.f11685g == roomDatabase$JournalMode2) {
            in.swiggy.android.network.interceptors.v.k(aVar, "PRAGMA synchronous = NORMAL");
        } else {
            in.swiggy.android.network.interceptors.v.k(aVar, "PRAGMA synchronous = FULL");
        }
        b(aVar);
        androidx.sqlite.c cVarU1 = aVar.u1("PRAGMA user_version");
        try {
            cVarU1.s1();
            int i2 = (int) cVarU1.getLong(0);
            com.google.android.gms.dynamite.f.S(cVarU1, null);
            int i3 = n0Var.f11519a;
            if (i2 != i3) {
                in.swiggy.android.network.interceptors.v.k(aVar, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    kotlin.k kVar = Result.b;
                    if (i2 == 0) {
                        sVar.d(aVar);
                    } else {
                        sVar.e(aVar, i2, i3);
                    }
                    in.swiggy.android.network.interceptors.v.k(aVar, "PRAGMA user_version = " + i3);
                    failure = Unit.f87273a;
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                if (!(failure instanceof Result.Failure)) {
                    in.swiggy.android.network.interceptors.v.k(aVar, "END TRANSACTION");
                }
                Throwable thA = Result.a(failure);
                if (thA != null) {
                    in.swiggy.android.network.interceptors.v.k(aVar, "ROLLBACK TRANSACTION");
                    throw thA;
                }
            }
            sVar.f(aVar);
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                com.google.android.gms.dynamite.f.S(cVarU1, th2);
                throw th3;
            }
        }
    }

    public static void b(androidx.sqlite.a aVar) {
        androidx.sqlite.c cVarU1 = aVar.u1("PRAGMA busy_timeout");
        try {
            cVarU1.s1();
            long j2 = cVarU1.getLong(0);
            com.google.android.gms.dynamite.f.S(cVarU1, null);
            if (j2 < 3000) {
                in.swiggy.android.network.interceptors.v.k(aVar, "PRAGMA busy_timeout = 3000");
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                com.google.android.gms.dynamite.f.S(cVarU1, th);
                throw th2;
            }
        }
    }

    public final androidx.sqlite.db.d c() {
        androidx.room.coroutines.b bVar = this.f11843f;
        androidx.room.driver.b bVar2 = bVar instanceof androidx.room.driver.b ? (androidx.room.driver.b) bVar : null;
        if (bVar2 != null) {
            return (androidx.sqlite.db.d) bVar2.f11785a.f11786a;
        }
        return null;
    }

    public final void d(androidx.sqlite.a aVar) {
        aVar.getClass();
        androidx.sqlite.c cVarU1 = aVar.u1("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (cVarU1.s1() && cVarU1.getLong(0) == 0) {
                z = true;
            }
            com.google.android.gms.dynamite.f.S(cVarU1, null);
            n0 n0Var = this.f11841d;
            n0Var.a(aVar);
            if (!z) {
                v vVarW = n0Var.w(aVar);
                if (!vVarW.b) {
                    d2.g(vVarW.f11914c, "Pre-packaged database has an invalid schema: ");
                    return;
                }
            }
            in.swiggy.android.network.interceptors.v.k(aVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            in.swiggy.android.network.interceptors.v.k(aVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + ((String) n0Var.b) + "')");
            n0Var.s(aVar);
            Iterator it = this.f11842e.iterator();
            while (it.hasNext()) {
                ((r) it.next()).getClass();
                if (aVar instanceof androidx.room.driver.a) {
                    ((androidx.room.driver.a) aVar).f11784a.getClass();
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                com.google.android.gms.dynamite.f.S(cVarU1, th);
                throw th2;
            }
        }
    }

    public final void e(androidx.sqlite.a aVar, int i2, int i3) {
        aVar.getClass();
        c cVar = this.f11840c;
        List<androidx.room.migration.a> listA = androidx.room.util.a.a(cVar.f11682d, i2, i3);
        n0 n0Var = this.f11841d;
        if (listA != null) {
            n0Var.v(aVar);
            for (androidx.room.migration.a aVar2 : listA) {
                aVar2.getClass();
                if (!(aVar instanceof androidx.room.driver.a)) {
                    throw new NotImplementedError("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
                }
                aVar2.a(((androidx.room.driver.a) aVar).f11784a);
            }
            v vVarW = n0Var.w(aVar);
            if (!vVarW.b) {
                d2.g(vVarW.f11914c, "Migration didn't properly handle: ");
                return;
            }
            n0Var.u(aVar);
            in.swiggy.android.network.interceptors.v.k(aVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            in.swiggy.android.network.interceptors.v.k(aVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + ((String) n0Var.b) + "')");
            return;
        }
        if (androidx.room.util.a.d(cVar, i2, i3)) {
            throw new IllegalStateException(("A migration from " + i2 + " to " + i3 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
        }
        if (cVar.s) {
            androidx.sqlite.c cVarU1 = aVar.u1("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
            try {
                ListBuilder listBuilderB = kotlin.collections.z.b();
                while (cVarU1.s1()) {
                    String strR0 = cVarU1.R0(0);
                    if (!kotlin.text.x.x(strR0, "sqlite_", false) && !strR0.equals("android_metadata")) {
                        listBuilderB.add(new Pair(strR0, Boolean.valueOf(Intrinsics.e(cVarU1.R0(1), "view"))));
                    }
                }
                ListBuilder listBuilderA = kotlin.collections.z.a(listBuilderB);
                com.google.android.gms.dynamite.f.S(cVarU1, null);
                ListIterator listIterator = listBuilderA.listIterator(0);
                while (true) {
                    kotlin.collections.builders.d dVar = (kotlin.collections.builders.d) listIterator;
                    if (!dVar.hasNext()) {
                        break;
                    }
                    Pair pair = (Pair) dVar.next();
                    String str = (String) pair.f87263a;
                    if (((Boolean) pair.b).booleanValue()) {
                        in.swiggy.android.network.interceptors.v.k(aVar, "DROP VIEW IF EXISTS " + str);
                    } else {
                        in.swiggy.android.network.interceptors.v.k(aVar, "DROP TABLE IF EXISTS " + str);
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    com.google.android.gms.dynamite.f.S(cVarU1, th);
                    throw th2;
                }
            }
        } else {
            n0Var.c(aVar);
        }
        Iterator it = this.f11842e.iterator();
        while (it.hasNext()) {
            ((r) it.next()).getClass();
            if (aVar instanceof androidx.room.driver.a) {
                ((androidx.room.driver.a) aVar).f11784a.getClass();
            }
        }
        n0Var.a(aVar);
    }

    public final void f(androidx.sqlite.a aVar) throws Throwable {
        Object failure;
        aVar.getClass();
        androidx.sqlite.c cVarU1 = aVar.u1("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            boolean z = cVarU1.s1() && cVarU1.getLong(0) != 0;
            com.google.android.gms.dynamite.f.S(cVarU1, null);
            n0 n0Var = this.f11841d;
            if (z) {
                androidx.sqlite.c cVarU2 = aVar.u1("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
                try {
                    String strR0 = cVarU2.s1() ? cVarU2.R0(0) : null;
                    com.google.android.gms.dynamite.f.S(cVarU2, null);
                    if (!((String) n0Var.b).equals(strR0) && !((String) n0Var.f11520c).equals(strR0)) {
                        throw new IllegalStateException(("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + ((String) n0Var.b) + ", found: " + strR0).toString());
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        com.google.android.gms.dynamite.f.S(cVarU2, th);
                        throw th2;
                    }
                }
            } else {
                in.swiggy.android.network.interceptors.v.k(aVar, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    kotlin.k kVar = Result.b;
                    v vVarW = n0Var.w(aVar);
                    if (!vVarW.b) {
                        throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + vVarW.f11914c).toString());
                    }
                    n0Var.u(aVar);
                    in.swiggy.android.network.interceptors.v.k(aVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                    in.swiggy.android.network.interceptors.v.k(aVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + ((String) n0Var.b) + "')");
                    failure = Unit.f87273a;
                    if (!(failure instanceof Result.Failure)) {
                        in.swiggy.android.network.interceptors.v.k(aVar, "END TRANSACTION");
                    }
                    Throwable thA = Result.a(failure);
                    if (thA != null) {
                        in.swiggy.android.network.interceptors.v.k(aVar, "ROLLBACK TRANSACTION");
                        throw thA;
                    }
                } catch (Throwable th3) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th3);
                }
            }
            n0Var.t(aVar);
            for (r rVar : this.f11842e) {
                rVar.getClass();
                if (aVar instanceof androidx.room.driver.a) {
                    rVar.a(((androidx.room.driver.a) aVar).f11784a);
                }
            }
            this.f11839a = true;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                com.google.android.gms.dynamite.f.S(cVarU1, th4);
                throw th5;
            }
        }
    }

    public s(c cVar, androidx.compose.foundation.w wVar) {
        RoomDatabase$JournalMode roomDatabase$JournalMode = cVar.f11685g;
        this.f11840c = cVar;
        this.f11841d = new p(-1, "", "");
        List list = cVar.f11683e;
        this.f11842e = list == null ? EmptyList.f87280a : list;
        ArrayList arrayListK0 = CollectionsKt.k0(new r(new androidx.compose.foundation.w(this, 14)), list == null ? EmptyList.f87280a : list);
        Context context = cVar.f11680a;
        String str = cVar.b;
        androidx.sqlite.db.c cVar2 = cVar.f11681c;
        l lVar = cVar.f11682d;
        boolean z = cVar.f11684f;
        Executor executor = cVar.f11686h;
        Executor executor2 = cVar.f11687i;
        Intent intent = cVar.f11688j;
        boolean z2 = cVar.f11689k;
        boolean z3 = cVar.f11690l;
        Set set = cVar.f11691m;
        String str2 = cVar.n;
        File file = cVar.o;
        Callable callable = cVar.p;
        List list2 = cVar.q;
        List list3 = cVar.r;
        boolean z4 = cVar.s;
        androidx.sqlite.b bVar = cVar.t;
        CoroutineContext coroutineContext = cVar.u;
        context.getClass();
        lVar.getClass();
        roomDatabase$JournalMode.getClass();
        executor.getClass();
        executor2.getClass();
        list2.getClass();
        list3.getClass();
        this.f11843f = new androidx.room.driver.b(new androidx.room.driver.c((androidx.sqlite.db.d) wVar.invoke(new c(context, str, cVar2, lVar, arrayListK0, z, roomDatabase$JournalMode, executor, executor2, intent, z2, z3, set, str2, file, callable, list2, list3, z4, bVar, coroutineContext))));
        boolean z5 = roomDatabase$JournalMode == RoomDatabase$JournalMode.WRITE_AHEAD_LOGGING;
        androidx.sqlite.db.d dVarC = c();
        if (dVarC != null) {
            dVarC.setWriteAheadLoggingEnabled(z5);
        }
    }
}
