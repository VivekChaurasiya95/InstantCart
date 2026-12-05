package androidx.compose.foundation.layout;

import androidx.compose.runtime.Recomposer$State;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.internal.SafeCollector;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b3 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3544a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b3(Object obj, int i2) {
        this.f3544a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0252 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x0254 A[Catch: all -> 0x0247, LOOP:6: B:111:0x0218->B:128:0x0254, LOOP_END, TryCatch #0 {all -> 0x0247, blocks: (B:104:0x01f5, B:106:0x0205, B:108:0x020b, B:111:0x0218, B:113:0x0223, B:115:0x022e, B:117:0x0234, B:119:0x023d, B:124:0x0249, B:125:0x024c, B:128:0x0254, B:138:0x027a, B:129:0x0258, B:130:0x025e, B:132:0x0264, B:134:0x026c, B:137:0x0276), top: B:166:0x01f5 }] */
    /* JADX WARN: Code duplicated, block: B:188:0x01d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:18:0x0047 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:193:0x027a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    /* JADX WARN: Code duplicated, block: B:8:0x0032  */
    /* JADX WARN: Code duplicated, block: B:93:0x01cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x01d1 A[LOOP:4: B:81:0x019b->B:94:0x01d1, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:21:0x004e, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object objJ0;
        kotlinx.coroutines.l lVarC = null;
        kotlinx.coroutines.g1 g1Var = null;
        pVar = null;
        pVar = null;
        pVar = null;
        kotlinx.coroutines.channels.p pVar = null;
        switch (this.f3544a) {
            case 0:
                return new androidx.compose.ui.unit.k(((long) ((androidx.compose.ui.e) this.b).a(0, (int) (((androidx.compose.ui.unit.m) obj).f8737a >> 32), (LayoutDirection) obj2)) << 32);
            case 1:
                return new androidx.compose.ui.unit.k(((long) ((androidx.compose.ui.f) this.b).a(0, (int) (((androidx.compose.ui.unit.m) obj).f8737a & 4294967295L))) & 4294967295L);
            case 2:
                return new androidx.compose.ui.unit.k(((androidx.compose.ui.c) this.b).a(0L, ((androidx.compose.ui.unit.m) obj).f8737a, (LayoutDirection) obj2));
            case 3:
                androidx.compose.runtime.internal.l lVar = (androidx.compose.runtime.internal.l) this.b;
                ((Integer) obj).getClass();
                if (obj2 instanceof androidx.compose.runtime.k) {
                    androidx.compose.runtime.k kVar = (androidx.compose.runtime.k) obj2;
                    androidx.collection.q0 q0Var = lVar.f6585h;
                    if (q0Var == null) {
                        androidx.collection.q0 q0Var2 = androidx.collection.x0.f2207a;
                        q0Var = new androidx.collection.q0();
                        lVar.f6585h = q0Var;
                    }
                    q0Var.k(kVar);
                    lVar.f6583f.b(kVar);
                }
                if (obj2 instanceof androidx.compose.runtime.n0) {
                    lVar.e((androidx.compose.runtime.n0) obj2);
                }
                if (obj2 instanceof androidx.compose.runtime.y1) {
                    ((androidx.compose.runtime.y1) obj2).c();
                }
                return Unit.f87273a;
            case 4:
                androidx.compose.runtime.d2 d2Var = (androidx.compose.runtime.d2) this.b;
                Set set = (Set) obj;
                synchronized (d2Var.f6430c) {
                    try {
                        if (((Recomposer$State) d2Var.u.getValue()).compareTo(Recomposer$State.Idle) >= 0) {
                            androidx.collection.q0 q0Var3 = d2Var.f6435h;
                            if (set instanceof androidx.compose.runtime.collection.e) {
                                androidx.collection.q0 q0Var4 = ((androidx.compose.runtime.collection.e) set).f6312a;
                                Object[] objArr = q0Var4.b;
                                long[] jArr = q0Var4.f2188a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i2 = 0;
                                    while (true) {
                                        long j2 = jArr[i2];
                                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                                            long j3 = j2;
                                            for (int i4 = 0; i4 < i3; i4++) {
                                                if ((j3 & 255) < 128) {
                                                    Object obj3 = objArr[(i2 << 3) + i4];
                                                    if (!(obj3 instanceof androidx.compose.runtime.snapshots.d0) || ((androidx.compose.runtime.snapshots.d0) obj3).g(1)) {
                                                        q0Var3.a(obj3);
                                                    }
                                                }
                                                j3 >>= 8;
                                            }
                                            if (i3 == 8) {
                                                if (i2 != length) {
                                                    i2++;
                                                }
                                            }
                                        } else if (i2 != length) {
                                            i2++;
                                        }
                                    }
                                }
                            } else {
                                for (Object obj4 : set) {
                                    if (!(obj4 instanceof androidx.compose.runtime.snapshots.d0) || ((androidx.compose.runtime.snapshots.d0) obj4).g(1)) {
                                        q0Var3.a(obj4);
                                    }
                                }
                            }
                            lVarC = d2Var.C();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                if (lVarC != null) {
                    kotlin.k kVar2 = Result.b;
                    ((kotlinx.coroutines.m) lVarC).resumeWith(Unit.f87273a);
                }
                return Unit.f87273a;
            case 5:
                androidx.compose.runtime.k2 k2Var = (androidx.compose.runtime.k2) this.b;
                Set set2 = (Set) obj;
                synchronized (k2Var.f6615a) {
                    try {
                        androidx.collection.q0 q0Var5 = k2Var.f6600d;
                        if (q0Var5 != null) {
                            Object[] objArr2 = q0Var5.b;
                            long[] jArr2 = q0Var5.f2188a;
                            int length2 = jArr2.length - 2;
                            if (length2 >= 0) {
                                int i5 = 0;
                                while (true) {
                                    long j4 = jArr2[i5];
                                    if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i6 = 8 - ((~(i5 - length2)) >>> 31);
                                        int i7 = 0;
                                        while (true) {
                                            if (i7 < i6) {
                                                if ((j4 & 255) >= 128 || !set2.contains(objArr2[(i5 << 3) + i7])) {
                                                    j4 >>= 8;
                                                    i7++;
                                                } else {
                                                    pVar = k2Var.f6602f;
                                                }
                                            } else if (i6 == 8) {
                                                if (i5 != length2) {
                                                    i5++;
                                                }
                                            }
                                        }
                                    } else if (i5 != length2) {
                                        i5++;
                                    }
                                }
                            }
                        } else if (CollectionsKt.N(set2, k2Var.b)) {
                            pVar = k2Var.f6602f;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (pVar != null) {
                    pVar.g(Unit.f87273a);
                }
                return Unit.f87273a;
            case 6:
                ((Function1) this.b).invoke(obj);
                return Unit.f87273a;
            case 7:
                androidx.compose.runtime.saveable.l lVar2 = (androidx.compose.runtime.saveable.l) obj;
                List list = (List) ((Function2) this.b).invoke(lVar2, obj2);
                List list2 = list;
                int size = list2.size();
                for (int i8 = 0; i8 < size; i8++) {
                    Object obj5 = list.get(i8);
                    if (obj5 != null && !lVar2.canBeSaved(obj5)) {
                        androidx.core.view.d2.f(" can't be saved: ", obj5, "item at index ", i8);
                        return null;
                    }
                }
                if (list2.isEmpty()) {
                    return null;
                }
                return new ArrayList(list2);
            case 8:
                androidx.compose.runtime.snapshots.v vVar = (androidx.compose.runtime.snapshots.v) this.b;
                Set set3 = (Set) obj;
                AtomicReference atomicReference = vVar.b;
                while (true) {
                    Object obj6 = atomicReference.get();
                    if (obj6 == null) {
                        objJ0 = set3;
                    } else if (obj6 instanceof Set) {
                        objJ0 = kotlin.collections.a0.j(obj6, set3);
                    } else {
                        if (!(obj6 instanceof List)) {
                            androidx.compose.runtime.o.b("Unexpected notification");
                            androidx.work.impl.model.p.e();
                            return null;
                        }
                        objJ0 = CollectionsKt.j0(kotlin.collections.z.c(set3), (Collection) obj6);
                    }
                    do {
                        if (atomicReference.compareAndSet(obj6, objJ0)) {
                            if (vVar.c()) {
                                vVar.f6778a.invoke(new androidx.compose.foundation.relocation.b(vVar, 10));
                            }
                            return Unit.f87273a;
                        }
                    } while (atomicReference.get() == obj6);
                }
                break;
            case 9:
                in.swiggy.android.repositories.interfaces.b bVar = (in.swiggy.android.repositories.interfaces.b) this.b;
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                return ((in.swiggy.android.repositories.saveablecontexts.h) bVar).b(str, str2);
            case 10:
                dagger.a aVar = (dagger.a) this.b;
                String str3 = (String) obj;
                HashMap map = (HashMap) obj2;
                str3.getClass();
                map.getClass();
                ((in.swiggy.android.analytics.newrelic.b) aVar.get()).a(str3, map);
                return Unit.f87273a;
            case 11:
                in.swiggy.android.analytics.newrelic.b bVar2 = (in.swiggy.android.analytics.newrelic.b) this.b;
                String str4 = (String) obj;
                HashMap map2 = (HashMap) obj2;
                str4.getClass();
                map2.getClass();
                bVar2.a(str4, map2);
                return Unit.f87273a;
            default:
                SafeCollector safeCollector = (SafeCollector) this.b;
                int iIntValue = ((Integer) obj).intValue();
                CoroutineContext.Element element = (CoroutineContext.Element) obj2;
                kotlin.coroutines.h key = element.getKey();
                CoroutineContext.Element element2 = safeCollector.b.get(key);
                if (key == kotlinx.coroutines.a0.b) {
                    kotlinx.coroutines.g1 g1Var2 = (kotlinx.coroutines.g1) element2;
                    kotlinx.coroutines.g1 parent = (kotlinx.coroutines.g1) element;
                    while (parent != null) {
                        if (parent != g1Var2 && (parent instanceof kotlinx.coroutines.internal.q)) {
                            kotlinx.coroutines.q qVar = (kotlinx.coroutines.q) kotlinx.coroutines.m1.b.get((kotlinx.coroutines.internal.q) parent);
                            parent = qVar != null ? qVar.getParent() : null;
                        } else {
                            g1Var = parent;
                            if (g1Var == g1Var2) {
                                throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + g1Var + ", expected child of " + g1Var2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                            }
                            if (g1Var2 != null) {
                                iIntValue++;
                            }
                        }
                    }
                    if (g1Var == g1Var2) {
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + g1Var + ", expected child of " + g1Var2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                    if (g1Var2 != null) {
                        iIntValue++;
                    }
                } else if (element != element2) {
                    iIntValue = Integer.MIN_VALUE;
                } else {
                    iIntValue++;
                }
                return Integer.valueOf(iIntValue);
        }
    }
}
