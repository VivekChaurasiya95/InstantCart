package com.google.android.material.tabs;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements androidx.viewpager.widget.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f22454a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22455c;

    public i(TabLayout tabLayout) {
        this.f22454a = new WeakReference(tabLayout);
    }

    @Override // androidx.viewpager.widget.f
    public final void a(float f2, int i2) {
        TabLayout tabLayout = (TabLayout) this.f22454a.get();
        if (tabLayout != null) {
            int i3 = this.f22455c;
            tabLayout.q(i2, f2, i3 != 2 || this.b == 1, (i3 == 2 && this.b == 0) ? false : true);
        }
    }

    @Override // androidx.viewpager.widget.f
    public final void b(int i2) {
        this.b = this.f22455c;
        this.f22455c = i2;
    }

    @Override // androidx.viewpager.widget.f
    public final void c(int i2) {
        TabLayout tabLayout = (TabLayout) this.f22454a.get();
        if (tabLayout == null || tabLayout.getSelectedTabPosition() == i2 || i2 >= tabLayout.getTabCount()) {
            return;
        }
        int i3 = this.f22455c;
        tabLayout.o(tabLayout.g(i2), i3 == 0 || (i3 == 2 && this.b == 0));
    }
}
