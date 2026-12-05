package in.swiggy.android.feature.collection;

import androidx.compose.runtime.w2;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48006a;
    public final /* synthetic */ in.swiggy.android.bottombar.interfaces.e b;

    public /* synthetic */ b0(in.swiggy.android.bottombar.interfaces.e eVar, int i2) {
        this.f48006a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f48006a;
        in.swiggy.android.bottombar.interfaces.e eVar = this.b;
        switch (i2) {
            case 0:
                k0 k0Var = (k0) eVar;
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                ((Integer) obj2).getClass();
                k0Var.t6 = true;
                int iB6 = k0Var.B6(iIntValue);
                Function2 function2 = k0Var.B7;
                if (function2 != null) {
                    ((CollectionFloatingCtaCoordinator$bind$1) function2).invoke(num, Integer.valueOf(iB6));
                }
                break;
            case 1:
                String str = (String) obj;
                HashMap map = (HashMap) obj2;
                str.getClass();
                map.getClass();
                ((k0) eVar).c5.c(map, "deeplink", str);
                break;
            default:
                CollectionFragment collectionFragment = (CollectionFragment) eVar;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i3 = CollectionFragment.w2;
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    in.swiggy.android.composer.feature.restaurantclosing.b bVar = (in.swiggy.android.composer.feature.restaurantclosing.b) ((w2) collectionFragment.r2).getValue();
                    if (bVar == null) {
                        i0Var.j0(-777740152);
                    } else {
                        i0Var.j0(-777740151);
                        in.swiggy.android.composer.feature.restaurantclosing.a.a(bVar, null, i0Var, 0, 2);
                    }
                    i0Var.s(false);
                } else {
                    i0Var.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
