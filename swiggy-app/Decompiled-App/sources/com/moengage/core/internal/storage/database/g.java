package com.moengage.core.internal.storage.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import androidx.appcompat.app.v;
import com.google.android.gms.cloudmessaging.l;
import com.moengage.core.internal.model.t;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f24592a;

    public g(Context context, t tVar) {
        context.getClass();
        tVar.getClass();
        this.f24592a = new v(new f(context, tVar, tVar.b.g().f23932a.f23923a ? "MOEInteractions_Encrypted" : "MOEInteractions"), 29);
    }

    public final long a(String str, ContentValues contentValues) {
        v vVar = this.f24592a;
        vVar.getClass();
        try {
            SQLiteDatabase writableDatabase = ((f) vVar.b).getWritableDatabase();
            return writableDatabase == null ? writableDatabase.insert(str, null, contentValues) : SQLiteInstrumentation.insert(writableDatabase, str, null, contentValues);
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new a(vVar, 0), 4);
            return -1L;
        }
    }

    public final Cursor b(String str, l lVar) {
        v vVar = this.f24592a;
        vVar.getClass();
        try {
            SQLiteDatabase writableDatabase = ((f) vVar.b).getWritableDatabase();
            String[] strArr = (String[]) lVar.f20558c;
            androidx.work.impl.model.e eVar = (androidx.work.impl.model.e) lVar.f20559d;
            String str2 = eVar != null ? (String) eVar.b : null;
            String[] strArr2 = eVar != null ? (String[]) eVar.f12623c : null;
            String str3 = (String) lVar.f20560e;
            int i2 = lVar.b;
            String strValueOf = i2 != -1 ? String.valueOf(i2) : null;
            return writableDatabase == null ? writableDatabase.query(str, strArr, str2, strArr2, null, null, str3, strValueOf) : SQLiteInstrumentation.query(writableDatabase, str, strArr, str2, strArr2, null, null, str3, strValueOf);
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new a(vVar, 1), 4);
            return null;
        }
    }

    public final long c(String str) {
        v vVar = this.f24592a;
        vVar.getClass();
        try {
            return DatabaseUtils.queryNumEntries(((f) vVar.b).getReadableDatabase(), str);
        } catch (Throwable th) {
            Lazy lazy = com.moengage.core.internal.logger.g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new a(vVar, 3), 4);
            return -1L;
        }
    }
}
