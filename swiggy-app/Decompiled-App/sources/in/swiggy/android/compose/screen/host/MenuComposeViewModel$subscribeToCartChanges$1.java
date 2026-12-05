package in.swiggy.android.compose.screen.host;

import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeViewModel$subscribeToCartChanges$1", f = "MenuComposeViewModel.kt", l = {3073}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuComposeViewModel$subscribeToCartChanges$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34404a;
    public final /* synthetic */ pb b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ xe f34405c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MenuItemV2Entity f34406d;

    /* JADX INFO: renamed from: in.swiggy.android.compose.screen.host.MenuComposeViewModel$subscribeToCartChanges$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeViewModel$subscribeToCartChanges$1$1", f = "MenuComposeViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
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
    public MenuComposeViewModel$subscribeToCartChanges$1(pb pbVar, xe xeVar, MenuItemV2Entity menuItemV2Entity, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = pbVar;
        this.f34405c = xeVar;
        this.f34406d = menuItemV2Entity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuComposeViewModel$subscribeToCartChanges$1(this.b, this.f34405c, this.f34406d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuComposeViewModel$subscribeToCartChanges$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34404a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            int i3 = pb.D3;
            pb pbVar = this.b;
            ICartService iCartServiceV3 = pbVar.V3();
            xe xeVar = this.f34405c;
            io.reactivex.d dVarSubscribeMenuItemChanged = iCartServiceV3.subscribeMenuItemChanged(xeVar.b);
            dVarSubscribeMenuItemChanged.getClass();
            kotlinx.coroutines.flow.n nVar = new kotlinx.coroutines.flow.n(kotlinx.coroutines.reactive.g.a(dVarSubscribeMenuItemChanged), new AnonymousClass1(3, null), 1);
            gb gbVar = new gb(3, pbVar, xeVar, this.f34406d);
            this.f34404a = 1;
            if (nVar.collect(gbVar, this) == coroutineSingletons) {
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
