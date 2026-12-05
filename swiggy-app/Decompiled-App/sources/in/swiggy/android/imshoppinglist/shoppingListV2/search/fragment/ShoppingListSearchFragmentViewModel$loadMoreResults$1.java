package in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment;

import in.swiggy.android.fragments.j;
import in.swiggy.android.imshoppinglist.shoppingListV2.search.data.f;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.ShoppingListSearchFragmentViewModel$loadMoreResults$1", f = "ShoppingListSearchFragmentViewModel.kt", l = {222}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ShoppingListSearchFragmentViewModel$loadMoreResults$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53267a;
    public final /* synthetic */ ShoppingListSearchFragmentViewModel b;

    /* JADX INFO: renamed from: in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.ShoppingListSearchFragmentViewModel$loadMoreResults$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.shoppingListV2.search.fragment.ShoppingListSearchFragmentViewModel$loadMoreResults$1$2", f = "ShoppingListSearchFragmentViewModel.kt", l = {223}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f53268a;
        public final /* synthetic */ ShoppingListSearchFragmentViewModel b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ShoppingListSearchFragmentViewModel shoppingListSearchFragmentViewModel, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = shoppingListSearchFragmentViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass2(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f53268a;
            if (i2 == 0) {
                l.b(obj);
                ShoppingListSearchFragmentViewModel shoppingListSearchFragmentViewModel = this.b;
                f fVar = (f) shoppingListSearchFragmentViewModel.S3().get();
                String str = shoppingListSearchFragmentViewModel.t;
                String str2 = (String) shoppingListSearchFragmentViewModel.v.getF87262a();
                ArrayList arrayList = (ArrayList) shoppingListSearchFragmentViewModel.u.getF87262a();
                String str3 = shoppingListSearchFragmentViewModel.R3().f61615l;
                Long l2 = shoppingListSearchFragmentViewModel.R3().f61616m;
                Integer num = l2 != null ? new Integer((int) l2.longValue()) : null;
                this.f53268a = 1;
                if (fVar.e(str, str2, arrayList, str3, num, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListSearchFragmentViewModel$loadMoreResults$1(ShoppingListSearchFragmentViewModel shoppingListSearchFragmentViewModel, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = shoppingListSearchFragmentViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ShoppingListSearchFragmentViewModel$loadMoreResults$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShoppingListSearchFragmentViewModel$loadMoreResults$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53267a;
        if (i2 == 0) {
            l.b(obj);
            ShoppingListSearchFragmentViewModel shoppingListSearchFragmentViewModel = this.b;
            shoppingListSearchFragmentViewModel.f53262m.removeIf(new a(2, new j(23)));
            in.swiggy.android.pagination.d.e(shoppingListSearchFragmentViewModel.R3(), false, null, 0, null, null, false, 0, 0, 0, 511);
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(shoppingListSearchFragmentViewModel, null);
            this.f53267a = 1;
            if (n.D(dVar, anonymousClass2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
