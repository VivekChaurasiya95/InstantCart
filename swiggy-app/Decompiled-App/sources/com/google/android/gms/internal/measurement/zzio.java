package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import androidx.collection.g;
import com.google.gson.internal.c;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
public final class zzio {
    private static final g zza = new g(0);

    public static synchronized Uri zza(String str) {
        Uri uri;
        g gVar = zza;
        uri = (Uri) gVar.get(str);
        if (uri == null) {
            uri = Uri.parse("content://com.google.android.gms.phenotype/" + Uri.encode(str));
            gVar.put(str, uri);
        }
        return uri;
    }

    public static String zza(Context context, String str) {
        if (!str.contains(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX)) {
            return w.m(str, ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, context.getPackageName());
        }
        c.t("The passed in package cannot already have a subpackage: ".concat(str));
        return null;
    }

    public static boolean zza(String str, String str2) {
        if (str.equals("eng") || str.equals("userdebug")) {
            return str2.contains("dev-keys") || str2.contains("test-keys");
        }
        return false;
    }
}
