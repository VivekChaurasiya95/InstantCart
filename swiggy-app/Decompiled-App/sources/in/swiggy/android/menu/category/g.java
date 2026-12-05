package in.swiggy.android.menu.category;

import androidx.compose.animation.core.v1;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends v1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f55687c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.mvvm.aarch.a f55688d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(Integer num, in.swiggy.android.mvvm.aarch.a aVar, int i2) {
        super(num, 8);
        this.f55687c = i2;
        this.f55688d = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.animation.core.v1
    public final void d(kotlin.reflect.k kVar, Comparable comparable, Comparable comparable2) {
        int i2 = this.f55687c;
        in.swiggy.android.mvvm.aarch.a aVar = this.f55688d;
        kVar.getClass();
        switch (i2) {
            case 0:
                int iIntValue = ((Number) comparable2).intValue();
                if (((Number) comparable).intValue() != iIntValue && iIntValue > 0) {
                    h hVar = (h) aVar;
                    String strV3 = hVar.V3(iIntValue, true);
                    strV3.getClass();
                    hVar.u = strV3;
                    break;
                }
                break;
            default:
                int iIntValue2 = ((Number) comparable2).intValue();
                if (((Number) comparable).intValue() != iIntValue2 && iIntValue2 > 0) {
                    j jVar = (j) aVar;
                    jVar.p = jVar.f55700d.e().getTitle() + " (" + iIntValue2 + ")";
                    break;
                }
                break;
        }
    }
}
