package in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.utils.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.ShoppingListV2FragmentViewModel$makeApiCall$$inlined$ioScope$1", f = "ShoppingListV2FragmentViewModel.kt", l = {156, 162, 167}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class ShoppingListV2FragmentViewModel$makeApiCall$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53109a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ShoppingListV2FragmentViewModel f53110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f53111d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShoppingListV2FragmentViewModel$makeApiCall$$inlined$ioScope$1(ShoppingListV2FragmentViewModel shoppingListV2FragmentViewModel, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f53110c = shoppingListV2FragmentViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        ShoppingListV2FragmentViewModel$makeApiCall$$inlined$ioScope$1 shoppingListV2FragmentViewModel$makeApiCall$$inlined$ioScope$1 = new ShoppingListV2FragmentViewModel$makeApiCall$$inlined$ioScope$1(this.f53110c, dVar);
        shoppingListV2FragmentViewModel$makeApiCall$$inlined$ioScope$1.b = obj;
        return shoppingListV2FragmentViewModel$makeApiCall$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ShoppingListV2FragmentViewModel$makeApiCall$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0085  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a6 A[LOOP:1: B:26:0x00a0->B:28:0x00a6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:45:0x012c  */
    /* JADX WARN: Code duplicated, block: B:48:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x007f A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00e4, code lost:
    
        if (kotlinx.coroutines.n.D(r3, r4, r11) == r0) goto L33;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i2;
        in.swiggy.android.imshoppinglist.shoppingListV2.listing.data.a aVar;
        ArrayList arrayList;
        ArrayList arrayList2;
        Iterator it;
        dagger.a aVar2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f53109a;
        ShoppingListV2FragmentViewModel shoppingListV2FragmentViewModel = this.f53110c;
        if (i3 == 0) {
            l.b(obj);
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.android.d dVar = m.f88127a;
            ShoppingListV2FragmentViewModel$makeApiCall$1$1 shoppingListV2FragmentViewModel$makeApiCall$1$1 = new ShoppingListV2FragmentViewModel$makeApiCall$1$1(shoppingListV2FragmentViewModel, null);
            this.b = null;
            this.f53111d = 0;
            this.f53109a = 1;
            if (n.D(dVar, shoppingListV2FragmentViewModel$makeApiCall$1$1, this) != coroutineSingletons) {
                i2 = 0;
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            i2 = this.f53111d;
            l.b(obj);
        } else if (i3 == 2) {
            i2 = this.f53111d;
            l.b(obj);
            aVar = (in.swiggy.android.imshoppinglist.shoppingListV2.listing.data.a) obj;
            List list = aVar.b;
            arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof in.swiggy.android.mxn.instamart.shoppingList.listing.f) {
                    arrayList.add(obj2);
                }
            }
            arrayList2 = new ArrayList(b0.q(arrayList, 10));
            it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((in.swiggy.android.mxn.instamart.shoppingList.listing.f) it.next()).b);
            }
            aVar2 = shoppingListV2FragmentViewModel.f53098f;
            if (aVar2 != null) {
                Intrinsics.l("selectionState");
                throw null;
            }
            ((in.swiggy.android.mxn.instamart.shoppingList.state.a) aVar2.get()).c(new in.swiggy.android.mxn.instamart.shoppingList.c(String.valueOf(shoppingListV2FragmentViewModel.C), aVar.f53091a, arrayList2, aVar.f53092c));
            shoppingListV2FragmentViewModel.X3();
            kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
            kotlinx.coroutines.android.d dVar2 = m.f88127a;
            ShoppingListV2FragmentViewModel$makeApiCall$1$2 shoppingListV2FragmentViewModel$makeApiCall$1$2 = new ShoppingListV2FragmentViewModel$makeApiCall$1$2(shoppingListV2FragmentViewModel, aVar, null);
            this.b = null;
            this.f53111d = i2;
            this.f53109a = 3;
        } else {
            if (i3 != 3) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        u1 u1Var = shoppingListV2FragmentViewModel.V;
        if (u1Var != null) {
            p.c(u1Var);
        }
        shoppingListV2FragmentViewModel.V = n.w(ViewModelKt.getViewModelScope(shoppingListV2FragmentViewModel), null, null, new ShoppingListV2FragmentViewModel$startMaxSaverUpdates$1(shoppingListV2FragmentViewModel, null), 3);
        u1 u1Var2 = shoppingListV2FragmentViewModel.T;
        if (u1Var2 != null) {
            p.c(u1Var2);
        }
        u1 u1Var3 = shoppingListV2FragmentViewModel.U;
        if (u1Var3 != null) {
            p.c(u1Var3);
        }
        shoppingListV2FragmentViewModel.T = n.w(ViewModelKt.getViewModelScope(shoppingListV2FragmentViewModel), null, null, new ShoppingListV2FragmentViewModel$startCollectors$1(shoppingListV2FragmentViewModel, null), 3);
        shoppingListV2FragmentViewModel.U = n.w(ViewModelKt.getViewModelScope(shoppingListV2FragmentViewModel), null, null, new ShoppingListV2FragmentViewModel$startCollectors$2(shoppingListV2FragmentViewModel, null), 3);
        return Unit.f87273a;
        String strValueOf = String.valueOf(shoppingListV2FragmentViewModel.C);
        ArrayList arrayList3 = (ArrayList) shoppingListV2FragmentViewModel.S.getF87262a();
        this.b = null;
        this.f53111d = i2;
        this.f53109a = 2;
        shoppingListV2FragmentViewModel.C = strValueOf;
        kotlinx.coroutines.scheduling.e eVar3 = o0.f88175a;
        obj = n.D(kotlinx.coroutines.scheduling.d.f88225a, new ShoppingListV2FragmentViewModel$loadShoppingList$2(shoppingListV2FragmentViewModel, strValueOf, arrayList3, null), this);
        if (obj != coroutineSingletons) {
            aVar = (in.swiggy.android.imshoppinglist.shoppingListV2.listing.data.a) obj;
            List list2 = aVar.b;
            arrayList = new ArrayList();
            while (r3.hasNext()) {
                if (obj2 instanceof in.swiggy.android.mxn.instamart.shoppingList.listing.f) {
                    arrayList.add(obj2);
                }
            }
            arrayList2 = new ArrayList(b0.q(arrayList, 10));
            it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((in.swiggy.android.mxn.instamart.shoppingList.listing.f) it.next()).b);
            }
            aVar2 = shoppingListV2FragmentViewModel.f53098f;
            if (aVar2 != null) {
                Intrinsics.l("selectionState");
                throw null;
            }
            ((in.swiggy.android.mxn.instamart.shoppingList.state.a) aVar2.get()).c(new in.swiggy.android.mxn.instamart.shoppingList.c(String.valueOf(shoppingListV2FragmentViewModel.C), aVar.f53091a, arrayList2, aVar.f53092c));
            shoppingListV2FragmentViewModel.X3();
            kotlinx.coroutines.scheduling.e eVar4 = o0.f88175a;
            kotlinx.coroutines.android.d dVar3 = m.f88127a;
            ShoppingListV2FragmentViewModel$makeApiCall$1$2 shoppingListV2FragmentViewModel$makeApiCall$1$3 = new ShoppingListV2FragmentViewModel$makeApiCall$1$2(shoppingListV2FragmentViewModel, aVar, null);
            this.b = null;
            this.f53111d = i2;
            this.f53109a = 3;
        }
        return coroutineSingletons;
    }
}
