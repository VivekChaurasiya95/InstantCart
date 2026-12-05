package com.google.android.material.tabs;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public final class m extends androidx.viewpager2.widget.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f22470a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22471c = 0;
    public int b = 0;

    public m(TabLayout tabLayout) {
        this.f22470a = new WeakReference(tabLayout);
    }

    @Override // androidx.viewpager2.widget.j
    public final void a(int i2) {
        this.b = this.f22471c;
        this.f22471c = i2;
    }

    @Override // androidx.viewpager2.widget.j
    public final void b(int i2, float f2, int i3) {
        TabLayout tabLayout = (TabLayout) this.f22470a.get();
        if (tabLayout != null) {
            int i4 = this.f22471c;
            tabLayout.q(i2, f2, i4 != 2 || this.b == 1, (i4 == 2 && this.b == 0) ? false : true);
        }
    }

    @Override // androidx.viewpager2.widget.j
    public final void c(int i2) {
        TabLayout tabLayout = (TabLayout) this.f22470a.get();
        if (tabLayout == null || tabLayout.getSelectedTabPosition() == i2 || i2 >= tabLayout.getTabCount()) {
            return;
        }
        int i3 = this.f22471c;
        tabLayout.o(tabLayout.g(i2), i3 == 0 || (i3 == 2 && this.b == 0));
    }
}
