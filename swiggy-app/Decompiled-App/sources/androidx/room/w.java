package androidx.room;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import androidx.core.view.d2;
import androidx.work.impl.WorkDatabase_Impl;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class w extends androidx.sqlite.db.a {
    public c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f11915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.work.impl.model.g f11916d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(c cVar, androidx.work.impl.model.g gVar) {
        super(23);
        cVar.getClass();
        this.f11915c = cVar.f11683e;
        this.b = cVar;
        this.f11916d = gVar;
    }

    @Override // androidx.sqlite.db.a
    public final void c(androidx.sqlite.db.framework.b bVar) throws IOException {
        Cursor cursorU = bVar.u(new androidx.work.impl.model.c("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'"));
        try {
            boolean z = false;
            if (cursorU.moveToFirst() && cursorU.getInt(0) == 0) {
                z = true;
            }
            cursorU.close();
            androidx.work.impl.model.g.c(bVar);
            if (!z) {
                v vVarD = androidx.work.impl.model.g.d(bVar);
                if (!vVarD.b) {
                    d2.n(vVarD.f11914c, "Pre-packaged database has an invalid schema: ");
                    return;
                }
            }
            SQLiteDatabase sQLiteDatabase = bVar.f12000a;
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
            List list = this.f11915c;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((r) it.next()).getClass();
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                com.facebook.appevents.c.j(cursorU, th);
                throw th2;
            }
        }
    }

    @Override // androidx.sqlite.db.a
    public final void d(androidx.sqlite.db.framework.b bVar, int i2, int i3) throws IOException {
        f(bVar, i2, i3);
    }

    @Override // androidx.sqlite.db.a
    public final void e(androidx.sqlite.db.framework.b bVar) throws IOException {
        SQLiteDatabase sQLiteDatabase = bVar.f12000a;
        Cursor cursorU = bVar.u(new androidx.work.impl.model.c("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'"));
        try {
            boolean z = cursorU.moveToFirst() && cursorU.getInt(0) != 0;
            cursorU.close();
            if (z) {
                Cursor cursorU2 = bVar.u(new androidx.work.impl.model.c("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1", null));
                try {
                    String string = cursorU2.moveToFirst() ? cursorU2.getString(0) : null;
                    cursorU2.close();
                    if (!"86254750241babac4b8d52996a675549".equals(string) && !"1cbd3130fa23b59692c061c594c16cc0".equals(string)) {
                        defpackage.e.f(defpackage.w.k("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: 86254750241babac4b8d52996a675549, found: ", string));
                        return;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        com.facebook.appevents.c.j(cursorU2, th);
                        throw th2;
                    }
                }
            } else {
                v vVarD = androidx.work.impl.model.g.d(bVar);
                if (!vVarD.b) {
                    d2.n(vVarD.f11914c, "Pre-packaged database has an invalid schema: ");
                    return;
                } else {
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                    sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
                }
            }
            WorkDatabase_Impl workDatabase_Impl = this.f11916d.f12625a;
            sQLiteDatabase.execSQL("PRAGMA foreign_keys = ON");
            workDatabase_Impl.s(new androidx.room.driver.a(bVar));
            List list = this.f11915c;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((r) it.next()).a(bVar);
                }
            }
            this.b = null;
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                com.facebook.appevents.c.j(cursorU, th3);
                throw th4;
            }
        }
    }

    @Override // androidx.sqlite.db.a
    public final void f(androidx.sqlite.db.framework.b bVar, int i2, int i3) throws IOException {
        SQLiteDatabase sQLiteDatabase = bVar.f12000a;
        c cVar = this.b;
        if (cVar != null) {
            l lVar = cVar.f11682d;
            lVar.getClass();
            List<androidx.room.migration.a> listA = androidx.room.util.a.a(lVar, i2, i3);
            if (listA != null) {
                androidx.camera.core.c.k(new androidx.room.driver.a(bVar));
                for (androidx.room.migration.a aVar : listA) {
                    aVar.getClass();
                    aVar.a(bVar);
                }
                v vVarD = androidx.work.impl.model.g.d(bVar);
                if (!vVarD.b) {
                    d2.n(vVarD.f11914c, "Migration didn't properly handle: ");
                    return;
                } else {
                    sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                    sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
                    return;
                }
            }
        }
        c cVar2 = this.b;
        if (cVar2 == null || androidx.room.util.a.d(cVar2, i2, i3)) {
            defpackage.e.f(defpackage.w.l("A migration from ", " to ", i2, i3, " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods."));
            return;
        }
        if (cVar2.s) {
            Cursor cursorU = bVar.u(new androidx.work.impl.model.c("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'"));
            try {
                ListBuilder listBuilderB = kotlin.collections.z.b();
                while (cursorU.moveToNext()) {
                    String string = cursorU.getString(0);
                    string.getClass();
                    if (!kotlin.text.x.x(string, "sqlite_", false) && !string.equals("android_metadata")) {
                        listBuilderB.add(new Pair(string, Boolean.valueOf(Intrinsics.e(cursorU.getString(1), "view"))));
                    }
                }
                ListBuilder listBuilderA = kotlin.collections.z.a(listBuilderB);
                cursorU.close();
                ListIterator listIterator = listBuilderA.listIterator(0);
                while (true) {
                    kotlin.collections.builders.d dVar = (kotlin.collections.builders.d) listIterator;
                    if (!dVar.hasNext()) {
                        break;
                    }
                    Pair pair = (Pair) dVar.next();
                    String str = (String) pair.f87263a;
                    if (((Boolean) pair.b).booleanValue()) {
                        sQLiteDatabase.execSQL("DROP VIEW IF EXISTS " + str);
                    } else {
                        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
                    }
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    com.facebook.appevents.c.j(cursorU, th);
                    throw th2;
                }
            }
        } else {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `Dependency`");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkSpec`");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkTag`");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `SystemIdInfo`");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkName`");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `WorkProgress`");
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS `Preference`");
        }
        List list = this.f11915c;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((r) it.next()).getClass();
            }
        }
        androidx.work.impl.model.g.c(bVar);
    }

    @Override // androidx.sqlite.db.a
    public final void b(androidx.sqlite.db.framework.b bVar) {
    }
}
