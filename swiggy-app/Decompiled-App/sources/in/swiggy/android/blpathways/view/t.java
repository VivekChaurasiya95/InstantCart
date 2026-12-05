package in.swiggy.android.blpathways.view;

import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30741a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ t(int i2, ViewGroup viewGroup) {
        this.f30741a = i2;
        this.b = viewGroup;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f30741a;
        ViewGroup viewGroup = this.b;
        switch (i2) {
            case 0:
                DecelerateInterpolator decelerateInterpolator = VerticalBlPathwaysView.q;
                int i3 = (int) ((VerticalBlPathwaysView) viewGroup).getResources().getDisplayMetrics().density;
                if (i3 < 1) {
                    i3 = 1;
                }
                return Integer.valueOf(i3);
            case 1:
                DecelerateInterpolator decelerateInterpolator2 = VerticalBlPathwaysView.q;
                return Integer.valueOf(((VerticalBlPathwaysView) viewGroup).getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_xxx_small));
            default:
                int i4 = AdaptiveBlPathwaysTabRow.o;
                ((AdaptiveBlPathwaysTabRow) viewGroup).o(false);
                return Unit.f87273a;
        }
    }
}
