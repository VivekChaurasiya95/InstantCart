package com.amazon.identity.auth.device.dataobject;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import androidx.camera.camera2.internal.l;
import androidx.compose.foundation.lazy.layout.v0;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import defpackage.w;
import f.d;
import java.io.Serializable;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public abstract class AbstractDataObject {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f14793a = -1;

    public static boolean b(Serializable serializable, Serializable serializable2) {
        if (serializable == null || serializable2 == null) {
            return false;
        }
        return serializable.equals(serializable2);
    }

    public final void a(Context context) {
        d dVarJ = d.J(context);
        long j2 = this.f14793a;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) dVarJ.b;
        String strK = l.k(j2, "rowid = ");
        if ((sQLiteDatabase == null ? sQLiteDatabase.delete("AuthorizationToken", strK, null) : SQLiteInstrumentation.delete(sQLiteDatabase, "AuthorizationToken", strK, null)) == 1) {
            this.f14793a = -1L;
        }
    }

    public abstract v0 c(Context context);

    public abstract ContentValues e(Context context);

    public final boolean f(Context context) {
        try {
            v0 v0VarC = c(context);
            long j2 = this.f14793a;
            ContentValues contentValuesE = e(context);
            SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) v0VarC.b;
            String strX = v0VarC.x();
            String str = "rowid = " + j2;
            return (sQLiteDatabase == null ? sQLiteDatabase.update(strX, contentValuesE, str, null) : SQLiteInstrumentation.update(sQLiteDatabase, strX, contentValuesE, str, null)) == 1;
        } catch (f.l unused) {
            return false;
        }
    }

    public String toString() {
        try {
            return "rowid = " + this.f14793a + CLConstants.SALT_DELIMETER + e(null).toString();
        } catch (f.l unused) {
            return w.i(this.f14793a, " | toString failed", new StringBuilder("rowid = "));
        }
    }
}
