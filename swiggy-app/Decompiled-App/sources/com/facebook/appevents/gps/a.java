package com.facebook.appevents.gps;

import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.v;
import com.facebook.appevents.g;
import com.facebook.k;
import com.facebook.w;
import kotlin.random.Random;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static final boolean b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f16038a;

    static {
        Random.f87473a.getClass();
        b = Random.b.h().nextDouble() <= 1.0E-4d;
    }

    public a(Context context) {
        this.f16038a = new v(context, 22);
    }

    public final void a(Bundle bundle, String str) {
        if (b && StringsKt.K(str, "gps", false)) {
            v vVar = this.f16038a;
            vVar.getClass();
            k kVar = k.f16347a;
            if (w.c()) {
                ((g) vVar.b).g(bundle, str);
            }
        }
    }
}
