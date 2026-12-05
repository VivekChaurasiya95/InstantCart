package in.swiggy.android.swiggylynx.plugin.dinersCart;

import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.DinersCartPayLoad;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes7.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.swiggylynx.plugin.dinersCart.DinersCartPlugin$processClearLocalCartInfo$1", f = "DinersCartPlugin.kt", l = {167}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DinersCartPlugin$processClearLocalCartInfo$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f65234a;
    public final /* synthetic */ DinersCartPayLoad b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f65235c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SwiggyLynxWebView f65236d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f65237e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DinersCartPlugin$processClearLocalCartInfo$1(d dVar, DinersCartPayLoad dinersCartPayLoad, SwiggyLynxWebView swiggyLynxWebView, String str, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = dinersCartPayLoad;
        this.f65235c = dVar;
        this.f65236d = swiggyLynxWebView;
        this.f65237e = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DinersCartPlugin$processClearLocalCartInfo$1(this.f65235c, this.b, this.f65236d, this.f65237e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DinersCartPlugin$processClearLocalCartInfo$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f65234a;
        SwiggyLynxWebView swiggyLynxWebView = this.f65236d;
        try {
            if (i2 == 0) {
                l.b(obj);
                DinersCartPayLoad dinersCartPayLoad = this.b;
                String flowType = dinersCartPayLoad != null ? dinersCartPayLoad.getFlowType() : null;
                g gVar = this.f65235c.f65256c;
                this.f65234a = 1;
                ((in.swiggy.android.docart.persistance.a) gVar).a(flowType);
                if (Unit.f87273a == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            String str = this.f65237e;
            com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
            com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, str, null, aVar, aVar.serializer(), 6);
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = "Failed to clear cart from local storage";
            }
            String str2 = message;
            c cVar = d.Companion;
            this.f65235c.E(this.f65237e, swiggyLynxWebView, this.b, "dineout_clear_local_cart", "LOCAL_STORAGE_CLEAR_FAILED", str2);
        }
        return Unit.f87273a;
    }
}
