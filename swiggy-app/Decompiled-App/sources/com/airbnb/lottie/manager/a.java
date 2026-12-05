package com.airbnb.lottie.manager;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import com.airbnb.lottie.y;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Object f14312d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14313a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f14314c;

    public a(Drawable.Callback callback, String str, Map map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.b = str;
        } else {
            this.b = str.concat(RemoteSettings.FORWARD_SLASH_STRING);
        }
        this.f14314c = map;
        if (callback instanceof View) {
            this.f14313a = ((View) callback).getContext().getApplicationContext();
        } else {
            this.f14313a = null;
        }
    }

    public final void a(Bitmap bitmap, String str) {
        synchronized (f14312d) {
            ((y) this.f14314c.get(str)).f14610f = bitmap;
        }
    }
}
