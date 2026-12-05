package in.swiggy.android.compose.screen.host;

import androidx.lifecycle.ViewModelKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeViewModel$searchResultSlots$1", f = "MenuComposeViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lkotlinx/collections/immutable/b;", "Lin/swiggy/android/widget/compose/kit/h0;", "slots", "Lin/swiggy/android/widget/menu/cross/sell/compose/factory/g;", "crossSellState", "<anonymous>", "(Lkotlinx/collections/immutable/b;Lin/swiggy/android/widget/menu/cross/sell/compose/factory/g;)Lkotlinx/collections/immutable/b;"}, k = 3, mv = {2, 2, 0})
final class MenuComposeViewModel$searchResultSlots$1 extends SuspendLambda implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ kotlinx.collections.immutable.b f34400a;
    public /* synthetic */ in.swiggy.android.widget.menu.cross.sell.compose.factory.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ pb f34401c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeViewModel$searchResultSlots$1(pb pbVar, kotlin.coroutines.d dVar) {
        super(3, dVar);
        this.f34401c = pbVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MenuComposeViewModel$searchResultSlots$1 menuComposeViewModel$searchResultSlots$1 = new MenuComposeViewModel$searchResultSlots$1(this.f34401c, (kotlin.coroutines.d) obj3);
        menuComposeViewModel$searchResultSlots$1.f34400a = (kotlinx.collections.immutable.b) obj;
        menuComposeViewModel$searchResultSlots$1.b = (in.swiggy.android.widget.menu.cross.sell.compose.factory.g) obj2;
        return menuComposeViewModel$searchResultSlots$1.invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.collections.immutable.b bVar = this.f34400a;
        in.swiggy.android.widget.menu.cross.sell.compose.factory.g gVar = this.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        in.swiggy.android.widget.menu.cross.sell.compose.factory.f fVar = gVar.f75084a;
        in.swiggy.android.widget.compose.kit.h0 h0Var = gVar.b;
        pb pbVar = this.f34401c;
        if (h0Var == null) {
            h0Var = pbVar.s.f75078l;
        }
        kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(pbVar);
        List list = gVar.f75085c;
        bVar.getClass();
        h0Var.getClass();
        viewModelScope.getClass();
        list.getClass();
        List<in.swiggy.android.widget.menu.cross.sell.compose.factory.e> list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
        for (in.swiggy.android.widget.menu.cross.sell.compose.factory.e eVar : list2) {
            arrayList.add(new Pair(eVar.f75080a, eVar.b));
        }
        return s0.O(bVar, CollectionsKt.j0(kotlin.collections.a0.k(fVar != null ? new Pair(fVar, h0Var) : null), arrayList), new in.swiggy.android.accounts.components.ui.header.f(26), new eg(viewModelScope, 19));
    }
}
