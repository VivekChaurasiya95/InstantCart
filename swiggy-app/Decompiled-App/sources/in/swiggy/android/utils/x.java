package in.swiggy.android.utils;

import androidx.compose.runtime.i0;
import in.swiggy.android.mndutils.navigation.h1;
import in.swiggy.android.swiggylynx.model.address.edit.OperationType;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class x implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f68115a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x(Object obj, int i2) {
        this.f68115a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f68115a;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                y yVar = (y) obj3;
                OperationType operationType = (OperationType) obj;
                Address address = (Address) obj2;
                operationType.getClass();
                address.getClass();
                if (!((Boolean) yVar.b.invoke()).booleanValue()) {
                    yVar.f68117c.setValue(new in.swiggy.android.commons.utils.l(new h1(address, operationType, new OfoHalfCardHandlerDelegate$canPresentOFOHalfCard$1$1(3, yVar, y.class, "halfCardCallback", "halfCardCallback(Lin/swiggy/android/tejas/feature/address/model/Address;Lin/swiggy/android/swiggylynx/model/address/edit/OperationType;I)V", 0), yVar.f68120f)));
                }
                break;
            case 1:
                in.swiggy.android.tejas.feature.restaurant.model.k kVar = (in.swiggy.android.tejas.feature.restaurant.model.k) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    i0Var.j0(-571786002);
                    in.swiggy.android.composer.feature.landing.plan.benefittracker.d.b(kVar, i0Var, 0);
                    i0Var.s(false);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                kotlinx.coroutines.flow.c0 c0Var = (kotlinx.coroutines.flow.c0) obj3;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    org.slf4j.helpers.g.m0((in.swiggy.android.feature.print.model.l) androidx.compose.runtime.t.d(c0Var, i0Var2, 0).getValue(), i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
