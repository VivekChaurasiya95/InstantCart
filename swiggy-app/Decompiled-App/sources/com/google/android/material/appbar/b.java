package com.google.android.material.appbar;

import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.accessibility.p;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CoordinatorLayout f21872a;
    public final /* synthetic */ AppBarLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f21873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f21874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout.BaseBehavior f21875e;

    public b(AppBarLayout.BaseBehavior baseBehavior, CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i2) {
        this.f21875e = baseBehavior;
        this.f21872a = coordinatorLayout;
        this.b = appBarLayout;
        this.f21873c = view;
        this.f21874d = i2;
    }

    @Override // androidx.core.view.accessibility.p
    public final boolean p(View view) {
        this.f21875e.y(this.f21872a, this.b, this.f21873c, this.f21874d, new int[]{0, 0});
        return true;
    }
}
