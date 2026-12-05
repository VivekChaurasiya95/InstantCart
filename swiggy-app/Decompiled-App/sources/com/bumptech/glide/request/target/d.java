package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d implements i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f15586c = com.bumptech.glide.i.glide_custom_view_target_tag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f15587a;
    public final View b;

    public d(View view) {
        com.bumptech.glide.e.h(view, "Argument must not be null");
        this.b = view;
        this.f15587a = new c(view);
    }

    @Override // com.bumptech.glide.request.target.i
    public final com.bumptech.glide.request.c a() {
        Object tag = this.b.getTag(f15586c);
        if (tag != null) {
            if (tag instanceof com.bumptech.glide.request.c) {
                return (com.bumptech.glide.request.c) tag;
            }
            com.google.gson.internal.c.t("You must not pass non-R.id ids to setTag(id)");
        }
        return null;
    }

    @Override // com.bumptech.glide.manager.i
    public final void b() {
    }

    @Override // com.bumptech.glide.request.target.i
    public final void c(com.bumptech.glide.request.h hVar) {
        this.f15587a.b.remove(hVar);
    }

    @Override // com.bumptech.glide.request.target.i
    public final void d(com.bumptech.glide.request.h hVar) {
        c cVar = this.f15587a;
        ArrayList arrayList = cVar.b;
        View view = cVar.f15584a;
        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int iA = cVar.a(view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        int iA2 = cVar.a(view.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
        if ((iA > 0 || iA == Integer.MIN_VALUE) && (iA2 > 0 || iA2 == Integer.MIN_VALUE)) {
            hVar.l(iA, iA2);
            return;
        }
        if (!arrayList.contains(hVar)) {
            arrayList.add(hVar);
        }
        if (cVar.f15585c == null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            androidx.coordinatorlayout.widget.f fVar = new androidx.coordinatorlayout.widget.f(cVar);
            cVar.f15585c = fVar;
            viewTreeObserver.addOnPreDrawListener(fVar);
        }
    }

    @Override // com.bumptech.glide.request.target.i
    public final void e(Drawable drawable) {
        k();
    }

    @Override // com.bumptech.glide.request.target.i
    public final void f(Drawable drawable) {
        c cVar = this.f15587a;
        ViewTreeObserver viewTreeObserver = cVar.f15584a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(cVar.f15585c);
        }
        cVar.f15585c = null;
        cVar.b.clear();
        i();
    }

    @Override // com.bumptech.glide.request.target.i
    public final void h(com.bumptech.glide.request.c cVar) {
        this.b.setTag(f15586c, cVar);
    }

    public abstract void i();

    @Override // com.bumptech.glide.manager.i
    public final void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.i
    public final void onStart() {
    }

    public final String toString() {
        return "Target for: " + this.b;
    }

    public void k() {
    }
}
