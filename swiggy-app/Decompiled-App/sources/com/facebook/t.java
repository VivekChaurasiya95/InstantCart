package com.facebook;

import android.content.Intent;
import android.content.SharedPreferences;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final com.google.android.material.shape.e f16400d = new com.google.android.material.shape.e(19);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile t f16401e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.localbroadcastmanager.content.c f16402a;
    public final androidx.appcompat.app.v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Profile f16403c;

    public t(androidx.localbroadcastmanager.content.c cVar, androidx.appcompat.app.v vVar) {
        cVar.getClass();
        this.f16402a = cVar;
        this.b = vVar;
    }

    public final void a(Profile profile, boolean z) {
        boolean zEquals;
        Profile profile2 = this.f16403c;
        this.f16403c = profile;
        if (z) {
            SharedPreferences sharedPreferences = (SharedPreferences) this.b.b;
            if (profile != null) {
                JSONObject jSONObjectA = profile.a();
                if (jSONObjectA != null) {
                    sharedPreferences.edit().putString("com.facebook.ProfileManager.CachedProfile", JSONObjectInstrumentation.toString(jSONObjectA)).apply();
                }
            } else {
                androidx.compose.ui.unit.a.s(sharedPreferences, "com.facebook.ProfileManager.CachedProfile");
            }
        }
        if (profile2 == null) {
            zEquals = profile == null;
        } else {
            zEquals = profile2.equals(profile);
        }
        if (zEquals) {
            return;
        }
        Intent intent = new Intent("com.facebook.sdk.ACTION_CURRENT_PROFILE_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_PROFILE", profile2);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_PROFILE", profile);
        this.f16402a.c(intent);
    }
}
