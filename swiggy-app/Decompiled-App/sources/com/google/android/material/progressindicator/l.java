package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import androidx.appcompat.widget.q2;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public abstract class l extends Drawable implements Animatable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final q2 f22247k = new q2(Float.class, "growFraction", 10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f22248a;
    public final h b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObjectAnimator f22250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObjectAnimator f22251e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f22252f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f22253g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f22254h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f22256j;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f22255i = new Paint();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f22249c = new a();

    public l(Context context, h hVar) {
        this.f22248a = context;
        this.b = hVar;
        setAlpha(255);
    }

    public final float b() {
        h hVar = this.b;
        if (hVar.f22239e == 0 && hVar.f22240f == 0) {
            return 1.0f;
        }
        return this.f22254h;
    }

    public final boolean c(boolean z, boolean z2, boolean z3) {
        a aVar = this.f22249c;
        ContentResolver contentResolver = this.f22248a.getContentResolver();
        aVar.getClass();
        return d(z, z2, z3 && Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    public boolean d(boolean z, boolean z2, boolean z3) {
        ObjectAnimator objectAnimator = this.f22250d;
        int i2 = 0;
        q2 q2Var = f22247k;
        if (objectAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, q2Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            this.f22250d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.f22250d.setInterpolator(com.google.android.material.animation.a.b);
            ObjectAnimator objectAnimator2 = this.f22250d;
            if (objectAnimator2 != null && objectAnimator2.isRunning()) {
                com.google.gson.internal.c.t("Cannot set showAnimator while the current showAnimator is running.");
                return false;
            }
            this.f22250d = objectAnimator2;
            objectAnimator2.addListener(new k(this, i2));
        }
        int i3 = 1;
        if (this.f22251e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, q2Var, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            this.f22251e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.f22251e.setInterpolator(com.google.android.material.animation.a.b);
            ObjectAnimator objectAnimator3 = this.f22251e;
            if (objectAnimator3 != null && objectAnimator3.isRunning()) {
                com.google.gson.internal.c.t("Cannot set hideAnimator while the current hideAnimator is running.");
                return false;
            }
            this.f22251e = objectAnimator3;
            objectAnimator3.addListener(new k(this, i3));
        }
        if (isVisible() || z) {
            ObjectAnimator objectAnimator4 = z ? this.f22250d : this.f22251e;
            if (!z3) {
                if (objectAnimator4.isRunning()) {
                    objectAnimator4.end();
                } else {
                    boolean z4 = this.f22253g;
                    this.f22253g = true;
                    new ValueAnimator[]{objectAnimator4}[0].end();
                    this.f22253g = z4;
                }
                return super.setVisible(z, false);
            }
            if (!z3 || !objectAnimator4.isRunning()) {
                boolean z5 = !z || super.setVisible(z, false);
                h hVar = this.b;
                if (!z ? hVar.f22240f != 0 : hVar.f22239e != 0) {
                    boolean z6 = this.f22253g;
                    this.f22253g = true;
                    new ValueAnimator[]{objectAnimator4}[0].end();
                    this.f22253g = z6;
                    return z5;
                }
                if (z2 || !objectAnimator4.isPaused()) {
                    objectAnimator4.start();
                    return z5;
                }
                objectAnimator4.resume();
                return z5;
            }
        }
        return false;
    }

    public final void e(c cVar) {
        ArrayList arrayList = this.f22252f;
        if (arrayList == null || !arrayList.contains(cVar)) {
            return;
        }
        this.f22252f.remove(cVar);
        if (this.f22252f.isEmpty()) {
            this.f22252f = null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f22256j;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        ObjectAnimator objectAnimator = this.f22250d;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            return true;
        }
        ObjectAnimator objectAnimator2 = this.f22251e;
        return objectAnimator2 != null && objectAnimator2.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i2) {
        this.f22256j = i2;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f22255i.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        return c(z, z2, true);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        d(true, true, false);
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        d(false, true, false);
    }
}
