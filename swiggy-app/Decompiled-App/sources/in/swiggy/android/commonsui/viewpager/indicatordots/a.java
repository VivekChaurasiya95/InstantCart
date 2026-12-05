package in.swiggy.android.commonsui.viewpager.indicatordots;

import android.view.View;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33043a;
    public final /* synthetic */ WormDotsIndicator b;

    public a(WormDotsIndicator wormDotsIndicator, int i2) {
        this.b = wormDotsIndicator;
        this.f33043a = i2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewPager viewPager;
        WormDotsIndicator wormDotsIndicator = this.b;
        if (!wormDotsIndicator.o || (viewPager = wormDotsIndicator.f33033d) == null || viewPager.getAdapter() == null) {
            return;
        }
        int iB = wormDotsIndicator.f33033d.getAdapter().b();
        int i2 = this.f33043a;
        if (i2 < iB) {
            wormDotsIndicator.f33033d.w(i2, true);
        }
    }
}
