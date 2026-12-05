package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f860a;
    public u2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f861c = 0;

    public z(ImageView imageView) {
        this.f860a = imageView;
    }

    public final void a() {
        u2 u2Var;
        ImageView imageView = this.f860a;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            l1.a(drawable);
        }
        if (drawable == null || (u2Var = this.b) == null) {
            return;
        }
        w.e(drawable, u2Var, imageView.getDrawableState());
    }

    public final void b(AttributeSet attributeSet, int i2) {
        int resourceId;
        ImageView imageView = this.f860a;
        androidx.work.impl.model.z zVarJ = androidx.work.impl.model.z.J(imageView.getContext(), attributeSet, androidx.appcompat.j.AppCompatImageView, i2);
        TypedArray typedArray = (TypedArray) zVarJ.f12685c;
        androidx.core.view.x0.n(imageView, imageView.getContext(), androidx.appcompat.j.AppCompatImageView, attributeSet, (TypedArray) zVarJ.f12685c, i2);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(androidx.appcompat.j.AppCompatImageView_srcCompat, -1)) != -1 && (drawable = com.bumptech.glide.e.q(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                l1.a(drawable);
            }
            if (typedArray.hasValue(androidx.appcompat.j.AppCompatImageView_tint)) {
                imageView.setImageTintList(zVarJ.o(androidx.appcompat.j.AppCompatImageView_tint));
            }
            if (typedArray.hasValue(androidx.appcompat.j.AppCompatImageView_tintMode)) {
                imageView.setImageTintMode(l1.c(typedArray.getInt(androidx.appcompat.j.AppCompatImageView_tintMode, -1), null));
            }
        } finally {
            zVarJ.K();
        }
    }

    public final void c(int i2) {
        ImageView imageView = this.f860a;
        if (i2 != 0) {
            Drawable drawableQ = com.bumptech.glide.e.q(imageView.getContext(), i2);
            if (drawableQ != null) {
                l1.a(drawableQ);
            }
            imageView.setImageDrawable(drawableQ);
        } else {
            imageView.setImageDrawable(null);
        }
        a();
    }
}
