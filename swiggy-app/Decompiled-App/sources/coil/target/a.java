package coil.target;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import coil.transition.g;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements g, DefaultLifecycleObserver, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f13404a;
    public final ImageView b;

    public a(ImageView imageView) {
        this.b = imageView;
    }

    @Override // coil.target.b
    public final void a(Drawable drawable) {
        c(drawable);
    }

    public final void b() {
        Object drawable = this.b.getDrawable();
        Animatable animatable = drawable instanceof Animatable ? (Animatable) drawable : null;
        if (animatable == null) {
            return;
        }
        if (this.f13404a) {
            animatable.start();
        } else {
            animatable.stop();
        }
    }

    public final void c(Drawable drawable) {
        ImageView imageView = this.b;
        Object drawable2 = imageView.getDrawable();
        Animatable animatable = drawable2 instanceof Animatable ? (Animatable) drawable2 : null;
        if (animatable != null) {
            animatable.stop();
        }
        imageView.setImageDrawable(drawable);
        b();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return Intrinsics.e(this.b, ((a) obj).b);
        }
        return false;
    }

    @Override // coil.target.b
    public final void f(Drawable drawable) {
        c(drawable);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner lifecycleOwner) {
        this.f13404a = true;
        b();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner lifecycleOwner) {
        this.f13404a = false;
        b();
    }

    @Override // coil.target.b
    public final void q(Drawable drawable) {
        c(drawable);
    }

    @Override // coil.transition.g
    public final Drawable u() {
        return this.b.getDrawable();
    }
}
