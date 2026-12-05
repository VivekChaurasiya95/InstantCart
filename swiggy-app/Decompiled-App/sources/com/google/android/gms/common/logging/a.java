package com.google.android.gms.common.logging;

import android.util.Log;
import com.google.android.gms.common.internal.c0;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20823a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20824c;

    public a(String str, String... strArr) {
        String string;
        if (strArr.length == 0) {
            string = "";
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            for (String str2 : strArr) {
                if (sb.length() > 1) {
                    sb.append(",");
                }
                sb.append(str2);
            }
            sb.append("] ");
            string = sb.toString();
        }
        this.b = string;
        this.f20823a = str;
        c0.c(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        int i2 = 2;
        while (i2 <= 7 && !Log.isLoggable(this.f20823a, i2)) {
            i2++;
        }
        this.f20824c = i2;
    }

    public final void a(String str, Object... objArr) {
        if (this.f20824c <= 3) {
            LogInstrumentation.d(this.f20823a, b(str, objArr));
        }
    }

    public final String b(String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(Locale.US, str, objArr);
        }
        return this.b.concat(str);
    }
}
