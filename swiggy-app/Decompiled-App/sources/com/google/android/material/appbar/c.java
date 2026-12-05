package com.google.android.material.appbar;

import android.view.View;
import androidx.core.view.accessibility.p;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f21876a;
    public final /* synthetic */ boolean b;

    public c(AppBarLayout appBarLayout, boolean z) {
        this.f21876a = appBarLayout;
        this.b = z;
    }

    @Override // androidx.core.view.accessibility.p
    public final boolean p(View view) {
        this.f21876a.setExpanded(this.b);
        return true;
    }
}
