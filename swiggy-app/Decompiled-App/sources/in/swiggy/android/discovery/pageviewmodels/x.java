package in.swiggy.android.discovery.pageviewmodels;

import in.swiggy.android.overlay.data.OverlayType;
import in.swiggy.android.swiggylynx.model.address.edit.OperationType;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class x implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42281a;
    public final /* synthetic */ in.swiggy.android.mvvm.aarch.a b;

    public /* synthetic */ x(in.swiggy.android.mvvm.aarch.a aVar, int i2) {
        this.f42281a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f42281a;
        in.swiggy.android.mvvm.aarch.a aVar = this.b;
        switch (i2) {
            case 0:
                c0 c0Var = (c0) aVar;
                int iIntValue = ((Integer) obj).intValue();
                int iIntValue2 = ((Integer) obj2).intValue();
                c0Var.x3.f(iIntValue);
                c0Var.y3.f(iIntValue2);
                break;
            case 1:
                c0 c0Var2 = (c0) aVar;
                OperationType operationType = (OperationType) obj;
                Address address = (Address) obj2;
                operationType.getClass();
                address.getClass();
                if (!c0Var2.o3) {
                    in.swiggy.android.composer.feature.referral.ui.t tVar = new in.swiggy.android.composer.feature.referral.ui.t(21, c0Var2, address, operationType);
                    if (c0Var2.u4().e()) {
                        in.swiggy.android.overlay.handler.b bVarU4 = c0Var2.u4();
                        in.swiggy.android.overlay.handler.b bVarU5 = c0Var2.u4();
                        OverlayType overlayType = OverlayType.ORDER_FOR_OTHERS_OVERLAY;
                        int iC = bVarU5.c(overlayType);
                        c0Var2.u4();
                        bVarU4.a(new in.swiggy.android.overlay.data.c(new in.swiggy.android.overlay.data.b(iC, kotlin.collections.z.c(0), overlayType, (Function0) new a(tVar, 3), (Function0) new w(c0Var2, 29), false, (String) null, 192)), false);
                    } else {
                        tVar.invoke();
                    }
                }
                break;
            default:
                String str = (String) obj;
                in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar = (in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) obj2;
                str.getClass();
                bVar.getClass();
                ((k) aVar).r3(str, bVar);
                break;
        }
        return Unit.f87273a;
    }
}
