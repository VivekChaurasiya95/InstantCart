package in.swiggy.android.dodigitalmenu.viewmodel;

import in.swiggy.android.dodigitalmenu.model.response.TablePinData$PinStatus;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.DigitalMenuPinSyncPayLoad;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.viewmodel.DoDigitalMenuViewModel$observePinDataSignals$1$1$1", f = "DoDigitalMenuViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DoDigitalMenuViewModel$observePinDataSignals$1$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f46345a;
    public final /* synthetic */ DigitalMenuPinSyncPayLoad b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoDigitalMenuViewModel$observePinDataSignals$1$1$1(e0 e0Var, DigitalMenuPinSyncPayLoad digitalMenuPinSyncPayLoad, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f46345a = e0Var;
        this.b = digitalMenuPinSyncPayLoad;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DoDigitalMenuViewModel$observePinDataSignals$1$1$1(this.f46345a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DoDigitalMenuViewModel$observePinDataSignals$1$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        DigitalMenuPinSyncPayLoad digitalMenuPinSyncPayLoad = this.b;
        String parentOrderId = digitalMenuPinSyncPayLoad.getParentOrderId();
        if (parentOrderId == null) {
            parentOrderId = "";
        }
        e0 e0Var = this.f46345a;
        e0Var.p2 = parentOrderId;
        String pin = digitalMenuPinSyncPayLoad.getPin();
        String str = pin == null ? "" : pin;
        String tableNo = digitalMenuPinSyncPayLoad.getTableNo();
        String str2 = tableNo == null ? "" : tableNo;
        String hostName = digitalMenuPinSyncPayLoad.getHostName();
        in.swiggy.android.dodigitalmenu.model.response.d dVar = new in.swiggy.android.dodigitalmenu.model.response.d(TablePinData$PinStatus.USER_VERIFIED, str, str2, hostName == null ? "" : hostName, "", "", e0Var.p2);
        e0Var.c3.postValue(dVar);
        e0Var.W = true;
        e0Var.X = true;
        e0Var.a5(e0Var.n2, e0Var.o2, e0Var.p2);
        e0Var.l5(str);
        Boolean bool = (Boolean) e0Var.S2.getValue();
        if (bool != null && bool.booleanValue()) {
            e0Var.D4();
        }
        c cVar = (c) e0Var.z2.getValue();
        if (cVar != null) {
            cVar.f46385j = str2;
        }
        p0 p0Var = (p0) e0Var.D2.getValue();
        if (p0Var != null) {
            String str3 = e0Var.p2;
            p0Var.q = str2;
            p0Var.r = str;
            p0Var.s = str3;
        }
        h0 h0Var = (h0) e0Var.B2.getValue();
        if (h0Var != null) {
            String str4 = e0Var.o2;
            h0Var.f46412i = dVar;
            h0Var.f46413j = str4;
        }
        in.swiggy.android.dodineoutwidgets.viewmodels.offers.d dVar2 = (in.swiggy.android.dodineoutwidgets.viewmodels.offers.d) e0Var.K2.getValue();
        if (dVar2 != null) {
            e0Var.b5(dVar2);
        }
        in.swiggy.android.widget_item_textbanner.d dVar3 = (in.swiggy.android.widget_item_textbanner.d) e0Var.M2.getValue();
        if (dVar3 != null) {
            dVar3.f79412k = e0Var.p2;
            dVar3.f79413l = str;
            dVar3.f79414m = str2;
        }
        return Unit.f87273a;
    }
}
