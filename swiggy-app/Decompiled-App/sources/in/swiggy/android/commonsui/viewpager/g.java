package in.swiggy.android.commonsui.viewpager;

import androidx.viewpager2.widget.ViewPager2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewPager2 f33029a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u1 f33030c;

    public g(ViewPager2 viewPager2, long j2) {
        viewPager2.getClass();
        this.f33029a = viewPager2;
        this.b = j2;
    }

    public final void a(d0 d0Var) {
        u1 u1Var = this.f33030c;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f33030c = n.w(d0Var, null, null, new ViewPager2AutoScrollHelper$startAutoScroll$1(this, d0Var, null), 3);
    }
}
