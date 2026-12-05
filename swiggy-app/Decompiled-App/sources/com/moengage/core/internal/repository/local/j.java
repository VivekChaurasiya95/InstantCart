package com.moengage.core.internal.repository.local;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import androidx.compose.foundation.text.input.internal.n;
import com.moengage.core.internal.model.storage.SharedPrefState;
import com.moengage.core.internal.model.storage.StorageEncryptionState;
import com.moengage.core.internal.model.t;
import com.moengage.core.model.data.UserAttributeLevel;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import com.payu.threedsbase.constants.APIConstants;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f24523a;
    public final t b;

    public j(Context context, t tVar, int i2) {
        switch (i2) {
            case 1:
                context.getClass();
                this.f24523a = context;
                this.b = tVar;
                break;
            default:
                context.getClass();
                tVar.getClass();
                this.f24523a = context;
                this.b = tVar;
                break;
        }
    }

    public static ContentValues e(com.moengage.core.internal.model.database.entity.c cVar) {
        ContentValues contentValues = new ContentValues();
        if (cVar.b() != -1) {
            contentValues.put("_id", Integer.valueOf(cVar.b()));
        }
        contentValues.put("trace", cVar.d());
        contentValues.put("crash_time", Long.valueOf(cVar.c()));
        contentValues.put("crash_id", cVar.a());
        return contentValues;
    }

    public static com.moengage.core.internal.model.database.entity.c j(Cursor cursor) {
        int i2 = cursor.getInt(0);
        String string = cursor.getString(1);
        string.getClass();
        long j2 = cursor.getLong(2);
        String string2 = cursor.getString(3);
        string2.getClass();
        return new com.moengage.core.internal.model.database.entity.c(string, string2, i2, j2);
    }

    public com.moengage.core.internal.model.database.entity.b a(Cursor cursor) {
        long j2 = cursor.getLong(0);
        String string = cursor.getString(1);
        string.getClass();
        com.facebook.appevents.cloudbridge.c.k(this.f24523a, this.b, string);
        int i2 = cursor.getInt(2);
        String string2 = cursor.getString(3);
        if (string2 == null) {
            string2 = APIConstants.AUTHENTICATION_INFO_VALUE;
        }
        return new com.moengage.core.internal.model.database.entity.b(string, string2, i2, j2);
    }

    public com.moengage.core.internal.model.database.entity.a b(Cursor cursor) {
        String string = cursor.getString(1);
        string.getClass();
        String string2 = cursor.getString(2);
        string2.getClass();
        com.facebook.appevents.cloudbridge.c.k(this.f24523a, this.b, string2);
        long j2 = cursor.getLong(3);
        String string3 = cursor.getString(4);
        string3.getClass();
        String string4 = cursor.getString(5);
        string4.getClass();
        return new com.moengage.core.internal.model.database.entity.a(string, string2, j2, string3, UserAttributeLevel.valueOf(string4));
    }

    public ContentValues c(com.moengage.core.internal.model.database.entity.a aVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", aVar.f24298a);
        String str = aVar.b;
        com.facebook.appevents.cloudbridge.c.l(this.f24523a, this.b, str);
        contentValues.put("value", str);
        contentValues.put("last_tracked_time", Long.valueOf(aVar.f24299c));
        contentValues.put("datatype", aVar.f24300d);
        contentValues.put("attribute_level", aVar.f24301e.name());
        return contentValues;
    }

    public ContentValues d(com.moengage.core.internal.model.database.entity.b bVar) {
        ContentValues contentValues = new ContentValues();
        long j2 = bVar.f24316a;
        if (j2 != -1) {
            contentValues.put("_id", Long.valueOf(j2));
        }
        String str = bVar.b;
        com.facebook.appevents.cloudbridge.c.l(this.f24523a, this.b, str);
        contentValues.put("batch_data", str);
        contentValues.put("retry_count", Integer.valueOf(bVar.f24317c));
        contentValues.put("retry_reason", bVar.f24318d);
        return contentValues;
    }

    public ContentValues f(com.moengage.core.internal.model.database.entity.d dVar) {
        ContentValues contentValues = new ContentValues();
        long j2 = dVar.f24322a;
        if (j2 != -1) {
            contentValues.put("_id", Long.valueOf(j2));
        }
        contentValues.put("gtime", Long.valueOf(dVar.b));
        String str = dVar.f24323c;
        com.facebook.appevents.cloudbridge.c.l(this.f24523a, this.b, str);
        contentValues.put("details", str);
        return contentValues;
    }

    public ContentValues g(n nVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("attribute_name", (String) nVar.b);
        String str = (String) nVar.f4810c;
        com.facebook.appevents.cloudbridge.c.l(this.f24523a, this.b, str);
        contentValues.put("attribute_value", str);
        return contentValues;
    }

    public ContentValues h(com.moengage.core.internal.model.database.entity.e eVar) {
        eVar.getClass();
        ContentValues contentValues = new ContentValues();
        contentValues.put("name", eVar.b());
        String strC = eVar.c();
        com.facebook.appevents.cloudbridge.c.l(this.f24523a, this.b, strC);
        contentValues.put("value", strC);
        contentValues.put("tracked_time", Long.valueOf(eVar.e()));
        contentValues.put("datatype", eVar.a());
        contentValues.put("sync_status", Integer.valueOf(eVar.d()));
        return contentValues;
    }

    public ContentValues i(com.moengage.core.internal.model.database.entity.g gVar) {
        ContentValues contentValues = new ContentValues();
        long j2 = gVar.f24332a;
        if (j2 != -1) {
            contentValues.put("_id", Long.valueOf(j2));
        }
        contentValues.put(PayU3DS2Constants.KEY, gVar.b);
        String str = gVar.f24333c;
        com.facebook.appevents.cloudbridge.c.l(this.f24523a, this.b, str);
        contentValues.put("value", str);
        contentValues.put("timestamp", Long.valueOf(gVar.f24334d));
        return contentValues;
    }

    public com.moengage.core.internal.model.database.entity.d k(Cursor cursor) {
        long j2 = cursor.getLong(0);
        long j3 = cursor.getLong(1);
        String string = cursor.getString(2);
        string.getClass();
        com.facebook.appevents.cloudbridge.c.k(this.f24523a, this.b, string);
        return new com.moengage.core.internal.model.database.entity.d(j2, j3, string);
    }

    public com.moengage.core.internal.model.database.entity.e l(Cursor cursor) {
        String string = cursor.getString(1);
        string.getClass();
        String string2 = cursor.getString(2);
        string2.getClass();
        com.facebook.appevents.cloudbridge.c.k(this.f24523a, this.b, string2);
        String string3 = cursor.getString(4);
        string3.getClass();
        return new com.moengage.core.internal.model.database.entity.e(cursor.getInt(5), cursor.getLong(3), string, string2, string3);
    }

    public n m(Cursor cursor) {
        String string = cursor.getString(1);
        string.getClass();
        String string2 = cursor.getString(2);
        string2.getClass();
        com.facebook.appevents.cloudbridge.c.k(this.f24523a, this.b, string2);
        return new n(string, string2);
    }

    public com.moengage.core.internal.model.database.entity.g n(Cursor cursor) {
        long j2 = cursor.getLong(0);
        String string = cursor.getString(1);
        string.getClass();
        String string2 = cursor.getString(2);
        string2.getClass();
        com.facebook.appevents.cloudbridge.c.k(this.f24523a, this.b, string2);
        return new com.moengage.core.internal.model.database.entity.g(j2, cursor.getLong(3), string, string2);
    }

    public void o(Context context, t tVar, SharedPrefState sharedPrefState) {
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.storage.d(this, sharedPrefState, 0), 7);
        new in.swiggy.android.widget.compact.item.v2.compose.factory.j(context, tVar).C();
        try {
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(23), 7);
            com.facebook.appevents.cloudbridge.c.j(context, tVar);
            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new d(24), 7);
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new d(25), 4);
        }
    }

    public void p(StorageEncryptionState storageEncryptionState, SharedPrefState sharedPrefState) {
        storageEncryptionState.getClass();
        sharedPrefState.getClass();
        t tVar = this.b;
        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.storage.c(this, 5), 7);
        com.moengage.core.internal.repository.a aVar = (com.moengage.core.internal.repository.a) com.moengage.core.internal.storage.h.b.getF87262a();
        com.moengage.core.internal.model.j jVar = tVar.f24462a;
        String str = jVar.f24344a;
        aVar.getClass();
        Context context = this.f24523a;
        context.getClass();
        str.getClass();
        com.moengage.core.internal.storage.h.a(context).b(storageEncryptionState.ordinal(), "is_storage_encryption_enabled".concat(str));
        String str2 = jVar.f24344a;
        str2.getClass();
        com.moengage.core.internal.storage.h.a(context).putString("core_moengage_pref_state".concat(str2), sharedPrefState.name());
    }
}
