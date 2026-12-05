package in.swiggy.android.compose.screen.host;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.widget.dish.compose.kit.MenuCategoryHeaderKind;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeViewModel$displaySlots$1", f = "MenuComposeViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lkotlinx/collections/immutable/b;", "Lin/swiggy/android/widget/compose/kit/h0;", "pagerSlots", "Lin/swiggy/android/widget/menu/cross/sell/compose/factory/g;", "crossSellState", "", "", "collapsedHeaderIds", "<anonymous>", "(Lkotlinx/collections/immutable/b;Lin/swiggy/android/widget/menu/cross/sell/compose/factory/g;Ljava/util/Set;)Lkotlinx/collections/immutable/b;"}, k = 3, mv = {2, 2, 0})
final class MenuComposeViewModel$displaySlots$1 extends SuspendLambda implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ kotlinx.collections.immutable.b f34348a;
    public /* synthetic */ in.swiggy.android.widget.menu.cross.sell.compose.factory.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Set f34349c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pb f34350d;

    /* JADX INFO: renamed from: in.swiggy.android.compose.screen.host.MenuComposeViewModel$displaySlots$1$4, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function2<in.swiggy.android.widget.compose.kit.c2, String, Boolean> {
        public static final AnonymousClass4 b = new AnonymousClass4(2, kc.class, "matchesCrossSellAnchorPlacement", "matchesCrossSellAnchorPlacement(Lin/swiggy/android/widget/compose/kit/UiItem;Ljava/lang/String;)Z", 1);

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            in.swiggy.android.widget.compose.kit.c2 c2Var = (in.swiggy.android.widget.compose.kit.c2) obj;
            String str = (String) obj2;
            c2Var.getClass();
            str.getClass();
            return Boolean.valueOf(kc.p(c2Var, str));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeViewModel$displaySlots$1(pb pbVar, kotlin.coroutines.d dVar) {
        super(4, dVar);
        this.f34350d = pbVar;
    }

    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        MenuComposeViewModel$displaySlots$1 menuComposeViewModel$displaySlots$1 = new MenuComposeViewModel$displaySlots$1(this.f34350d, (kotlin.coroutines.d) obj4);
        menuComposeViewModel$displaySlots$1.f34348a = (kotlinx.collections.immutable.b) obj;
        menuComposeViewModel$displaySlots$1.b = (in.swiggy.android.widget.menu.cross.sell.compose.factory.g) obj2;
        menuComposeViewModel$displaySlots$1.f34349c = (Set) obj3;
        return menuComposeViewModel$displaySlots$1.invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x012c  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Pair pair;
        int iNextIndex;
        in.swiggy.android.widget.compose.kit.h0 h0Var;
        in.swiggy.android.widget.dish.compose.kit.j0 j0Var;
        kotlinx.collections.immutable.b bVar = this.f34348a;
        in.swiggy.android.widget.menu.cross.sell.compose.factory.g gVar = this.b;
        Set set = this.f34349c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        pb pbVar = this.f34350d;
        in.swiggy.android.widget.menu.cross.sell.compose.factory.d dVar = pbVar.r;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : bVar) {
            if (((in.swiggy.android.widget.compose.kit.h0) obj2).f69889a != dVar.f75078l.f69889a) {
                arrayList.add(obj2);
            }
        }
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (true) {
            pair = null;
            if (!listIterator.hasPrevious()) {
                iNextIndex = -1;
                break;
            }
            Object value = ((in.swiggy.android.widget.compose.kit.h0) listIterator.previous()).f69889a.getValue();
            in.swiggy.android.widget.dish.compose.kit.k0 k0Var = value instanceof in.swiggy.android.widget.dish.compose.kit.k0 ? (in.swiggy.android.widget.dish.compose.kit.k0) value : null;
            if (((k0Var == null || (j0Var = k0Var.f70920f) == null) ? null : j0Var.f70906d) == MenuCategoryHeaderKind.CATEGORY) {
                iNextIndex = listIterator.nextIndex();
                break;
            }
        }
        if (iNextIndex >= 0) {
            Iterator it = kotlin.collections.a0.h(arrayList).iterator();
            Object obj3 = null;
            while (((kotlin.ranges.j) it).f87490c) {
                Object next = ((kotlin.collections.k0) it).next();
                int iIntValue = ((Number) next).intValue();
                if (iIntValue > iNextIndex && (((in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) arrayList.get(iIntValue)).f69889a.getValue()) instanceof in.swiggy.android.widget.dish.compose.kit.b0)) {
                    obj3 = next;
                }
            }
            Integer num = (Integer) obj3;
            if (num != null) {
                int iIntValue2 = num.intValue();
                in.swiggy.android.widget.compose.kit.c2 c2Var = (in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) arrayList.get(iIntValue2)).f69889a.getValue();
                c2Var.getClass();
                if (((in.swiggy.android.widget.dish.compose.kit.b0) c2Var).f70858h.v) {
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    in.swiggy.android.widget.compose.kit.h0 h0Var2 = (in.swiggy.android.widget.compose.kit.h0) arrayList2.get(iIntValue2);
                    LinkedHashMap linkedHashMap = pbVar.V1;
                    Object objL = linkedHashMap.get(h0Var2);
                    if (objL == null) {
                        objL = s0.L(h0Var2, ViewModelKt.getViewModelScope(pbVar), kotlinx.coroutines.flow.l0.f88055a);
                        linkedHashMap.put(h0Var2, objL);
                    }
                    arrayList2.set(iIntValue2, (in.swiggy.android.widget.compose.kit.h0) objL);
                    arrayList = arrayList2;
                }
            }
        }
        set.getClass();
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        boolean zContains = false;
        boolean zContains2 = false;
        boolean zContains3 = false;
        while (true) {
            boolean z = true;
            if (!it2.hasNext()) {
                in.swiggy.android.widget.menu.cross.sell.compose.factory.f fVar = gVar.f75084a;
                if (fVar != null) {
                    if (arrayList3.isEmpty()) {
                        dVar.v(true);
                        break;
                    }
                    Iterator it3 = arrayList3.iterator();
                    do {
                        if (!it3.hasNext()) {
                            dVar.v(true);
                            break;
                        }
                    } while (!kc.p((in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) it3.next()).f69889a.getValue(), fVar.b));
                }
                List<in.swiggy.android.widget.menu.cross.sell.compose.factory.e> list = gVar.f75085c;
                ArrayList arrayList4 = new ArrayList(kotlin.collections.b0.q(list, 10));
                for (in.swiggy.android.widget.menu.cross.sell.compose.factory.e eVar : list) {
                    arrayList4.add(new Pair(eVar.f75080a, eVar.b));
                }
                if (fVar != null && (h0Var = gVar.b) != null) {
                    pair = new Pair(fVar, h0Var);
                }
                return s0.O(arrayList3, CollectionsKt.j0(kotlin.collections.a0.k(pair), arrayList4), AnonymousClass4.b, new eg(pbVar, 14));
            }
            Object next2 = it2.next();
            in.swiggy.android.widget.compose.kit.c2 c2Var2 = (in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) next2).f69889a.getValue();
            if (!(c2Var2 instanceof in.swiggy.android.widget.dish.compose.kit.k0)) {
                if (c2Var2 instanceof in.swiggy.android.widget.menu.combo.item.compose.kit.e) {
                    zContains3 = set.contains(((in.swiggy.android.widget.menu.combo.item.compose.kit.e) c2Var2).f75000c);
                } else if ((c2Var2 instanceof in.swiggy.android.widget.dish.compose.kit.b0) || (c2Var2 instanceof in.swiggy.android.widget.menu.category.footer.compose.kit.c) || (c2Var2 instanceof in.swiggy.android.widget.menu.category.footer.compose.kit.a) || (c2Var2 instanceof in.swiggy.android.widget.menu.combo.item.compose.kit.l)) {
                    if (zContains || zContains2 || zContains3) {
                        z = false;
                        break;
                    }
                } else if (c2Var2 instanceof in.swiggy.android.widget.grid.compose.i1) {
                    kotlinx.collections.immutable.b bVar2 = ((in.swiggy.android.widget.grid.compose.i1) c2Var2).f71620d;
                    if (bVar2 == null || !bVar2.isEmpty()) {
                        Iterator<E> it4 = bVar2.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                in.swiggy.android.widget.compose.kit.c2 c2Var3 = (in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) it4.next()).f69889a.getValue();
                                c2Var3.getClass();
                                if (c2Var3 instanceof in.swiggy.android.widget.grid.dish.first.compose.kit.r) {
                                    if (!zContains && !zContains2 && !zContains3) {
                                        break;
                                    }
                                    z = false;
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    zContains = false;
                    zContains2 = false;
                    zContains3 = zContains2;
                }
                zContains = false;
                zContains2 = false;
                break;
            }
            in.swiggy.android.widget.dish.compose.kit.k0 k0Var2 = (in.swiggy.android.widget.dish.compose.kit.k0) c2Var2;
            String str = k0Var2.f70917c;
            int i2 = vd.f35808a[k0Var2.f70920f.f70906d.ordinal()];
            if (i2 == 1) {
                zContains = set.contains(str);
                zContains2 = false;
                zContains3 = zContains2;
            } else {
                if (i2 != 2) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                if (zContains) {
                    z = false;
                    break;
                }
                zContains2 = set.contains(str);
            }
            if (z) {
                arrayList3.add(next2);
            }
        }
    }
}
