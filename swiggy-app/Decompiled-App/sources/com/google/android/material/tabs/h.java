package com.google.android.material.tabs;

import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22451a;
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TabLayout f22452c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f22453d;

    public final void a() {
        TabLayout tabLayout = this.f22452c;
        if (tabLayout != null) {
            tabLayout.n(this);
        } else {
            com.google.gson.internal.c.t("Tab not attached to a TabLayout");
        }
    }
}
