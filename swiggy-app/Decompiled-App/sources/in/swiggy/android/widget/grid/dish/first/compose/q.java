package in.swiggy.android.widget.grid.dish.first.compose;

import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstDietaryType;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class q implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72317a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ GridDishFirstDietaryType f72318c;

    public /* synthetic */ q(String str, GridDishFirstDietaryType gridDishFirstDietaryType, int i2, int i3) {
        this.f72317a = i3;
        this.b = str;
        this.f72318c = gridDishFirstDietaryType;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f72317a;
        GridDishFirstDietaryType gridDishFirstDietaryType = this.f72318c;
        String str = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                t.g(str, gridDishFirstDietaryType, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                a1.i(str, gridDishFirstDietaryType, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
