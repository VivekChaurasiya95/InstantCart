package in.swiggy.dls.componentkit.menuitem;

import android.animation.StateListAnimator;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.dls.componentkit.databinding.r0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f81013a;
    public final /* synthetic */ ConstraintLayout b;

    public /* synthetic */ a0(ConstraintLayout constraintLayout, int i2) {
        this.f81013a = i2;
        this.b = constraintLayout;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f81013a;
        ConstraintLayout constraintLayout = this.b;
        switch (i2) {
            case 0:
                StateListAnimator stateListAnimator = RecommendedDishFirstRevampedItemToingBoldV2.n;
                return (r0) androidx.work.impl.utils.a.o((RecommendedDishFirstRevampedItemToingBoldV2) constraintLayout, RecommendedDishFirstRevampedItemToingBoldV2$binding$2$1.b);
            case 1:
                int i3 = RecommendedDishFirstRevampedItemToing.f80965g;
                return ((RecommendedDishFirstRevampedItemToing) constraintLayout).getResources().getString(in.swiggy.dls.componentkit.l.dls_ck_restaurant_name_prefix);
            default:
                int i4 = RecommendedDishFirstRevampedItemToingV2.o;
                return ((RecommendedDishFirstRevampedItemToingV2) constraintLayout).getResources().getString(in.swiggy.dls.componentkit.l.dls_ck_restaurant_name_prefix);
        }
    }
}
