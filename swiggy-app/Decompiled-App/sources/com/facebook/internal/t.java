package com.facebook.internal;

import android.content.ContentResolver;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.payu.threeDS2.constants.LoggingConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f16333a;
    public static final ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f16334c;

    static {
        t tVar = new t();
        f16333a = tVar;
        b = tVar.a();
        ArrayList arrayList = null;
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(tVar)) {
            try {
                ArrayList arrayListE = a0.e(new s(0));
                arrayListE.addAll(tVar.a());
                arrayList = arrayListE;
            } catch (Throwable th) {
                com.facebook.internal.instrument.crashshield.a.a(th, tVar);
            }
        }
        t tVar2 = f16333a;
        if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(tVar2)) {
            try {
                HashMap map = new HashMap();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(new s(2));
                ArrayList arrayList3 = b;
                map.put("com.facebook.platform.action.request.OGACTIONPUBLISH_DIALOG", arrayList3);
                map.put("com.facebook.platform.action.request.FEED_DIALOG", arrayList3);
                map.put("com.facebook.platform.action.request.LIKE_DIALOG", arrayList3);
                map.put("com.facebook.platform.action.request.APPINVITES_DIALOG", arrayList3);
                map.put("com.facebook.platform.action.request.MESSAGE_DIALOG", arrayList2);
                map.put("com.facebook.platform.action.request.OGMESSAGEPUBLISH_DIALOG", arrayList2);
                map.put("com.facebook.platform.action.request.CAMERA_EFFECT", arrayList);
                map.put("com.facebook.platform.action.request.SHARE_STORY", arrayList3);
            } catch (Throwable th2) {
                com.facebook.internal.instrument.crashshield.a.a(th2, tVar2);
            }
        }
        f16334c = new AtomicBoolean(false);
    }

    public final ArrayList a() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return null;
        }
        try {
            return a0.e(new s(1), new s(3));
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
            return null;
        }
    }

    public final TreeSet b(s sVar) {
        Uri uri;
        Cursor cursorQuery;
        ProviderInfo providerInfoResolveContentProvider;
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (set.contains(this)) {
            return null;
        }
        try {
            TreeSet treeSet = new TreeSet();
            ContentResolver contentResolver = com.facebook.k.a().getContentResolver();
            String[] strArr = {LoggingConstants.VERSION_KEY};
            if (set.contains(this)) {
                uri = null;
            } else {
                try {
                    Uri uri2 = Uri.parse("content://" + sVar.a() + ".provider.PlatformProvider/versions");
                    uri2.getClass();
                    uri = uri2;
                } catch (Throwable th) {
                    com.facebook.internal.instrument.crashshield.a.a(th, this);
                    uri = null;
                }
            }
            try {
                try {
                    providerInfoResolveContentProvider = com.facebook.k.a().getPackageManager().resolveContentProvider(sVar.a().concat(".provider.PlatformProvider"), 0);
                } catch (RuntimeException e2) {
                    LogInstrumentation.e("com.facebook.internal.t", "Failed to query content resolver.", e2);
                    providerInfoResolveContentProvider = null;
                }
                if (providerInfoResolveContentProvider != null) {
                    try {
                        try {
                            try {
                                cursorQuery = contentResolver.query(uri, strArr, null, null, null);
                            } catch (IllegalArgumentException unused) {
                                LogInstrumentation.e("com.facebook.internal.t", "Failed to query content resolver.");
                                cursorQuery = null;
                            }
                        } catch (NullPointerException unused2) {
                            LogInstrumentation.e("com.facebook.internal.t", "Failed to query content resolver.");
                            cursorQuery = null;
                        }
                    } catch (SecurityException unused3) {
                        LogInstrumentation.e("com.facebook.internal.t", "Failed to query content resolver.");
                        cursorQuery = null;
                    }
                    if (cursorQuery != null) {
                        while (cursorQuery.moveToNext()) {
                            try {
                                treeSet.add(Integer.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndex(LoggingConstants.VERSION_KEY))));
                            } catch (Throwable th2) {
                                th = th2;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                throw th;
                            }
                        }
                    }
                } else {
                    cursorQuery = null;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return treeSet;
            } catch (Throwable th3) {
                th = th3;
                cursorQuery = null;
            }
        } catch (Throwable th4) {
            com.facebook.internal.instrument.crashshield.a.a(th4, this);
            return null;
        }
    }
}
