package in.swiggy.android.food.pageviewmodels;

import androidx.databinding.ObservableArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.food.pageviewmodels.FoodDiscoveryFragmentViewModel$removeItem$1", f = "FoodDiscoveryFragmentViewModel.kt", l = {6692}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FoodDiscoveryFragmentViewModel$removeItem$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50897a;
    public final /* synthetic */ y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.feature.listing.reminderbanner.a f50898c;

    /* JADX INFO: renamed from: in.swiggy.android.food.pageviewmodels.FoodDiscoveryFragmentViewModel$removeItem$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.food.pageviewmodels.FoodDiscoveryFragmentViewModel$removeItem$1$1", f = "FoodDiscoveryFragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ y f50899a;
        public final /* synthetic */ in.swiggy.android.feature.listing.reminderbanner.a b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(y yVar, in.swiggy.android.feature.listing.reminderbanner.a aVar, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.f50899a = yVar;
            this.b = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.f50899a, this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.l.b(obj);
            ObservableArrayList observableArrayList = this.f50899a.t3;
            Iterator<T> it = observableArrayList.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                }
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it.next();
                if ((aVar instanceof in.swiggy.android.feature.listing.reminderbanner.a) && Intrinsics.e(((in.swiggy.android.feature.listing.reminderbanner.a) aVar).v.h(), this.b.v.h())) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoodDiscoveryFragmentViewModel$removeItem$1(y yVar, in.swiggy.android.feature.listing.reminderbanner.a aVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = yVar;
        this.f50898c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FoodDiscoveryFragmentViewModel$removeItem$1(this.b, this.f50898c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FoodDiscoveryFragmentViewModel$removeItem$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f50897a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            y yVar = this.b;
            kotlinx.coroutines.z zVarW2 = yVar.t.w2();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(yVar, this.f50898c, null);
            this.f50897a = 1;
            if (kotlinx.coroutines.n.D(zVarW2, anonymousClass1, this) == coroutineSingletons) {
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
