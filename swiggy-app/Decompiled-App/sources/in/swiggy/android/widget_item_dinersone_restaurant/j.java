package in.swiggy.android.widget_item_dinersone_restaurant;

import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class j extends c implements in.swiggy.android.listingkit.interfaces.o {
    public final DinersoneRestaurantEntity N;
    public final Lazy O;
    public final Lazy P;
    public final Lazy Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(DinersoneRestaurantEntity dinersoneRestaurantEntity, final int i2, final int i3, int i4, in.swiggy.android.analytics.interfaces.a aVar, String str, in.swiggy.android.exoplayer.b bVar) {
        super(dinersoneRestaurantEntity, i2, i3, i4, aVar, str, bVar);
        str.getClass();
        this.N = dinersoneRestaurantEntity;
        final int i5 = 0;
        this.O = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.widget_item_dinersone_restaurant.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                j jVar = this;
                int iN = i2;
                switch (i6) {
                    case 0:
                        if (iN <= 0) {
                            iN = jVar.T0().n(in.swiggy.android.commonsui.ui.g.dimen_280dp);
                        }
                        return Integer.valueOf(iN);
                    default:
                        if (iN <= 0) {
                            iN = jVar.T0().n(in.swiggy.android.commonsui.ui.g.dimen_320dp);
                        }
                        return Integer.valueOf(iN);
                }
            }
        });
        final int i6 = 1;
        this.P = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.widget_item_dinersone_restaurant.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                j jVar = this;
                int iN = i3;
                switch (i7) {
                    case 0:
                        if (iN <= 0) {
                            iN = jVar.T0().n(in.swiggy.android.commonsui.ui.g.dimen_280dp);
                        }
                        return Integer.valueOf(iN);
                    default:
                        if (iN <= 0) {
                            iN = jVar.T0().n(in.swiggy.android.commonsui.ui.g.dimen_320dp);
                        }
                        return Integer.valueOf(iN);
                }
            }
        });
        this.Q = LazyKt.lazy(new h(this, 1));
    }

    @Override // in.swiggy.android.listingkit.interfaces.o
    public final int b() {
        return ((Number) this.Q.getF87262a()).intValue();
    }
}
