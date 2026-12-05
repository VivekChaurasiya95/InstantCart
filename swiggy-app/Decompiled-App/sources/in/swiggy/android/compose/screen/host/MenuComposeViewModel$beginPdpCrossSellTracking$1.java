package in.swiggy.android.compose.screen.host;

import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeViewModel$beginPdpCrossSellTracking$1", f = "MenuComposeViewModel.kt", l = {1823}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuComposeViewModel$beginPdpCrossSellTracking$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34343a;
    public final /* synthetic */ ICartService b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.dish.compose.kit.u f34344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MenuItem f34345d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.menu.cross.sell.compose.factory.d f34346e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pb f34347f;

    /* JADX INFO: renamed from: in.swiggy.android.compose.screen.host.MenuComposeViewModel$beginPdpCrossSellTracking$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeViewModel$beginPdpCrossSellTracking$1$1", f = "MenuComposeViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/MenuItemInCart;", "kotlin.jvm.PlatformType", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements kotlin.jvm.functions.c {
        @Override // kotlin.jvm.functions.c
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return new AnonymousClass1(3, (kotlin.coroutines.d) obj3).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeViewModel$beginPdpCrossSellTracking$1(ICartService iCartService, in.swiggy.android.widget.dish.compose.kit.u uVar, MenuItem menuItem, in.swiggy.android.widget.menu.cross.sell.compose.factory.d dVar, pb pbVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.b = iCartService;
        this.f34344c = uVar;
        this.f34345d = menuItem;
        this.f34346e = dVar;
        this.f34347f = pbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuComposeViewModel$beginPdpCrossSellTracking$1(this.b, this.f34344c, this.f34345d, this.f34346e, this.f34347f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuComposeViewModel$beginPdpCrossSellTracking$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34343a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            String str = this.f34344c.f70960a;
            ICartService iCartService = this.b;
            io.reactivex.d dVarSubscribeMenuItemChanged = iCartService.subscribeMenuItemChanged(str);
            dVarSubscribeMenuItemChanged.getClass();
            kotlinx.coroutines.flow.n nVar = new kotlinx.coroutines.flow.n(kotlinx.coroutines.reactive.g.a(dVarSubscribeMenuItemChanged), new AnonymousClass1(3, null), 1);
            com.swiggy.android.dw.state.c cVar = new com.swiggy.android.dw.state.c(iCartService, this.f34345d, this.f34346e, this.f34344c, this.f34347f, 1);
            this.f34343a = 1;
            if (nVar.collect(cVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
