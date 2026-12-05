package in.swiggy.android.foodcart.plugins;

import in.swiggy.android.commons.utils.w;
import in.swiggy.android.imCart.y;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.koordinates.compass.core.dataModels.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.foodcart.plugins.CartPlugin$clearLocalGiftingCart$1", f = "CartPlugin.kt", l = {1273}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CartPlugin$clearLocalGiftingCart$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51219a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SwiggyLynxWebView f51220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f51221d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartPlugin$clearLocalGiftingCart$1(f fVar, SwiggyLynxWebView swiggyLynxWebView, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = fVar;
        this.f51220c = swiggyLynxWebView;
        this.f51221d = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new CartPlugin$clearLocalGiftingCart$1(this.b, this.f51220c, this.f51221d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CartPlugin$clearLocalGiftingCart$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f51219a;
        SwiggyLynxWebView swiggyLynxWebView = this.f51220c;
        f fVar = this.b;
        try {
            if (i2 == 0) {
                l.b(obj);
                in.swiggy.android.imCart.data.persistance.b bVar = (in.swiggy.android.imCart.data.persistance.b) fVar.v.get();
                this.f51219a = 1;
                if (bVar.a() == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            ((y) fVar.u.get()).C((j) ((in.swiggy.koordinates.compass.impl.c) fVar.f51236g).f85010f.getValue());
            String str = this.f51221d;
            com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
            com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, str, null, aVar, aVar.serializer(), 6);
        } catch (Exception e2) {
            w.l("CartPlugin", e2);
            com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.a(this.f51221d, 1, "Failed to clear gifting local cart", aVar2, aVar2.serializer());
        }
        return Unit.f87273a;
    }
}
