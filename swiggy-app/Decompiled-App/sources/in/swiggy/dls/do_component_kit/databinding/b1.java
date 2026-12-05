package in.swiggy.dls.do_component_kit.databinding;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager2.widget.ViewPager2;
import in.swiggy.dls.common_component_kit.view.dotIndicator.DotIndicator;

/* JADX INFO: loaded from: classes8.dex */
public final class b1 implements androidx.viewbinding.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f82651a;
    public final DotIndicator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewPager2 f82652c;

    public b1(ViewGroup viewGroup, DotIndicator dotIndicator, ViewPager2 viewPager2) {
        this.f82651a = viewGroup;
        this.b = dotIndicator;
        this.f82652c = viewPager2;
    }

    @Override // androidx.viewbinding.a
    public final View getRoot() {
        return this.f82651a;
    }
}
