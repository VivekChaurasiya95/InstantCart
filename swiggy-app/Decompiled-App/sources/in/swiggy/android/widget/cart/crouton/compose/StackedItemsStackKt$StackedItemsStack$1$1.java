package in.swiggy.android.widget.cart.crouton.compose;

import androidx.compose.animation.core.n0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.g0;
import kotlin.collections.o0;
import kotlin.collections.z0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.cart.crouton.compose.StackedItemsStackKt$StackedItemsStack$1$1", f = "StackedItemsStack.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class StackedItemsStackKt$StackedItemsStack$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f69108a;
    public final /* synthetic */ in.swiggy.android.widget.cart.crouton.compose.kit.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SnapshotStateList f69109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f69110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f69111e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedItemsStackKt$StackedItemsStack$1$1(List list, in.swiggy.android.widget.cart.crouton.compose.kit.c cVar, SnapshotStateList snapshotStateList, Function1 function1, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f69108a = list;
        this.b = cVar;
        this.f69109c = snapshotStateList;
        this.f69110d = function1;
        this.f69111e = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new StackedItemsStackKt$StackedItemsStack$1$1(this.f69108a, this.b, this.f69109c, this.f69110d, this.f69111e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((StackedItemsStackKt$StackedItemsStack$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        ?? arrayList;
        Function1 function1;
        n0 n0Var;
        z zVar;
        z zVar2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        List list = this.f69108a;
        List list2 = list;
        ArrayList arrayList2 = new ArrayList(b0.q(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList2.add(((in.swiggy.android.widget.cart.crouton.compose.kit.j) it.next()).f69190a);
        }
        Set setI0 = CollectionsKt.I0(arrayList2);
        h1 h1Var = this.f69111e;
        Set setKeySet = ((Map) h1Var.getValue()).keySet();
        Set setH = z0.h(setI0, setKeySet);
        Set setH2 = z0.h(setKeySet, setI0);
        in.swiggy.android.widget.cart.crouton.compose.kit.c cVar = this.b;
        boolean z = true;
        boolean z2 = (cVar instanceof in.swiggy.android.widget.cart.crouton.compose.kit.b) && !setH.isEmpty();
        boolean z3 = (cVar instanceof in.swiggy.android.widget.cart.crouton.compose.kit.a) && !setH2.isEmpty();
        ArrayList arrayList3 = new ArrayList();
        SnapshotStateList snapshotStateList = this.f69109c;
        ListIterator listIterator = snapshotStateList.listIterator();
        while (true) {
            androidx.compose.runtime.snapshots.y yVar = (androidx.compose.runtime.snapshots.y) listIterator;
            if (!yVar.hasNext()) {
                break;
            }
            Object next = yVar.next();
            if (!setI0.contains(((z) next).f69232a.f69190a)) {
                arrayList3.add(next);
            }
        }
        if (z3) {
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                ((z) it2.next()).b.x(Boolean.FALSE);
            }
        } else {
            snapshotStateList.removeAll(arrayList3);
        }
        if (z3) {
            ArrayList arrayList4 = new ArrayList(b0.q(snapshotStateList, 10));
            ListIterator listIterator2 = snapshotStateList.listIterator();
            while (true) {
                androidx.compose.runtime.snapshots.y yVar2 = (androidx.compose.runtime.snapshots.y) listIterator2;
                if (!yVar2.hasNext()) {
                    break;
                }
                arrayList4.add(((z) yVar2.next()).f69232a.f69190a);
            }
            th = null;
            Set setH3 = z0.h(setH2, CollectionsKt.I0(arrayList4));
            arrayList = new ArrayList();
            Iterator it3 = setH3.iterator();
            while (it3.hasNext()) {
                in.swiggy.android.widget.cart.crouton.compose.kit.j jVar = (in.swiggy.android.widget.cart.crouton.compose.kit.j) ((Map) h1Var.getValue()).get((String) it3.next());
                if (jVar != null) {
                    n0 n0Var2 = new n0(Boolean.TRUE);
                    n0Var2.x(Boolean.FALSE);
                    zVar2 = new z(jVar, n0Var2, 2, true);
                } else {
                    zVar2 = null;
                }
                if (zVar2 != null) {
                    arrayList.add(zVar2);
                }
            }
        } else {
            th = null;
            arrayList = EmptyList.f87280a;
        }
        ArrayList arrayList5 = new ArrayList();
        ListIterator listIterator3 = snapshotStateList.listIterator();
        while (true) {
            androidx.compose.runtime.snapshots.y yVar3 = (androidx.compose.runtime.snapshots.y) listIterator3;
            if (!yVar3.hasNext()) {
                break;
            }
            Object next2 = yVar3.next();
            if (setI0.contains(((z) next2).f69232a.f69190a)) {
                arrayList5.add(next2);
            }
        }
        int iA = o0.a(b0.q(arrayList5, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (Object obj2 : arrayList5) {
            linkedHashMap.put(((z) obj2).f69232a.f69190a, obj2);
        }
        List listW0 = CollectionsKt.w0(g0.G(list), 3);
        ArrayList arrayList6 = new ArrayList(b0.q(listW0, 10));
        int i2 = 0;
        for (Object obj3 : listW0) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw th;
            }
            boolean z4 = z;
            in.swiggy.android.widget.cart.crouton.compose.kit.j jVar2 = (in.swiggy.android.widget.cart.crouton.compose.kit.j) obj3;
            z zVar3 = (z) linkedHashMap.get(jVar2.f69190a);
            if (zVar3 != null) {
                zVar = new z(zVar3.f69232a, zVar3.b, i2, zVar3.f69234d);
            } else {
                if (z2) {
                    n0Var = new n0(Boolean.FALSE);
                    n0Var.x(Boolean.TRUE);
                } else {
                    n0Var = new n0(Boolean.TRUE);
                }
                zVar = new z(jVar2, n0Var, i2, false);
            }
            arrayList6.add(zVar);
            i2 = i3;
            z = z4;
        }
        boolean z5 = z;
        Iterable iterable = arrayList3;
        if (!z3) {
            iterable = EmptyList.f87280a;
        }
        snapshotStateList.clear();
        ArrayList arrayListJ0 = CollectionsKt.j0((Iterable) arrayList, CollectionsKt.j0(iterable, arrayList6));
        in.swiggy.android.viewmodels.g gVar = new in.swiggy.android.viewmodels.g(6);
        in.swiggy.android.viewmodels.g gVar2 = new in.swiggy.android.viewmodels.g(7);
        Function1[] function1Arr = new Function1[2];
        function1Arr[0] = gVar;
        function1Arr[z5 ? 1 : 0] = gVar2;
        snapshotStateList.addAll(CollectionsKt.s0(kotlin.comparisons.a.a(function1Arr), arrayListJ0));
        List list3 = list;
        int iA2 = o0.a(b0.q(list3, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA2 < 16 ? 16 : iA2);
        for (Object obj4 : list3) {
            linkedHashMap2.put(((in.swiggy.android.widget.cart.crouton.compose.kit.j) obj4).f69190a, obj4);
        }
        h1Var.setValue(linkedHashMap2);
        if ((z2 || z3) && (function1 = this.f69110d) != null) {
            function1.invoke(Boolean.valueOf(z2));
        }
        return Unit.f87273a;
    }
}
