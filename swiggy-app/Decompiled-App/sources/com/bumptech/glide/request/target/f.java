package com.bumptech.glide.request.target;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class f implements i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f15588d = com.bumptech.glide.i.glide_custom_view_target_tag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f15589a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Animatable f15590c;

    public f(ImageView imageView) {
        com.bumptech.glide.e.h(imageView, "Argument must not be null");
        this.f15589a = imageView;
        this.b = new k(imageView);
    }

    @Override // com.bumptech.glide.request.target.i
    public final com.bumptech.glide.request.c a() {
        Object tag = this.f15589a.getTag(f15588d);
        if (tag != null) {
            if (tag instanceof com.bumptech.glide.request.c) {
                return (com.bumptech.glide.request.c) tag;
            }
            com.google.gson.internal.c.t("You must not call setTag() on a view Glide is targeting");
        }
        return null;
    }

    @Override // com.bumptech.glide.manager.i
    public final void b() {
        Animatable animatable = this.f15590c;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Override // com.bumptech.glide.request.target.i
    public final void c(com.bumptech.glide.request.h hVar) {
        this.b.b.remove(hVar);
    }

    @Override // com.bumptech.glide.request.target.i
    public final void d(com.bumptech.glide.request.h hVar) {
        k kVar = this.b;
        ArrayList arrayList = kVar.b;
        View view = kVar.f15596a;
        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int iA = kVar.a(view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        int iA2 = kVar.a(view.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
        if ((iA > 0 || iA == Integer.MIN_VALUE) && (iA2 > 0 || iA2 == Integer.MIN_VALUE)) {
            hVar.l(iA, iA2);
            return;
        }
        if (!arrayList.contains(hVar)) {
            arrayList.add(hVar);
        }
        if (kVar.f15597c == null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            j jVar = new j(kVar);
            kVar.f15597c = jVar;
            viewTreeObserver.addOnPreDrawListener(jVar);
        }
    }

    @Override // com.bumptech.glide.request.target.i
    public final void e(Drawable drawable) {
        i(null);
        this.f15590c = null;
        this.f15589a.setImageDrawable(drawable);
    }

    @Override // com.bumptech.glide.request.target.i
    public final void f(Drawable drawable) {
        k kVar = this.b;
        ViewTreeObserver viewTreeObserver = kVar.f15596a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(kVar.f15597c);
        }
        kVar.f15597c = null;
        kVar.b.clear();
        Animatable animatable = this.f15590c;
        if (animatable != null) {
            animatable.stop();
        }
        i(null);
        this.f15590c = null;
        this.f15589a.setImageDrawable(drawable);
    }

    @Override // com.bumptech.glide.request.target.i
    public final void g(Object obj, com.bumptech.glide.request.transition.d dVar) {
        if (dVar != null && dVar.a(obj, this)) {
            if (!(obj instanceof Animatable)) {
                this.f15590c = null;
                return;
            }
            Animatable animatable = (Animatable) obj;
            this.f15590c = animatable;
            animatable.start();
            return;
        }
        i(obj);
        if (!(obj instanceof Animatable)) {
            this.f15590c = null;
            return;
        }
        Animatable animatable2 = (Animatable) obj;
        this.f15590c = animatable2;
        animatable2.start();
    }

    @Override // com.bumptech.glide.request.target.i
    public final void h(com.bumptech.glide.request.c cVar) {
        this.f15589a.setTag(f15588d, cVar);
    }

    public abstract void i(Object obj);

    @Override // com.bumptech.glide.request.target.i
    public final void j(Drawable drawable) {
        i(null);
        this.f15590c = null;
        this.f15589a.setImageDrawable(drawable);
    }

    @Override // com.bumptech.glide.manager.i
    public final void onStart() {
        Animatable animatable = this.f15590c;
        if (animatable != null) {
            animatable.start();
        }
    }

    public final String toString() {
        return "Target for: " + this.f15589a;
    }

    @Override // com.bumptech.glide.manager.i
    public final void onDestroy() {
    }
}
