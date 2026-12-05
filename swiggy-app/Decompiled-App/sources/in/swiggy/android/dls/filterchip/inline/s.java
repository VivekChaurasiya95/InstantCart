package in.swiggy.android.dls.filterchip.inline;

import android.view.ViewGroup;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class s implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45143a;
    public final /* synthetic */ MoreFilterChip b;

    public /* synthetic */ s(MoreFilterChip moreFilterChip, int i2) {
        this.f45143a = i2;
        this.b = moreFilterChip;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f45143a;
        MoreFilterChip moreFilterChip = this.b;
        switch (i2) {
            case 0:
                int i3 = MoreFilterChip.B;
                return Integer.valueOf(moreFilterChip.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.dimen_22dp));
            default:
                int i4 = MoreFilterChip.B;
                moreFilterChip.setMinWidth(moreFilterChip.r);
                moreFilterChip.setMaxWidth(moreFilterChip.s);
                ViewGroup.LayoutParams layoutParams = moreFilterChip.getLayoutParams();
                layoutParams.width = -2;
                moreFilterChip.setLayoutParams(layoutParams);
                moreFilterChip.requestLayout();
                moreFilterChip.A();
                return Unit.f87273a;
        }
    }
}
