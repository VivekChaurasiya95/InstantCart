package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.coordinatorlayout.widget.b;
import androidx.core.view.x0;
import androidx.customview.widget.e;
import com.google.android.exoplayer2.text.pgs.c;
import com.google.android.gms.dynamic.d;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class SwipeDismissBehavior<V extends View> extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f21922a;
    public d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f21923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21924d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f21925e = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f21926f = 0.5f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f21927g = new a(this);

    @Override // androidx.coordinatorlayout.widget.b
    public boolean g(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean zP = this.f21923c;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            zP = coordinatorLayout.p(view, (int) motionEvent.getX(), (int) motionEvent.getY());
            this.f21923c = zP;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f21923c = false;
        }
        if (!zP) {
            return false;
        }
        if (this.f21922a == null) {
            this.f21922a = new e(coordinatorLayout.getContext(), coordinatorLayout, this.f21927g);
        }
        return this.f21922a.p(motionEvent);
    }

    @Override // androidx.coordinatorlayout.widget.b
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i2) {
        WeakHashMap weakHashMap = x0.f10008a;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
            x0.l(view, 1048576);
            x0.i(view, 0);
            if (s(view)) {
                x0.m(view, androidx.core.view.accessibility.b.f9877m, null, new c(this, 5));
            }
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.b
    public final boolean r(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        e eVar = this.f21922a;
        if (eVar == null) {
            return false;
        }
        eVar.j(motionEvent);
        return true;
    }

    public boolean s(View view) {
        return true;
    }
}
