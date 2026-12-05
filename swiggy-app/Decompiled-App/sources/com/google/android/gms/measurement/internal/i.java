package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.zzfn;
import com.google.android.gms.internal.measurement.zzgn;
import com.google.android.gms.internal.measurement.zzlc;
import com.google.android.gms.internal.measurement.zzox;
import com.google.android.gms.internal.measurement.zzpd;
import com.google.android.gms.internal.measurement.zzpo;
import com.google.android.gms.internal.measurement.zzpv;
import com.google.android.gms.internal.measurement.zzqn;
import com.google.android.gms.internal.measurement.zzrl;
import com.google.android.gms.internal.measurement.zzrw;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends p3 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f21459g = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f21460h = {FirebaseAnalytics.Param.ORIGIN, "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f21461i = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;", "dma_consent_state", "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;", "daily_realtime_dcu_count", "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;", "bundle_delivery_index", "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;", "serialized_npa_metadata", "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;", "unmatched_pfo", "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;", "unmatched_uwa", "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;", "ad_campaign_info", "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;"};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String[] f21462j = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String[] f21463k = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String[] f21464l = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String[] f21465m = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
    public static final String[] n = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    public static final String[] o = {"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;", "storage_consent_at_bundling", "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"};
    public static final String[] p = {"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f21466e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.compose.foundation.gestures.n1 f21467f;

    public i(u3 u3Var) {
        super(u3Var);
        this.f21467f = new androidx.compose.foundation.gestures.n1(((f1) this.b).n);
        this.f21466e = new l(this, ((f1) this.b).f21411a);
    }

    public static void Q(ContentValues contentValues, Object obj) {
        com.google.android.gms.common.internal.c0.f("value");
        com.google.android.gms.common.internal.c0.i(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
            return;
        }
        if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else if (obj instanceof Double) {
            contentValues.put("value", (Double) obj);
        } else {
            com.google.gson.internal.c.t("Invalid value type");
        }
    }

    public final void A0() {
        z();
        D().beginTransaction();
    }

    @Override // com.google.android.gms.measurement.internal.p3
    public final boolean B() {
        return false;
    }

    public final void B0(String str) {
        v();
        z();
        try {
            SQLiteDatabase sQLiteDatabaseD = D();
            String[] strArr = {str};
            if (sQLiteDatabaseD == null) {
                sQLiteDatabaseD.execSQL("delete from default_event_params where app_id=?", strArr);
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabaseD, "delete from default_event_params where app_id=?", strArr);
            }
        } catch (SQLiteException e2) {
            zzj().f21443g.c("Error clearing default event params", e2);
        }
    }

    public final long C() {
        Cursor cursorRawQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseD = D();
                cursorRawQuery = sQLiteDatabaseD == null ? sQLiteDatabaseD.rawQuery("select rowid from raw_events order by rowid desc limit 1;", null) : SQLiteInstrumentation.rawQuery(sQLiteDatabaseD, "select rowid from raw_events order by rowid desc limit 1;", null);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return -1L;
                }
                long j2 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j2;
            } catch (SQLiteException e2) {
                zzj().f21443g.c("Error querying raw events", e2);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return -1L;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0073  */
    /* JADX WARN: Code duplicated, block: B:38:? A[SYNTHETIC] */
    public final void C0(String str) {
        r rVarR0;
        x0("events_snapshot", str);
        List listSingletonList = Collections.singletonList("name");
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseD = D();
                String[] strArr = (String[]) listSingletonList.toArray(new String[0]);
                String[] strArr2 = {str};
                cursorQuery = sQLiteDatabaseD == null ? sQLiteDatabaseD.query("events", strArr, "app_id=?", strArr2, null, null, null) : SQLiteInstrumentation.query(sQLiteDatabaseD, "events", strArr, "app_id=?", strArr2, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return;
                }
                do {
                    String string = cursorQuery.getString(0);
                    if (string != null && (rVarR0 = r0("events", str, string)) != null) {
                        W("events_snapshot", rVarR0);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return;
            } catch (SQLiteException e2) {
                zzj().f21443g.a(h0.z(str), "Error creating snapshot. appId", e2);
                if (cursorQuery != null) {
                    cursorQuery.close();
                    return;
                }
                return;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                throw th;
            }
            cursorQuery.close();
            throw th;
        }
        if (cursorQuery != null) {
            throw th;
        }
        cursorQuery.close();
        throw th;
    }

    public final SQLiteDatabase D() {
        v();
        try {
            return this.f21466e.getWritableDatabase();
        } catch (SQLiteException e2) {
            zzj().f21446j.c("Error opening database", e2);
            throw e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x010f  */
    /* JADX WARN: Code duplicated, block: B:80:0x011b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x011d A[ADDED_TO_REGION] */
    public final void D0(String str) throws Throwable {
        boolean z;
        r rVarR0;
        ArrayList arrayList = new ArrayList(Arrays.asList("name", "lifetime_count"));
        r rVarR1 = r0("events", str, "_f");
        r rVarR2 = r0("events", str, "_v");
        x0("events", str);
        boolean z2 = false;
        Cursor cursor = null;
        try {
            SQLiteDatabase sQLiteDatabaseD = D();
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            String[] strArr2 = {str};
            Cursor cursorQuery = sQLiteDatabaseD == null ? sQLiteDatabaseD.query("events_snapshot", strArr, "app_id=?", strArr2, null, null, null) : SQLiteInstrumentation.query(sQLiteDatabaseD, "events_snapshot", strArr, "app_id=?", strArr2, null, null, null);
            try {
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    if (rVarR1 != null) {
                        W("events", rVarR1);
                    } else if (rVarR2 != null) {
                        W("events", rVarR2);
                    }
                    x0("events_snapshot", str);
                    return;
                }
                boolean z3 = false;
                z = false;
                do {
                    try {
                        String string = cursorQuery.getString(0);
                        if (((f1) this.b).f21416g.I(null, t.d1)) {
                            if (cursorQuery.getLong(1) >= 1) {
                                if ("_f".equals(string)) {
                                    z3 = true;
                                } else if ("_v".equals(string)) {
                                    z = true;
                                }
                            }
                        } else if ("_f".equals(string)) {
                            z3 = true;
                        } else if ("_v".equals(string)) {
                            z = true;
                        }
                        if (string != null && (rVarR0 = r0("events_snapshot", str, string)) != null) {
                            W("events", rVarR0);
                        }
                    } catch (SQLiteException e2) {
                        e = e2;
                        cursor = cursorQuery;
                        z2 = z3;
                        try {
                            zzj().f21443g.a(h0.z(str), "Error querying snapshot. appId", e);
                            if (cursor != null) {
                                cursor.close();
                            }
                            if (!z2 && rVarR1 != null) {
                                W("events", rVarR1);
                            } else if (!z && rVarR2 != null) {
                                W("events", rVarR2);
                            }
                            x0("events_snapshot", str);
                            return;
                        } catch (Throwable th) {
                            th = th;
                            if (cursor != null) {
                                cursor.close();
                            }
                            if (z2 && rVarR1 != null) {
                                W("events", rVarR1);
                            } else if (!z && rVarR2 != null) {
                                W("events", rVarR2);
                            }
                            x0("events_snapshot", str);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursor = cursorQuery;
                        z2 = z3;
                        if (cursor != null) {
                            cursor.close();
                        }
                        if (z2) {
                            if (!z) {
                                W("events", rVarR2);
                            }
                        } else if (!z) {
                            W("events", rVarR2);
                        }
                        x0("events_snapshot", str);
                        throw th;
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                if (!z3 && rVarR1 != null) {
                    W("events", rVarR1);
                } else if (!z && rVarR2 != null) {
                    W("events", rVarR2);
                }
                x0("events_snapshot", str);
            } catch (SQLiteException e3) {
                e = e3;
                z = false;
                cursor = cursorQuery;
            } catch (Throwable th3) {
                th = th3;
                z = false;
                cursor = cursorQuery;
            }
        } catch (SQLiteException e4) {
            e = e4;
            z = false;
        } catch (Throwable th4) {
            th = th4;
            z = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0047  */
    public final String E() throws Throwable {
        Cursor cursor;
        SQLiteDatabase sQLiteDatabaseD = D();
        Cursor cursor2 = null;
        try {
            Cursor cursorRawQuery = sQLiteDatabaseD == null ? sQLiteDatabaseD.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null) : SQLiteInstrumentation.rawQuery(sQLiteDatabaseD, "select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
            try {
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return null;
                }
                String string = cursorRawQuery.getString(0);
                cursorRawQuery.close();
                return string;
            } catch (SQLiteException e2) {
                cursor = cursorRawQuery;
                e = e2;
                try {
                    zzj().f21443g.c("Database error getting next bundle app id", e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursorRawQuery;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final boolean E0(String str) {
        return (!zzrw.zza() || ((f1) this.b).f21416g.I(null, t.y0)) && k0("SELECT COUNT(1) > 0 FROM upload_queue WHERE ".concat(i0()), new String[]{str}) != 0;
    }

    public final long F(zzgn.zzk zzkVar) {
        v();
        z();
        com.google.android.gms.common.internal.c0.i(zzkVar);
        com.google.android.gms.common.internal.c0.f(zzkVar.zzz());
        byte[] bArrZzca = zzkVar.zzca();
        long jD = w().D(bArrZzca);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzkVar.zzz());
        contentValues.put("metadata_fingerprint", Long.valueOf(jD));
        contentValues.put("metadata", bArrZzca);
        try {
            SQLiteDatabase sQLiteDatabaseD = D();
            if (sQLiteDatabaseD == null) {
                sQLiteDatabaseD.insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
                return jD;
            }
            SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseD, "raw_events_metadata", null, contentValues, 4);
            return jD;
        } catch (SQLiteException e2) {
            zzj().f21443g.a(h0.z(zzkVar.zzz()), "Error storing raw event metadata. appId", e2);
            throw e2;
        }
    }

    public final void F0() {
        z();
        D().endTransaction();
    }

    public final long G(String str) {
        com.google.android.gms.common.internal.c0.f(str);
        v();
        z();
        try {
            SQLiteDatabase sQLiteDatabaseD = D();
            String[] strArr = {str, String.valueOf(Math.max(0, Math.min(1000000, ((f1) this.b).f21416g.C(str, t.q))))};
            return sQLiteDatabaseD == null ? sQLiteDatabaseD.delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", strArr) : SQLiteInstrumentation.delete(sQLiteDatabaseD, "raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", strArr);
        } catch (SQLiteException e2) {
            zzj().f21443g.a(h0.z(str), "Error deleting over the limit events. appId", e2);
            return 0L;
        }
    }

    public final void G0() {
        f1 f1Var = (f1) this.b;
        v();
        z();
        if (h0()) {
            u3 u3Var = this.f21537c;
            long jF = u3Var.f21666i.f21399f.f();
            f1Var.n.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(jElapsedRealtime - jF) > ((Long) t.z.a(null)).longValue()) {
                u3Var.f21666i.f21399f.g(jElapsedRealtime);
                v();
                z();
                if (h0()) {
                    SQLiteDatabase sQLiteDatabaseD = D();
                    f1Var.n.getClass();
                    String[] strArr = {String.valueOf(System.currentTimeMillis()), String.valueOf(f.K())};
                    int iDelete = sQLiteDatabaseD == null ? sQLiteDatabaseD.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", strArr) : SQLiteInstrumentation.delete(sQLiteDatabaseD, "queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", strArr);
                    if (iDelete > 0) {
                        zzj().o.c("Deleted stale rows. rowsDeleted", Integer.valueOf(iDelete));
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0037  */
    public final long H(String str, String[] strArr, long j2) {
        SQLiteDatabase sQLiteDatabaseD = D();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = sQLiteDatabaseD == null ? sQLiteDatabaseD.rawQuery(str, strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabaseD, str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return j2;
                }
                long j3 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j3;
            } catch (SQLiteException e2) {
                zzj().f21443g.a(str, "Database error", e2);
                throw e2;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        throw th;
    }

    public final void H0() {
        z();
        D().setTransactionSuccessful();
    }

    public final k I(long j2, String str, long j3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        com.google.android.gms.common.internal.c0.f(str);
        v();
        z();
        String[] strArr = {str};
        k kVar = new k();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseD = D();
                String[] strArr2 = {"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count", "daily_realtime_dcu_count"};
                String[] strArr3 = {str};
                Cursor cursorQuery = sQLiteDatabaseD == null ? sQLiteDatabaseD.query("apps", strArr2, "app_id=?", strArr3, null, null, null) : SQLiteInstrumentation.query(sQLiteDatabaseD, "apps", strArr2, "app_id=?", strArr3, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    zzj().f21446j.c("Not updating daily counts, app is not known. appId", h0.z(str));
                    cursorQuery.close();
                    return kVar;
                }
                if (cursorQuery.getLong(0) == j2) {
                    kVar.b = cursorQuery.getLong(1);
                    kVar.f21494a = cursorQuery.getLong(2);
                    kVar.f21495c = cursorQuery.getLong(3);
                    kVar.f21496d = cursorQuery.getLong(4);
                    kVar.f21497e = cursorQuery.getLong(5);
                    kVar.f21498f = cursorQuery.getLong(6);
                }
                if (z) {
                    kVar.b += j3;
                }
                if (z2) {
                    kVar.f21494a += j3;
                }
                if (z3) {
                    kVar.f21495c += j3;
                }
                if (z4) {
                    kVar.f21496d += j3;
                }
                if (z5) {
                    kVar.f21497e += j3;
                }
                if (z6) {
                    kVar.f21498f += j3;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j2));
                contentValues.put("daily_public_events_count", Long.valueOf(kVar.f21494a));
                contentValues.put("daily_events_count", Long.valueOf(kVar.b));
                contentValues.put("daily_conversions_count", Long.valueOf(kVar.f21495c));
                contentValues.put("daily_error_events_count", Long.valueOf(kVar.f21496d));
                contentValues.put("daily_realtime_events_count", Long.valueOf(kVar.f21497e));
                contentValues.put("daily_realtime_dcu_count", Long.valueOf(kVar.f21498f));
                if (sQLiteDatabaseD == null) {
                    sQLiteDatabaseD.update("apps", contentValues, "app_id=?", strArr);
                } else {
                    SQLiteInstrumentation.update(sQLiteDatabaseD, "apps", contentValues, "app_id=?", strArr);
                }
                cursorQuery.close();
                return kVar;
            } catch (SQLiteException e2) {
                zzj().f21443g.a(h0.z(str), "Error updating daily counts. appId", e2);
                if (0 != 0) {
                    cursor.close();
                }
                return kVar;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                throw th;
            }
            cursor.close();
            throw th;
        }
    }

    public final Object J(Cursor cursor, int i2) {
        int type = cursor.getType(i2);
        if (type == 0) {
            zzj().f21443g.b("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i2));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i2));
        }
        if (type == 3) {
            return cursor.getString(i2);
        }
        if (type != 4) {
            zzj().f21443g.c("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
            return null;
        }
        zzj().f21443g.b("Loaded invalid blob type value, ignoring it");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    public final String K(long j2) throws Throwable {
        Cursor cursor;
        v();
        z();
        Cursor cursor2 = null;
        try {
            SQLiteDatabase sQLiteDatabaseD = D();
            String[] strArr = {String.valueOf(j2)};
            Cursor cursorRawQuery = sQLiteDatabaseD == null ? sQLiteDatabaseD.rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabaseD, "select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", strArr);
            try {
                if (cursorRawQuery.moveToFirst()) {
                    String string = cursorRawQuery.getString(0);
                    cursorRawQuery.close();
                    return string;
                }
                zzj().o.b("No expired configs for apps with pending events");
                cursorRawQuery.close();
                return null;
            } catch (SQLiteException e2) {
                cursor = cursorRawQuery;
                e = e2;
                try {
                    zzj().f21443g.c("Error selecting expired configs", e);
                    if (cursor != null) {
                        cursor.close();
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursorRawQuery;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0039  */
    public final String L(String str, String[] strArr) {
        SQLiteDatabase sQLiteDatabaseD = D();
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = sQLiteDatabaseD == null ? sQLiteDatabaseD.rawQuery(str, strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabaseD, str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return "";
                }
                String string = cursorRawQuery.getString(0);
                cursorRawQuery.close();
                return string;
            } catch (SQLiteException e2) {
                zzj().f21443g.a(str, "Database error", e2);
                throw e2;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        throw th;
    }

    public final List M(int i2, int i3, String str) {
        long jZzc;
        long jZzc2;
        v();
        z();
        int i4 = 1;
        com.google.android.gms.common.internal.c0.a(i2 > 0);
        com.google.android.gms.common.internal.c0.a(i3 > 0);
        com.google.android.gms.common.internal.c0.f(str);
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseD = D();
                String[] strArr = {"rowid", "data", "retry_count"};
                String[] strArr2 = {str};
                String strValueOf = String.valueOf(i2);
                Cursor cursorQuery = sQLiteDatabaseD == null ? sQLiteDatabaseD.query("queue", strArr, "app_id=?", strArr2, null, null, "rowid", strValueOf) : SQLiteInstrumentation.query(sQLiteDatabaseD, "queue", strArr, "app_id=?", strArr2, null, null, "rowid", strValueOf);
                if (!cursorQuery.moveToFirst()) {
                    List list = Collections.EMPTY_LIST;
                    cursorQuery.close();
                    return list;
                }
                ArrayList arrayList = new ArrayList();
                int length = 0;
                while (true) {
                    long j2 = cursorQuery.getLong(0);
                    try {
                        byte[] bArrK0 = w().k0(cursorQuery.getBlob(i4));
                        if (!arrayList.isEmpty() && bArrK0.length + length > i3) {
                            break;
                        }
                        try {
                            zzgn.zzk.zza zzaVar = (zzgn.zzk.zza) x3.J(zzgn.zzk.zzw(), bArrK0);
                            if (!arrayList.isEmpty()) {
                                zzgn.zzk zzkVar = (zzgn.zzk) ((Pair) arrayList.get(0)).first;
                                zzgn.zzk zzkVar2 = (zzgn.zzk) ((zzlc) zzaVar.zzai());
                                if (!zzkVar.zzae().equals(zzkVar2.zzae()) || !zzkVar.zzad().equals(zzkVar2.zzad()) || zzkVar.zzau() != zzkVar2.zzau() || !zzkVar.zzaf().equals(zzkVar2.zzaf())) {
                                    break;
                                }
                                Iterator<zzgn.zzo> it = zzkVar.zzas().iterator();
                                while (true) {
                                    jZzc = -1;
                                    if (!it.hasNext()) {
                                        jZzc2 = -1;
                                        break;
                                    }
                                    zzgn.zzo next = it.next();
                                    if ("_npa".equals(next.zzg())) {
                                        jZzc2 = next.zzc();
                                        break;
                                    }
                                }
                                for (zzgn.zzo zzoVar : zzkVar2.zzas()) {
                                    if ("_npa".equals(zzoVar.zzg())) {
                                        jZzc = zzoVar.zzc();
                                        break;
                                    }
                                }
                                if (jZzc2 != jZzc) {
                                    break;
                                }
                            }
                            if (!cursorQuery.isNull(2)) {
                                zzaVar.zzi(cursorQuery.getInt(2));
                            }
                            length += bArrK0.length;
                            arrayList.add(Pair.create((zzgn.zzk) ((zzlc) zzaVar.zzai()), Long.valueOf(j2)));
                        } catch (IOException e2) {
                            zzj().f21443g.a(h0.z(str), "Failed to merge queued bundle. appId", e2);
                        }
                        if (!cursorQuery.moveToNext() || length > i3) {
                            break;
                        }
                        i4 = 1;
                    } catch (IOException e3) {
                        zzj().f21443g.a(h0.z(str), "Failed to unzip queued bundle. appId", e3);
                    }
                }
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e4) {
                zzj().f21443g.a(h0.z(str), "Error querying bundles. appId", e4);
                List list2 = Collections.EMPTY_LIST;
                if (0 != 0) {
                    cursor.close();
                }
                return list2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public final List N(String str, String str2, String str3) {
        com.google.android.gms.common.internal.c0.f(str);
        v();
        z();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(str3 + ComposeSessionReplayConstants.Masking.MASK_CHARACTER);
            sb.append(" and name glob ?");
        }
        return O(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public final List O(String str, String[] strArr) {
        v();
        z();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseD = D();
                String[] strArr2 = {"app_id", FirebaseAnalytics.Param.ORIGIN, "name", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"};
                cursorQuery = sQLiteDatabaseD == null ? sQLiteDatabaseD.query("conditional_properties", strArr2, str, strArr, null, null, "rowid", "1001") : SQLiteInstrumentation.query(sQLiteDatabaseD, "conditional_properties", strArr2, str, strArr, null, null, "rowid", "1001");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (arrayList.size() < 1000) {
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    String string3 = cursorQuery.getString(2);
                    Object objJ = J(cursorQuery, 3);
                    boolean z = cursorQuery.getInt(4) != 0;
                    String string4 = cursorQuery.getString(5);
                    long j2 = cursorQuery.getLong(6);
                    x3 x3VarW = w();
                    byte[] blob = cursorQuery.getBlob(7);
                    Parcelable.Creator<zzbh> creator = zzbh.CREATOR;
                    zzbh zzbhVar = (zzbh) x3VarW.G(blob, creator);
                    arrayList.add(new zzaf(string, string2, new zzok(cursorQuery.getLong(10), objJ, string3, string2), cursorQuery.getLong(8), z, string4, zzbhVar, j2, (zzbh) w().G(cursorQuery.getBlob(9), creator), cursorQuery.getLong(11), (zzbh) w().G(cursorQuery.getBlob(12), creator)));
                    if (!cursorQuery.moveToNext()) {
                        cursorQuery.close();
                        return arrayList;
                    }
                }
                zzj().f21443g.c("Read more than the max allowed conditional properties, ignoring extra", 1000);
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e2) {
                zzj().f21443g.c("Error querying conditional user property value", e2);
                List list = Collections.EMPTY_LIST;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return list;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public final void P(ContentValues contentValues) {
        try {
            SQLiteDatabase sQLiteDatabaseD = D();
            String asString = contentValues.getAsString("app_id");
            if (asString == null) {
                zzj().f21445i.c("Value of the primary key is not set.", h0.z("app_id"));
                return;
            }
            String[] strArr = {asString};
            if ((sQLiteDatabaseD == null ? sQLiteDatabaseD.update("consent_settings", contentValues, "app_id = ?", strArr) : SQLiteInstrumentation.update(sQLiteDatabaseD, "consent_settings", contentValues, "app_id = ?", strArr)) == 0) {
                if ((sQLiteDatabaseD == null ? sQLiteDatabaseD.insertWithOnConflict("consent_settings", null, contentValues, 5) : SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseD, "consent_settings", null, contentValues, 5)) == -1) {
                    zzj().f21443g.a(h0.z("consent_settings"), "Failed to insert/update table (got -1). key", h0.z("app_id"));
                }
            }
        } catch (SQLiteException e2) {
            zzj().f21443g.d("Error storing into table. key", h0.z("consent_settings"), h0.z("app_id"), e2);
        }
    }

    public final void R(zzgn.zzk zzkVar, boolean z) {
        v();
        z();
        com.google.android.gms.common.internal.c0.i(zzkVar);
        com.google.android.gms.common.internal.c0.f(zzkVar.zzz());
        com.google.android.gms.common.internal.c0.k(zzkVar.zzbj());
        G0();
        ((f1) this.b).n.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (zzkVar.zzm() < jCurrentTimeMillis - f.K() || zzkVar.zzm() > f.K() + jCurrentTimeMillis) {
            zzj().f21446j.d("Storing bundle outside of the max uploading time span. appId, now, timestamp", h0.z(zzkVar.zzz()), Long.valueOf(jCurrentTimeMillis), Long.valueOf(zzkVar.zzm()));
        }
        try {
            byte[] bArrH0 = w().h0(zzkVar.zzca());
            zzj().o.c("Saving bundle, size", Integer.valueOf(bArrH0.length));
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", zzkVar.zzz());
            contentValues.put("bundle_end_timestamp", Long.valueOf(zzkVar.zzm()));
            contentValues.put("data", bArrH0);
            contentValues.put("has_realtime", Integer.valueOf(z ? 1 : 0));
            if (zzkVar.zzbq()) {
                contentValues.put("retry_count", Integer.valueOf(zzkVar.zzg()));
            }
            try {
                SQLiteDatabase sQLiteDatabaseD = D();
                if ((sQLiteDatabaseD == null ? sQLiteDatabaseD.insert("queue", null, contentValues) : SQLiteInstrumentation.insert(sQLiteDatabaseD, "queue", null, contentValues)) == -1) {
                    zzj().f21443g.c("Failed to insert bundle (got -1). appId", h0.z(zzkVar.zzz()));
                }
            } catch (SQLiteException e2) {
                zzj().f21443g.a(h0.z(zzkVar.zzz()), "Error storing bundle. appId", e2);
            }
        } catch (IOException e3) {
            zzj().f21443g.a(h0.z(zzkVar.zzz()), "Data loss. Failed to serialize bundle. appId", e3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0044  */
    public final void S(t0 t0Var, boolean z) {
        f1 f1Var = (f1) this.b;
        f1 f1Var2 = t0Var.f21634a;
        v();
        z();
        String strF = t0Var.f();
        com.google.android.gms.common.internal.c0.i(strF);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", strF);
        boolean zZza = zzpd.zza();
        u3 u3Var = this.f21537c;
        if (!zZza || !f1Var.f21416g.I(null, t.b1)) {
            contentValues.put("app_instance_id", t0Var.g());
        } else if (z) {
            contentValues.put("app_instance_id", (String) null);
        } else if (u3Var.C(strF).i(zzjc$zza.ANALYTICS_STORAGE)) {
            contentValues.put("app_instance_id", t0Var.g());
        }
        contentValues.put("gmp_app_id", t0Var.j());
        if (!zzpd.zza() || !f1Var.f21416g.I(null, t.b1) || u3Var.C(strF).i(zzjc$zza.AD_STORAGE)) {
            a1 a1Var = f1Var2.f21419j;
            f1.d(a1Var);
            a1Var.v();
            contentValues.put("resettable_device_id_hash", t0Var.f21637e);
        }
        a1 a1Var2 = f1Var2.f21419j;
        f1.d(a1Var2);
        a1Var2.v();
        contentValues.put("last_bundle_index", Long.valueOf(t0Var.f21639g));
        a1 a1Var3 = f1Var2.f21419j;
        f1.d(a1Var3);
        a1Var3.v();
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(t0Var.f21640h));
        a1 a1Var4 = f1Var2.f21419j;
        f1.d(a1Var4);
        a1Var4.v();
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(t0Var.f21641i));
        contentValues.put("app_version", t0Var.h());
        a1 a1Var5 = f1Var2.f21419j;
        f1.d(a1Var5);
        a1Var5.v();
        contentValues.put("app_store", t0Var.f21644l);
        a1 a1Var6 = f1Var2.f21419j;
        f1.d(a1Var6);
        a1Var6.v();
        contentValues.put("gmp_version", Long.valueOf(t0Var.f21645m));
        a1 a1Var7 = f1Var2.f21419j;
        f1.d(a1Var7);
        a1Var7.v();
        contentValues.put("dev_cert_hash", Long.valueOf(t0Var.n));
        a1 a1Var8 = f1Var2.f21419j;
        f1.d(a1Var8);
        a1Var8.v();
        contentValues.put("measurement_enabled", Boolean.valueOf(t0Var.o));
        a1 a1Var9 = f1Var2.f21419j;
        a1 a1Var10 = f1Var2.f21419j;
        f1.d(a1Var9);
        a1Var9.v();
        contentValues.put("day", Long.valueOf(t0Var.J));
        f1.d(a1Var10);
        a1Var10.v();
        contentValues.put("daily_public_events_count", Long.valueOf(t0Var.K));
        f1.d(a1Var10);
        a1Var10.v();
        contentValues.put("daily_events_count", Long.valueOf(t0Var.L));
        f1.d(a1Var10);
        a1Var10.v();
        contentValues.put("daily_conversions_count", Long.valueOf(t0Var.M));
        a1 a1Var11 = f1Var2.f21419j;
        f1.d(a1Var11);
        a1Var11.v();
        contentValues.put("config_fetched_time", Long.valueOf(t0Var.R));
        a1 a1Var12 = f1Var2.f21419j;
        f1.d(a1Var12);
        a1Var12.v();
        contentValues.put("failed_config_fetch_time", Long.valueOf(t0Var.S));
        contentValues.put("app_version_int", Long.valueOf(t0Var.z()));
        contentValues.put("firebase_instance_id", t0Var.i());
        f1.d(a1Var10);
        a1Var10.v();
        contentValues.put("daily_error_events_count", Long.valueOf(t0Var.N));
        f1.d(a1Var10);
        a1Var10.v();
        contentValues.put("daily_realtime_events_count", Long.valueOf(t0Var.O));
        f1.d(a1Var10);
        a1Var10.v();
        contentValues.put("health_monitor_sample", t0Var.P);
        a1 a1Var13 = f1Var2.f21419j;
        f1.d(a1Var13);
        a1Var13.v();
        contentValues.put("android_id", (Long) 0L);
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(t0Var.n()));
        contentValues.put("admob_app_id", t0Var.d());
        contentValues.put("dynamite_version", Long.valueOf(t0Var.O()));
        if (!zzpd.zza() || !f1Var.f21416g.I(null, t.b1) || u3Var.C(strF).i(zzjc$zza.ANALYTICS_STORAGE)) {
            a1 a1Var14 = f1Var2.f21419j;
            f1.d(a1Var14);
            a1Var14.v();
            contentValues.put("session_stitching_token", t0Var.u);
        }
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(t0Var.p()));
        a1 a1Var15 = f1Var2.f21419j;
        f1.d(a1Var15);
        a1Var15.v();
        contentValues.put("target_os_version", Long.valueOf(t0Var.w));
        a1 a1Var16 = f1Var2.f21419j;
        f1.d(a1Var16);
        a1Var16.v();
        contentValues.put("session_stitching_token_hash", Long.valueOf(t0Var.x));
        if (zzrl.zza() && f1Var.f21416g.I(strF, t.F0)) {
            a1 a1Var17 = f1Var2.f21419j;
            f1.d(a1Var17);
            a1Var17.v();
            contentValues.put("ad_services_version", Integer.valueOf(t0Var.y));
            a1 a1Var18 = f1Var2.f21419j;
            f1.d(a1Var18);
            a1Var18.v();
            contentValues.put("attribution_eligibility_status", Long.valueOf(t0Var.C));
        }
        if (zzpo.zza() && f1Var.f21416g.I(strF, t.Q0)) {
            a1 a1Var19 = f1Var2.f21419j;
            f1.d(a1Var19);
            a1Var19.v();
            contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(t0Var.z));
        }
        contentValues.put("npa_metadata_value", t0Var.V());
        if (zzrw.zza() && f1Var.f21416g.I(strF, t.v0)) {
            u();
            if (a4.z0(strF)) {
                a1 a1Var20 = f1Var2.f21419j;
                f1.d(a1Var20);
                a1Var20.v();
                contentValues.put("bundle_delivery_index", Long.valueOf(t0Var.G));
            }
        }
        if (zzrw.zza() && f1Var.f21416g.I(strF, t.w0)) {
            contentValues.put("sgtm_preview_key", t0Var.l());
        }
        f1.d(a1Var10);
        a1Var10.v();
        contentValues.put("dma_consent_state", Integer.valueOf(t0Var.E));
        f1.d(a1Var10);
        a1Var10.v();
        contentValues.put("daily_realtime_dcu_count", Integer.valueOf(t0Var.F));
        if (zzox.zza() && f1Var.f21416g.I(strF, t.V0)) {
            contentValues.put("serialized_npa_metadata", t0Var.k());
        }
        a1 a1Var21 = f1Var2.f21419j;
        f1.d(a1Var21);
        a1Var21.v();
        ArrayList arrayList = t0Var.t;
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                zzj().f21446j.c("Safelisted events should not be an empty list. appId", strF);
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", arrayList));
            }
        }
        if (zzpv.zza() && f1Var.f21416g.I(null, t.s0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        if (f1Var.f21416g.I(null, t.Y0)) {
            a1 a1Var22 = f1Var2.f21419j;
            f1.d(a1Var22);
            a1Var22.v();
            contentValues.put("unmatched_pfo", t0Var.A);
            a1 a1Var23 = f1Var2.f21419j;
            f1.d(a1Var23);
            a1Var23.v();
            contentValues.put("unmatched_uwa", t0Var.B);
        }
        if (zzqn.zza() && f1Var.f21416g.I(strF, t.S0)) {
            a1 a1Var24 = f1Var2.f21419j;
            f1.d(a1Var24);
            a1Var24.v();
            contentValues.put("ad_campaign_info", t0Var.I);
        }
        try {
            SQLiteDatabase sQLiteDatabaseD = D();
            String[] strArr = {strF};
            if ((sQLiteDatabaseD == null ? sQLiteDatabaseD.update("apps", contentValues, "app_id = ?", strArr) : SQLiteInstrumentation.update(sQLiteDatabaseD, "apps", contentValues, "app_id = ?", strArr)) == 0) {
                if ((sQLiteDatabaseD == null ? sQLiteDatabaseD.insertWithOnConflict("apps", null, contentValues, 5) : SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseD, "apps", null, contentValues, 5)) == -1) {
                    zzj().f21443g.c("Failed to insert/update app (got -1). appId", h0.z(strF));
                }
            }
        } catch (SQLiteException e2) {
            zzj().f21443g.a(h0.z(strF), "Error storing app. appId", e2);
        }
    }

    public final void T(Long l2) {
        v();
        z();
        if ((!zzrw.zza() || ((f1) this.b).f21416g.I(null, t.y0)) && h0()) {
            if (k0("SELECT COUNT(1) FROM upload_queue WHERE rowid = " + l2 + " AND retry_count =  2147483647 LIMIT 1", null) > 0) {
                zzj().f21446j.b("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseD = D();
                String str = "UPDATE upload_queue SET retry_count = retry_count + 1 WHERE rowid = " + l2 + " AND retry_count < 2147483647";
                if (sQLiteDatabaseD == null) {
                    sQLiteDatabaseD.execSQL(str);
                } else {
                    SQLiteInstrumentation.execSQL(sQLiteDatabaseD, str);
                }
            } catch (SQLiteException e2) {
                zzj().f21443g.c("Error incrementing retry count. error", e2);
            }
        }
    }

    public final void U(String str, Bundle bundle) {
        v();
        z();
        byte[] bArrZzca = w().H(new com.google.android.exoplayer2.source.dash.i((f1) this.b, "", str, "dep", 0L, 0L, bundle)).zzca();
        zzj().o.a(((f1) this.b).f21422m.c(str), "Saving default event parameters, appId, data size", Integer.valueOf(bArrZzca.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("parameters", bArrZzca);
        try {
            SQLiteDatabase sQLiteDatabaseD = D();
            if ((sQLiteDatabaseD == null ? sQLiteDatabaseD.insertWithOnConflict("default_event_params", null, contentValues, 5) : SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseD, "default_event_params", null, contentValues, 5)) == -1) {
                zzj().f21443g.c("Failed to insert default event parameters (got -1). appId", h0.z(str));
            }
        } catch (SQLiteException e2) {
            zzj().f21443g.a(h0.z(str), "Error storing default event parameters. appId", e2);
        }
    }

    public final void V(String str, zzgn.zzj zzjVar, String str2, Map map, zznt zzntVar) {
        f1 f1Var = (f1) this.b;
        v();
        z();
        com.google.android.gms.common.internal.c0.i(zzjVar);
        com.google.android.gms.common.internal.c0.f(str);
        if (!zzrw.zza() || f1Var.f21416g.I(null, t.y0)) {
            v();
            z();
            if (h0()) {
                u3 u3Var = this.f21537c;
                long jF = u3Var.f21666i.f21400g.f();
                f1Var.n.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (Math.abs(jElapsedRealtime - jF) > ((Long) t.z.a(null)).longValue()) {
                    u3Var.f21666i.f21400g.g(jElapsedRealtime);
                    v();
                    z();
                    if (h0()) {
                        SQLiteDatabase sQLiteDatabaseD = D();
                        f1Var.n.getClass();
                        System.currentTimeMillis();
                        zznt zzntVar2 = zznt.GOOGLE_SIGNAL;
                        zzntVar2.zza();
                        ((Long) t.F.a(null)).longValue();
                        zzntVar2.zza();
                        f.K();
                        String[] strArr = new String[0];
                        int iDelete = sQLiteDatabaseD == null ? sQLiteDatabaseD.delete("upload_queue", "ABS(creation_timestamp - ?) > CAST(? as integer)", strArr) : SQLiteInstrumentation.delete(sQLiteDatabaseD, "upload_queue", "ABS(creation_timestamp - ?) > CAST(? as integer)", strArr);
                        if (iDelete > 0) {
                            zzj().o.c("Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted", Integer.valueOf(iDelete));
                        }
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : map.entrySet()) {
                com.appsflyer.internal.k.x((String) entry.getKey(), "=", (String) entry.getValue(), arrayList);
            }
            byte[] bArrZzca = zzjVar.zzca();
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", str);
            contentValues.put("measurement_batch", bArrZzca);
            contentValues.put("upload_uri", str2);
            StringBuilder sb = new StringBuilder();
            int size = arrayList.size();
            if (size > 0) {
                sb.append((CharSequence) arrayList.get(0));
                int i2 = 1;
                while (i2 < size) {
                    sb.append((CharSequence) "\r\n");
                    Object obj = arrayList.get(i2);
                    i2++;
                    sb.append((CharSequence) obj);
                }
            }
            contentValues.put("upload_headers", sb.toString());
            contentValues.put("upload_type", Integer.valueOf(zzntVar.zza()));
            f1Var.n.getClass();
            contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("retry_count", (Integer) 0);
            try {
                SQLiteDatabase sQLiteDatabaseD2 = D();
                if ((sQLiteDatabaseD2 == null ? sQLiteDatabaseD2.insert("upload_queue", null, contentValues) : SQLiteInstrumentation.insert(sQLiteDatabaseD2, "upload_queue", null, contentValues)) == -1) {
                    zzj().f21443g.c("Failed to insert MeasurementBatch (got -1) to upload_queue. appId", str);
                }
            } catch (SQLiteException e2) {
                zzj().f21443g.a(str, "Error storing MeasurementBatch to upload_queue. appId", e2);
            }
        }
    }

    public final void W(String str, r rVar) {
        com.google.android.gms.common.internal.c0.i(rVar);
        v();
        z();
        ContentValues contentValues = new ContentValues();
        String str2 = rVar.f21588a;
        contentValues.put("app_id", str2);
        contentValues.put("name", rVar.b);
        contentValues.put("lifetime_count", Long.valueOf(rVar.f21589c));
        contentValues.put("current_bundle_count", Long.valueOf(rVar.f21590d));
        contentValues.put("last_fire_timestamp", Long.valueOf(rVar.f21592f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(rVar.f21593g));
        contentValues.put("last_bundled_day", rVar.f21594h);
        contentValues.put("last_sampled_complex_event_id", rVar.f21595i);
        contentValues.put("last_sampling_rate", rVar.f21596j);
        contentValues.put("current_session_count", Long.valueOf(rVar.f21591e));
        Boolean bool = rVar.f21597k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            SQLiteDatabase sQLiteDatabaseD = D();
            if ((sQLiteDatabaseD == null ? sQLiteDatabaseD.insertWithOnConflict(str, null, contentValues, 5) : SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseD, str, null, contentValues, 5)) == -1) {
                zzj().f21443g.c("Failed to insert/update event aggregates (got -1). appId", h0.z(str2));
            }
        } catch (SQLiteException e2) {
            zzj().f21443g.a(h0.z(str2), "Error storing event aggregates. appId", e2);
        }
    }

    public final void X(String str, q1 q1Var) {
        com.google.android.gms.common.internal.c0.i(str);
        v();
        z();
        m0(str, w0(str));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("storage_consent_at_bundling", q1Var.o());
        P(contentValues);
    }

    public final void Y(String str, zznk zznkVar) {
        v();
        z();
        com.google.android.gms.common.internal.c0.f(str);
        ((f1) this.b).n.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = zznkVar.b;
        if (j2 < jCurrentTimeMillis - f.K() || j2 > f.K() + jCurrentTimeMillis) {
            zzj().f21446j.d("Storing trigger URI outside of the max retention time span. appId, now, timestamp", h0.z(str), Long.valueOf(jCurrentTimeMillis), Long.valueOf(j2));
        }
        zzj().o.b("Saving trigger URI");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("trigger_uri", zznkVar.f21750a);
        contentValues.put("source", Integer.valueOf(zznkVar.f21751c));
        contentValues.put("timestamp_millis", Long.valueOf(j2));
        try {
            SQLiteDatabase sQLiteDatabaseD = D();
            if ((sQLiteDatabaseD == null ? sQLiteDatabaseD.insert("trigger_uris", null, contentValues) : SQLiteInstrumentation.insert(sQLiteDatabaseD, "trigger_uris", null, contentValues)) == -1) {
                zzj().f21443g.c("Failed to insert trigger URI (got -1). appId", h0.z(str));
            }
        } catch (SQLiteException e2) {
            zzj().f21443g.a(h0.z(str), "Error storing trigger URI. appId", e2);
        }
    }

    public final void Z(String str, Long l2, long j2, zzgn.zzf zzfVar) {
        v();
        z();
        com.google.android.gms.common.internal.c0.i(zzfVar);
        com.google.android.gms.common.internal.c0.f(str);
        byte[] bArrZzca = zzfVar.zzca();
        zzj().o.a(((f1) this.b).f21422m.c(str), "Saving complex main event, appId, data size", Integer.valueOf(bArrZzca.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l2);
        contentValues.put("children_to_process", Long.valueOf(j2));
        contentValues.put("main_event", bArrZzca);
        try {
            SQLiteDatabase sQLiteDatabaseD = D();
            if ((sQLiteDatabaseD == null ? sQLiteDatabaseD.insertWithOnConflict("main_event_params", null, contentValues, 5) : SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseD, "main_event_params", null, contentValues, 5)) == -1) {
                zzj().f21443g.c("Failed to insert complex main event (got -1). appId", h0.z(str));
            }
        } catch (SQLiteException e2) {
            zzj().f21443g.a(h0.z(str), "Error storing complex main event. appId", e2);
        }
    }

    public final void a0(String str, String str2) {
        com.google.android.gms.common.internal.c0.f(str);
        com.google.android.gms.common.internal.c0.f(str2);
        v();
        z();
        try {
            SQLiteDatabase sQLiteDatabaseD = D();
            String[] strArr = {str, str2};
            if (sQLiteDatabaseD == null) {
                sQLiteDatabaseD.delete("conditional_properties", "app_id=? and name=?", strArr);
            } else {
                SQLiteInstrumentation.delete(sQLiteDatabaseD, "conditional_properties", "app_id=? and name=?", strArr);
            }
        } catch (SQLiteException e2) {
            zzj().f21443g.d("Error deleting conditional property", h0.z(str), ((f1) this.b).f21422m.g(str2), e2);
        }
    }

    public final void b0(List list) {
        v();
        z();
        com.google.android.gms.common.internal.c0.i(list);
        if (((ArrayList) list).size() == 0) {
            com.google.gson.internal.c.t("Given Integer is zero");
            return;
        }
        if (h0()) {
            String strD = defpackage.w.D("(", TextUtils.join(",", list), ")");
            if (k0("SELECT COUNT(1) FROM queue WHERE rowid IN " + strD + " AND retry_count =  2147483647 LIMIT 1", null) > 0) {
                zzj().f21446j.b("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseD = D();
                String str = "UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN " + strD + " AND (retry_count IS NULL OR retry_count < 2147483647)";
                if (sQLiteDatabaseD == null) {
                    sQLiteDatabaseD.execSQL(str);
                } else {
                    SQLiteInstrumentation.execSQL(sQLiteDatabaseD, str);
                }
            } catch (SQLiteException e2) {
                zzj().f21443g.c("Error incrementing retry count. error", e2);
            }
        }
    }

    public final boolean c0(com.google.android.exoplayer2.source.dash.i iVar, long j2, boolean z) {
        v();
        z();
        String str = (String) iVar.f18297d;
        com.google.android.gms.common.internal.c0.f(str);
        byte[] bArrZzca = w().H(iVar).zzca();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("name", (String) iVar.f18298e);
        contentValues.put("timestamp", Long.valueOf(iVar.b));
        contentValues.put("metadata_fingerprint", Long.valueOf(j2));
        contentValues.put("data", bArrZzca);
        contentValues.put("realtime", Integer.valueOf(z ? 1 : 0));
        try {
            SQLiteDatabase sQLiteDatabaseD = D();
            if ((sQLiteDatabaseD == null ? sQLiteDatabaseD.insert("raw_events", null, contentValues) : SQLiteInstrumentation.insert(sQLiteDatabaseD, "raw_events", null, contentValues)) != -1) {
                return true;
            }
            zzj().f21443g.c("Failed to insert raw event (got -1). appId", h0.z(str));
            return false;
        } catch (SQLiteException e2) {
            zzj().f21443g.a(h0.z(str), "Error storing raw event. appId", e2);
            return false;
        }
    }

    public final boolean d0(zzaf zzafVar) {
        v();
        z();
        String str = zzafVar.f21735a;
        com.google.android.gms.common.internal.c0.i(str);
        if (t0(str, zzafVar.f21736c.b) == null && k0("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str}) >= 1000) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put(FirebaseAnalytics.Param.ORIGIN, zzafVar.b);
        contentValues.put("name", zzafVar.f21736c.b);
        Object objA = zzafVar.f21736c.a();
        com.google.android.gms.common.internal.c0.i(objA);
        Q(contentValues, objA);
        contentValues.put("active", Boolean.valueOf(zzafVar.f21738e));
        contentValues.put("trigger_event_name", zzafVar.f21739f);
        contentValues.put("trigger_timeout", Long.valueOf(zzafVar.f21741h));
        u();
        contentValues.put("timed_out_event", a4.l0(zzafVar.f21740g));
        contentValues.put("creation_timestamp", Long.valueOf(zzafVar.f21737d));
        u();
        contentValues.put("triggered_event", a4.l0(zzafVar.f21742i));
        contentValues.put("triggered_timestamp", Long.valueOf(zzafVar.f21736c.f21753c));
        contentValues.put("time_to_live", Long.valueOf(zzafVar.f21743j));
        u();
        contentValues.put("expired_event", a4.l0(zzafVar.f21744k));
        try {
            SQLiteDatabase sQLiteDatabaseD = D();
            if ((sQLiteDatabaseD == null ? sQLiteDatabaseD.insertWithOnConflict("conditional_properties", null, contentValues, 5) : SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseD, "conditional_properties", null, contentValues, 5)) != -1) {
                return true;
            }
            zzj().f21443g.c("Failed to insert/update conditional user property (got -1)", h0.z(str));
            return true;
        } catch (SQLiteException e2) {
            zzj().f21443g.a(h0.z(str), "Error storing conditional user property", e2);
            return true;
        }
    }

    public final boolean e0(y3 y3Var) {
        String str = y3Var.b;
        v();
        z();
        String str2 = y3Var.f21726a;
        String str3 = y3Var.f21727c;
        if (t0(str2, str3) == null) {
            if (a4.D0(str3)) {
                if (k0("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{str2}) >= Math.max(Math.min(((f1) this.b).f21416g.C(str2, t.I), 100), 25)) {
                    return false;
                }
            } else if (!"_npa".equals(str3) && k0("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{str2, str}) >= 25) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str2);
        contentValues.put(FirebaseAnalytics.Param.ORIGIN, str);
        contentValues.put("name", str3);
        contentValues.put("set_timestamp", Long.valueOf(y3Var.f21728d));
        Q(contentValues, y3Var.f21729e);
        try {
            SQLiteDatabase sQLiteDatabaseD = D();
            if ((sQLiteDatabaseD == null ? sQLiteDatabaseD.insertWithOnConflict("user_attributes", null, contentValues, 5) : SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseD, "user_attributes", null, contentValues, 5)) != -1) {
                return true;
            }
            zzj().f21443g.c("Failed to insert/update user property (got -1). appId", h0.z(str2));
            return true;
        } catch (SQLiteException e2) {
            zzj().f21443g.a(h0.z(str2), "Error storing user property. appId", e2);
            return true;
        }
    }

    public final boolean f0(String str, int i2, zzfn.zzb zzbVar) {
        z();
        v();
        com.google.android.gms.common.internal.c0.f(str);
        com.google.android.gms.common.internal.c0.i(zzbVar);
        if (zzbVar.zzf().isEmpty()) {
            zzj().f21446j.d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", h0.z(str), Integer.valueOf(i2), String.valueOf(zzbVar.zzl() ? Integer.valueOf(zzbVar.zzb()) : null));
            return false;
        }
        byte[] bArrZzca = zzbVar.zzca();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i2));
        contentValues.put("filter_id", zzbVar.zzl() ? Integer.valueOf(zzbVar.zzb()) : null);
        contentValues.put("event_name", zzbVar.zzf());
        contentValues.put("session_scoped", zzbVar.zzm() ? Boolean.valueOf(zzbVar.zzj()) : null);
        contentValues.put("data", bArrZzca);
        try {
            SQLiteDatabase sQLiteDatabaseD = D();
            if ((sQLiteDatabaseD == null ? sQLiteDatabaseD.insertWithOnConflict("event_filters", null, contentValues, 5) : SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseD, "event_filters", null, contentValues, 5)) != -1) {
                return true;
            }
            zzj().f21443g.c("Failed to insert event filter (got -1). appId", h0.z(str));
            return true;
        } catch (SQLiteException e2) {
            zzj().f21443g.a(h0.z(str), "Error storing event filter. appId", e2);
            return false;
        }
    }

    public final boolean g0(String str, int i2, zzfn.zze zzeVar) {
        z();
        v();
        com.google.android.gms.common.internal.c0.f(str);
        com.google.android.gms.common.internal.c0.i(zzeVar);
        if (zzeVar.zze().isEmpty()) {
            zzj().f21446j.d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", h0.z(str), Integer.valueOf(i2), String.valueOf(zzeVar.zzi() ? Integer.valueOf(zzeVar.zza()) : null));
            return false;
        }
        byte[] bArrZzca = zzeVar.zzca();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i2));
        contentValues.put("filter_id", zzeVar.zzi() ? Integer.valueOf(zzeVar.zza()) : null);
        contentValues.put("property_name", zzeVar.zze());
        contentValues.put("session_scoped", zzeVar.zzj() ? Boolean.valueOf(zzeVar.zzh()) : null);
        contentValues.put("data", bArrZzca);
        try {
            SQLiteDatabase sQLiteDatabaseD = D();
            if ((sQLiteDatabaseD == null ? sQLiteDatabaseD.insertWithOnConflict("property_filters", null, contentValues, 5) : SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseD, "property_filters", null, contentValues, 5)) != -1) {
                return true;
            }
            zzj().f21443g.c("Failed to insert property filter (got -1). appId", h0.z(str));
            return false;
        } catch (SQLiteException e2) {
            zzj().f21443g.a(h0.z(str), "Error storing property filter. appId", e2);
            return false;
        }
    }

    public final boolean h0() {
        return ((f1) this.b).f21411a.getDatabasePath("google_app_measurement.db").exists();
    }

    public final String i0() {
        ((f1) this.b).n.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        zznt zzntVar = zznt.GOOGLE_SIGNAL;
        int iZza = zzntVar.zza();
        long jLongValue = ((Long) t.F.a(null)).longValue();
        StringBuilder sb = new StringBuilder("(upload_type = ");
        sb.append(iZza);
        sb.append(" AND (ABS(creation_timestamp - ");
        sb.append(jCurrentTimeMillis);
        String strK = androidx.compose.ui.unit.a.k(jLongValue, ") <= CAST(", " AS INTEGER)))", sb);
        int iZza2 = zzntVar.zza();
        long jK = f.K();
        StringBuilder sb2 = new StringBuilder("(upload_type != ");
        sb2.append(iZza2);
        sb2.append(" AND (ABS(creation_timestamp - ");
        sb2.append(jCurrentTimeMillis);
        return androidx.camera.camera2.internal.l.q("app_id=? AND (", strK, " OR", androidx.compose.ui.unit.a.k(jK, ") <= CAST(", " AS INTEGER)))", sb2), ")");
    }

    public final long j0(String str) {
        com.google.android.gms.common.internal.c0.f(str);
        com.google.android.gms.common.internal.c0.f("first_open_count");
        v();
        z();
        SQLiteDatabase sQLiteDatabaseD = D();
        sQLiteDatabaseD.beginTransaction();
        long j2 = 0;
        try {
            try {
                long jH = H("select first_open_count from app2 where app_id=?", new String[]{str}, -1L);
                if (jH == -1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put("first_open_count", (Integer) 0);
                    contentValues.put("previous_install_count", (Integer) 0);
                    if (SQLiteInstrumentation.insertWithOnConflict(sQLiteDatabaseD, "app2", null, contentValues, 5) == -1) {
                        zzj().f21443g.a(h0.z(str), "Failed to insert column (got -1). appId", "first_open_count");
                        return -1L;
                    }
                    jH = 0;
                    zzj().f21443g.d("Error inserting column. appId", h0.z(str), "first_open_count", e);
                    return j2;
                }
                try {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", str);
                    contentValues2.put("first_open_count", Long.valueOf(1 + jH));
                    if (SQLiteInstrumentation.update(sQLiteDatabaseD, "app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                        zzj().f21443g.a(h0.z(str), "Failed to update column (got 0). appId", "first_open_count");
                        return -1L;
                    }
                    sQLiteDatabaseD.setTransactionSuccessful();
                    return jH;
                } catch (SQLiteException e2) {
                    e = e2;
                    j2 = jH;
                }
            } catch (SQLiteException e3) {
                e = e3;
            }
        } finally {
            sQLiteDatabaseD.endTransaction();
        }
    }

    public final long k0(String str, String[] strArr) {
        SQLiteDatabase sQLiteDatabaseD = D();
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = sQLiteDatabaseD == null ? sQLiteDatabaseD.rawQuery(str, strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabaseD, str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j2 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j2;
            } catch (SQLiteException e2) {
                zzj().f21443g.a(str, "Database error", e2);
                throw e2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0109  */
    public final List l0(String str, String str2, String str3) {
        i iVar;
        String string;
        com.google.android.gms.common.internal.c0.f(str);
        v();
        z();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                ArrayList arrayList2 = new ArrayList(3);
                String str4 = str;
                arrayList2.add(str4);
                StringBuilder sb = new StringBuilder("app_id=?");
                if (TextUtils.isEmpty(str2)) {
                    string = str2;
                } else {
                    string = str2;
                    try {
                        arrayList2.add(string);
                        sb.append(" and origin=?");
                    } catch (SQLiteException e2) {
                        e = e2;
                        iVar = this;
                        iVar.zzj().f21443g.d("(2)Error querying user properties", h0.z(str), string, e);
                        List list = Collections.EMPTY_LIST;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return list;
                    }
                }
                if (!TextUtils.isEmpty(str3)) {
                    arrayList2.add(str3 + ComposeSessionReplayConstants.Masking.MASK_CHARACTER);
                    sb.append(" and name glob ?");
                }
                String[] strArr = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
                SQLiteDatabase sQLiteDatabaseD = D();
                String[] strArr2 = {"name", "set_timestamp", "value", FirebaseAnalytics.Param.ORIGIN};
                String string2 = sb.toString();
                cursorQuery = sQLiteDatabaseD == null ? sQLiteDatabaseD.query("user_attributes", strArr2, string2, strArr, null, null, "rowid", "1001") : SQLiteInstrumentation.query(sQLiteDatabaseD, "user_attributes", strArr2, string2, strArr, null, null, "rowid", "1001");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (arrayList.size() < 1000) {
                    String string3 = cursorQuery.getString(0);
                    long j2 = cursorQuery.getLong(1);
                    iVar = this;
                    try {
                        Object objJ = iVar.J(cursorQuery, 2);
                        string = cursorQuery.getString(3);
                        if (objJ == null) {
                            iVar.zzj().f21443g.d("(2)Read invalid user property value, ignoring it", h0.z(str4), string, str3);
                        } else {
                            arrayList.add(new y3(str4, string, string3, j2, objJ));
                        }
                        if (!cursorQuery.moveToNext()) {
                            cursorQuery.close();
                            return arrayList;
                        }
                        str4 = str;
                    } catch (SQLiteException e3) {
                        e = e3;
                        iVar.zzj().f21443g.d("(2)Error querying user properties", h0.z(str), string, e);
                        List list2 = Collections.EMPTY_LIST;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return list2;
                    }
                }
                zzj().f21443g.c("Read more than the max allowed user properties, ignoring excess", 1000);
                cursorQuery.close();
                return arrayList;
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (SQLiteException e4) {
            e = e4;
            iVar = this;
            string = str2;
        }
    }

    public final void m0(String str, q1 q1Var) {
        com.google.android.gms.common.internal.c0.i(str);
        com.google.android.gms.common.internal.c0.i(q1Var);
        v();
        z();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", q1Var.o());
        contentValues.put("consent_source", Integer.valueOf(q1Var.b));
        P(contentValues);
    }

    public final void n0(String str, ArrayList arrayList) {
        com.google.android.gms.common.internal.c0.f(str);
        z();
        v();
        SQLiteDatabase sQLiteDatabaseD = D();
        try {
            long jK0 = k0("select count(1) from audience_filter_values where app_id=?", new String[]{str});
            int iMax = Math.max(0, Math.min(2000, ((f1) this.b).f21416g.C(str, t.H)));
            if (jK0 <= iMax) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                Integer num = (Integer) arrayList.get(i2);
                if (num == null) {
                    return;
                }
                arrayList2.add(Integer.toString(num.intValue()));
            }
            String strD = defpackage.w.D("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ", defpackage.w.D("(", TextUtils.join(",", arrayList2), ")"), " order by rowid desc limit -1 offset ?)");
            String[] strArr = {str, Integer.toString(iMax)};
            if (sQLiteDatabaseD == null) {
                sQLiteDatabaseD.delete("audience_filter_values", strD, strArr);
            } else {
                SQLiteInstrumentation.delete(sQLiteDatabaseD, "audience_filter_values", strD, strArr);
            }
        } catch (SQLiteException e2) {
            zzj().f21443g.a(h0.z(str), "Database error querying filters. appId", e2);
        }
    }

    public final long o0(String str) {
        com.google.android.gms.common.internal.c0.f(str);
        v();
        z();
        return H("select first_open_count from app2 where app_id=?", new String[]{str}, -1L);
    }

    public final long p0(String str) {
        com.google.android.gms.common.internal.c0.f(str);
        return H("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0127  */
    public final zzaf q0(String str, String str2) throws Throwable {
        String str3;
        Cursor cursorQuery;
        f1 f1Var = (f1) this.b;
        com.google.android.gms.common.internal.c0.f(str);
        com.google.android.gms.common.internal.c0.f(str2);
        v();
        z();
        Cursor cursor = null;
        try {
            SQLiteDatabase sQLiteDatabaseD = D();
            String[] strArr = {FirebaseAnalytics.Param.ORIGIN, "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"};
            String[] strArr2 = {str, str2};
            cursorQuery = sQLiteDatabaseD == null ? sQLiteDatabaseD.query("conditional_properties", strArr, "app_id=? and name=?", strArr2, null, null, null) : SQLiteInstrumentation.query(sQLiteDatabaseD, "conditional_properties", strArr, "app_id=? and name=?", strArr2, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    String string = cursorQuery.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    String str4 = string;
                    Object objJ = J(cursorQuery, 1);
                    boolean z = cursorQuery.getInt(2) != 0;
                    String string2 = cursorQuery.getString(3);
                    long j2 = cursorQuery.getLong(4);
                    x3 x3VarW = w();
                    byte[] blob = cursorQuery.getBlob(5);
                    Parcelable.Creator<zzbh> creator = zzbh.CREATOR;
                    str3 = str2;
                    try {
                        zzaf zzafVar = new zzaf(str, str4, new zzok(cursorQuery.getLong(8), objJ, str3, str4), cursorQuery.getLong(6), z, string2, (zzbh) x3VarW.G(blob, creator), j2, (zzbh) w().G(cursorQuery.getBlob(7), creator), cursorQuery.getLong(9), (zzbh) w().G(cursorQuery.getBlob(10), creator));
                        if (cursorQuery.moveToNext()) {
                            zzj().f21443g.a(h0.z(str), "Got multiple records for conditional property, expected one", f1Var.f21422m.g(str3));
                        }
                        cursorQuery.close();
                        return zzafVar;
                    } catch (SQLiteException e2) {
                        e = e2;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e3) {
                e = e3;
                str3 = str2;
            }
        } catch (SQLiteException e4) {
            e = e4;
            str3 = str2;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        zzj().f21443g.d("Error querying conditional property", h0.z(str), f1Var.f21422m.g(str3), e);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0136  */
    /* JADX WARN: Multi-variable type inference failed */
    public final r r0(String str, String str2, String str3) {
        Cursor cursorQuery;
        Boolean boolValueOf;
        com.google.android.gms.common.internal.c0.f(str2);
        com.google.android.gms.common.internal.c0.f(str3);
        v();
        z();
        ArrayList arrayList = new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count"));
        SQLiteCursor sQLiteCursor = 0;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseD = D();
                String[] strArr = (String[]) arrayList.toArray(new String[0]);
                String[] strArr2 = {str2, str3};
                cursorQuery = sQLiteDatabaseD == null ? sQLiteDatabaseD.query(str, strArr, "app_id=? and name=?", strArr2, null, null, null) : SQLiteInstrumentation.query(sQLiteDatabaseD, str, strArr, "app_id=? and name=?", strArr2, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    long j2 = cursorQuery.getLong(0);
                    long j3 = cursorQuery.getLong(1);
                    long j4 = cursorQuery.getLong(2);
                    long j5 = cursorQuery.isNull(3) ? 0L : cursorQuery.getLong(3);
                    Long lValueOf = cursorQuery.isNull(4) ? null : Long.valueOf(cursorQuery.getLong(4));
                    Long lValueOf2 = cursorQuery.isNull(5) ? null : Long.valueOf(cursorQuery.getLong(5));
                    Long lValueOf3 = cursorQuery.isNull(6) ? null : Long.valueOf(cursorQuery.getLong(6));
                    if (cursorQuery.isNull(7)) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(cursorQuery.getLong(7) == 1);
                    }
                    r rVar = new r(str2, str3, j2, j3, cursorQuery.isNull(8) ? 0L : cursorQuery.getLong(8), j4, j5, lValueOf, lValueOf2, lValueOf3, boolValueOf);
                    if (cursorQuery.moveToNext()) {
                        zzj().f21443g.c("Got multiple records for event aggregates, expected one. appId", h0.z(str2));
                    }
                    cursorQuery.close();
                    return rVar;
                } catch (SQLiteException e2) {
                    e = e2;
                    zzj().f21443g.d("Error querying events. appId", h0.z(str2), ((f1) this.b).f21422m.c(str3), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                sQLiteCursor = "current_bundle_count";
                if (sQLiteCursor != 0) {
                    sQLiteCursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (sQLiteCursor != 0) {
                sQLiteCursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:164:0x0465  */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x00c3: MOVE (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:196), block:B:23:0x00c3 */
    public final t0 s0(String str) {
        Cursor cursorQuery;
        Cursor cursor;
        Boolean boolValueOf;
        f1 f1Var = (f1) this.b;
        u3 u3Var = this.f21537c;
        com.google.android.gms.common.internal.c0.f(str);
        v();
        z();
        Cursor cursor2 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseD = D();
                String[] strArr = {"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id", "session_stitching_token", "sgtm_upload_enabled", "target_os_version", "session_stitching_token_hash", "ad_services_version", "unmatched_first_open_without_ad_id", "npa_metadata_value", "attribution_eligibility_status", "sgtm_preview_key", "dma_consent_state", "daily_realtime_dcu_count", "bundle_delivery_index", "serialized_npa_metadata", "unmatched_pfo", "unmatched_uwa", "ad_campaign_info"};
                String[] strArr2 = {str};
                cursorQuery = sQLiteDatabaseD == null ? sQLiteDatabaseD.query("apps", strArr, "app_id=?", strArr2, null, null, null) : SQLiteInstrumentation.query(sQLiteDatabaseD, "apps", strArr, "app_id=?", strArr2, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    t0 t0Var = new t0(u3Var.f21669l, str);
                    f1 f1Var2 = t0Var.f21634a;
                    if (!zzpd.zza() || !f1Var.f21416g.I(null, t.b1) || u3Var.C(str).i(zzjc$zza.ANALYTICS_STORAGE)) {
                        t0Var.s(cursorQuery.getString(0));
                    }
                    boolean z = true;
                    t0Var.D(cursorQuery.getString(1));
                    if (!zzpd.zza() || !f1Var.f21416g.I(null, t.b1) || u3Var.C(str).i(zzjc$zza.AD_STORAGE)) {
                        t0Var.H(cursorQuery.getString(2));
                    }
                    t0Var.R(cursorQuery.getLong(3));
                    t0Var.S(cursorQuery.getLong(4));
                    t0Var.Q(cursorQuery.getLong(5));
                    t0Var.y(cursorQuery.getString(6));
                    t0Var.w(cursorQuery.getString(7));
                    t0Var.N(cursorQuery.getLong(8));
                    t0Var.K(cursorQuery.getLong(9));
                    t0Var.t(cursorQuery.isNull(10) || cursorQuery.getInt(10) != 0);
                    t0Var.J(cursorQuery.getLong(11));
                    t0Var.G(cursorQuery.getLong(12));
                    t0Var.E(cursorQuery.getLong(13));
                    t0Var.A(cursorQuery.getLong(14));
                    t0Var.x(cursorQuery.getLong(15));
                    t0Var.M(cursorQuery.getLong(16));
                    t0Var.r(cursorQuery.isNull(17) ? -2147483648L : cursorQuery.getInt(17));
                    t0Var.B(cursorQuery.getString(18));
                    t0Var.C(cursorQuery.getLong(19));
                    t0Var.I(cursorQuery.getLong(20));
                    t0Var.F(cursorQuery.getString(21));
                    boolean z2 = cursorQuery.isNull(23) || cursorQuery.getInt(23) != 0;
                    a1 a1Var = f1Var2.f21419j;
                    f1.d(a1Var);
                    a1Var.v();
                    t0Var.Q |= t0Var.p != z2;
                    t0Var.p = z2;
                    t0Var.b(cursorQuery.getString(24));
                    t0Var.L(cursorQuery.isNull(25) ? 0L : cursorQuery.getLong(25));
                    if (!cursorQuery.isNull(26)) {
                        t0Var.c(Arrays.asList(cursorQuery.getString(26).split(",", -1)));
                    }
                    if (!zzpd.zza() || !f1Var.f21416g.I(null, t.b1) || u3Var.C(str).i(zzjc$zza.ANALYTICS_STORAGE)) {
                        String string = cursorQuery.getString(28);
                        a1 a1Var2 = f1Var2.f21419j;
                        f1.d(a1Var2);
                        a1Var2.v();
                        t0Var.Q |= !Objects.equals(t0Var.u, string);
                        t0Var.u = string;
                    }
                    if (zzrw.zza() && f1Var.f21416g.I(null, t.v0)) {
                        u();
                        if (a4.z0(str)) {
                            boolean z3 = (cursorQuery.isNull(29) || cursorQuery.getInt(29) == 0) ? false : true;
                            a1 a1Var3 = f1Var2.f21419j;
                            f1.d(a1Var3);
                            a1Var3.v();
                            t0Var.Q |= t0Var.v != z3;
                            t0Var.v = z3;
                            t0Var.P(cursorQuery.getLong(39));
                            if (f1Var.f21416g.I(null, t.w0)) {
                                String string2 = cursorQuery.getString(36);
                                a1 a1Var4 = f1Var2.f21419j;
                                f1.d(a1Var4);
                                a1Var4.v();
                                t0Var.Q |= t0Var.D != string2;
                                t0Var.D = string2;
                            }
                        }
                    }
                    t0Var.U(cursorQuery.getLong(30));
                    t0Var.T(cursorQuery.getLong(31));
                    if (zzrl.zza() && f1Var.f21416g.I(str, t.F0)) {
                        int i2 = cursorQuery.getInt(32);
                        a1 a1Var5 = f1Var2.f21419j;
                        f1.d(a1Var5);
                        a1Var5.v();
                        t0Var.Q |= t0Var.y != i2;
                        t0Var.y = i2;
                        t0Var.v(cursorQuery.getLong(35));
                    }
                    if (zzpo.zza() && f1Var.f21416g.I(str, t.Q0)) {
                        boolean z4 = (cursorQuery.isNull(33) || cursorQuery.getInt(33) == 0) ? false : true;
                        a1 a1Var6 = f1Var2.f21419j;
                        f1.d(a1Var6);
                        a1Var6.v();
                        t0Var.Q |= t0Var.z != z4;
                        t0Var.z = z4;
                    }
                    if (cursorQuery.isNull(34)) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(cursorQuery.getInt(34) != 0);
                    }
                    a1 a1Var7 = f1Var2.f21419j;
                    f1.d(a1Var7);
                    a1Var7.v();
                    t0Var.Q |= !Objects.equals(t0Var.r, boolValueOf);
                    t0Var.r = boolValueOf;
                    t0Var.u(cursorQuery.getInt(37));
                    t0Var.q(cursorQuery.getInt(38));
                    if (zzox.zza() && f1Var.f21416g.I(str, t.V0)) {
                        String string3 = cursorQuery.getString(40);
                        if (string3 == null) {
                            string3 = "";
                        }
                        a1 a1Var8 = f1Var2.f21419j;
                        f1.d(a1Var8);
                        a1Var8.v();
                        t0Var.Q |= t0Var.H != string3;
                        t0Var.H = string3;
                    }
                    if (f1Var.f21416g.I(null, t.Y0)) {
                        if (!cursorQuery.isNull(41)) {
                            Long lValueOf = Long.valueOf(cursorQuery.getLong(41));
                            a1 a1Var9 = f1Var2.f21419j;
                            f1.d(a1Var9);
                            a1Var9.v();
                            t0Var.Q |= !Objects.equals(t0Var.A, lValueOf);
                            t0Var.A = lValueOf;
                        }
                        if (!cursorQuery.isNull(42)) {
                            Long lValueOf2 = Long.valueOf(cursorQuery.getLong(42));
                            a1 a1Var10 = f1Var2.f21419j;
                            f1.d(a1Var10);
                            a1Var10.v();
                            t0Var.Q |= !Objects.equals(t0Var.B, lValueOf2);
                            t0Var.B = lValueOf2;
                        }
                    }
                    if (zzqn.zza() && f1Var.f21416g.I(str, t.S0)) {
                        byte[] blob = cursorQuery.getBlob(43);
                        a1 a1Var11 = f1Var2.f21419j;
                        f1.d(a1Var11);
                        a1Var11.v();
                        boolean z5 = t0Var.Q;
                        if (t0Var.I == blob) {
                            z = false;
                        }
                        t0Var.Q = z5 | z;
                        t0Var.I = blob;
                    }
                    a1 a1Var12 = f1Var2.f21419j;
                    f1.d(a1Var12);
                    a1Var12.v();
                    t0Var.Q = false;
                    if (cursorQuery.moveToNext()) {
                        zzj().f21443g.c("Got multiple records for app, expected one. appId", h0.z(str));
                    }
                    cursorQuery.close();
                    return t0Var;
                } catch (SQLiteException e2) {
                    e = e2;
                    zzj().f21443g.a(h0.z(str), "Error querying app. appId", e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:49:? A[SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x007a: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]) (LINE:123), block:B:30:0x0079 */
    public final y3 t0(String str, String str2) {
        Throwable th;
        String str3;
        String str4;
        Cursor cursorQuery;
        Cursor cursor;
        com.google.android.gms.common.internal.c0.f(str);
        com.google.android.gms.common.internal.c0.f(str2);
        v();
        z();
        Cursor cursor2 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseD = D();
                String[] strArr = {"set_timestamp", "value", FirebaseAnalytics.Param.ORIGIN};
                String[] strArr2 = {str, str2};
                cursorQuery = sQLiteDatabaseD == null ? sQLiteDatabaseD.query("user_attributes", strArr, "app_id=? and name=?", strArr2, null, null, null) : SQLiteInstrumentation.query(sQLiteDatabaseD, "user_attributes", strArr, "app_id=? and name=?", strArr2, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    long j2 = cursorQuery.getLong(0);
                    Object objJ = J(cursorQuery, 1);
                    if (objJ == null) {
                        cursorQuery.close();
                        return null;
                    }
                    str3 = str;
                    str4 = str2;
                    try {
                        y3 y3Var = new y3(str3, cursorQuery.getString(2), str4, j2, objJ);
                        if (cursorQuery.moveToNext()) {
                            zzj().f21443g.c("Got multiple records for user property, expected one. appId", h0.z(str3));
                        }
                        cursorQuery.close();
                        return y3Var;
                    } catch (SQLiteException e2) {
                        e = e2;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                    str3 = str;
                    str4 = str2;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursor;
                if (cursor2 != null) {
                    throw th;
                }
                cursor2.close();
                throw th;
            }
        } catch (SQLiteException e4) {
            e = e4;
            str3 = str;
            str4 = str2;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor2 != null) {
                throw th;
            }
            cursor2.close();
            throw th;
        }
        zzj().f21443g.d("Error querying user property. appId", h0.z(str3), ((f1) this.b).f21422m.g(str4), e);
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    public final q1 u0(String str) {
        com.google.android.gms.common.internal.c0.i(str);
        v();
        z();
        return q1.e(100, L("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", new String[]{str}));
    }

    public final void v0(String str, String str2) {
        com.google.android.gms.common.internal.c0.f(str);
        com.google.android.gms.common.internal.c0.f(str2);
        v();
        z();
        try {
            SQLiteDatabase sQLiteDatabaseD = D();
            String[] strArr = {str, str2};
            if (sQLiteDatabaseD == null) {
                sQLiteDatabaseD.delete("user_attributes", "app_id=? and name=?", strArr);
            } else {
                SQLiteInstrumentation.delete(sQLiteDatabaseD, "user_attributes", "app_id=? and name=?", strArr);
            }
        } catch (SQLiteException e2) {
            zzj().f21443g.d("Error deleting user property. appId", h0.z(str), ((f1) this.b).f21422m.g(str2), e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006d  */
    public final q1 w0(String str) {
        Cursor cursor;
        com.google.android.gms.common.internal.c0.i(str);
        v();
        z();
        String[] strArr = {str};
        Cursor cursor2 = null;
        q1VarE = null;
        q1VarE = null;
        q1 q1VarE = null;
        try {
            SQLiteDatabase sQLiteDatabaseD = D();
            Cursor cursorRawQuery = sQLiteDatabaseD == null ? sQLiteDatabaseD.rawQuery("select consent_state, consent_source from consent_settings where app_id=? limit 1;", strArr) : SQLiteInstrumentation.rawQuery(sQLiteDatabaseD, "select consent_state, consent_source from consent_settings where app_id=? limit 1;", strArr);
            try {
                if (cursorRawQuery.moveToFirst()) {
                    q1VarE = q1.e(cursorRawQuery.getInt(1), cursorRawQuery.getString(0));
                    cursorRawQuery.close();
                } else {
                    zzj().o.b("No data found");
                    cursorRawQuery.close();
                }
            } catch (SQLiteException e2) {
                cursor = cursorRawQuery;
                e = e2;
                try {
                    zzj().f21443g.c("Error querying database.", e);
                    if (cursor != null) {
                        cursor.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor2 = cursor;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursorRawQuery;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
        }
        return q1VarE == null ? q1.f21574c : q1VarE;
    }

    public final void x0(String str, String str2) {
        com.google.android.gms.common.internal.c0.f(str2);
        v();
        z();
        try {
            SQLiteDatabase sQLiteDatabaseD = D();
            String[] strArr = {str2};
            if (sQLiteDatabaseD == null) {
                sQLiteDatabaseD.delete(str, "app_id=?", strArr);
            } else {
                SQLiteInstrumentation.delete(sQLiteDatabaseD, str, "app_id=?", strArr);
            }
        } catch (SQLiteException e2) {
            zzj().f21443g.a(h0.z(str2), "Error deleting snapshot. appId", e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:0x016a  */
    /* JADX WARN: Code duplicated, block: B:76:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public final w3 y0(String str) throws Throwable {
        Throwable th;
        Cursor cursorQuery;
        a0 a0Var;
        com.google.android.gms.common.internal.c0.f(str);
        v();
        z();
        ?? r1 = 0;
        if (zzrw.zza()) {
            f fVar = ((f1) this.b).f21416g;
            a0Var = t.y0;
            if (fVar.I(null, a0Var)) {
            }
            return null;
        }
        try {
            try {
                SQLiteDatabase sQLiteDatabaseD = D();
                String[] strArr = {"rowId", "app_id", "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count"};
                String strI0 = i0();
                String[] strArr2 = {str};
                cursorQuery = sQLiteDatabaseD == null ? sQLiteDatabaseD.query("upload_queue", strArr, strI0, strArr2, null, null, "creation_timestamp ASC", "1") : SQLiteInstrumentation.query(sQLiteDatabaseD, "upload_queue", strArr, strI0, strArr2, null, null, "creation_timestamp ASC", "1");
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    String string = cursorQuery.getString(3);
                    if (TextUtils.isEmpty(string)) {
                        zzj().n.b("Upload uri is null or empty. Destination is unknown. Dropping batch. ");
                        cursorQuery.close();
                        return null;
                    }
                    try {
                        zzgn.zzj.zza zzaVar = (zzgn.zzj.zza) x3.J(zzgn.zzj.zzb(), cursorQuery.getBlob(2));
                        zznt zzntVar = zznt.values()[cursorQuery.getInt(5)];
                        if (zzntVar == zznt.SGTM || zzntVar == zznt.GOOGLE_ANALYTICS) {
                            if (cursorQuery.getInt(6) > 0) {
                                ArrayList arrayList = new ArrayList();
                                Iterator<zzgn.zzk> it = zzaVar.zzd().iterator();
                                while (it.hasNext()) {
                                    zzgn.zzk.zza zzaVarZzcd = it.next().zzcd();
                                    zzaVarZzcd.zzi(cursorQuery.getInt(6));
                                    arrayList.add((zzgn.zzk) ((zzlc) zzaVarZzcd.zzai()));
                                }
                                zzaVar.zzb();
                                zzaVar.zza(arrayList);
                            }
                        }
                        HashMap map = new HashMap();
                        String string2 = cursorQuery.getString(4);
                        if (string2 != null) {
                            for (String str2 : string2.split("\r\n")) {
                                if (str2.isEmpty()) {
                                    break;
                                }
                                String[] strArrSplit = str2.split("=", 2);
                                if (strArrSplit.length != 2) {
                                    zzj().f21443g.c("Invalid upload header: ", str2);
                                    break;
                                }
                                map.put(strArrSplit[0], strArrSplit[1]);
                            }
                        }
                        long j2 = cursorQuery.getLong(0);
                        zzgn.zzj zzjVar = (zzgn.zzj) ((zzlc) zzaVar.zzai());
                        w3 w3Var = new w3();
                        w3Var.f21702a = j2;
                        w3Var.b = zzjVar;
                        w3Var.f21703c = string;
                        w3Var.f21704d = map;
                        cursorQuery.close();
                        return w3Var;
                    } catch (IOException e2) {
                        zzj().f21443g.a(str, "Failed to queued MeasurementBatch from upload_queue. appId", e2);
                        cursorQuery.close();
                        return null;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                    zzj().f21443g.a(str, "Error to querying MeasurementBatch from upload_queue. appId", e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                r1 = a0Var;
                if (r1 != 0) {
                    throw th;
                }
                r1.close();
                throw th;
            }
        } catch (SQLiteException e4) {
            e = e4;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (r1 != 0) {
                throw th;
            }
            r1.close();
            throw th;
        }
    }

    public final List z0(String str) {
        String str2;
        com.google.android.gms.common.internal.c0.f(str);
        v();
        z();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseD = D();
                String[] strArr = {"name", FirebaseAnalytics.Param.ORIGIN, "set_timestamp", "value"};
                String[] strArr2 = {str};
                cursorQuery = sQLiteDatabaseD == null ? sQLiteDatabaseD.query("user_attributes", strArr, "app_id=?", strArr2, null, null, "rowid", "1000") : SQLiteInstrumentation.query(sQLiteDatabaseD, "user_attributes", strArr, "app_id=?", strArr2, null, null, "rowid", "1000");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (true) {
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    if (string2 == null) {
                        string2 = "";
                    }
                    String str3 = string2;
                    long j2 = cursorQuery.getLong(2);
                    Object objJ = J(cursorQuery, 3);
                    if (objJ == null) {
                        zzj().f21443g.c("Read invalid user property value, ignoring it. appId", h0.z(str));
                        str2 = str;
                    } else {
                        str2 = str;
                        arrayList.add(new y3(str2, str3, string, j2, objJ));
                    }
                    try {
                        if (!cursorQuery.moveToNext()) {
                            cursorQuery.close();
                            return arrayList;
                        }
                        str = str2;
                    } catch (SQLiteException e2) {
                        e = e2;
                    }
                }
            } catch (SQLiteException e3) {
                e = e3;
                str2 = str;
            }
        } catch (Throwable th) {
            if (cursorQuery == null) {
                throw th;
            }
            cursorQuery.close();
            throw th;
        }
        zzj().f21443g.a(h0.z(str2), "Error querying user properties. appId", e);
        List list = Collections.EMPTY_LIST;
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return list;
    }
}
