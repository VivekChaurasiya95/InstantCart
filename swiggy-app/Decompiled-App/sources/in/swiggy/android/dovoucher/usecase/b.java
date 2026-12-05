package in.swiggy.android.dovoucher.usecase;

import androidx.concurrent.futures.q;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.dovoucher.models.VoucherCartData;
import in.swiggy.android.dovoucher.models.VoucherItem;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.coroutines.g;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.w1;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dineout.cart.b f47474a;
    public final in.swiggy.android.dineout.cart.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f47475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q0 f47476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e0 f47477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f47478f;

    public b(in.swiggy.android.dineout.cart.b bVar, in.swiggy.android.dineout.cart.a aVar) {
        bVar.getClass();
        aVar.getClass();
        this.f47474a = bVar;
        this.b = aVar;
        w1 w1VarD = n.d();
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        q qVarA = n.a(g.c(w1VarD, kotlinx.coroutines.scheduling.d.f88225a));
        this.f47475c = qVarA;
        q0 q0VarA = i.a(p0.c());
        this.f47476d = q0VarA;
        this.f47477e = i.d(q0VarA);
        this.f47478f = new LinkedHashMap();
        n.w(qVarA, null, null, new VoucherCartService$1(this, null), 3);
        ((in.swiggy.android.docart.persistance.a) bVar.f41532a).f45511d.put("STEAL_DEAL_CART", new Function0() { // from class: in.swiggy.android.dovoucher.usecase.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                b bVar2 = this.f47473a;
                n.w(bVar2.f47475c, null, null, new VoucherCartService$2$1(bVar2, null), 3);
                return Unit.f87273a;
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(b bVar, String str, ContinuationImpl continuationImpl) {
        VoucherCartService$loadFromStorage$1 voucherCartService$loadFromStorage$1;
        Map mapC;
        List<VoucherItem> items;
        if (continuationImpl instanceof VoucherCartService$loadFromStorage$1) {
            voucherCartService$loadFromStorage$1 = (VoucherCartService$loadFromStorage$1) continuationImpl;
            int i2 = voucherCartService$loadFromStorage$1.f47402c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                voucherCartService$loadFromStorage$1.f47402c = i2 - Integer.MIN_VALUE;
            } else {
                voucherCartService$loadFromStorage$1 = new VoucherCartService$loadFromStorage$1(bVar, continuationImpl);
            }
        } else {
            voucherCartService$loadFromStorage$1 = new VoucherCartService$loadFromStorage$1(bVar, continuationImpl);
        }
        Object objA = voucherCartService$loadFromStorage$1.f47401a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = voucherCartService$loadFromStorage$1.f47402c;
        if (i3 == 0) {
            l.b(objA);
            in.swiggy.android.dineout.cart.b bVar2 = bVar.f47474a;
            voucherCartService$loadFromStorage$1.f47402c = 1;
            objA = bVar2.a(str, voucherCartService$loadFromStorage$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objA);
        }
        VoucherCartData voucherCartData = (VoucherCartData) objA;
        if (voucherCartData == null || (items = voucherCartData.getItems()) == null) {
            mapC = p0.c();
        } else {
            List<VoucherItem> list = items;
            int iA = kotlin.collections.o0.a(b0.q(list, 10));
            if (iA < 16) {
                iA = 16;
            }
            mapC = new LinkedHashMap(iA);
            for (Object obj : list) {
                mapC.put(((VoucherItem) obj).getItemId(), obj);
            }
        }
        q0 q0Var = bVar.f47476d;
        q0Var.getClass();
        q0Var.l(null, mapC);
        Iterator it = mapC.values().iterator();
        int quantity = 0;
        while (it.hasNext()) {
            quantity += ((VoucherItem) it.next()).getQuantity();
        }
        double saving = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        for (VoucherItem voucherItem : mapC.values()) {
            saving += voucherItem.getSaving() * ((double) voucherItem.getQuantity());
        }
        in.swiggy.android.docombinedinventory.usecase.a.b(quantity, saving / 100.0d);
        in.swiggy.android.docombinedinventory.usecase.a.a();
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, ContinuationImpl continuationImpl) {
        VoucherCartService$clearCart$1 voucherCartService$clearCart$1;
        Unit unit;
        if (continuationImpl instanceof VoucherCartService$clearCart$1) {
            voucherCartService$clearCart$1 = (VoucherCartService$clearCart$1) continuationImpl;
            int i2 = voucherCartService$clearCart$1.f47400c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                voucherCartService$clearCart$1.f47400c = i2 - Integer.MIN_VALUE;
            } else {
                voucherCartService$clearCart$1 = new VoucherCartService$clearCart$1(this, continuationImpl);
            }
        } else {
            voucherCartService$clearCart$1 = new VoucherCartService$clearCart$1(this, continuationImpl);
        }
        Object obj = voucherCartService$clearCart$1.f47399a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = voucherCartService$clearCart$1.f47400c;
        if (i3 == 0) {
            l.b(obj);
            LinkedHashMap linkedHashMap = this.f47478f;
            g1 g1Var = (g1) linkedHashMap.get(str);
            if (g1Var != null) {
                g1Var.e(null);
            }
            linkedHashMap.remove(str);
            Map mapC = p0.c();
            q0 q0Var = this.f47476d;
            q0Var.getClass();
            q0Var.l(null, mapC);
            voucherCartService$clearCart$1.f47400c = 1;
            in.swiggy.android.dineout.cart.b bVar = this.f47474a;
            bVar.getClass();
            if (Intrinsics.e(str, "STEAL_DEAL_CART")) {
                ((in.swiggy.android.docart.persistance.a) bVar.f41532a).a(str);
                unit = Unit.f87273a;
            } else {
                unit = Unit.f87273a;
            }
            if (unit == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        in.swiggy.android.docombinedinventory.usecase.a.b(0, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        in.swiggy.android.docombinedinventory.usecase.a.a();
        return Unit.f87273a;
    }

    public final int c(String str) {
        str.getClass();
        VoucherItem voucherItem = (VoucherItem) ((Map) this.f47477e.f87960a.getValue()).get(str);
        if (voucherItem != null) {
            return voucherItem.getQuantity();
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object d(VoucherItem voucherItem, int i2, boolean z, ContinuationImpl continuationImpl) {
        VoucherCartService$setQuantity$1 voucherCartService$setQuantity$1;
        q0 q0Var;
        Object value;
        LinkedHashMap linkedHashMap;
        boolean z2;
        Object objB;
        LinkedHashMap linkedHashMap2;
        int i3;
        if (continuationImpl instanceof VoucherCartService$setQuantity$1) {
            voucherCartService$setQuantity$1 = (VoucherCartService$setQuantity$1) continuationImpl;
            int i4 = voucherCartService$setQuantity$1.f47409f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                voucherCartService$setQuantity$1.f47409f = i4 - Integer.MIN_VALUE;
            } else {
                voucherCartService$setQuantity$1 = new VoucherCartService$setQuantity$1(this, continuationImpl);
            }
        } else {
            voucherCartService$setQuantity$1 = new VoucherCartService$setQuantity$1(this, continuationImpl);
        }
        Object obj = voucherCartService$setQuantity$1.f47407d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = voucherCartService$setQuantity$1.f47409f;
        if (i5 == 0) {
            l.b(obj);
            int i6 = i2 < 0 ? 0 : i2;
            do {
                q0Var = this.f47476d;
                value = q0Var.getValue();
                LinkedHashMap linkedHashMapS = p0.s((Map) value);
                if (i6 > 0) {
                    linkedHashMap = linkedHashMapS;
                } else {
                    linkedHashMap = linkedHashMapS;
                }
            } while (!q0Var.j(value, linkedHashMap));
            voucherCartService$setQuantity$1.f47405a = linkedHashMap;
            z2 = z;
            voucherCartService$setQuantity$1.f47406c = z2;
            voucherCartService$setQuantity$1.b = i6;
            voucherCartService$setQuantity$1.f47409f = 1;
            boolean zIsEmpty = linkedHashMap.isEmpty();
            in.swiggy.android.dineout.cart.b bVar = this.f47474a;
            if (zIsEmpty) {
                bVar.getClass();
                if (Intrinsics.e("STEAL_DEAL_CART", "STEAL_DEAL_CART")) {
                    ((in.swiggy.android.docart.persistance.a) bVar.f41532a).a("STEAL_DEAL_CART");
                    objB = Unit.f87273a;
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                } else {
                    objB = Unit.f87273a;
                }
                if (objB != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    objB = Unit.f87273a;
                }
            } else {
                objB = bVar.b("STEAL_DEAL_CART", new VoucherCartData(CollectionsKt.E0(linkedHashMap.values())), voucherCartService$setQuantity$1);
                if (objB != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    objB = Unit.f87273a;
                }
            }
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
            linkedHashMap2 = linkedHashMap;
            i3 = i6;
        } else {
            if (i5 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i3 = voucherCartService$setQuantity$1.b;
            boolean z3 = voucherCartService$setQuantity$1.f47406c;
            linkedHashMap2 = voucherCartService$setQuantity$1.f47405a;
            l.b(obj);
            z2 = z3;
        }
        Iterator it = linkedHashMap2.values().iterator();
        int quantity = 0;
        while (it.hasNext()) {
            quantity += ((VoucherItem) it.next()).getQuantity();
        }
        double saving = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        for (VoucherItem voucherItem2 : linkedHashMap2.values()) {
            saving += voucherItem2.getSaving() * ((double) voucherItem2.getQuantity());
        }
        in.swiggy.android.docombinedinventory.usecase.a.b(quantity, saving / 100.0d);
        in.swiggy.android.docombinedinventory.usecase.a.a();
        if (z2 && !linkedHashMap2.isEmpty()) {
            LinkedHashMap linkedHashMap3 = this.f47478f;
            g1 g1Var = (g1) linkedHashMap3.get("STEAL_DEAL_CART");
            if (g1Var != null) {
                g1Var.e(null);
            }
            linkedHashMap3.put("STEAL_DEAL_CART", n.w(this.f47475c, null, null, new VoucherCartService$schedulePostCartUpdate$1(this, linkedHashMap2, null), 3));
        }
        return new Integer(i3);
    }
}
