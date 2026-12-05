package com.google.android.material.behavior;

import android.view.View;
import android.view.ViewParent;
import androidx.camera.camera2.internal.e0;
import androidx.core.view.x0;
import com.google.android.gms.dynamic.d;
import com.google.android.material.snackbar.f;
import com.google.android.material.snackbar.l;
import in.swiggy.android.commons.utils.c;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21929e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SwipeDismissBehavior f21930f;

    public a(SwipeDismissBehavior swipeDismissBehavior) {
        this.f21930f = swipeDismissBehavior;
    }

    @Override // in.swiggy.android.commons.utils.c
    public final int B(View view) {
        return view.getWidth();
    }

    @Override // in.swiggy.android.commons.utils.c
    public final void N(View view, int i2) {
        this.f21929e = i2;
        this.f21928d = view.getLeft();
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }

    @Override // in.swiggy.android.commons.utils.c
    public final void O(int i2) {
        d dVar = this.f21930f.b;
        if (dVar != null) {
            f fVar = ((l) dVar.b).p;
            if (i2 == 0) {
                androidx.appcompat.view.f.H().X(fVar);
            } else if (i2 == 1 || i2 == 2) {
                androidx.appcompat.view.f.H().V(fVar);
            }
        }
    }

    @Override // in.swiggy.android.commons.utils.c
    public final void P(View view, int i2, int i3) {
        float f2 = this.f21928d;
        float width = view.getWidth();
        SwipeDismissBehavior swipeDismissBehavior = this.f21930f;
        float f3 = (width * swipeDismissBehavior.f21925e) + f2;
        float width2 = (view.getWidth() * swipeDismissBehavior.f21926f) + this.f21928d;
        float f4 = i2;
        if (f4 <= f3) {
            view.setAlpha(1.0f);
        } else if (f4 >= width2) {
            view.setAlpha(b.DEFAULT_ASPECT_RATIO);
        } else {
            view.setAlpha(Math.min(Math.max(b.DEFAULT_ASPECT_RATIO, 1.0f - ((f4 - f3) / (width2 - f3))), 1.0f));
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    @Override // in.swiggy.android.commons.utils.c
    public final void Q(View view, float f2, float f3) {
        int left;
        int i2;
        int i3;
        d dVar;
        this.f21929e = -1;
        int width = view.getWidth();
        boolean z = false;
        SwipeDismissBehavior swipeDismissBehavior = this.f21930f;
        if (f2 != b.DEFAULT_ASPECT_RATIO) {
            WeakHashMap weakHashMap = x0.f10008a;
            boolean z2 = view.getLayoutDirection() == 1;
            int i4 = swipeDismissBehavior.f21924d;
            if (i4 != 2 && (i4 != 0 ? i4 != 1 || (!z2 ? f2 < b.DEFAULT_ASPECT_RATIO : f2 > b.DEFAULT_ASPECT_RATIO) : !z2 ? f2 > b.DEFAULT_ASPECT_RATIO : f2 < b.DEFAULT_ASPECT_RATIO)) {
                i3 = this.f21928d;
            } else {
                left = view.getLeft();
                i2 = this.f21928d;
                if (left < i2) {
                    i3 = i2 - width;
                } else {
                    i3 = i2 + width;
                }
                z = true;
            }
        } else {
            if (Math.abs(view.getLeft() - this.f21928d) >= Math.round(view.getWidth() * 0.5f)) {
                left = view.getLeft();
                i2 = this.f21928d;
                if (left < i2) {
                    i3 = i2 - width;
                } else {
                    i3 = i2 + width;
                }
                z = true;
            } else {
                i3 = this.f21928d;
            }
        }
        if (swipeDismissBehavior.f21922a.o(i3, view.getTop())) {
            e0 e0Var = new e0(swipeDismissBehavior, view, z);
            WeakHashMap weakHashMap2 = x0.f10008a;
            view.postOnAnimation(e0Var);
        } else {
            if (!z || (dVar = swipeDismissBehavior.b) == null) {
                return;
            }
            dVar.o(view);
        }
    }

    @Override // in.swiggy.android.commons.utils.c
    public final boolean c0(View view, int i2) {
        int i3 = this.f21929e;
        return (i3 == -1 || i3 == i2) && this.f21930f.s(view);
    }

    @Override // in.swiggy.android.commons.utils.c
    public final int r(View view, int i2) {
        int width;
        int width2;
        WeakHashMap weakHashMap = x0.f10008a;
        boolean z = view.getLayoutDirection() == 1;
        int i3 = this.f21930f.f21924d;
        if (i3 == 0) {
            width = this.f21928d;
            if (z) {
                width -= view.getWidth();
                width2 = this.f21928d;
            } else {
                width2 = view.getWidth() + width;
            }
        } else {
            int i4 = this.f21928d;
            if (i3 != 1) {
                width = i4 - view.getWidth();
                width2 = this.f21928d + view.getWidth();
            } else if (z) {
                width2 = view.getWidth() + i4;
                width = i4;
            } else {
                width = i4 - view.getWidth();
                width2 = this.f21928d;
            }
        }
        return Math.min(Math.max(width, i2), width2);
    }

    @Override // in.swiggy.android.commons.utils.c
    public final int s(View view, int i2) {
        return view.getTop();
    }
}
