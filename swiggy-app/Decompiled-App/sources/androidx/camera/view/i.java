package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.Size;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.camera.core.impl.i0;
import androidx.camera.core.r1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Size f2004a;
    public final FrameLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f2005c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2006d = false;

    public i(FrameLayout frameLayout, e eVar) {
        this.b = frameLayout;
        this.f2005c = eVar;
    }

    public abstract View a();

    public abstract Bitmap b();

    public abstract void c();

    public abstract void d();

    public abstract void e(r1 r1Var, i0 i0Var);

    public final void f() {
        View viewA = a();
        if (viewA == null || !this.f2006d) {
            return;
        }
        FrameLayout frameLayout = this.b;
        Size size = new Size(frameLayout.getWidth(), frameLayout.getHeight());
        int layoutDirection = frameLayout.getLayoutDirection();
        e eVar = this.f2005c;
        eVar.getClass();
        if (size.getHeight() == 0 || size.getWidth() == 0) {
            in.swiggy.android.instamart_widgets.di.b.h0("PreviewTransform", "Transform not applied due to PreviewView size: " + size);
            return;
        }
        if (eVar.f()) {
            if (viewA instanceof TextureView) {
                ((TextureView) viewA).setTransform(eVar.d());
            } else {
                Display display = viewA.getDisplay();
                boolean z = false;
                boolean z2 = (!eVar.f1988g || display == null || display.getRotation() == eVar.f1986e) ? false : true;
                boolean z3 = eVar.f1988g;
                if (!z3) {
                    if ((!z3 ? eVar.f1984c : -in.swiggy.android.accounts.utils.b.E(eVar.f1986e)) != 0) {
                        z = true;
                    }
                }
                if (z2 || z) {
                    in.swiggy.android.instamart_widgets.di.b.u("PreviewTransform", "Custom rotation not supported with SurfaceView/PERFORMANCE mode.");
                }
            }
            RectF rectFE = eVar.e(size, layoutDirection);
            viewA.setPivotX(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            viewA.setPivotY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            viewA.setScaleX(rectFE.width() / eVar.f1983a.getWidth());
            viewA.setScaleY(rectFE.height() / eVar.f1983a.getHeight());
            viewA.setTranslationX(rectFE.left - viewA.getLeft());
            viewA.setTranslationY(rectFE.top - viewA.getTop());
        }
    }

    public abstract com.google.common.util.concurrent.j g();
}
