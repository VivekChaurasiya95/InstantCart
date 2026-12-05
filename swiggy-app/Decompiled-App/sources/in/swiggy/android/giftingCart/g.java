package in.swiggy.android.giftingCart;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.d0;
import in.swiggy.android.imCart.e0;
import in.swiggy.android.imCart.operations.h;
import in.swiggy.android.imCart.p0;
import in.swiggy.android.imCart.q;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.store.m;
import in.swiggy.android.instamart_base.store.p;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastInfo;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import in.swiggy.koordinates.compass.core.dataModels.j;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.l;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements y {
    public final q0 A;
    public final q0 B;
    public u1 C;
    public String D;
    public final j0 E;
    public final q0 F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.imCart.data.persistance.a f51659a;
    public final in.swiggy.android.imCart.validator.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final coil.f f51660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f51661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z f51662e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z f51663f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f51664g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.k f51665h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.imCart.models.b f51666i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p f51667j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public LinkedHashMap f51668k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f51669l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final j0 f51670m;
    public final j0 n;
    public final q0 o;
    public final j0 p;
    public final j0 q;
    public final j0 r;
    public final j0 s;
    public final j0 t;
    public final q0 u;
    public final j0 v;
    public final q0 w;
    public final kotlinx.coroutines.channels.b x;
    public final kotlinx.coroutines.channels.b y;
    public final kotlinx.coroutines.channels.b z;

    public g(in.swiggy.android.imCart.data.persistance.a aVar, in.swiggy.android.imCart.validator.a aVar2, coil.f fVar, k kVar, e eVar, in.swiggy.android.instamart.repository.k kVar2) {
        kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
        kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
        aVar.getClass();
        aVar2.getClass();
        kVar.getClass();
        eVar2.getClass();
        dVar.getClass();
        eVar.getClass();
        kVar2.getClass();
        this.f51659a = aVar;
        this.b = aVar2;
        this.f51660c = fVar;
        this.f51661d = kVar;
        this.f51662e = eVar2;
        this.f51663f = dVar;
        this.f51664g = eVar;
        this.f51665h = kVar2;
        this.f51668k = new LinkedHashMap();
        j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.f51670m = j0VarB;
        this.n = j0VarB;
        this.o = i.a(d0.f52209a);
        j0 j0VarB2 = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.p = j0VarB2;
        this.q = j0VarB2;
        this.r = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.s = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.t = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.u = i.a(null);
        i.a(null);
        this.v = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.w = i.a(Boolean.FALSE);
        this.x = l.a(Integer.MAX_VALUE, 6, null);
        this.y = l.a(Integer.MAX_VALUE, 6, null);
        this.z = l.a(-1, 6, null);
        this.A = i.a(null);
        this.B = i.a(null);
        this.E = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.F = i.a(EmptySet.f87282a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static final Object f(g gVar, in.swiggy.android.imCart.data.l lVar, int i2, String str, String str2, ContinuationImpl continuationImpl) {
        GiftingIMCartImpl$checkForBulkCartConstraints$1 giftingIMCartImpl$checkForBulkCartConstraints$1;
        m mVar;
        in.swiggy.android.instamart_base.store.l lVarA;
        in.swiggy.android.instamart_base.store.c cVar;
        if (continuationImpl instanceof GiftingIMCartImpl$checkForBulkCartConstraints$1) {
            giftingIMCartImpl$checkForBulkCartConstraints$1 = (GiftingIMCartImpl$checkForBulkCartConstraints$1) continuationImpl;
            int i3 = giftingIMCartImpl$checkForBulkCartConstraints$1.f51613c;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                giftingIMCartImpl$checkForBulkCartConstraints$1.f51613c = i3 - Integer.MIN_VALUE;
            } else {
                giftingIMCartImpl$checkForBulkCartConstraints$1 = new GiftingIMCartImpl$checkForBulkCartConstraints$1(gVar, continuationImpl);
            }
        } else {
            giftingIMCartImpl$checkForBulkCartConstraints$1 = new GiftingIMCartImpl$checkForBulkCartConstraints$1(gVar, continuationImpl);
        }
        Object obj = giftingIMCartImpl$checkForBulkCartConstraints$1.f51612a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = giftingIMCartImpl$checkForBulkCartConstraints$1.f51613c;
        if (i4 == 0) {
            kotlin.l.b(obj);
            if (gVar.f51669l < 2) {
                in.swiggy.android.imCart.models.b bVar = gVar.f51666i;
                if (bVar == null || (mVar = bVar.f52395a) == null || (lVarA = mVar.a(lVar.f52276e)) == null || (cVar = lVarA.f54247e) == null) {
                    return Unit.f87273a;
                }
                double d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                double d3 = 0.0d;
                for (in.swiggy.android.imCart.data.l lVar2 : gVar.f51668k.values()) {
                    int weight = lVar2.f52274c.getWeightInfo().getWeight();
                    int i5 = lVar2.b;
                    d3 += (double) (weight * i5);
                    d2 += (double) i5;
                }
                double d4 = d2 + ((double) i2);
                double weight2 = d3 + ((double) (lVar.f52274c.getWeightInfo().getWeight() * i2));
                if (d4 > cVar.f54207a || weight2 > cVar.b) {
                    j0 j0Var = gVar.p;
                    in.swiggy.android.imCart.m mVar2 = new in.swiggy.android.imCart.m(gVar.f51661d.getString(p0.bulk_cart_message), str, str2);
                    giftingIMCartImpl$checkForBulkCartConstraints$1.f51613c = 1;
                    if (j0Var.emit(mVar2, giftingIMCartImpl$checkForBulkCartConstraints$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
            return Unit.f87273a;
        }
        if (i4 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        gVar.f51669l++;
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:? A[LOOP:0: B:29:0x00bb->B:39:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    public static final Object g(g gVar, List list, boolean z, ContinuationImpl continuationImpl) {
        GiftingIMCartImpl$merge$1 giftingIMCartImpl$merge$1;
        boolean z2;
        boolean z3;
        int i2;
        Iterator it;
        in.swiggy.android.imCart.operations.f fVarA;
        List<in.swiggy.android.imCart.operations.f> list2 = list;
        j0 j0Var = gVar.f51670m;
        if (continuationImpl instanceof GiftingIMCartImpl$merge$1) {
            giftingIMCartImpl$merge$1 = (GiftingIMCartImpl$merge$1) continuationImpl;
            int i3 = giftingIMCartImpl$merge$1.f51622g;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                giftingIMCartImpl$merge$1.f51622g = i3 - Integer.MIN_VALUE;
            } else {
                giftingIMCartImpl$merge$1 = new GiftingIMCartImpl$merge$1(gVar, continuationImpl);
            }
        } else {
            giftingIMCartImpl$merge$1 = new GiftingIMCartImpl$merge$1(gVar, continuationImpl);
        }
        Object obj = giftingIMCartImpl$merge$1.f51620e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = giftingIMCartImpl$merge$1.f51622g;
        if (i4 == 0) {
            kotlin.l.b(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (in.swiggy.android.imCart.operations.f fVar : list2) {
                linkedHashMap.put(fVar.b.f52274c.getItemId(), in.swiggy.android.imCart.data.l.a(fVar.b, fVar.f52422c, null, null, null, 0, null, null, null, null, null, 65533));
            }
            if (!Intrinsics.e(gVar.f51668k, linkedHashMap)) {
                gVar.f51668k = linkedHashMap;
                if (z) {
                    in.swiggy.android.imCart.operations.d dVar = new in.swiggy.android.imCart.operations.d(true);
                    giftingIMCartImpl$merge$1.f51617a = list2;
                    giftingIMCartImpl$merge$1.f51618c = z;
                    giftingIMCartImpl$merge$1.f51622g = 1;
                    if (j0Var.emit(dVar, giftingIMCartImpl$merge$1) != coroutineSingletons) {
                        z2 = z;
                    }
                    return coroutineSingletons;
                }
            }
            return Unit.f87273a;
        }
        if (i4 == 1) {
            z2 = giftingIMCartImpl$merge$1.f51618c;
            list2 = (List) giftingIMCartImpl$merge$1.f51617a;
            kotlin.l.b(obj);
        } else {
            if (i4 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = giftingIMCartImpl$merge$1.f51619d;
            z3 = giftingIMCartImpl$merge$1.f51618c;
            it = giftingIMCartImpl$merge$1.b;
            kotlin.l.b(obj);
        }
        while (it.hasNext()) {
            fVarA = in.swiggy.android.imCart.operations.f.a((in.swiggy.android.imCart.operations.f) it.next());
            giftingIMCartImpl$merge$1.f51617a = null;
            giftingIMCartImpl$merge$1.b = it;
            giftingIMCartImpl$merge$1.f51618c = z3;
            giftingIMCartImpl$merge$1.f51619d = i2;
            giftingIMCartImpl$merge$1.f51622g = 2;
            if (j0Var.emit(fVarA, giftingIMCartImpl$merge$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f87273a;
        Iterator it2 = list2.iterator();
        z3 = z2;
        i2 = 0;
        it = it2;
        while (it.hasNext()) {
            fVarA = in.swiggy.android.imCart.operations.f.a((in.swiggy.android.imCart.operations.f) it.next());
            giftingIMCartImpl$merge$1.f51617a = null;
            giftingIMCartImpl$merge$1.b = it;
            giftingIMCartImpl$merge$1.f51618c = z3;
            giftingIMCartImpl$merge$1.f51619d = i2;
            giftingIMCartImpl$merge$1.f51622g = 2;
            if (j0Var.emit(fVarA, giftingIMCartImpl$merge$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f87273a;
    }

    @Override // in.swiggy.android.imCart.y
    public final kotlinx.coroutines.channels.b A() {
        return this.x;
    }

    @Override // in.swiggy.android.imCart.y
    public final void C(j jVar) {
        jVar.getClass();
        n.w(n.a(this.f51662e.plus(this.f51660c)), this.f51663f, null, new GiftingIMCartImpl$syncLocalCart$1(this, null), 2);
    }

    @Override // in.swiggy.android.imCart.y
    public final q0 D() {
        return this.u;
    }

    @Override // in.swiggy.android.imCart.y
    public final j0 E() {
        return this.s;
    }

    @Override // in.swiggy.android.imCart.y
    public final q0 F() {
        return this.o;
    }

    @Override // in.swiggy.android.imCart.y
    public final m G() {
        in.swiggy.android.imCart.models.b bVar = this.f51666i;
        if (bVar != null) {
            return bVar.f52395a;
        }
        return null;
    }

    @Override // in.swiggy.android.imCart.y
    public final void I(in.swiggy.android.instamart_base.store.l lVar, j jVar, String str) {
        jVar.getClass();
        in.swiggy.android.imCart.models.b bVar = new in.swiggy.android.imCart.models.b(new m(kotlin.collections.z.c(lVar)), jVar);
        if (this.f51666i == null) {
            this.f51666i = bVar;
            n.w(n.a(this.f51662e.plus(this.f51660c)), this.f51663f, null, new GiftingIMCartImpl$restorePersistedCart$1(this, null), 2);
        }
    }

    @Override // in.swiggy.android.imCart.y
    public final void J(m mVar, j jVar, String str) {
        mVar.getClass();
        jVar.getClass();
        str.getClass();
        in.swiggy.android.imCart.models.b bVar = this.f51666i;
        if (bVar != null) {
            if (this.f51665h.f54094d) {
                return;
            }
            m mVar2 = bVar.f52395a;
            if (mVar2 != null) {
                for (in.swiggy.android.instamart_base.store.l lVar : mVar2.f54253c) {
                    in.swiggy.android.instamart_base.store.l lVarA = mVar.a(lVar.f54244a);
                    if (lVarA == null || lVar.f54250h != lVarA.f54250h) {
                    }
                }
                in.swiggy.android.imCart.models.b bVar2 = this.f51666i;
                m mVar3 = bVar2 != null ? bVar2.f52395a : null;
                if (mVar3 == null || mVar3.f54253c.size() >= mVar.f54253c.size()) {
                    return;
                }
            }
        }
        this.f51666i = new in.swiggy.android.imCart.models.b(mVar, jVar);
        n.w(n.a(this.f51662e.plus(this.f51660c)), this.f51663f, null, new GiftingIMCartImpl$restorePersistedCart$1(this, null), 2);
    }

    @Override // in.swiggy.android.imCart.y
    public final void K() {
    }

    @Override // in.swiggy.android.imCart.y
    public final j0 L() {
        return this.v;
    }

    @Override // in.swiggy.android.imCart.y
    public final boolean N() {
        return false;
    }

    @Override // in.swiggy.android.imCart.y
    public final kotlinx.coroutines.channels.b O() {
        return this.y;
    }

    @Override // in.swiggy.android.imCart.y
    public final void P(j jVar) {
        jVar.getClass();
    }

    @Override // in.swiggy.android.imCart.q0
    public final j0 a() {
        return this.E;
    }

    @Override // in.swiggy.android.imCart.g
    public final q0 b() {
        return this.B;
    }

    @Override // in.swiggy.android.imCart.q0
    public final q0 c() {
        return this.F;
    }

    @Override // in.swiggy.android.imCart.y
    public final Object d(OfferToastInfo offerToastInfo, SuspendLambda suspendLambda) {
        return Unit.f87273a;
    }

    @Override // in.swiggy.android.imCart.q0
    public final q0 e() {
        return this.A;
    }

    @Override // in.swiggy.android.imCart.y
    public final e0 getCart() {
        in.swiggy.android.imCart.models.b bVar = this.f51666i;
        if (bVar != null) {
            m mVar = bVar.f52395a;
            if (!mVar.b.isEmpty()) {
                return new c0(new in.swiggy.android.imCart.data.i(mVar.f54253c, CollectionsKt.E0(this.f51668k.values()), this.D, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Integer) null, (List) null, 16376));
            }
        }
        return d0.f52209a;
    }

    @Override // in.swiggy.android.imCart.g0
    public final q0 h() {
        return this.w;
    }

    public final void i() {
        u1 u1Var = this.C;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        this.C = n.w(n.a(this.f51662e.plus(this.f51660c)), this.f51663f, null, new GiftingIMCartImpl$persistCart$1(this, null), 2);
    }

    @Override // in.swiggy.android.imCart.y
    public final void o(in.swiggy.android.imCart.operations.i iVar) {
        Object next;
        HashMap map = new HashMap();
        boolean z = iVar instanceof in.swiggy.android.imCart.operations.d;
        o oVarA = in.swiggy.android.imCart.listeners.i.f52387c;
        if (z) {
            this.f51668k.clear();
        } else if (iVar instanceof in.swiggy.android.imCart.operations.e) {
            LinkedHashMap linkedHashMap = this.f51668k;
            in.swiggy.android.imCart.operations.e eVar = (in.swiggy.android.imCart.operations.e) iVar;
            String str = eVar.b;
            in.swiggy.android.imCart.data.l lVar = (in.swiggy.android.imCart.data.l) linkedHashMap.get(str);
            if (lVar != null) {
                int i2 = lVar.b;
                int i3 = eVar.f52419d;
                if (i2 > i3) {
                    this.f51668k.put(str, in.swiggy.android.imCart.data.l.a(lVar, i2 - i3, null, null, null, 0, null, null, null, null, null, 65533));
                } else {
                    if (lVar.f52275d) {
                        map.put("removedFreebieSpins", lVar.f52274c.getSpinId());
                    }
                    this.f51668k.remove(str);
                }
                i();
            }
        } else if (iVar instanceof in.swiggy.android.imCart.operations.f) {
            in.swiggy.android.imCart.operations.f fVar = (in.swiggy.android.imCart.operations.f) iVar;
            in.swiggy.android.imCart.data.l lVar2 = fVar.b;
            oVarA = this.b.a(lVar2, fVar.f52422c, fVar.f52423d, null, this.f51668k, this.f51667j, null);
            if (oVarA instanceof in.swiggy.android.imCart.listeners.i) {
                in.swiggy.android.imCart.data.l lVar3 = (in.swiggy.android.imCart.data.l) this.f51668k.get(lVar2.f52274c.getItemId());
                this.f51668k.put(lVar2.f52274c.getItemId(), lVar3 != null ? in.swiggy.android.imCart.data.l.a(lVar3, lVar3.b + fVar.f52422c, null, null, null, 0, null, null, null, null, null, 65533) : in.swiggy.android.imCart.data.l.a(fVar.b, fVar.f52422c, null, null, null, 0, null, null, null, null, null, 65533));
                i();
            }
        } else if (iVar instanceof in.swiggy.android.imCart.operations.g) {
            LinkedHashMap linkedHashMap2 = this.f51668k;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                if (Intrinsics.e(((in.swiggy.android.imCart.data.l) entry.getValue()).f52278g, "PRINT")) {
                    linkedHashMap3.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it = CollectionsKt.E0(linkedHashMap3.keySet()).iterator();
            while (it.hasNext()) {
                this.f51668k.remove((String) it.next());
            }
            for (in.swiggy.android.imCart.data.l lVar4 : ((in.swiggy.android.imCart.operations.g) iVar).f52430a) {
                this.f51668k.put(lVar4.f52274c.getItemId(), lVar4);
            }
        } else if (!(iVar instanceof in.swiggy.android.imCart.operations.b) && !(iVar instanceof in.swiggy.android.imCart.operations.c)) {
            if (!(iVar instanceof h)) {
                androidx.work.impl.model.p.j();
                return;
            }
            h hVar = (h) iVar;
            in.swiggy.android.imCart.data.l lVar5 = (in.swiggy.android.imCart.data.l) this.f51668k.get(hVar.f52431a);
            if (lVar5 == null) {
                Iterator it2 = this.f51668k.values().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!Intrinsics.e(((in.swiggy.android.imCart.data.l) next).f52274c.getSpinId(), hVar.b));
                lVar5 = (in.swiggy.android.imCart.data.l) next;
            }
            in.swiggy.android.imCart.data.l lVar6 = lVar5;
            if (lVar6 != null) {
                this.f51668k.put(lVar6.f52274c.getItemId(), in.swiggy.android.imCart.data.l.a(lVar6, 0, null, null, null, 0, null, null, null, null, kotlin.collections.z.c(hVar.f52432c), 32767));
                i();
            }
        }
        n.w(n.a(this.f51662e.plus(this.f51660c)), null, null, new GiftingIMCartImpl$emitUpdateCartOperationResult$1(iVar, oVarA, this, null), 3);
    }

    @Override // in.swiggy.android.imCart.y
    public final void p(q qVar) {
    }

    @Override // in.swiggy.android.imCart.y
    public final j0 q() {
        return this.q;
    }

    @Override // in.swiggy.android.imCart.y
    public final void r(p pVar) {
        if (pVar != null) {
            this.f51667j = pVar;
        }
    }

    @Override // in.swiggy.android.imCart.y
    public final kotlinx.coroutines.channels.b t() {
        return this.z;
    }

    @Override // in.swiggy.android.imCart.y
    public final j0 u() {
        return this.r;
    }

    @Override // in.swiggy.android.imCart.y
    public final void w() {
    }

    @Override // in.swiggy.android.imCart.y
    public final j0 x() {
        return this.n;
    }

    @Override // in.swiggy.android.imCart.y
    public final Unit y(Set set) {
        return Unit.f87273a;
    }

    @Override // in.swiggy.android.imCart.y
    public final j0 z() {
        return this.t;
    }
}
