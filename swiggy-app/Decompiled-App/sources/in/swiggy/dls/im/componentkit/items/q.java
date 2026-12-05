package in.swiggy.dls.im.componentkit.items;

import in.swiggy.dls.componentkit.menuitem.RecommendedDishFirstRevampedItemToingV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class q implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83974a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f83975c;

    public /* synthetic */ q(Object obj, int i2, int i3) {
        this.f83974a = i3;
        this.f83975c = obj;
        this.b = i2;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0021  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f83974a;
        int i3 = this.b;
        Object obj = this.f83975c;
        switch (i2) {
            case 0:
                in.swiggy.android.food.feature.offers.bottomsheet.a aVar = ((r) obj).f83980h;
                if (aVar != null) {
                    aVar.invoke(Integer.valueOf(i3));
                }
                break;
            default:
                RecommendedDishFirstRevampedItemToingV2 recommendedDishFirstRevampedItemToingV2 = (RecommendedDishFirstRevampedItemToingV2) obj;
                recommendedDishFirstRevampedItemToingV2.f80991j = i3;
                if (recommendedDishFirstRevampedItemToingV2.f80992k) {
                    int i4 = recommendedDishFirstRevampedItemToingV2.f80993l;
                    if (i4 <= 0 || i3 != 1) {
                        recommendedDishFirstRevampedItemToingV2.f80988g.postDelayed(recommendedDishFirstRevampedItemToingV2.n, 3500L);
                    } else {
                        int i5 = recommendedDishFirstRevampedItemToingV2.f80994m + 1;
                        recommendedDishFirstRevampedItemToingV2.f80994m = i5;
                        if (i5 < i4) {
                            recommendedDishFirstRevampedItemToingV2.f80988g.postDelayed(recommendedDishFirstRevampedItemToingV2.n, 3500L);
                        }
                    }
                }
                break;
        }
        return Unit.f87273a;
    }
}
