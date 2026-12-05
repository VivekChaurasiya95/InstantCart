package in.swiggy.android.discovery.usecases;

import androidx.databinding.ObservableArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.DiscoveryListingUseCase$removeItem$$inlined$uiScope$1", f = "DiscoveryListingUseCase.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DiscoveryListingUseCase$removeItem$$inlined$uiScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f42696a;
    public final /* synthetic */ o0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.feature.listing.reminderbanner.a f42697c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryListingUseCase$removeItem$$inlined$uiScope$1(kotlin.coroutines.d dVar, o0 o0Var, in.swiggy.android.feature.listing.reminderbanner.a aVar) {
        super(2, dVar);
        this.b = o0Var;
        this.f42697c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DiscoveryListingUseCase$removeItem$$inlined$uiScope$1 discoveryListingUseCase$removeItem$$inlined$uiScope$1 = new DiscoveryListingUseCase$removeItem$$inlined$uiScope$1(dVar, this.b, this.f42697c);
        discoveryListingUseCase$removeItem$$inlined$uiScope$1.f42696a = obj;
        return discoveryListingUseCase$removeItem$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryListingUseCase$removeItem$$inlined$uiScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        ObservableArrayList observableArrayList = this.b.f42916l;
        Iterator<T> it = observableArrayList.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it.next();
            if ((aVar instanceof in.swiggy.android.feature.listing.reminderbanner.a) && Intrinsics.e(((in.swiggy.android.feature.listing.reminderbanner.a) aVar).v.h(), this.f42697c.v.h())) {
                break;
            }
            i2++;
        }
        if (i2 >= 0) {
            observableArrayList.remove(i2);
        }
        return Unit.f87273a;
    }
}
