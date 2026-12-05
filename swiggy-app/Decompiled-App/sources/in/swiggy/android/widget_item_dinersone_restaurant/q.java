package in.swiggy.android.widget_item_dinersone_restaurant;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DinersoneRestaurantEntity;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public class q extends c {
    public final DinersoneRestaurantEntity N;
    public final IFeatureFlags O;
    public final Lazy P;
    public final Lazy Q;
    public final Lazy R;
    public final Lazy S;
    public final String T;
    public final ObservableField U;
    public final ObservableBoolean V;
    public final String W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(DinersoneRestaurantEntity dinersoneRestaurantEntity, final int i2, final int i3, int i4, in.swiggy.android.analytics.interfaces.a aVar, String str, in.swiggy.android.exoplayer.b bVar, IFeatureFlags iFeatureFlags) {
        super(dinersoneRestaurantEntity, i2, i3, i4, aVar, str, bVar);
        str.getClass();
        this.N = dinersoneRestaurantEntity;
        this.O = iFeatureFlags;
        final int i5 = 0;
        this.P = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget_item_dinersone_restaurant.o
            public final /* synthetic */ q b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                q qVar = this.b;
                switch (i6) {
                    case 0:
                        return Integer.valueOf(qVar.T0().n(in.swiggy.android.commonsui.ui.g.dimen_112dp));
                    default:
                        IFeatureFlags iFeatureFlags2 = qVar.O;
                        iFeatureFlags2.getClass();
                        return String.valueOf(com.facebook.appevents.j.O(iFeatureFlags2.getValue("enable_async_viewstub"), false));
                }
            }
        });
        this.Q = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.widget_item_dinersone_restaurant.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                q qVar = this;
                int iIntValue = i2;
                switch (i6) {
                    case 0:
                        if (iIntValue <= 0) {
                            iIntValue = ((Number) qVar.P.getF87262a()).intValue();
                        }
                        return Integer.valueOf(iIntValue);
                    default:
                        if (iIntValue <= 0) {
                            iIntValue = ((Number) qVar.P.getF87262a()).intValue();
                        }
                        return Integer.valueOf(iIntValue);
                }
            }
        });
        final int i6 = 1;
        this.R = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.widget_item_dinersone_restaurant.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                q qVar = this;
                int iIntValue = i3;
                switch (i7) {
                    case 0:
                        if (iIntValue <= 0) {
                            iIntValue = ((Number) qVar.P.getF87262a()).intValue();
                        }
                        return Integer.valueOf(iIntValue);
                    default:
                        if (iIntValue <= 0) {
                            iIntValue = ((Number) qVar.P.getF87262a()).intValue();
                        }
                        return Integer.valueOf(iIntValue);
                }
            }
        });
        this.S = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget_item_dinersone_restaurant.o
            public final /* synthetic */ q b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                q qVar = this.b;
                switch (i7) {
                    case 0:
                        return Integer.valueOf(qVar.T0().n(in.swiggy.android.commonsui.ui.g.dimen_112dp));
                    default:
                        IFeatureFlags iFeatureFlags2 = qVar.O;
                        iFeatureFlags2.getClass();
                        return String.valueOf(com.facebook.appevents.j.O(iFeatureFlags2.getValue("enable_async_viewstub"), false));
                }
            }
        });
        String name = dinersoneRestaurantEntity.getData().getName();
        this.T = name == null ? "" : name;
        this.U = new ObservableField();
        this.V = new ObservableBoolean(false);
        this.W = androidx.camera.camera2.internal.l.o(dinersoneRestaurantEntity.getData().getName(), (String) this.J.getF87262a());
    }

    public String V0() {
        return this.N.getData().getLocality();
    }
}
