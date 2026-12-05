package in.swiggy.android.menupage.viewmodel;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.dish.dishviewmodels.c0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.menupage.viewmodel.MenuSearchViewModel$initLocalSearchIfNeeded$$inlined$ioScope$1", f = "MenuSearchViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class MenuSearchViewModel$initLocalSearchIfNeeded$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f56900a;
    public final /* synthetic */ v b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuSearchViewModel$initLocalSearchIfNeeded$$inlined$ioScope$1(kotlin.coroutines.d dVar, v vVar) {
        super(2, dVar);
        this.b = vVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MenuSearchViewModel$initLocalSearchIfNeeded$$inlined$ioScope$1 menuSearchViewModel$initLocalSearchIfNeeded$$inlined$ioScope$1 = new MenuSearchViewModel$initLocalSearchIfNeeded$$inlined$ioScope$1(dVar, this.b);
        menuSearchViewModel$initLocalSearchIfNeeded$$inlined$ioScope$1.f56900a = obj;
        return menuSearchViewModel$initLocalSearchIfNeeded$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuSearchViewModel$initLocalSearchIfNeeded$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0046  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objB;
        Collection collection;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        v vVar = this.b;
        String strC = vVar.W3().c(in.swiggy.dls.common_component_kit.f.menu_synonyms);
        String value = vVar.U3().getValue("menu_client_search_config");
        if (value == null) {
            value = "{\"searchTypeWeights\":{\"exact\":1.0,\"prefix\":0.25,\"fuzzy\":0.1},\"isBestSellerFlagWeight\":{\"true\":1.25,\"false\":1.0},\"rankingGroupsDividers\":[0.25,0.75]}";
        }
        Object objB2 = null;
        if (strC != null) {
            try {
                in.swiggy.android.commons.utils.gson.c cVarU = kotlin.jvm.internal.m.u();
                cVarU.getClass();
                objB = cVarU.b(strC, new MenuSearchViewModel$initLocalSearchIfNeeded$lambda$0$$inlined$toClass$1().getType());
            } catch (Throwable th) {
                in.swiggy.android.commons.utils.w.l("Extension", th);
                objB = null;
            }
            collection = (List) objB;
            if (collection == null) {
                collection = EmptyList.f87280a;
            }
        } else {
            collection = EmptyList.f87280a;
        }
        try {
            in.swiggy.android.commons.utils.gson.c cVarU2 = kotlin.jvm.internal.m.u();
            cVarU2.getClass();
            objB2 = cVarU2.b(value, new MenuSearchViewModel$initLocalSearchIfNeeded$lambda$0$$inlined$toClass$2().getType());
        } catch (Throwable th2) {
            in.swiggy.android.commons.utils.w.l("Extension", th2);
        }
        in.swiggy.android.dish.model.c cVar = (in.swiggy.android.dish.model.c) objB2;
        if (cVar == null) {
            cVar = new in.swiggy.android.dish.model.c(0);
        }
        Collection collection2 = collection;
        vVar.p0 = new in.swiggy.localsearch.text.d(new in.swiggy.dls.dodigitalmenu.databinding.f(collection2), new in.swiggy.dls.componentkit.restaurantlist.usecase.a(12), new in.swiggy.localsearch.config.c(collection2, cVar.getRankingGroupsDividers()));
        ObservableArrayList observableArrayList = vVar.V3().b;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : observableArrayList) {
            if (obj2 instanceof c0) {
                arrayList.add(obj2);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (hashSet.add(((c0) obj3).getItemId())) {
                arrayList2.add(obj3);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            ((c0) it.next()).e2.f(false);
        }
        in.swiggy.localsearch.text.d dVar = vVar.p0;
        if (dVar != null) {
            dVar.a(arrayList2);
        }
        return Unit.f87273a;
    }
}
