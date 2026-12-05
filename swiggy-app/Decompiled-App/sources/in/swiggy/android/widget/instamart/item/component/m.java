package in.swiggy.android.widget.instamart.item.component;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class m implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73983a;
    public final /* synthetic */ FullWidthHorizontalComponent b;

    public /* synthetic */ m(FullWidthHorizontalComponent fullWidthHorizontalComponent, int i2) {
        this.f73983a = i2;
        this.b = fullWidthHorizontalComponent;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f73983a;
        FullWidthHorizontalComponent fullWidthHorizontalComponent = this.b;
        switch (i2) {
            case 0:
                in.swiggy.dls.im.componentkit.items.n0 n0Var = fullWidthHorizontalComponent.b;
                if (n0Var != null && n0Var.m0) {
                    fullWidthHorizontalComponent.f73788i = true;
                    fullWidthHorizontalComponent.l();
                }
                return Unit.f87273a;
            case 1:
                fullWidthHorizontalComponent.f73788i = false;
                fullWidthHorizontalComponent.l();
                return Unit.f87273a;
            default:
                int i3 = FullWidthHorizontalComponent.q;
                return Integer.valueOf(fullWidthHorizontalComponent.getResources().getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_3dp));
        }
    }
}
