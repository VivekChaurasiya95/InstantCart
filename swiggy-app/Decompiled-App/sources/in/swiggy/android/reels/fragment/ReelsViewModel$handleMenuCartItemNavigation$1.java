package in.swiggy.android.reels.fragment;

import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.BoltMenuItemEntity;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.reels.fragment.ReelsViewModel$handleMenuCartItemNavigation$1", f = "ReelsViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ReelsViewModel$handleMenuCartItemNavigation$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f62446a;
    public final /* synthetic */ BoltMenuItemEntity b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReelsViewModel$handleMenuCartItemNavigation$1(e eVar, BoltMenuItemEntity boltMenuItemEntity, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f62446a = eVar;
        this.b = boltMenuItemEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ReelsViewModel$handleMenuCartItemNavigation$1(this.f62446a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ReelsViewModel$handleMenuCartItemNavigation$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        BoltMenuItemEntity boltMenuItemEntity = this.b;
        Object obj2 = boltMenuItemEntity.getData().getRestaurant().requestContexts;
        if (obj2 == null) {
            obj2 = EmptyList.f87280a;
        }
        HashMap mapE = p0.e(new Pair("restaurant_request_context", obj2));
        dagger.a aVar = this.f62446a.u;
        if (aVar != null) {
            ((k) aVar.get()).c(mapE, "deeplink", boltMenuItemEntity.getDeeplink());
            return Unit.f87273a;
        }
        Intrinsics.l("clickActionDelegate");
        throw null;
    }
}
