package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.content.ContentResolver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.provider.Settings;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends l {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e f22258l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public g f22259m;

    @Override // com.google.android.material.progressindicator.l
    public final boolean d(boolean z, boolean z2, boolean z3) {
        ObjectAnimator objectAnimator;
        boolean zD = super.d(z, z2, z3);
        if (!isRunning() && (objectAnimator = this.f22259m.f22228d) != null) {
            objectAnimator.cancel();
        }
        a aVar = this.f22249c;
        ContentResolver contentResolver = this.f22248a.getContentResolver();
        aVar.getClass();
        Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f);
        if (z && z3) {
            g gVar = this.f22259m;
            int i2 = 0;
            if (gVar.f22228d == null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(gVar, g.o, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                gVar.f22228d = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(5400L);
                gVar.f22228d.setInterpolator(null);
                gVar.f22228d.setRepeatCount(-1);
                gVar.f22228d.addListener(new f(gVar, i2));
            }
            if (gVar.f22229e == null) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(gVar, g.p, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                gVar.f22229e = objectAnimatorOfFloat2;
                objectAnimatorOfFloat2.setDuration(333L);
                gVar.f22229e.setInterpolator(gVar.f22230f);
                gVar.f22229e.addListener(new f(gVar, 1));
            }
            gVar.f22232h = 0;
            gVar.f22227c[0] = u.u(gVar.f22231g.f22237c[0], gVar.f22226a.f22256j);
            gVar.f22234j = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            gVar.f22228d.start();
        }
        return zD;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (getBounds().isEmpty() || !isVisible() || !canvas.getClipBounds(rect)) {
            return;
        }
        canvas.save();
        this.f22258l.a(canvas, b());
        e eVar = this.f22258l;
        Paint paint = this.f22255i;
        eVar.d(canvas, paint);
        int i2 = 0;
        while (true) {
            g gVar = this.f22259m;
            int[] iArr = gVar.f22227c;
            if (i2 >= iArr.length) {
                canvas.restore();
                return;
            }
            e eVar2 = this.f22258l;
            float[] fArr = gVar.b;
            int i3 = i2 * 2;
            eVar2.c(canvas, paint, fArr[i3], fArr[i3 + 1], iArr[i2]);
            i2++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f22258l.e();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f22258l.e();
    }
}
