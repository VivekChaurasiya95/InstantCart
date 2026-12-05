package com.google.android.material.internal;

import android.content.Context;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f22192c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WeakReference f22194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.google.android.material.resources.e f22195f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f22191a = new TextPaint(1);
    public final com.google.android.material.chip.a b = new com.google.android.material.chip.a(this, 1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f22193d = true;

    public i(h hVar) {
        this.f22194e = new WeakReference(null);
        this.f22194e = new WeakReference(hVar);
    }

    public final float a(String str) {
        if (!this.f22193d) {
            return this.f22192c;
        }
        float fMeasureText = str == null ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : this.f22191a.measureText((CharSequence) str, 0, str.length());
        this.f22192c = fMeasureText;
        this.f22193d = false;
        return fMeasureText;
    }

    public final void b(com.google.android.material.resources.e eVar, Context context) {
        if (this.f22195f != eVar) {
            this.f22195f = eVar;
            WeakReference weakReference = this.f22194e;
            if (eVar != null) {
                TextPaint textPaint = this.f22191a;
                com.google.android.material.chip.a aVar = this.b;
                eVar.f(context, textPaint, aVar);
                h hVar = (h) weakReference.get();
                if (hVar != null) {
                    textPaint.drawableState = hVar.getState();
                }
                eVar.e(context, textPaint, aVar);
                this.f22193d = true;
            }
            h hVar2 = (h) weakReference.get();
            if (hVar2 != null) {
                hVar2.a();
                hVar2.onStateChange(hVar2.getState());
            }
        }
    }
}
