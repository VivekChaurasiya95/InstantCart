package in.swiggy.android.compose.screen.host;

import com.google.mlkit.vision.common.InputImage;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuRequestContextUpdater$start$1", f = "MenuRequestContextUpdater.kt", l = {InputImage.IMAGE_FORMAT_YUV_420_888}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuRequestContextUpdater$start$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34494a;
    public final /* synthetic */ v5 b;

    /* JADX INFO: renamed from: in.swiggy.android.compose.screen.host.MenuRequestContextUpdater$start$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuRequestContextUpdater$start$1$1", f = "MenuRequestContextUpdater.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/MenuItemInCart;", "kotlin.jvm.PlatformType", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements kotlin.jvm.functions.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Throwable f34495a;

        @Override // kotlin.jvm.functions.c
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (kotlin.coroutines.d) obj3);
            anonymousClass1.f34495a = (Throwable) obj2;
            return anonymousClass1.invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th = this.f34495a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            in.swiggy.android.commons.utils.w.l("MenuRequestContextUpdater", th);
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuRequestContextUpdater$start$1(v5 v5Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = v5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuRequestContextUpdater$start$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuRequestContextUpdater$start$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34494a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            v5 v5Var = this.b;
            io.reactivex.d dVarSubscribeFirstItemAdded = ((ICartServiceProvider) v5Var.f35778a).getCartService(new CartServiceProviderContext((String) v5Var.b, null, 2, null)).subscribeFirstItemAdded();
            dVarSubscribeFirstItemAdded.getClass();
            kotlinx.coroutines.flow.n nVar = new kotlinx.coroutines.flow.n(kotlinx.coroutines.reactive.g.a(dVarSubscribeFirstItemAdded), new AnonymousClass1(3, null), 1);
            n2 n2Var = new n2(v5Var, 1);
            this.f34494a = 1;
            if (nVar.collect(n2Var, this) == coroutineSingletons) {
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
