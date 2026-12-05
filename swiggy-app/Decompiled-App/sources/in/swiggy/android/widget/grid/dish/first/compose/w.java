package in.swiggy.android.widget.grid.dish.first.compose;

import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstDietaryType;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class w implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72354a;
    public final /* synthetic */ GridDishFirstDietaryType b;

    public /* synthetic */ w(GridDishFirstDietaryType gridDishFirstDietaryType, int i2, int i3) {
        this.f72354a = i3;
        this.b = gridDishFirstDietaryType;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f72354a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                z.c(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                z.c(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 2:
                z.c(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 3:
                d0.a(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                d0.a(this.b, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
