package com.facebook.appevents.internal;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    public static final l b = new l();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile g f16158c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f16159a = LazyKt.lazy(AppLinkManager$preferences$2.b);

    public final SharedPreferences a() {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return null;
        }
        try {
            Object f87262a = this.f16159a.getF87262a();
            f87262a.getClass();
            return (SharedPreferences) f87262a;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
            return null;
        }
    }

    public final void b(Activity activity) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            activity.getClass();
            Uri data = activity.getIntent().getData();
            if (data == null) {
                return;
            }
            Intent intent = activity.getIntent();
            intent.getClass();
            c(intent, data);
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003b A[Catch: all -> 0x0067, TRY_LEAVE, TryCatch #2 {all -> 0x0067, blocks: (B:5:0x000a, B:20:0x003b, B:29:0x0051, B:32:0x0057, B:18:0x0035, B:23:0x0044, B:26:0x004b, B:9:0x001a, B:12:0x0021, B:16:0x002d), top: B:43:0x000a, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x004a  */
    /* JADX WARN: Code duplicated, block: B:26:0x004b A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {all -> 0x0050, blocks: (B:23:0x0044, B:26:0x004b), top: B:39:0x0044, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0057 A[Catch: all -> 0x0067, TRY_LEAVE, TryCatch #2 {all -> 0x0067, blocks: (B:5:0x000a, B:20:0x003b, B:29:0x0051, B:32:0x0057, B:18:0x0035, B:23:0x0044, B:26:0x004b, B:9:0x001a, B:12:0x0021, B:16:0x002d), top: B:43:0x000a, inners: #0, #3 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0069 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x0044 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final void c(Intent intent, Uri uri) {
        String string;
        Bundle bundleExtra;
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (set.contains(this)) {
            return;
        }
        try {
            intent.getClass();
            String string2 = null;
            if (set.contains(this)) {
                string = null;
            } else {
                try {
                    String queryParameter = uri.getQueryParameter("al_applink_data");
                    if (queryParameter == null) {
                        string = null;
                    } else {
                        try {
                            string = new JSONObject(queryParameter).getString("campaign_ids");
                        } catch (Exception unused) {
                            LogInstrumentation.d("AppLinkManager", "Fail to parse Applink data from Uri");
                            string = null;
                            if (string == null) {
                                if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
                                    try {
                                        bundleExtra = intent.getBundleExtra("al_applink_data");
                                        if (bundleExtra == null) {
                                            string2 = bundleExtra.getString("campaign_ids");
                                        }
                                    } catch (Throwable th) {
                                        com.facebook.internal.instrument.crashshield.a.a(th, this);
                                    }
                                }
                                string = string2;
                            }
                            if (string != null) {
                                a().edit().putString("campaign_ids", string).apply();
                            }
                        }
                    }
                } catch (Throwable th2) {
                    com.facebook.internal.instrument.crashshield.a.a(th2, this);
                    string = null;
                }
            }
            if (string == null) {
                if (!com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
                    bundleExtra = intent.getBundleExtra("al_applink_data");
                    if (bundleExtra == null) {
                        string2 = bundleExtra.getString("campaign_ids");
                    }
                }
                string = string2;
            }
            if (string != null) {
                a().edit().putString("campaign_ids", string).apply();
            }
        } catch (Throwable th3) {
            com.facebook.internal.instrument.crashshield.a.a(th3, this);
        }
    }
}
