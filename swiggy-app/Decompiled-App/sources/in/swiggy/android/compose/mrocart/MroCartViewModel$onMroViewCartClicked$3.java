package in.swiggy.android.compose.mrocart;

import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.mrocart.MroCartViewModel$onMroViewCartClicked$3", f = "MroCartViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MroCartViewModel$onMroViewCartClicked$3 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f33771a;
    public final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MroCartViewModel$onMroViewCartClicked$3(x xVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f33771a = xVar;
        this.b = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MroCartViewModel$onMroViewCartClicked$3(this.f33771a, this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MroCartViewModel$onMroViewCartClicked$3) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Object next;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        x xVar = this.f33771a;
        ICartServiceProvider iCartServiceProvider = xVar.f33817a;
        IMroCartService iMroCartService = xVar.b;
        Iterator<T> it = iCartServiceProvider.getActiveCartEntries().iterator();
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
        if (mroCartEntry != null) {
            iMroCartService.copyToDefaultCartService(mroCartEntry.getCartService());
        }
        IFoodCartMetadataService.retainSelectedRestaurantIds$default(iMroCartService, null, z.c(str), 1, null);
        j jVar = xVar.f33821f;
        jVar.b();
        i iVar = xVar.f33823h;
        jVar.c(p0.e(new Pair("cartSource", iVar.b), new Pair("cartEntry", iVar.f33786c)));
        xVar.o();
        return Unit.f87273a;
    }
}
