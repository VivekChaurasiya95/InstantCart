package androidx.sqlite.db.framework;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import java.io.Closeable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Closeable {
    public static final String[] b = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f11997c = new String[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy f11998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy f11999e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SQLiteDatabase f12000a;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        f11998d = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new defpackage.h(25));
        f11999e = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new defpackage.h(26));
    }

    public b(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        this.f12000a = sQLiteDatabase;
    }

    public final void a() {
        this.f12000a.beginTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f12000a.close();
    }

    public final void d() {
        this.f12000a.beginTransactionNonExclusive();
    }

    public final h e(String str) {
        str.getClass();
        SQLiteStatement sQLiteStatementCompileStatement = this.f12000a.compileStatement(str);
        sQLiteStatementCompileStatement.getClass();
        return new h(sQLiteStatementCompileStatement);
    }

    public final void k() {
        this.f12000a.endTransaction();
    }

    public final void q(String str) {
        str.getClass();
        this.f12000a.execSQL(str);
    }

    public final void r(Object[] objArr) {
        this.f12000a.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", objArr);
    }

    public final boolean s() {
        return this.f12000a.inTransaction();
    }

    public final Cursor u(androidx.sqlite.db.f fVar) {
        final androidx.compose.ui.text.platform.c cVar = new androidx.compose.ui.text.platform.c(fVar, 1);
        Cursor cursorRawQueryWithFactory = this.f12000a.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: androidx.sqlite.db.framework.a
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return (Cursor) cVar.invoke(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, fVar.d(), f11997c, null);
        cursorRawQueryWithFactory.getClass();
        return cursorRawQueryWithFactory;
    }

    public final void v() {
        this.f12000a.setTransactionSuccessful();
    }
}
