package com.facebook.appevents.codeless;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f15974a = new c();

    public static final a a(com.facebook.appevents.codeless.internal.a aVar, View view, View view2) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(c.class)) {
            return null;
        }
        try {
            a aVar2 = new a();
            aVar2.f15966a = aVar;
            aVar2.b = new WeakReference(view2);
            aVar2.f15967c = new WeakReference(view);
            aVar2.f15968d = com.facebook.appevents.codeless.internal.e.f(view2);
            aVar2.f15969e = true;
            return aVar2;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, c.class);
            return null;
        }
    }

    public static final b b(com.facebook.appevents.codeless.internal.a aVar, View view, AdapterView adapterView) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(c.class)) {
            return null;
        }
        try {
            b bVar = new b();
            bVar.f15970a = aVar;
            bVar.b = new WeakReference(adapterView);
            bVar.f15971c = new WeakReference(view);
            bVar.f15972d = adapterView.getOnItemClickListener();
            bVar.f15973e = true;
            return bVar;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, c.class);
            return null;
        }
    }

    public static final void c(com.facebook.appevents.codeless.internal.a aVar, View view, View view2) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(c.class)) {
            return;
        }
        try {
            aVar.getClass();
            String str = aVar.f15997a;
            Bundle bundleT = com.google.android.material.shape.e.t(aVar, view, view2);
            f15974a.d(bundleT);
            com.facebook.k.c().execute(new androidx.work.impl.utils.c(6, str, bundleT));
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, c.class);
        }
    }

    public final void d(Bundle bundle) {
        Locale locale;
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            String string = bundle.getString("_valueToSum");
            if (string != null) {
                double dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                try {
                    Matcher matcher = Pattern.compile("[-+]*\\d+([.,]\\d+)*([.,]\\d+)?", 8).matcher(string);
                    if (matcher.find()) {
                        String strGroup = matcher.group(0);
                        try {
                            locale = com.facebook.k.a().getResources().getConfiguration().locale;
                        } catch (Exception unused) {
                            locale = null;
                        }
                        if (locale == null) {
                            locale = Locale.getDefault();
                            locale.getClass();
                        }
                        dDoubleValue = NumberFormat.getNumberInstance(locale).parse(strGroup).doubleValue();
                    }
                } catch (ParseException unused2) {
                }
                bundle.putDouble("_valueToSum", dDoubleValue);
            }
            bundle.putString("_is_fb_codeless", "1");
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }
}
