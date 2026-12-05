package androidx.core.view.insets;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9925a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.core.graphics.c f9926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.core.graphics.c f9927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f9928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ColorDrawable f9929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f9930g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f9931h;

    static {
        new PathInterpolator(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
        new PathInterpolator(0.6f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f);
        new PathInterpolator(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.2f, 1.0f);
        new PathInterpolator(0.4f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1.0f);
    }

    public a(int i2, int i3) {
        b bVar = new b();
        bVar.f9932a = -1;
        bVar.b = -1;
        androidx.core.graphics.c cVar = androidx.core.graphics.c.f9750e;
        bVar.f9933c = cVar;
        bVar.f9934d = false;
        bVar.f9935e = null;
        bVar.f9936f = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        bVar.f9937g = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        bVar.f9938h = 1.0f;
        this.b = bVar;
        this.f9926c = cVar;
        this.f9927d = cVar;
        this.f9928e = null;
        if (i2 != 1 && i2 != 2 && i2 != 4 && i2 != 8) {
            com.google.gson.internal.c.t(l.i(i2, "Unexpected side: "));
            throw null;
        }
        this.f9925a = i2;
        ColorDrawable colorDrawable = new ColorDrawable();
        this.f9929f = colorDrawable;
        this.f9931h = 0;
        this.f9930g = true;
        if (i3 != 0) {
            this.f9931h = i3;
            colorDrawable.setColor(i3);
            bVar.f9935e = colorDrawable;
            androidx.work.impl.model.c cVar2 = bVar.f9939i;
            if (cVar2 != null) {
                ((View) cVar2.b).setBackground(colorDrawable);
            }
        }
    }

    public final void a(float f2) {
        float f3 = f2 * 1.0f;
        b bVar = this.b;
        if (bVar.f9938h != f3) {
            bVar.f9938h = f3;
            androidx.work.impl.model.c cVar = bVar.f9939i;
            if (cVar != null) {
                ((View) cVar.b).setAlpha(f3);
            }
        }
    }

    public final void b(float f2) {
        float f3 = f2 * 1.0f;
        b bVar = this.b;
        int i2 = this.f9925a;
        if (i2 == 1) {
            float f4 = (-(1.0f - f3)) * bVar.f9932a;
            if (bVar.f9936f != f4) {
                bVar.f9936f = f4;
                androidx.work.impl.model.c cVar = bVar.f9939i;
                if (cVar != null) {
                    ((View) cVar.b).setTranslationX(f4);
                    return;
                }
                return;
            }
            return;
        }
        if (i2 == 2) {
            float f5 = (-(1.0f - f3)) * bVar.b;
            if (bVar.f9937g != f5) {
                bVar.f9937g = f5;
                androidx.work.impl.model.c cVar2 = bVar.f9939i;
                if (cVar2 != null) {
                    ((View) cVar2.b).setTranslationY(f5);
                    return;
                }
                return;
            }
            return;
        }
        if (i2 == 4) {
            float f6 = (1.0f - f3) * bVar.f9932a;
            if (bVar.f9936f != f6) {
                bVar.f9936f = f6;
                androidx.work.impl.model.c cVar3 = bVar.f9939i;
                if (cVar3 != null) {
                    ((View) cVar3.b).setTranslationX(f6);
                    return;
                }
                return;
            }
            return;
        }
        if (i2 != 8) {
            return;
        }
        float f7 = (1.0f - f3) * bVar.b;
        if (bVar.f9937g != f7) {
            bVar.f9937g = f7;
            androidx.work.impl.model.c cVar4 = bVar.f9939i;
            if (cVar4 != null) {
                ((View) cVar4.b).setTranslationY(f7);
            }
        }
    }
}
