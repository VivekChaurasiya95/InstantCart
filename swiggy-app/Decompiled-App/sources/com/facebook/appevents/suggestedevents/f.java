package com.facebook.appevents.suggestedevents;

import android.view.View;
import com.facebook.k;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Set;
import kotlin.text.x;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements View.OnClickListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HashSet f16232e = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View.OnClickListener f16233a;
    public final WeakReference b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference f16234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f16235d;

    public f(View view, View view2, String str) {
        this.f16233a = com.facebook.appevents.codeless.internal.e.f(view);
        this.b = new WeakReference(view2);
        this.f16234c = new WeakReference(view);
        String lowerCase = str.toLowerCase();
        lowerCase.getClass();
        this.f16235d = x.t(lowerCase, "activity", "", false);
    }

    public final void a() {
        f fVar;
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (set.contains(this)) {
            return;
        }
        try {
            View view = (View) this.b.get();
            View view2 = (View) this.f16234c.get();
            if (view == null || view2 == null) {
                return;
            }
            try {
                String strD = c.d(view2);
                String strB = b.b(view2, strD);
                if (strB != null && !a.a(strB, strD)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("view", c.b(view, view2));
                    jSONObject.put("screenname", this.f16235d);
                    if (!set.contains(this)) {
                        try {
                            fVar = this;
                            try {
                                k.c().execute(new androidx.camera.camera2.internal.compat.c(jSONObject, strD, fVar, strB, 8));
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    com.facebook.internal.instrument.crashshield.a.a(th, fVar);
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fVar = this;
                        }
                    }
                }
                return;
            } catch (Exception unused) {
                return;
            }
        } catch (Throwable th4) {
            th = th4;
            fVar = this;
        }
        com.facebook.internal.instrument.crashshield.a.a(th, fVar);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return;
        }
        try {
            view.getClass();
            View.OnClickListener onClickListener = this.f16233a;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            a();
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
        }
    }
}
