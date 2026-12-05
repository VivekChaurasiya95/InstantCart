package com.google.android.gms.measurement.internal;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzcf;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.newrelic.agent.android.instrumentation.SQLiteInstrumentation;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Collections;
import java.util.HashSet;

/* JADX INFO: loaded from: classes4.dex */
public abstract class s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f21614a = {"ad_activeview", "ad_click", "ad_exposure", "ad_query", "ad_reward", "adunit_exposure", "app_clear_data", "app_exception", "app_remove", "app_store_refund", "app_store_subscription_cancel", "app_store_subscription_convert", "app_store_subscription_renew", "app_upgrade", "app_update", "ga_campaign", "error", "first_open", "first_visit", "in_app_purchase", "notification_dismiss", "notification_foreground", "notification_open", "notification_receive", "os_update", "session_start", "session_start_with_rollout", "user_engagement", FirebaseAnalytics.Event.AD_IMPRESSION, FirebaseAnalytics.Event.SCREEN_VIEW, "ga_extra_parameter", "app_background", "firebase_campaign"};
    public static final String[] b = {FirebaseAnalytics.Event.AD_IMPRESSION};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f21615c = {"_aa", "_ac", "_xa", "_aq", "_ar", "_xu", "_cd", "_ae", "_ui", "app_store_refund", "app_store_subscription_cancel", "app_store_subscription_convert", "app_store_subscription_renew", "_ug", "_au", Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN, "_err", "_f", "_v", "_iap", Constants.ScionAnalytics.EVENT_NOTIFICATION_DISMISS, Constants.ScionAnalytics.EVENT_NOTIFICATION_FOREGROUND, Constants.ScionAnalytics.EVENT_NOTIFICATION_OPEN, Constants.ScionAnalytics.EVENT_NOTIFICATION_RECEIVE, "_ou", "_s", "_ssr", "_e", "_ai", "_vs", "_ep", "_ab", Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f21616d = {FirebaseAnalytics.Event.PURCHASE, FirebaseAnalytics.Event.REFUND, FirebaseAnalytics.Event.ADD_PAYMENT_INFO, FirebaseAnalytics.Event.ADD_SHIPPING_INFO, FirebaseAnalytics.Event.ADD_TO_CART, FirebaseAnalytics.Event.ADD_TO_WISHLIST, FirebaseAnalytics.Event.BEGIN_CHECKOUT, FirebaseAnalytics.Event.REMOVE_FROM_CART, FirebaseAnalytics.Event.SELECT_ITEM, FirebaseAnalytics.Event.SELECT_PROMOTION, FirebaseAnalytics.Event.VIEW_CART, FirebaseAnalytics.Event.VIEW_ITEM, FirebaseAnalytics.Event.VIEW_ITEM_LIST, FirebaseAnalytics.Event.VIEW_PROMOTION, "ecommerce_purchase", "purchase_refund", "set_checkout_option", "checkout_progress", FirebaseAnalytics.Event.SELECT_CONTENT, FirebaseAnalytics.Event.VIEW_SEARCH_RESULTS};

    public static Object a(Bundle bundle, String str, Class cls, Object obj) {
        Object obj2 = bundle.get(str);
        if (obj2 == null) {
            return obj;
        }
        if (cls.isAssignableFrom(obj2.getClass())) {
            return obj2;
        }
        String canonicalName = cls.getCanonicalName();
        defpackage.e.f(androidx.camera.camera2.internal.l.v(defpackage.w.w("Invalid conditional user property field type. '", str, "' expected [", canonicalName, "] but was ["), obj2.getClass().getCanonicalName(), "]"));
        return null;
    }

    public static Object b(Object obj) {
        ObjectInputStream objectInputStream;
        ObjectOutputStream objectOutputStream;
        try {
            if (obj == null) {
                return null;
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    objectOutputStream.writeObject(obj);
                    objectOutputStream.flush();
                    objectInputStream = new ObjectInputStream(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
                    try {
                        Object object = objectInputStream.readObject();
                        objectOutputStream.close();
                        objectInputStream.close();
                        return object;
                    } catch (Throwable th) {
                        th = th;
                        if (objectOutputStream != null) {
                            objectOutputStream.close();
                        }
                        if (objectInputStream != null) {
                            objectInputStream.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    objectInputStream = null;
                }
            } catch (Throwable th3) {
                th = th3;
                objectInputStream = null;
                objectOutputStream = null;
            }
        } catch (IOException | ClassNotFoundException unused) {
            return null;
        }
    }

    public static String c(String str) {
        return d(str, f21615c, f21614a);
    }

    public static String d(String str, String[] strArr, String[] strArr2) {
        int iMin = Math.min(strArr.length, strArr2.length);
        for (int i2 = 0; i2 < iMin; i2++) {
            String str2 = strArr[i2];
            if ((str == null && str2 == null) ? true : str == null ? false : str.equals(str2)) {
                return strArr2[i2];
            }
        }
        return null;
    }

    public static void e(Bundle bundle, Object obj) {
        if (obj instanceof Double) {
            bundle.putDouble("value", ((Double) obj).doubleValue());
        } else if (obj instanceof Long) {
            bundle.putLong("value", ((Long) obj).longValue());
        } else {
            bundle.putString("value", obj.toString());
        }
    }

    public static void f(h0 h0Var, SQLiteDatabase sQLiteDatabase) {
        j0 j0Var = h0Var.f21446j;
        File file = new File(zzcf.zza().zza(sQLiteDatabase.getPath()));
        if (!file.setReadable(false, false)) {
            j0Var.b("Failed to turn off database read permission");
        }
        if (!file.setWritable(false, false)) {
            j0Var.b("Failed to turn off database write permission");
        }
        if (!file.setReadable(true, true)) {
            j0Var.b("Failed to turn on database read permission for owner");
        }
        if (file.setWritable(true, true)) {
            return;
        }
        j0Var.b("Failed to turn on database write permission for owner");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:31:0x005b  */
    /* JADX WARN: Code duplicated, block: B:34:0x006d A[Catch: SQLiteException -> 0x00b3, TryCatch #2 {SQLiteException -> 0x00b3, blocks: (B:32:0x005e, B:34:0x006d, B:37:0x007d, B:39:0x008c, B:41:0x0094, B:42:0x0097, B:43:0x00b2, B:47:0x00b7, B:49:0x00ba, B:51:0x00c2, B:52:0x00c9, B:53:0x00cc, B:55:0x00d2, B:58:0x00df, B:59:0x00e2, B:35:0x0072, B:36:0x0076), top: B:69:0x005e, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0072 A[Catch: SQLiteException -> 0x00b3, TRY_LEAVE, TryCatch #2 {SQLiteException -> 0x00b3, blocks: (B:32:0x005e, B:34:0x006d, B:37:0x007d, B:39:0x008c, B:41:0x0094, B:42:0x0097, B:43:0x00b2, B:47:0x00b7, B:49:0x00ba, B:51:0x00c2, B:52:0x00c9, B:53:0x00cc, B:55:0x00d2, B:58:0x00df, B:59:0x00e2, B:35:0x0072, B:36:0x0076), top: B:69:0x005e, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x008c A[Catch: SQLiteException -> 0x00b3, TryCatch #2 {SQLiteException -> 0x00b3, blocks: (B:32:0x005e, B:34:0x006d, B:37:0x007d, B:39:0x008c, B:41:0x0094, B:42:0x0097, B:43:0x00b2, B:47:0x00b7, B:49:0x00ba, B:51:0x00c2, B:52:0x00c9, B:53:0x00cc, B:55:0x00d2, B:58:0x00df, B:59:0x00e2, B:35:0x0072, B:36:0x0076), top: B:69:0x005e, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0094 A[Catch: SQLiteException -> 0x00b3, LOOP:0: B:38:0x008a->B:41:0x0094, LOOP_END, TryCatch #2 {SQLiteException -> 0x00b3, blocks: (B:32:0x005e, B:34:0x006d, B:37:0x007d, B:39:0x008c, B:41:0x0094, B:42:0x0097, B:43:0x00b2, B:47:0x00b7, B:49:0x00ba, B:51:0x00c2, B:52:0x00c9, B:53:0x00cc, B:55:0x00d2, B:58:0x00df, B:59:0x00e2, B:35:0x0072, B:36:0x0076), top: B:69:0x005e, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00b7 A[Catch: SQLiteException -> 0x00b3, LOOP:1: B:47:0x00b7->B:52:0x00c9, LOOP_START, PHI: r15
  0x00b7: PHI (r15v1 int) = (r15v0 int), (r15v2 int) binds: [B:46:0x00b5, B:52:0x00c9] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {SQLiteException -> 0x00b3, blocks: (B:32:0x005e, B:34:0x006d, B:37:0x007d, B:39:0x008c, B:41:0x0094, B:42:0x0097, B:43:0x00b2, B:47:0x00b7, B:49:0x00ba, B:51:0x00c2, B:52:0x00c9, B:53:0x00cc, B:55:0x00d2, B:58:0x00df, B:59:0x00e2, B:35:0x0072, B:36:0x0076), top: B:69:0x005e, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ba A[Catch: SQLiteException -> 0x00b3, TryCatch #2 {SQLiteException -> 0x00b3, blocks: (B:32:0x005e, B:34:0x006d, B:37:0x007d, B:39:0x008c, B:41:0x0094, B:42:0x0097, B:43:0x00b2, B:47:0x00b7, B:49:0x00ba, B:51:0x00c2, B:52:0x00c9, B:53:0x00cc, B:55:0x00d2, B:58:0x00df, B:59:0x00e2, B:35:0x0072, B:36:0x0076), top: B:69:0x005e, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00c2 A[Catch: SQLiteException -> 0x00b3, TryCatch #2 {SQLiteException -> 0x00b3, blocks: (B:32:0x005e, B:34:0x006d, B:37:0x007d, B:39:0x008c, B:41:0x0094, B:42:0x0097, B:43:0x00b2, B:47:0x00b7, B:49:0x00ba, B:51:0x00c2, B:52:0x00c9, B:53:0x00cc, B:55:0x00d2, B:58:0x00df, B:59:0x00e2, B:35:0x0072, B:36:0x0076), top: B:69:0x005e, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00d2 A[Catch: SQLiteException -> 0x00b3, TryCatch #2 {SQLiteException -> 0x00b3, blocks: (B:32:0x005e, B:34:0x006d, B:37:0x007d, B:39:0x008c, B:41:0x0094, B:42:0x0097, B:43:0x00b2, B:47:0x00b7, B:49:0x00ba, B:51:0x00c2, B:52:0x00c9, B:53:0x00cc, B:55:0x00d2, B:58:0x00df, B:59:0x00e2, B:35:0x0072, B:36:0x0076), top: B:69:0x005e, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:76:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    public static void g(h0 h0Var, SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String[] strArr) throws Throwable {
        SQLiteDatabase sQLiteDatabase2;
        Cursor cursor;
        boolean zMoveToFirst;
        HashSet hashSet;
        String strD;
        Cursor cursorRawQuery;
        int i2;
        Cursor cursorQuery;
        j0 j0Var = h0Var.f21446j;
        Cursor cursor2 = null;
        try {
            try {
                try {
                    String[] strArr2 = {"name"};
                    String[] strArr3 = {str};
                    if (sQLiteDatabase == null) {
                        cursorQuery = sQLiteDatabase.query("SQLITE_MASTER", strArr2, "name=?", strArr3, null, null, null);
                        sQLiteDatabase2 = sQLiteDatabase;
                    } else {
                        sQLiteDatabase2 = sQLiteDatabase;
                        try {
                            cursorQuery = SQLiteInstrumentation.query(sQLiteDatabase2, "SQLITE_MASTER", strArr2, "name=?", strArr3, null, null, null);
                        } catch (SQLiteException e2) {
                            e = e2;
                            cursor = null;
                            j0Var.a(str, "Error querying for table", e);
                            if (cursor != null) {
                                cursor.close();
                            }
                            zMoveToFirst = false;
                            if (!zMoveToFirst) {
                                if (sQLiteDatabase2 == null) {
                                    sQLiteDatabase2.execSQL(str2);
                                } else {
                                    SQLiteInstrumentation.execSQL(sQLiteDatabase2, str2);
                                }
                            }
                            hashSet = new HashSet();
                            strD = defpackage.w.D("SELECT * FROM ", str, " LIMIT 0");
                            if (sQLiteDatabase2 == null) {
                                cursorRawQuery = sQLiteDatabase2.rawQuery(strD, null);
                            } else {
                                cursorRawQuery = SQLiteInstrumentation.rawQuery(sQLiteDatabase2, strD, null);
                            }
                            Collections.addAll(hashSet, cursorRawQuery.getColumnNames());
                            cursorRawQuery.close();
                            for (String str4 : str3.split(",")) {
                                if (hashSet.remove(str4)) {
                                    throw new SQLiteException("Table " + str + " is missing required column: " + str4);
                                }
                            }
                            if (strArr != null) {
                                for (int i3 = 0; i3 < strArr.length; i3 += 2) {
                                    if (!hashSet.remove(strArr[i3])) {
                                        SQLiteInstrumentation.execSQL(sQLiteDatabase2, strArr[i3 + 1]);
                                    }
                                }
                            }
                            if (hashSet.isEmpty()) {
                            }
                            j0Var.a(str, "Table has extra columns. table, columns", TextUtils.join(", ", hashSet));
                        }
                    }
                    cursor = cursorQuery;
                    try {
                        zMoveToFirst = cursor.moveToFirst();
                        cursor.close();
                    } catch (SQLiteException e3) {
                        e = e3;
                        j0Var.a(str, "Error querying for table", e);
                        if (cursor != null) {
                            cursor.close();
                        }
                        zMoveToFirst = false;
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
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e4) {
            e = e4;
            sQLiteDatabase2 = sQLiteDatabase;
        }
        if (!zMoveToFirst) {
            if (sQLiteDatabase2 == null) {
                sQLiteDatabase2.execSQL(str2);
            } else {
                SQLiteInstrumentation.execSQL(sQLiteDatabase2, str2);
            }
        }
        try {
            hashSet = new HashSet();
            strD = defpackage.w.D("SELECT * FROM ", str, " LIMIT 0");
            if (sQLiteDatabase2 == null) {
                cursorRawQuery = sQLiteDatabase2.rawQuery(strD, null);
            } else {
                cursorRawQuery = SQLiteInstrumentation.rawQuery(sQLiteDatabase2, strD, null);
            }
            try {
                Collections.addAll(hashSet, cursorRawQuery.getColumnNames());
                cursorRawQuery.close();
                while (i2 < r4) {
                    if (hashSet.remove(str4)) {
                        throw new SQLiteException("Table " + str + " is missing required column: " + str4);
                    }
                }
                if (strArr != null) {
                    while (i3 < strArr.length) {
                        if (!hashSet.remove(strArr[i3])) {
                            SQLiteInstrumentation.execSQL(sQLiteDatabase2, strArr[i3 + 1]);
                        }
                    }
                }
                if (hashSet.isEmpty()) {
                    j0Var.a(str, "Table has extra columns. table, columns", TextUtils.join(", ", hashSet));
                }
            } catch (Throwable th3) {
                cursorRawQuery.close();
                throw th3;
            }
        } catch (SQLiteException e5) {
            h0Var.f21443g.c("Failed to verify columns on table that was just created", str);
            throw e5;
        }
    }

    public static String h(String str) {
        return d(str, f21614a, f21615c);
    }
}
