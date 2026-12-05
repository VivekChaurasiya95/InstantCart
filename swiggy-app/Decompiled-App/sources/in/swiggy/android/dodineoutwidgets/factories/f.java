package in.swiggy.android.dodineoutwidgets.factories;

import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineoutRestaurantLuxeTileEntity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46571a;
    public final /* synthetic */ l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DineoutRestaurantLuxeTileEntity f46572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f46573d;

    public /* synthetic */ f(l lVar, DineoutRestaurantLuxeTileEntity dineoutRestaurantLuxeTileEntity, int i2, int i3) {
        this.f46571a = i3;
        this.b = lVar;
        this.f46572c = dineoutRestaurantLuxeTileEntity;
        this.f46573d = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f46571a;
        int i3 = this.f46573d;
        DineoutRestaurantLuxeTileEntity dineoutRestaurantLuxeTileEntity = this.f46572c;
        l lVar = this.b;
        switch (i2) {
            case 0:
                lVar.c(dineoutRestaurantLuxeTileEntity, i3, false);
                break;
            default:
                lVar.c(dineoutRestaurantLuxeTileEntity, i3, true);
                break;
        }
        return Unit.f87273a;
    }
}
