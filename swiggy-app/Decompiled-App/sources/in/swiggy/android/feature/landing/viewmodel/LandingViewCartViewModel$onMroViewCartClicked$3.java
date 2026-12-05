package in.swiggy.android.feature.landing.viewmodel;

import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.feature.landing.viewmodel.LandingViewCartViewModel$onMroViewCartClicked$3", f = "LandingViewCartViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LandingViewCartViewModel$onMroViewCartClicked$3 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f49350a;
    public final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandingViewCartViewModel$onMroViewCartClicked$3(k0 k0Var, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f49350a = k0Var;
        this.b = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LandingViewCartViewModel$onMroViewCartClicked$3(this.f49350a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LandingViewCartViewModel$onMroViewCartClicked$3) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Object next;
        Object next2;
        ICartService cartService;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        k0 k0Var = this.f49350a;
        Iterator<T> it = k0Var.r().getActiveCartEntries().iterator();
        do {
            boolean zHasNext = it.hasNext();
            str = this.b;
            if (!zHasNext) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((MroCartEntry) next).getContext().getRestaurantId(), str));
        MroCartEntry mroCartEntry = (MroCartEntry) next;
        if (mroCartEntry != null && (cartService = mroCartEntry.getCartService()) != null) {
            k0Var.y().copyToDefaultCartService(cartService);
        }
        Iterator it2 = k0Var.G().iterator();
        do {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it2.next();
        } while (!Intrinsics.e(((ICartService) next2).getCart().g0(), str));
        ICartService iCartService = (ICartService) next2;
        if (iCartService != null) {
            List listC = kotlin.collections.z.c(str);
            if (k0Var.f49393k != null) {
                ICartServiceProvider.retainSelectedRestaurantIds$default(k0Var.r(), null, listC, 1, null);
            } else if (k0Var.f49392j != null) {
                IFoodCartMetadataService.retainSelectedRestaurantIds$default(k0Var.y(), null, listC, 1, null);
            }
            k0Var.O(iCartService);
        }
        return Unit.f87273a;
    }
}
