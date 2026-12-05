package androidx.swiperefreshlayout.widget;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends Animation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12050a = 1;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f12052d;

    public h(View view, int i2) {
        this.f12052d = view;
        this.b = i2;
        this.f12051c = view.getWidth();
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f2, Transformation transformation) {
        int i2 = this.f12050a;
        int i3 = this.b;
        int i4 = this.f12051c;
        View view = this.f12052d;
        switch (i2) {
            case 0:
                ((m) view).y.setAlpha((int) (((i4 - i3) * f2) + i3));
                break;
            default:
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                } else {
                    layoutParams.width = i4 + ((int) ((i3 - i4) * f2));
                    view.setLayoutParams(layoutParams);
                }
                break;
        }
    }

    public h(m mVar, int i2, int i3) {
        this.f12052d = mVar;
        this.b = i2;
        this.f12051c = i3;
    }
}
