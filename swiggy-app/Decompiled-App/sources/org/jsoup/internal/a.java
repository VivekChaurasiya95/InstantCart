package org.jsoup.internal;

import androidx.camera.camera2.internal.l;
import java.util.Locale;
import kotlinx.serialization.SerializationException;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    public static String a(String str) {
        return str != null ? str.toLowerCase(Locale.ENGLISH) : "";
    }

    public static String b(String str) {
        return a(str).trim();
    }

    public static final void c(int i2) {
        throw new SerializationException(l.i(i2, "An unknown field for index "));
    }
}
