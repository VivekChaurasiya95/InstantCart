package in.swiggy.android.dodigitalmenu.viewmodel;

import androidx.lifecycle.ViewModel;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.RestaurantMenuConfig;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46426a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewModel f46427c;

    public /* synthetic */ k(ViewModel viewModel, String str, int i2) {
        this.f46426a = i2;
        this.f46427c = viewModel;
        this.b = str;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b3  */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        DoDigitalMenuActivityViewModel$fetchMenuConfig$3$emit$1 doDigitalMenuActivityViewModel$fetchMenuConfig$3$emit$1;
        l lVar;
        int i2 = this.f46426a;
        String str = this.b;
        ViewModel viewModel = this.f46427c;
        switch (i2) {
            case 0:
                l lVar2 = (l) viewModel;
                if (dVar instanceof DoDigitalMenuActivityViewModel$fetchMenuConfig$3$emit$1) {
                    doDigitalMenuActivityViewModel$fetchMenuConfig$3$emit$1 = (DoDigitalMenuActivityViewModel$fetchMenuConfig$3$emit$1) dVar;
                    int i3 = doDigitalMenuActivityViewModel$fetchMenuConfig$3$emit$1.f46298d;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        doDigitalMenuActivityViewModel$fetchMenuConfig$3$emit$1.f46298d = i3 - Integer.MIN_VALUE;
                    } else {
                        doDigitalMenuActivityViewModel$fetchMenuConfig$3$emit$1 = new DoDigitalMenuActivityViewModel$fetchMenuConfig$3$emit$1(this, dVar);
                    }
                } else {
                    doDigitalMenuActivityViewModel$fetchMenuConfig$3$emit$1 = new DoDigitalMenuActivityViewModel$fetchMenuConfig$3$emit$1(this, dVar);
                }
                Object objA = doDigitalMenuActivityViewModel$fetchMenuConfig$3$emit$1.b;
                Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i4 = doDigitalMenuActivityViewModel$fetchMenuConfig$3$emit$1.f46298d;
                if (i4 == 0) {
                    kotlin.l.b(objA);
                    in.swiggy.android.swiggylynx.plugin.dinersCart.i iVar = lVar2.f46437e;
                    doDigitalMenuActivityViewModel$fetchMenuConfig$3$emit$1.f46296a = lVar2;
                    doDigitalMenuActivityViewModel$fetchMenuConfig$3$emit$1.f46298d = 1;
                    objA = iVar.a();
                    if (objA == obj2) {
                        return obj2;
                    }
                    lVar = lVar2;
                } else {
                    if (i4 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    lVar = doDigitalMenuActivityViewModel$fetchMenuConfig$3$emit$1.f46296a;
                    kotlin.l.b(objA);
                }
                lVar.f46443k = (RestaurantMenuConfig) objA;
                l.R3(lVar2, str, lVar2.f46443k);
                return Unit.f87273a;
            default:
                Object obj3 = ((Result) obj).f87264a;
                s0 s0Var = (s0) viewModel;
                kotlinx.coroutines.flow.q0 q0Var = s0Var.f46491c;
                in.swiggy.android.mvvm.services.k kVar = s0Var.f46490a;
                Throwable thA = Result.a(obj3);
                if (thA == null) {
                    in.swiggy.android.dodigitalmenu.usecase.m mVar = (in.swiggy.android.dodigitalmenu.usecase.m) obj3;
                    if (mVar.f46264a) {
                        in.swiggy.android.dodigitalmenu.ui.bottomsheet.a aVar = s0Var.f46499k;
                        if (aVar != null) {
                            aVar.invoke(str, mVar.f46267e);
                        }
                        s0Var.J3();
                    } else {
                        in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.a aVar2 = new in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.a(s0Var.f46496h, s0Var.f46495g.length(), kVar.getString(in.swiggy.dls.dodigitalmenu.f.wrong_pin_error), kVar.getString(in.swiggy.dls.dodigitalmenu.f.confirm_pin), false, new r0(s0Var, 2), new q0(s0Var, 4));
                        q0Var.getClass();
                        q0Var.l(null, aVar2);
                    }
                } else {
                    String message = thA.getMessage();
                    if (message == null) {
                        message = kVar.getString(in.swiggy.dls.dodigitalmenu.f.wrong_pin_error);
                    } else {
                        if (message.length() <= 0) {
                            message = null;
                        }
                        if (message == null) {
                            message = kVar.getString(in.swiggy.dls.dodigitalmenu.f.wrong_pin_error);
                        }
                    }
                    in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.a aVar3 = new in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.a(s0Var.f46496h, s0Var.f46495g.length(), message, kVar.getString(in.swiggy.dls.dodigitalmenu.f.confirm_pin), false, new r0(s0Var, 3), new q0(s0Var, 5));
                    q0Var.getClass();
                    q0Var.l(null, aVar3);
                }
                return Unit.f87273a;
        }
    }
}
