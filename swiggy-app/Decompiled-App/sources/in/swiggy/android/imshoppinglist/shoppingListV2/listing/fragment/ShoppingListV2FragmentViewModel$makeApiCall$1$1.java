package in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment;

import androidx.databinding.ObservableArrayList;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.collections.k0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.ranges.IntRange;
import kotlin.ranges.j;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.ShoppingListV2FragmentViewModel$makeApiCall$1$1", f = "ShoppingListV2FragmentViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class ShoppingListV2FragmentViewModel$makeApiCall$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ShoppingListV2FragmentViewModel f53112a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListV2FragmentViewModel$makeApiCall$1$1(ShoppingListV2FragmentViewModel shoppingListV2FragmentViewModel, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f53112a = shoppingListV2FragmentViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new ShoppingListV2FragmentViewModel$makeApiCall$1$1(this.f53112a, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShoppingListV2FragmentViewModel$makeApiCall$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        ShoppingListV2FragmentViewModel shoppingListV2FragmentViewModel = this.f53112a;
        shoppingListV2FragmentViewModel.I.f(false);
        shoppingListV2FragmentViewModel.F.f(true);
        shoppingListV2FragmentViewModel.G.f(new Integer(4));
        ObservableArrayList observableArrayList = shoppingListV2FragmentViewModel.H;
        observableArrayList.clear();
        PageType pageType = (PageType) shoppingListV2FragmentViewModel.w.b;
        IntRange intRange = new IntRange(1, (pageType == null ? -1 : d.f53124a[pageType.ordinal()]) == 1 ? 2 : 5, 1);
        ArrayList arrayList = new ArrayList(b0.q(intRange, 10));
        Iterator it = intRange.iterator();
        while (((j) it).f87490c) {
            ((k0) it).nextInt();
            arrayList.add(new in.swiggy.android.mxn.instamart.shoppingList.shimmer.a(((Boolean) shoppingListV2FragmentViewModel.M.getF87262a()).booleanValue()));
        }
        observableArrayList.addAll(arrayList);
        return Unit.f87273a;
    }
}
