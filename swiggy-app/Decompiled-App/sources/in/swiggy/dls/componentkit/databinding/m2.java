package in.swiggy.dls.componentkit.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class m2 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f80592a;
    public final ImageView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f80593c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f80594d;

    public m2(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, View view) {
        this.f80592a = constraintLayout;
        this.b = imageView;
        this.f80593c = imageView2;
        this.f80594d = view;
    }

    public static m2 a(View view) {
        View viewU;
        int i2 = in.swiggy.dls.componentkit.g.secondary_cta_one;
        ImageView imageView = (ImageView) com.facebook.appevents.c.u(view, i2);
        if (imageView != null) {
            i2 = in.swiggy.dls.componentkit.g.secondary_cta_two;
            ImageView imageView2 = (ImageView) com.facebook.appevents.c.u(view, i2);
            if (imageView2 != null && (viewU = com.facebook.appevents.c.u(view, (i2 = in.swiggy.dls.componentkit.g.separator_view))) != null) {
                return new m2((ConstraintLayout) view, imageView, imageView2, viewU);
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
        return null;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f80592a;
    }
}
