package com.bumptech.glide.load.model;

import android.util.Base64;
import android.util.Log;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class e implements com.bumptech.glide.load.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15334a;

    public /* synthetic */ e(int i2) {
        this.f15334a = i2;
    }

    public static ByteArrayInputStream a(String str) {
        if (!str.startsWith("data:image")) {
            com.google.gson.internal.c.t("Not a valid image data URL.");
            return null;
        }
        int iIndexOf = str.indexOf(44);
        if (iIndexOf == -1) {
            com.google.gson.internal.c.t("Missing comma in data URL.");
            return null;
        }
        if (str.substring(0, iIndexOf).endsWith(";base64")) {
            return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
        }
        com.google.gson.internal.c.t("Not a base64 image data URL.");
        return null;
    }

    @Override // com.bumptech.glide.load.a
    public boolean n(Object obj, File file, com.bumptech.glide.load.g gVar) {
        try {
            com.bumptech.glide.util.b.e((ByteBuffer) obj, file);
            return true;
        } catch (IOException e2) {
            if (!Log.isLoggable("ByteBufferEncoder", 3)) {
                return false;
            }
            LogInstrumentation.d("ByteBufferEncoder", "Failed to write data", e2);
            return false;
        }
    }
}
