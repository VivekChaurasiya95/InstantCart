package com.moengage.pushbase.internal.repository;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import androidx.appcompat.app.d0;
import androidx.appcompat.app.v;
import androidx.appcompat.view.f;
import androidx.work.impl.model.e;
import com.google.android.gms.cloudmessaging.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.model.t;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import kotlin.Lazy;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f24719a;

    public d(f fVar, t tVar) {
        tVar.getClass();
        this.f24719a = fVar;
    }

    public final void a() {
        f fVar = this.f24719a;
        try {
            v vVar = ((com.moengage.core.internal.model.database.a) fVar.f370d).b.f24592a;
            vVar.i("MESSAGES");
            vVar.i("CAMPAIGNLIST");
            vVar.i("PUSH_REPOST_CAMPAIGNS");
        } catch (Throwable th) {
            g.a(((t) fVar.b).a(), 1, th, null, new com.moengage.pushbase.internal.repository.local.a(fVar, 12), 4);
        }
    }

    public final long b(String str) {
        str.getClass();
        f fVar = this.f24719a;
        t tVar = (t) fVar.b;
        Cursor cursorB = null;
        try {
            if (!StringsKt.T(str)) {
                cursorB = ((com.moengage.core.internal.model.database.a) fVar.f370d).b.b("CAMPAIGNLIST", new l(new String[]{"notification_id", "sent_time"}, new e(12, "notification_id =?", new String[]{str}), "sent_time DESC", 0, 44));
                if (cursorB != null && cursorB.moveToFirst()) {
                    long j2 = cursorB.getLong(cursorB.getColumnIndexOrThrow("sent_time"));
                    g.a(tVar.a(), 0, null, null, new com.moengage.campaigns.core.internal.ulink.c(fVar, j2, 1), 7);
                    cursorB.close();
                    return j2;
                }
                if (cursorB != null) {
                    cursorB.close();
                    return -1L;
                }
            }
        } catch (Throwable th) {
            try {
                g.a(tVar.a(), 1, th, null, new com.moengage.pushbase.internal.repository.local.a(fVar, 15), 4);
            } finally {
                if (cursorB != null) {
                    cursorB.close();
                }
            }
        }
        return -1L;
    }

    public final int c() {
        f fVar = this.f24719a;
        g.a(((t) fVar.b).a(), 0, null, null, new com.moengage.pushbase.internal.repository.local.a(fVar, 2), 7);
        return ((com.moengage.core.internal.model.database.a) fVar.f370d).f24296a.getInt("notification_permission_request_count", 0);
    }

    public final long d(long j2, String str, String str2) {
        f fVar = this.f24719a;
        try {
            com.moengage.core.internal.storage.database.g gVar = ((com.moengage.core.internal.model.database.a) fVar.f370d).b;
            com.airbnb.lottie.network.f fVar2 = (com.airbnb.lottie.network.f) fVar.f371e;
            long jCurrentTimeMillis = System.currentTimeMillis() + 2419200000L;
            fVar2.getClass();
            return gVar.a("CAMPAIGNLIST", com.airbnb.lottie.network.f.r(jCurrentTimeMillis, j2, str, str2));
        } catch (Throwable th) {
            g.a(((t) fVar.b).a(), 1, th, null, new com.moengage.pushbase.internal.repository.local.a(fVar, 3), 4);
            return -1L;
        }
    }

    /* JADX INFO: Removed unreachable split cross block B:26:0x0096 */
    public final long e(com.moengage.pushbase.model.d dVar, long j2) {
        f fVar = this.f24719a;
        com.airbnb.lottie.network.f fVar2 = (com.airbnb.lottie.network.f) fVar.f371e;
        try {
            fVar2.getClass();
            String str = (String) dVar.f24753a;
            String strJ = d0.j((Bundle) dVar.f24754c);
            ContentValues contentValues = new ContentValues();
            com.facebook.appevents.cloudbridge.c.l((Context) fVar2.b, (t) fVar2.f14457c, strJ);
            contentValues.put("campaign_payload", strJ);
            contentValues.put("expiry_time", Long.valueOf(j2));
            contentValues.put(FirebaseAnalytics.Param.CAMPAIGN_ID, str);
            boolean zY = fVar.y(str);
            com.moengage.core.internal.model.database.a aVar = (com.moengage.core.internal.model.database.a) fVar.f370d;
            if (zY) {
                String[] strArr = {str};
                v vVar = aVar.b.f24592a;
                vVar.getClass();
                try {
                    SQLiteDatabase writableDatabase = ((com.moengage.core.internal.storage.database.f) vVar.b).getWritableDatabase();
                    if (writableDatabase == null) {
                        writableDatabase.update("PUSH_REPOST_CAMPAIGNS", contentValues, "campaign_id = ? ", strArr);
                    } else {
                        SQLiteInstrumentation.update(writableDatabase, "PUSH_REPOST_CAMPAIGNS", contentValues, "campaign_id = ? ", strArr);
                    }
                } catch (Throwable th) {
                    Lazy lazy = g.f24176c;
                    com.moengage.firebase.a.q(1, th, null, new com.google.accompanist.drawablepainter.a(vVar, 14), 4);
                }
            } else {
                aVar.b.a("PUSH_REPOST_CAMPAIGNS", contentValues);
            }
            return -1L;
        } catch (Throwable th2) {
            g.a(((t) fVar.b).a(), 1, th2, null, new com.moengage.pushbase.internal.repository.local.a(fVar, 13), 4);
            return -1L;
        }
    }

    public final int f(Bundle bundle) {
        f fVar = this.f24719a;
        t tVar = (t) fVar.b;
        com.moengage.core.internal.model.database.a aVar = (com.moengage.core.internal.model.database.a) fVar.f370d;
        try {
            String string = bundle.getString("gcm_campaign_id");
            if (string != null) {
                ((com.airbnb.lottie.network.f) fVar.f371e).getClass();
                ContentValues contentValues = new ContentValues();
                contentValues.put("msgclicked", Boolean.TRUE);
                int i2 = 14;
                if (fVar.x(string)) {
                    String[] strArr = {string};
                    v vVar = aVar.b.f24592a;
                    vVar.getClass();
                    try {
                        SQLiteDatabase writableDatabase = ((com.moengage.core.internal.storage.database.f) vVar.b).getWritableDatabase();
                        return writableDatabase == null ? writableDatabase.update("MESSAGES", contentValues, "campaign_id = ? ", strArr) : SQLiteInstrumentation.update(writableDatabase, "MESSAGES", contentValues, "campaign_id = ? ", strArr);
                    } catch (Throwable th) {
                        Lazy lazy = g.f24176c;
                        com.moengage.firebase.a.q(1, th, null, new com.google.accompanist.drawablepainter.a(vVar, i2), 4);
                    }
                } else {
                    long j2 = bundle.getLong("MOE_MSG_RECEIVED_TIME", -1L);
                    if (j2 == -1) {
                        g.a(tVar.a(), 0, null, null, new com.moengage.pushbase.internal.repository.local.a(fVar, 4), 7);
                        return -1;
                    }
                    com.moengage.core.internal.storage.database.g gVar = aVar.b;
                    String[] strArr2 = {String.valueOf(j2)};
                    v vVar2 = gVar.f24592a;
                    vVar2.getClass();
                    try {
                        SQLiteDatabase writableDatabase2 = ((com.moengage.core.internal.storage.database.f) vVar2.b).getWritableDatabase();
                        return writableDatabase2 == null ? writableDatabase2.update("MESSAGES", contentValues, "gtime = ? ", strArr2) : SQLiteInstrumentation.update(writableDatabase2, "MESSAGES", contentValues, "gtime = ? ", strArr2);
                    } catch (Throwable th2) {
                        Lazy lazy2 = g.f24176c;
                        com.moengage.firebase.a.q(1, th2, null, new com.google.accompanist.drawablepainter.a(vVar2, i2), 4);
                    }
                }
            }
        } catch (Throwable th3) {
            g.a(tVar.a(), 1, th3, null, new com.moengage.pushbase.internal.repository.local.a(fVar, 5), 4);
        }
        return -1;
    }

    public final void g() {
        f fVar = this.f24719a;
        g.a(((t) fVar.b).a(), 0, null, null, new com.moengage.pushbase.internal.repository.local.a(fVar, 10), 7);
        com.moengage.core.internal.model.database.a aVar = (com.moengage.core.internal.model.database.a) fVar.f370d;
        aVar.f24296a.b(1 + aVar.f24296a.getInt("notification_permission_request_count", 0), "notification_permission_request_count");
    }
}
