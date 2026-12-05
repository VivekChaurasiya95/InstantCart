package in.swiggy.android.widget.grid.dish.first.compose;

import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstDietaryType;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71872a;
    public final /* synthetic */ GridDishFirstDietaryType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f71873c;

    public /* synthetic */ c(GridDishFirstDietaryType gridDishFirstDietaryType, androidx.compose.ui.q qVar, int i2, int i3) {
        this.f71872a = i3;
        this.b = gridDishFirstDietaryType;
        this.f71873c = qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f71872a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                j.b(this.b, this.f71873c, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                j.b(this.b, this.f71873c, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 2:
                p.e(this.b, this.f71873c, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                p.e(this.b, this.f71873c, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
