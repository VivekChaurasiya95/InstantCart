package androidx.dynamicanimation.animation;

import in.swiggy.android.commonsui.viewpager.indicatordots.WormDotsIndicator;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends in.swiggy.android.widget.clustercard.di.a {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10500c;

    public /* synthetic */ d(Object obj, int i2) {
        this.b = i2;
        this.f10500c = obj;
    }

    @Override // in.swiggy.android.widget.clustercard.di.a
    public final void I(Object obj, float f2) {
        int i2 = this.b;
        Object obj2 = this.f10500c;
        switch (i2) {
            case 0:
                ((g) obj2).f10501a = f2;
                break;
            default:
                WormDotsIndicator wormDotsIndicator = (WormDotsIndicator) obj2;
                wormDotsIndicator.b.getLayoutParams().width = (int) f2;
                wormDotsIndicator.b.requestLayout();
                break;
        }
    }

    @Override // in.swiggy.android.widget.clustercard.di.a
    public final float r(Object obj) {
        int i2 = this.b;
        Object obj2 = this.f10500c;
        switch (i2) {
            case 0:
                return ((g) obj2).f10501a;
            default:
                return ((WormDotsIndicator) obj2).b.getLayoutParams().width;
        }
    }
}
