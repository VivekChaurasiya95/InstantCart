package in.swiggy.address.formV2.ui.buildingPhoto;

import androidx.compose.runtime.i0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class q implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28182a;
    public final /* synthetic */ in.swiggy.address.formV2.statemanagers.buildingPhoto.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f28183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f28184d;

    public /* synthetic */ q(in.swiggy.address.formV2.statemanagers.buildingPhoto.c cVar, Function1 function1, Function0 function0) {
        this.f28182a = 1;
        this.b = cVar;
        this.f28183c = function1;
        this.f28184d = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        in.swiggy.address.formV2.statemanagers.buildingPhoto.j iVar;
        int i2 = this.f28182a;
        Function0 function0 = this.f28184d;
        Function1 function1 = this.f28183c;
        in.swiggy.address.formV2.statemanagers.buildingPhoto.c cVar = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                num.getClass();
                in.swiggy.android.commons.utils.c.a(cVar, function1, function0, mVar, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 1:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    if (cVar instanceof in.swiggy.address.formV2.statemanagers.buildingPhoto.a) {
                        iVar = new in.swiggy.address.formV2.statemanagers.buildingPhoto.h(((in.swiggy.address.formV2.statemanagers.buildingPhoto.a) cVar).f27929a);
                    } else {
                        iVar = null;
                        if (!(cVar instanceof in.swiggy.address.formV2.statemanagers.buildingPhoto.b)) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        String str = ((in.swiggy.address.formV2.statemanagers.buildingPhoto.b) cVar).f27932c;
                        if (str != null) {
                            iVar = new in.swiggy.address.formV2.statemanagers.buildingPhoto.i(str);
                        }
                    }
                    in.swiggy.address.formV2.statemanagers.buildingPhoto.j jVar = iVar;
                    String strA = cVar.a();
                    boolean zG = i0Var.g(function1) | i0Var.g(cVar);
                    Object objU = i0Var.U();
                    if (zG || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new com.moengage.pushbase.internal.action.b(function1, cVar, false, 10);
                        i0Var.t0(objU);
                    }
                    in.swiggy.android.commons.utils.c.b(jVar, strA, (Function0) objU, this.f28184d, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            default:
                num.getClass();
                in.swiggy.android.commons.utils.c.a(cVar, function1, function0, mVar, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ q(in.swiggy.address.formV2.statemanagers.buildingPhoto.c cVar, Function1 function1, Function0 function0, int i2, int i3) {
        this.f28182a = i3;
        this.b = cVar;
        this.f28183c = function1;
        this.f28184d = function0;
    }
}
