package in.swiggy.android.imCart;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.InstamartCartImpl$handleBulkAddition$1", f = "InstamartCartImpl.kt", l = {525, 528}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartCartImpl$handleBulkAddition$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51948a;
    public final /* synthetic */ b0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.imCart.operations.b f51949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f51950d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCartImpl$handleBulkAddition$1(b0 b0Var, in.swiggy.android.imCart.operations.b bVar, HashMap map, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = b0Var;
        this.f51949c = bVar;
        this.f51950d = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartCartImpl$handleBulkAddition$1(this.b, this.f51949c, this.f51950d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartCartImpl$handleBulkAddition$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x0294, code lost:
    
        if (r2.emit(r1, r25) == r3) goto L107;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.imCart.listeners.i iVar;
        Object cVar;
        in.swiggy.android.imCart.validator.c cVar2;
        b0 b0Var = this.b;
        kotlinx.coroutines.flow.j0 j0Var = b0Var.E;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f51948a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f51948a = 1;
            if (j0Var.emit(c.f52016a, this) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            kotlin.l.b(obj);
        } else {
            if (i2 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
        in.swiggy.android.imCart.validator.c cVar3 = b0Var.b;
        in.swiggy.android.imCart.operations.b bVar = this.f51949c;
        String str = bVar.f52411c;
        in.swiggy.android.imCart.models.b bVar2 = b0Var.f52015m;
        in.swiggy.android.instamart_base.store.m mVar = bVar2 != null ? bVar2.f52395a : null;
        LinkedHashMap linkedHashMap = b0Var.o;
        in.swiggy.android.instamart_base.store.p pVar = b0Var.n;
        in.swiggy.android.mvvm.services.k kVar = cVar3.f52502a;
        linkedHashMap.getClass();
        Iterable iterableValues = in.swiggy.android.imCart.validator.b.f52501a[bVar.b.ordinal()] == 1 ? EmptyList.f87280a : linkedHashMap.values();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj2 : iterableValues) {
            String strH = ((in.swiggy.android.imCart.data.l) obj2).h();
            Object obj3 = linkedHashMap2.get(strH);
            if (obj3 == null) {
                ArrayList arrayList = new ArrayList();
                linkedHashMap2.put(strH, arrayList);
                obj3 = arrayList;
            }
            ((List) obj3).add(obj2);
        }
        List listA = bVar.a();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Object obj4 : (ArrayList) listA) {
            String strH2 = ((in.swiggy.android.imCart.data.l) obj4).h();
            Object obj5 = linkedHashMap3.get(strH2);
            if (obj5 == null) {
                ArrayList arrayList2 = new ArrayList();
                linkedHashMap3.put(strH2, arrayList2);
                obj5 = arrayList2;
            }
            ((List) obj5).add(obj4);
        }
        Iterator it = linkedHashMap3.entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            iVar = in.swiggy.android.imCart.listeners.i.f52387c;
            if (!zHasNext) {
                cVar = iVar;
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str2 = (String) entry.getKey();
            List list = (List) entry.getValue();
            in.swiggy.android.instamart_base.store.l lVarA = mVar != null ? mVar.a(str2) : null;
            Iterator it2 = it;
            int iD = lVarA != null ? lVarA.d() : pVar != null ? pVar.d() : 200;
            double dC = lVarA != null ? lVarA.c() : pVar != null ? pVar.c() : 38000.0d;
            double dB = lVarA != null ? lVarA.b() : pVar != null ? pVar.b() : 100000.0d;
            if (lVarA == null && pVar == null) {
                cVar3.g(str2, mVar, str);
                cVar = new in.swiggy.android.imCart.listeners.c("Oops, something went wrong. Try again later", true);
                break;
            }
            Collection collection = (List) linkedHashMap2.get(str2);
            if (collection == null) {
                collection = EmptyList.f87280a;
            }
            List list2 = list;
            Collection<in.swiggy.android.imCart.data.l> collection2 = collection;
            Iterator it3 = collection2.iterator();
            int volume = 0;
            int iF = 0;
            while (it3.hasNext()) {
                iF = ((in.swiggy.android.imCart.data.l) it3.next()).f() + iF;
            }
            List<in.swiggy.android.imCart.data.l> list3 = list2;
            Iterator it4 = list3.iterator();
            int iF2 = 0;
            while (it4.hasNext()) {
                iF2 = ((in.swiggy.android.imCart.data.l) it4.next()).f() + iF2;
            }
            if (iF + iF2 > iD) {
                cVar2 = cVar3;
                cVar = new in.swiggy.android.imCart.listeners.c(kVar.d(p0.cart_level_quantity_failure_message, String.valueOf(iD)));
            } else {
                int weight = 0;
                for (in.swiggy.android.imCart.data.l lVar : collection2) {
                    weight = (lVar.i().getWeightInfo().getWeight() * lVar.f()) + weight;
                }
                int weight2 = 0;
                for (in.swiggy.android.imCart.data.l lVar2 : list3) {
                    weight2 = (lVar2.i().getWeightInfo().getWeight() * lVar2.f()) + weight2;
                }
                int i3 = weight + weight2;
                cVar2 = cVar3;
                if (i3 > dC) {
                    cVar = new in.swiggy.android.imCart.listeners.c(kVar.d(p0.cart_level_weight_failure_message, String.valueOf(dC / 1000.0d)));
                } else {
                    int volume2 = 0;
                    for (in.swiggy.android.imCart.data.l lVar3 : collection2) {
                        volume2 += lVar3.i().getDimension().getVolume() * lVar3.f();
                    }
                    for (in.swiggy.android.imCart.data.l lVar4 : list3) {
                        volume = (lVar4.i().getDimension().getVolume() * lVar4.f()) + volume;
                    }
                    cVar = ((double) (volume2 + volume)) > dB ? new in.swiggy.android.imCart.listeners.c(kVar.getString(p0.cart_level_volume_failure_message)) : iVar;
                }
            }
            if (cVar instanceof in.swiggy.android.imCart.listeners.c) {
                break;
            }
            it = it2;
            cVar3 = cVar2;
        }
        if (cVar instanceof in.swiggy.android.imCart.listeners.c) {
            b bVar3 = new b(((in.swiggy.android.imCart.listeners.c) cVar).f52374c);
            this.f51948a = 2;
        } else if (cVar.equals(iVar)) {
            u1 u1Var = b0Var.J;
            if (u1Var != null) {
                u1Var.e(null);
            }
            b0Var.k(bVar, iVar);
            b0Var.J = kotlinx.coroutines.n.w(b0Var.m(), b0Var.f52009g, null, new InstamartCartImpl$syncCartForBulkUpdate$1(b0Var, bVar, this.f51950d, null), 2);
        }
        return Unit.f87273a;
    }
}
