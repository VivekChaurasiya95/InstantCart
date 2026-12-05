package in.swiggy.android.feature.collection;

import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMealsSection;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final class g0 implements Function1 {
    public static final g0 b = new g0(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g0 f48053c = new g0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48054a;

    public /* synthetic */ g0(int i2) {
        this.f48054a = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f48054a) {
            case 0:
                return Boolean.valueOf(obj instanceof GridEntity);
            default:
                return Boolean.valueOf(obj instanceof GridMealsSection);
        }
    }
}
