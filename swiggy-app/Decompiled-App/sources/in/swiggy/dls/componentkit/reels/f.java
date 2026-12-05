package in.swiggy.dls.componentkit.reels;

import android.view.View;
import androidx.core.view.accessibility.p;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81687a;
    public final /* synthetic */ ReelView b;

    public /* synthetic */ f(ReelView reelView, int i2) {
        this.f81687a = i2;
        this.b = reelView;
    }

    @Override // androidx.core.view.accessibility.p
    public final boolean p(View view) {
        int i2 = this.f81687a;
        ReelView reelView = this.b;
        switch (i2) {
            case 0:
                int i3 = ReelView.o;
                view.getClass();
                reelView.f81657a.f80811h.performClick();
                break;
            case 1:
                int i4 = ReelView.o;
                view.getClass();
                reelView.f81657a.f80809f.performClick();
                break;
            default:
                int i5 = ReelView.o;
                view.getClass();
                reelView.f81657a.o.performClick();
                break;
        }
        return true;
    }
}
