package com.moengage.core.internal;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import com.moengage.core.internal.model.t;
import java.util.Set;
import kotlin.collections.x0;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f24197a = x0.b("com.moengage.pushbase.activities.PushClickDialogTracker");

    public static final void a(Activity activity, t tVar) {
        Bundle extras;
        String string;
        Intent intent;
        Bundle extras2;
        String string2;
        String string3;
        tVar.getClass();
        try {
            Intent intent2 = activity.getIntent();
            String strSubstring = null;
            if (intent2 != null && (extras = intent2.getExtras()) != null && (string = extras.getString("moe_app_id", null)) != null) {
                strSubstring = !x.p(string, "_DEBUG", false) ? string : string.substring(0, StringsKt.R(string, "_DEBUG", 0, false, 6));
            }
            if (strSubstring != null && (intent = activity.getIntent()) != null && (extras2 = intent.getExtras()) != null && strSubstring.equals(tVar.f24462a.f24344a)) {
                if (f24197a.contains(activity.getClass().getName())) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new k(activity), 7);
                    return;
                }
                if (extras2.containsKey("gcm_show_dialog")) {
                    intent.removeExtra("gcm_show_dialog");
                    if (!extras2.containsKey("gcm_coupon_code") || (string2 = extras2.getString("gcm_alert")) == null || (string3 = extras2.getString("gcm_coupon_code")) == null) {
                        return;
                    }
                    intent.removeExtra("gcm_alert");
                    intent.removeExtra("gcm_coupon_code");
                    AlertDialog.Builder builder = new AlertDialog.Builder(activity);
                    builder.setMessage(string2).setPositiveButton("Copy Code", new l(activity, string3, tVar, 0));
                    builder.create().show();
                }
            }
        } catch (Throwable th) {
            com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.campaigns.core.internal.ulink.e(22), 4);
        }
    }
}
