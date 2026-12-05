package androidx.navigation3.ui;

import androidx.collection.g0;
import androidx.collection.s0;
import androidx.compose.animation.core.j0;
import androidx.compose.animation.core.o1;
import androidx.compose.animation.core.q1;
import androidx.compose.animation.core.u0;
import androidx.compose.animation.core.u1;
import androidx.compose.animation.core.v1;
import androidx.compose.animation.v;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.n;
import androidx.compose.runtime.snapshots.s;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w1;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.x;
import androidx.compose.runtime.y1;
import androidx.compose.ui.q;
import androidx.compose.ui.text.r0;
import androidx.core.view.d2;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import androidx.lifecycle.compose.RememberLifecycleOwnerKt;
import androidx.navigationevent.k;
import androidx.work.impl.model.p;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.compose.screen.host.r4;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.k0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes3.dex */
public abstract class d {
    /* JADX WARN: Code duplicated, block: B:103:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:228:0x052a A[PHI: r7
  0x052a: PHI (r7v47 kotlin.jvm.functions.Function2) = (r7v35 kotlin.jvm.functions.Function2), (r7v48 kotlin.jvm.functions.Function2) binds: [B:227:0x0528, B:223:0x0521] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:232:0x0540  */
    /* JADX WARN: Code duplicated, block: B:235:0x0549  */
    /* JADX WARN: Code duplicated, block: B:238:0x054f A[PHI: r9
  0x054f: PHI (r9v39 kotlin.jvm.functions.Function1) = (r9v36 kotlin.jvm.functions.Function1), (r9v40 kotlin.jvm.functions.Function1) binds: [B:237:0x054d, B:233:0x0546] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:239:0x0552  */
    /* JADX WARN: Code duplicated, block: B:242:0x055e  */
    /* JADX WARN: Code duplicated, block: B:245:0x0567  */
    /* JADX WARN: Code duplicated, block: B:249:0x056e  */
    /* JADX WARN: Code duplicated, block: B:252:0x0578 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:253:0x057a  */
    /* JADX WARN: Code duplicated, block: B:258:0x05b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:259:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:262:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:265:0x0611 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:266:0x0613  */
    /* JADX WARN: Code duplicated, block: B:269:0x062a A[LOOP:2: B:269:0x062a->B:289:0x06ec, LOOP_START, PHI: r1 r29
  0x062a: PHI (r1v36 int) = (r1v35 int), (r1v40 int) binds: [B:268:0x0628, B:289:0x06ec] A[DONT_GENERATE, DONT_INLINE]
  0x062a: PHI (r29v1 java.util.ArrayList) = (r29v0 java.util.ArrayList), (r29v2 java.util.ArrayList) binds: [B:268:0x0628, B:289:0x06ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:271:0x0642  */
    /* JADX WARN: Code duplicated, block: B:273:0x0646  */
    /* JADX WARN: Code duplicated, block: B:276:0x0672  */
    /* JADX WARN: Code duplicated, block: B:278:0x06a2 A[LOOP:3: B:277:0x06a0->B:278:0x06a2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:281:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:283:0x06cd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:284:0x06cf  */
    /* JADX WARN: Code duplicated, block: B:286:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:289:0x06ec A[LOOP:2: B:269:0x062a->B:289:0x06ec, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:303:0x06f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:304:0x0703 A[EDGE_INSN: B:304:0x0703->B:297:0x0703 BREAK  A[LOOP:2: B:269:0x062a->B:289:0x06ec], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r10v34, types: [int] */
    /* JADX WARN: Type inference failed for: r10v41 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v18, types: [androidx.collection.g0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r9v2, types: [androidx.compose.runtime.i0] */
    /* JADX WARN: Type inference failed for: r9v38, types: [androidx.compose.runtime.i0, androidx.compose.runtime.m] */
    public static final void a(androidx.navigation3.scene.f fVar, androidx.navigationevent.compose.f fVar2, q qVar, androidx.compose.ui.c cVar, Function1 function1, Function1 function2, Function2 function3, m mVar, int i2) {
        ?? r9;
        float f2;
        int i3;
        Object next;
        boolean z;
        float f3;
        float fC;
        SnapshotStateList snapshotStateList;
        Object objPut;
        Object obj;
        boolean z2;
        final Function2 function4;
        boolean z3;
        final Function1 function5;
        boolean z4;
        final Function1 function6;
        boolean z5;
        Object obj2;
        Function1 function7;
        Ref$ObjectRef ref$ObjectRef;
        boolean zG;
        Object objU;
        Object objU2;
        SnapshotStateList snapshotStateList2;
        boolean zG2;
        Object objU3;
        int size;
        int i4;
        r4 r4Var;
        Lifecycle.State state;
        w1 w1VarA;
        Object obj3;
        w1 w1VarA2;
        w1 w1VarA3;
        x xVar;
        Object obj4;
        ArrayList arrayList;
        int size2;
        ?? r10;
        ArrayList arrayList2;
        boolean zG3;
        Object objU4;
        boolean z6;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-303833701);
        int i5 = (i2 & 6) == 0 ? (i0Var.g(fVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i5 |= i0Var.g(fVar2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= i0Var.g(qVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= i0Var.g(cVar) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= i0Var.i(null) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i5 |= i0Var.i(function1) ? 131072 : Streams.DEFAULT_BUFFER_SIZE;
        }
        if ((i2 & 1572864) == 0) {
            i5 |= i0Var.i(function2) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i5 |= i0Var.i(function3) ? 8388608 : 4194304;
        }
        boolean z7 = true;
        if (i0Var.Z(i5 & 1, (i5 & 4793491) != 4793490)) {
            i0Var.e0();
            if ((i2 & 1) != 0 && !i0Var.F()) {
                i0Var.c0();
            }
            i0Var.t();
            androidx.navigation3.scene.b bVar = fVar.f11144c;
            ArrayList arrayList3 = fVar.f11143a;
            Object objU5 = i0Var.U();
            Object obj5 = l.f6605a;
            if (objU5 == obj5) {
                objU5 = new u0(bVar);
                i0Var.t0(objU5);
            }
            u0 u0Var = (u0) objU5;
            q1 q1VarI = u1.i(u0Var, "scene", i0Var, 56, 0);
            v1 v1Var = q1VarI.f2630a;
            h1 h1Var = q1VarI.f2632d;
            boolean zG4 = i0Var.g((androidx.navigation3.scene.b) v1Var.h());
            Object objU6 = i0Var.U();
            if (zG4 || objU6 == obj5) {
                objU6 = CollectionsKt.E0(arrayList3);
                i0Var.t0(objU6);
            }
            List list = (List) objU6;
            androidx.navigation3.scene.b bVar2 = (androidx.navigation3.scene.b) CollectionsKt.d0(fVar.f11145d);
            int i6 = i5;
            androidx.navigationevent.m mVar2 = (androidx.navigationevent.m) ((w2) fVar2.f11245a).getValue();
            boolean z8 = mVar2 instanceof androidx.navigationevent.l;
            final boolean z9 = z8 && bVar2 != null;
            boolean z10 = mVar2 instanceof k;
            if (z10) {
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                if (!z8) {
                    p.j();
                    return;
                }
                f2 = ((androidx.navigationevent.l) mVar2).f11273a.b;
            }
            if (z10) {
                i3 = 2;
            } else {
                if (!z8) {
                    p.j();
                    return;
                }
                i3 = ((androidx.navigationevent.l) mVar2).f11273a.f11214a;
            }
            List list2 = list;
            ArrayList arrayList4 = new ArrayList(b0.q(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList4.add(((androidx.navigation3.runtime.g) it.next()).b);
            }
            ArrayList arrayList5 = new ArrayList(b0.q(arrayList3, 10));
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                arrayList5.add(((androidx.navigation3.runtime.g) it2.next()).b);
            }
            if (Intrinsics.e(CollectionsKt.U(arrayList4), CollectionsKt.U(arrayList5)) && arrayList5.size() <= arrayList4.size()) {
                Iterator it3 = a0.h(arrayList5).iterator();
                while (true) {
                    if (!((kotlin.ranges.j) it3).f87490c) {
                        next = null;
                        break;
                    }
                    next = ((k0) it3).next();
                    int iIntValue = ((Number) next).intValue();
                    Iterator it4 = it3;
                    if (!Intrinsics.e(arrayList5.get(iIntValue), arrayList4.get(iIntValue))) {
                        break;
                    } else {
                        it3 = it4;
                    }
                }
                if (((Integer) next) != null || arrayList5.size() == arrayList4.size()) {
                    z = false;
                } else {
                    z = true;
                }
            } else {
                z = false;
            }
            Object objU7 = i0Var.U();
            if (objU7 == obj5) {
                objU7 = new s();
                i0Var.t0(objU7);
            }
            s sVar = (s) objU7;
            Object objU8 = i0Var.U();
            if (objU8 == obj5) {
                int i7 = s0.f2195a;
                objU8 = new g0(6);
                i0Var.t0(objU8);
            }
            ?? r14 = (g0) objU8;
            a aVar = new a((androidx.navigation3.scene.b) v1Var.h());
            w2 w2Var = (w2) h1Var;
            final boolean z11 = z;
            a aVar2 = new a((androidx.navigation3.scene.b) w2Var.getValue());
            int iB = r14.b(aVar);
            if (iB >= 0) {
                f3 = r14.f2134c[iB];
            } else {
                f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                r14.e(aVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
            float f4 = f3;
            if (!z9 && !Intrinsics.e(w2Var.getValue(), bVar) && r14.b(aVar2) >= 0) {
                fC = r14.c(aVar2);
            } else if (aVar.equals(aVar2)) {
                fC = f4;
            } else {
                fC = (z11 || z9) ? f4 - 1.0f : f4 + 1.0f;
            }
            sVar.put(aVar2, w2Var.getValue());
            n nVar = sVar.b;
            r14.e(aVar2, fC);
            ArrayList arrayList6 = fVar.b;
            Object objU9 = i0Var.U();
            if (objU9 == obj5) {
                objU9 = new SnapshotStateList();
                i0Var.t0(objU9);
            }
            SnapshotStateList snapshotStateList3 = (SnapshotStateList) objU9;
            boolean zI = i0Var.i(arrayList6);
            float f5 = fC;
            Object objU10 = i0Var.U();
            if (zI || objU10 == obj5) {
                objU10 = new NavDisplayKt__NavDisplayKt$NavDisplay$10$1(arrayList6, snapshotStateList3, null);
                i0Var.t0(objU10);
            }
            androidx.compose.runtime.j.g(i0Var, arrayList6, (Function2) objU10);
            List listE0 = CollectionsKt.E0(nVar);
            snapshotStateList3.getClass();
            ArrayList arrayList7 = arrayList6;
            boolean zG5 = i0Var.g(listE0) | i0Var.g(androidx.compose.runtime.snapshots.q.e(snapshotStateList3).f6794c) | i0Var.g(r14.toString());
            Object objU11 = i0Var.U();
            if (zG5 || objU11 == obj5) {
                MapBuilder mapBuilder = new MapBuilder();
                ArrayList arrayList8 = new ArrayList();
                List listS0 = CollectionsKt.s0(new androidx.camera.core.streamsharing.a(r14, 4), nVar);
                ArrayList<androidx.navigation3.scene.b> arrayList9 = new ArrayList(b0.q(listS0, 10));
                Iterator it5 = listS0.iterator();
                while (it5.hasNext()) {
                    arrayList9.add((androidx.navigation3.scene.b) ((Map.Entry) it5.next()).getValue());
                }
                for (androidx.navigation3.scene.b bVar3 : arrayList9) {
                    if (!arrayList8.contains(bVar3)) {
                        arrayList8.add(bVar3);
                    }
                }
                ArrayList arrayListJ0 = CollectionsKt.j0(arrayList8, snapshotStateList3);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                boolean zE = Intrinsics.e(w2Var.getValue(), CollectionsKt.U(arrayList8));
                int size3 = arrayListJ0.size();
                int i8 = 0;
                while (i8 < size3) {
                    SnapshotStateList snapshotStateList4 = snapshotStateList3;
                    androidx.navigation3.scene.b bVar4 = (androidx.navigation3.scene.b) arrayListJ0.get(i8);
                    ArrayList arrayList10 = arrayListJ0;
                    List listJ = bVar4.j();
                    boolean z12 = zE;
                    int i9 = size3;
                    int i10 = i8;
                    ArrayList arrayList11 = new ArrayList(b0.q(listJ, 10));
                    Iterator it6 = listJ.iterator();
                    while (it6.hasNext()) {
                        arrayList11.add(((androidx.navigation3.runtime.g) it6.next()).b);
                    }
                    ArrayList arrayList12 = new ArrayList();
                    for (Object obj6 : arrayList11) {
                        if (!linkedHashSet.contains(obj6)) {
                            arrayList12.add(obj6);
                        }
                    }
                    Set setI0 = CollectionsKt.I0(arrayList12);
                    if (z12 || Intrinsics.e(w2Var.getValue(), bVar4)) {
                        objPut = mapBuilder.put(new a(bVar4), CollectionsKt.H0(linkedHashSet));
                    } else {
                        a aVar3 = new a(bVar4);
                        List listJ2 = ((androidx.navigation3.scene.b) w2Var.getValue()).j();
                        ArrayList arrayList13 = new ArrayList(listJ2.size());
                        int size4 = listJ2.size();
                        int i11 = 0;
                        while (i11 < size4) {
                            arrayList13.add(((androidx.navigation3.runtime.g) listJ2.get(i11)).b);
                            i11++;
                            listJ2 = listJ2;
                        }
                        HashSet hashSet = new HashSet(arrayList13.size());
                        int i12 = 0;
                        for (int size5 = arrayList13.size(); i12 < size5; size5 = size5) {
                            hashSet.add(arrayList13.get(i12));
                            i12++;
                        }
                        objPut = mapBuilder.put(aVar3, hashSet);
                    }
                    linkedHashSet.addAll(setI0);
                    i8 = i10 + 1;
                    zE = z12;
                    snapshotStateList3 = snapshotStateList4;
                    arrayListJ0 = arrayList10;
                    size3 = i9;
                }
                snapshotStateList = snapshotStateList3;
                if (!zE) {
                    mapBuilder.put(new a((androidx.navigation3.scene.b) w2Var.getValue()), EmptySet.f87282a);
                }
                objU11 = mapBuilder.b();
                i0Var.t0(objU11);
            } else {
                snapshotStateList = snapshotStateList3;
            }
            Map map = (Map) objU11;
            androidx.navigation3.scene.b bVar5 = f4 >= f5 ? (androidx.navigation3.scene.b) v1Var.h() : (androidx.navigation3.scene.b) w2Var.getValue();
            if (z9) {
                i0Var.j0(-2006161995);
                if (Intrinsics.e(v1Var.h(), bVar2)) {
                    z6 = false;
                    i0Var.j0(-2005904633);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-2006108365);
                    Float fValueOf = Float.valueOf(f2);
                    boolean zI2 = i0Var.i(u0Var) | i0Var.d(f2) | i0Var.g(bVar2);
                    Object objU12 = i0Var.U();
                    if (zI2 || objU12 == obj5) {
                        objU12 = new NavDisplayKt__NavDisplayKt$NavDisplay$11$1(u0Var, f2, bVar2, null);
                        i0Var.t0(objU12);
                    }
                    androidx.compose.runtime.j.i(bVar2, fValueOf, (Function2) objU12, i0Var);
                    z6 = false;
                    i0Var.s(false);
                }
                i0Var.s(z6);
                z2 = z6;
                obj = null;
            } else {
                i0Var.j0(-2005826792);
                boolean zI3 = i0Var.i(u0Var) | i0Var.g(bVar) | i0Var.g(q1VarI);
                Object objU13 = i0Var.U();
                if (zI3 || objU13 == obj5) {
                    obj = null;
                    objU13 = new NavDisplayKt__NavDisplayKt$NavDisplay$12$1(u0Var, bVar, q1VarI, null);
                    i0Var.t0(objU13);
                } else {
                    obj = null;
                }
                androidx.compose.runtime.j.g(i0Var, bVar, (Function2) objU13);
                z2 = false;
                i0Var.s(false);
            }
            boolean zH = i0Var.h(z9) | i0Var.g(bVar5) | i0Var.e(i3);
            if (((i6 & 29360128) ^ 12582912) > 8388608) {
                function4 = function3;
                if (i0Var.g(function4)) {
                    z3 = true;
                }
                boolean zH2 = zH | z3 | i0Var.h(z11);
                if (((i6 & 3670016) ^ 1572864) > 1048576) {
                    function5 = function2;
                    if (!i0Var.g(function5)) {
                        z4 = true;
                    }
                    boolean z13 = zH2 | z4;
                    if (((i6 & 458752) ^ 196608) > 131072) {
                        function6 = function1;
                        if (!i0Var.g(function6)) {
                        }
                        z5 = z13 | z7;
                        Object objU14 = i0Var.U();
                        if (!z5 || objU14 == obj5) {
                            final int i13 = i3;
                            final androidx.navigation3.scene.b bVar6 = bVar5;
                            obj2 = new Function1() { // from class: androidx.navigation3.ui.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj7) {
                                    v vVar;
                                    v vVar2;
                                    v vVar3;
                                    androidx.compose.animation.l lVar = (androidx.compose.animation.l) obj7;
                                    boolean z14 = z9;
                                    androidx.navigation3.scene.b bVar7 = bVar6;
                                    if (z14) {
                                        Object obj8 = bVar7.h().get(c.b.toString());
                                        if (obj8 == null) {
                                            obj8 = null;
                                        }
                                        Function2 function8 = u.H(2, obj8) ? (Function2) obj8 : null;
                                        int i14 = i13;
                                        return (function8 == null || (vVar3 = (v) function8.invoke(lVar, Integer.valueOf(i14))) == null) ? (v) function4.invoke(lVar, Integer.valueOf(i14)) : vVar3;
                                    }
                                    if (z11) {
                                        Object obj9 = bVar7.h().get(c.f11172a.toString());
                                        if (obj9 == null) {
                                            obj9 = null;
                                        }
                                        Function1 function9 = u.H(1, obj9) ? (Function1) obj9 : null;
                                        return (function9 == null || (vVar2 = (v) function9.invoke(lVar)) == null) ? (v) function5.invoke(lVar) : vVar2;
                                    }
                                    Object obj10 = bVar7.h().get(c.f11173c.toString());
                                    if (obj10 == null) {
                                        obj10 = null;
                                    }
                                    Function1 function10 = u.H(1, obj10) ? (Function1) obj10 : null;
                                    return (function10 == null || (vVar = (v) function10.invoke(lVar)) == null) ? (v) function6.invoke(lVar) : vVar;
                                }
                            };
                            i0Var.t0(obj2);
                        } else {
                            obj2 = objU14;
                        }
                        function7 = (Function1) obj2;
                        ref$ObjectRef = new Ref$ObjectRef();
                        zG = i0Var.g(function7) | i0Var.d(f5) | i0Var.i(obj);
                        objU = i0Var.U();
                        if (zG || objU == obj5) {
                            objU = new o1(function7, f5, 4);
                            i0Var.t0(objU);
                        }
                        Function1 function8 = (Function1) objU;
                        objU2 = i0Var.U();
                        if (objU2 == obj5) {
                            objU2 = new r0(21);
                            i0Var.t0(objU2);
                        }
                        snapshotStateList2 = snapshotStateList;
                        r9 = i0Var;
                        androidx.compose.animation.f.a(q1VarI, qVar, function8, cVar, (Function1) objU2, androidx.compose.runtime.internal.g.d(-1167420988, new in.swiggy.android.feature.landing.service.e(q1VarI, snapshotStateList2, ref$ObjectRef, map, 2), i0Var), r9, ((i6 >> 3) & 112) | 221184 | (i6 & 7168));
                        zG2 = r9.g(q1VarI) | r9.i(r14);
                        objU3 = r9.U();
                        if (zG2 || objU3 == obj5) {
                            objU3 = new NavDisplayKt__NavDisplayKt$NavDisplay$16$1(q1VarI, sVar, r14, obj);
                            r9.t0(objU3);
                        }
                        androidx.compose.runtime.j.g(r9, q1VarI, (Function2) objU3);
                        size = snapshotStateList2.size() - 1;
                        if (size >= 0) {
                            while (true) {
                                i4 = size - 1;
                                r4Var = (r4) snapshotStateList2.get(size);
                                r9.g0(43486632, r4Var);
                                if (Intrinsics.e(CollectionsKt.firstOrNull(arrayList7), r4Var)) {
                                    state = Lifecycle.State.RESUMED;
                                } else {
                                    state = Lifecycle.State.STARTED;
                                }
                                w1VarA = LocalLifecycleOwnerKt.getLocalLifecycleOwner().a(RememberLifecycleOwnerKt.rememberLifecycleOwner(state, obj, r9, z2, 2));
                                x xVar2 = androidx.navigation3.scene.e.f11142a;
                                a aVar4 = new a(r4Var);
                                obj3 = r4Var.f35499c;
                                w1VarA2 = xVar2.a(p0.d(map, aVar4));
                                w1VarA3 = androidx.navigation3.scene.h.f11146a.a(r4Var);
                                xVar = b.f11171a;
                                obj4 = ref$ObjectRef.f87429a;
                                if (obj4 != null) {
                                    Intrinsics.l("animatedContentScope");
                                    throw obj;
                                }
                                androidx.compose.runtime.j.b(new w1[]{w1VarA, w1VarA2, w1VarA3, xVar.a((androidx.compose.animation.h) obj4)}, androidx.compose.runtime.internal.g.d(-1656080439, new androidx.compose.animation.core.g0(r4Var, 15), r9), r9, 56);
                                r9.s(z2);
                                arrayList = new ArrayList(arrayList7.size());
                                size2 = arrayList7.size();
                                for (r10 = z2; r10 < size2; r10++) {
                                    arrayList.add(((r4) arrayList7.get(r10)).f35499c);
                                }
                                arrayList2 = arrayList7;
                                if (arrayList.contains(obj3)) {
                                    r9.j0(1349212134);
                                    r9.s(z2);
                                } else {
                                    r9.j0(1349048764);
                                    zG3 = r9.g(r4Var);
                                    objU4 = r9.U();
                                    if (zG3 || objU4 == obj5) {
                                        objU4 = new NavDisplayKt__NavDisplayKt$NavDisplay$17$3$1(r4Var, snapshotStateList2, obj);
                                        r9.t0(objU4);
                                    }
                                    androidx.compose.runtime.j.g(r9, obj3, (Function2) objU4);
                                    r9.s(z2);
                                }
                                if (i4 < 0) {
                                    break;
                                }
                                size = i4;
                                arrayList7 = arrayList2;
                            }
                        }
                    } else {
                        function6 = function1;
                    }
                    if ((i6 & 196608) != 131072) {
                        z7 = z2;
                    }
                    z5 = z13 | z7;
                    Object objU15 = i0Var.U();
                    if (z5) {
                        final int i14 = i3;
                        final androidx.navigation3.scene.b bVar7 = bVar5;
                        obj2 = new Function1() { // from class: androidx.navigation3.ui.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj7) {
                                v vVar;
                                v vVar2;
                                v vVar3;
                                androidx.compose.animation.l lVar = (androidx.compose.animation.l) obj7;
                                boolean z14 = z9;
                                androidx.navigation3.scene.b bVar8 = bVar7;
                                if (z14) {
                                    Object obj8 = bVar8.h().get(c.b.toString());
                                    if (obj8 == null) {
                                        obj8 = null;
                                    }
                                    Function2 function9 = u.H(2, obj8) ? (Function2) obj8 : null;
                                    int i15 = i14;
                                    return (function9 == null || (vVar3 = (v) function9.invoke(lVar, Integer.valueOf(i15))) == null) ? (v) function4.invoke(lVar, Integer.valueOf(i15)) : vVar3;
                                }
                                if (z11) {
                                    Object obj9 = bVar8.h().get(c.f11172a.toString());
                                    if (obj9 == null) {
                                        obj9 = null;
                                    }
                                    Function1 function10 = u.H(1, obj9) ? (Function1) obj9 : null;
                                    return (function10 == null || (vVar2 = (v) function10.invoke(lVar)) == null) ? (v) function5.invoke(lVar) : vVar2;
                                }
                                Object obj10 = bVar8.h().get(c.f11173c.toString());
                                if (obj10 == null) {
                                    obj10 = null;
                                }
                                Function1 function11 = u.H(1, obj10) ? (Function1) obj10 : null;
                                return (function11 == null || (vVar = (v) function11.invoke(lVar)) == null) ? (v) function6.invoke(lVar) : vVar;
                            }
                        };
                        i0Var.t0(obj2);
                    } else {
                        final int i15 = i3;
                        final androidx.navigation3.scene.b bVar8 = bVar5;
                        obj2 = new Function1() { // from class: androidx.navigation3.ui.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj7) {
                                v vVar;
                                v vVar2;
                                v vVar3;
                                androidx.compose.animation.l lVar = (androidx.compose.animation.l) obj7;
                                boolean z14 = z9;
                                androidx.navigation3.scene.b bVar9 = bVar8;
                                if (z14) {
                                    Object obj8 = bVar9.h().get(c.b.toString());
                                    if (obj8 == null) {
                                        obj8 = null;
                                    }
                                    Function2 function9 = u.H(2, obj8) ? (Function2) obj8 : null;
                                    int i16 = i15;
                                    return (function9 == null || (vVar3 = (v) function9.invoke(lVar, Integer.valueOf(i16))) == null) ? (v) function4.invoke(lVar, Integer.valueOf(i16)) : vVar3;
                                }
                                if (z11) {
                                    Object obj9 = bVar9.h().get(c.f11172a.toString());
                                    if (obj9 == null) {
                                        obj9 = null;
                                    }
                                    Function1 function10 = u.H(1, obj9) ? (Function1) obj9 : null;
                                    return (function10 == null || (vVar2 = (v) function10.invoke(lVar)) == null) ? (v) function5.invoke(lVar) : vVar2;
                                }
                                Object obj10 = bVar9.h().get(c.f11173c.toString());
                                if (obj10 == null) {
                                    obj10 = null;
                                }
                                Function1 function11 = u.H(1, obj10) ? (Function1) obj10 : null;
                                return (function11 == null || (vVar = (v) function11.invoke(lVar)) == null) ? (v) function6.invoke(lVar) : vVar;
                            }
                        };
                        i0Var.t0(obj2);
                    }
                    function7 = (Function1) obj2;
                    ref$ObjectRef = new Ref$ObjectRef();
                    zG = i0Var.g(function7) | i0Var.d(f5) | i0Var.i(obj);
                    objU = i0Var.U();
                    if (zG) {
                        objU = new o1(function7, f5, 4);
                        i0Var.t0(objU);
                    } else {
                        objU = new o1(function7, f5, 4);
                        i0Var.t0(objU);
                    }
                    Function1 function9 = (Function1) objU;
                    objU2 = i0Var.U();
                    if (objU2 == obj5) {
                        objU2 = new r0(21);
                        i0Var.t0(objU2);
                    }
                    snapshotStateList2 = snapshotStateList;
                    r9 = i0Var;
                    androidx.compose.animation.f.a(q1VarI, qVar, function9, cVar, (Function1) objU2, androidx.compose.runtime.internal.g.d(-1167420988, new in.swiggy.android.feature.landing.service.e(q1VarI, snapshotStateList2, ref$ObjectRef, map, 2), i0Var), r9, ((i6 >> 3) & 112) | 221184 | (i6 & 7168));
                    zG2 = r9.g(q1VarI) | r9.i(r14);
                    objU3 = r9.U();
                    if (zG2) {
                        objU3 = new NavDisplayKt__NavDisplayKt$NavDisplay$16$1(q1VarI, sVar, r14, obj);
                        r9.t0(objU3);
                    } else {
                        objU3 = new NavDisplayKt__NavDisplayKt$NavDisplay$16$1(q1VarI, sVar, r14, obj);
                        r9.t0(objU3);
                    }
                    androidx.compose.runtime.j.g(r9, q1VarI, (Function2) objU3);
                    size = snapshotStateList2.size() - 1;
                    if (size >= 0) {
                        while (true) {
                            i4 = size - 1;
                            r4Var = (r4) snapshotStateList2.get(size);
                            r9.g0(43486632, r4Var);
                            if (Intrinsics.e(CollectionsKt.firstOrNull(arrayList7), r4Var)) {
                                state = Lifecycle.State.RESUMED;
                            } else {
                                state = Lifecycle.State.STARTED;
                            }
                            w1VarA = LocalLifecycleOwnerKt.getLocalLifecycleOwner().a(RememberLifecycleOwnerKt.rememberLifecycleOwner(state, obj, r9, z2, 2));
                            x xVar3 = androidx.navigation3.scene.e.f11142a;
                            a aVar5 = new a(r4Var);
                            obj3 = r4Var.f35499c;
                            w1VarA2 = xVar3.a(p0.d(map, aVar5));
                            w1VarA3 = androidx.navigation3.scene.h.f11146a.a(r4Var);
                            xVar = b.f11171a;
                            obj4 = ref$ObjectRef.f87429a;
                            if (obj4 != null) {
                                Intrinsics.l("animatedContentScope");
                                throw obj;
                            }
                            androidx.compose.runtime.j.b(new w1[]{w1VarA, w1VarA2, w1VarA3, xVar.a((androidx.compose.animation.h) obj4)}, androidx.compose.runtime.internal.g.d(-1656080439, new androidx.compose.animation.core.g0(r4Var, 15), r9), r9, 56);
                            r9.s(z2);
                            arrayList = new ArrayList(arrayList7.size());
                            size2 = arrayList7.size();
                            while (r10 < size2) {
                                arrayList.add(((r4) arrayList7.get(r10)).f35499c);
                            }
                            arrayList2 = arrayList7;
                            if (arrayList.contains(obj3)) {
                                r9.j0(1349048764);
                                zG3 = r9.g(r4Var);
                                objU4 = r9.U();
                                if (zG3) {
                                    objU4 = new NavDisplayKt__NavDisplayKt$NavDisplay$17$3$1(r4Var, snapshotStateList2, obj);
                                    r9.t0(objU4);
                                } else {
                                    objU4 = new NavDisplayKt__NavDisplayKt$NavDisplay$17$3$1(r4Var, snapshotStateList2, obj);
                                    r9.t0(objU4);
                                }
                                androidx.compose.runtime.j.g(r9, obj3, (Function2) objU4);
                                r9.s(z2);
                            } else {
                                r9.j0(1349212134);
                                r9.s(z2);
                            }
                            if (i4 < 0) {
                                break;
                                break;
                            } else {
                                size = i4;
                                arrayList7 = arrayList2;
                            }
                        }
                    }
                } else {
                    function5 = function2;
                }
                if ((i6 & 1572864) == 1048576) {
                    z4 = true;
                } else {
                    z4 = z2;
                }
                boolean z14 = zH2 | z4;
                if (((i6 & 458752) ^ 196608) > 131072) {
                    function6 = function1;
                    if (!i0Var.g(function6)) {
                    }
                    z5 = z14 | z7;
                    Object objU16 = i0Var.U();
                    if (z5) {
                        final int i16 = i3;
                        final androidx.navigation3.scene.b bVar9 = bVar5;
                        obj2 = new Function1() { // from class: androidx.navigation3.ui.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj7) {
                                v vVar;
                                v vVar2;
                                v vVar3;
                                androidx.compose.animation.l lVar = (androidx.compose.animation.l) obj7;
                                boolean z15 = z9;
                                androidx.navigation3.scene.b bVar10 = bVar9;
                                if (z15) {
                                    Object obj8 = bVar10.h().get(c.b.toString());
                                    if (obj8 == null) {
                                        obj8 = null;
                                    }
                                    Function2 function10 = u.H(2, obj8) ? (Function2) obj8 : null;
                                    int i17 = i16;
                                    return (function10 == null || (vVar3 = (v) function10.invoke(lVar, Integer.valueOf(i17))) == null) ? (v) function4.invoke(lVar, Integer.valueOf(i17)) : vVar3;
                                }
                                if (z11) {
                                    Object obj9 = bVar10.h().get(c.f11172a.toString());
                                    if (obj9 == null) {
                                        obj9 = null;
                                    }
                                    Function1 function11 = u.H(1, obj9) ? (Function1) obj9 : null;
                                    return (function11 == null || (vVar2 = (v) function11.invoke(lVar)) == null) ? (v) function5.invoke(lVar) : vVar2;
                                }
                                Object obj10 = bVar10.h().get(c.f11173c.toString());
                                if (obj10 == null) {
                                    obj10 = null;
                                }
                                Function1 function12 = u.H(1, obj10) ? (Function1) obj10 : null;
                                return (function12 == null || (vVar = (v) function12.invoke(lVar)) == null) ? (v) function6.invoke(lVar) : vVar;
                            }
                        };
                        i0Var.t0(obj2);
                    } else {
                        final int i17 = i3;
                        final androidx.navigation3.scene.b bVar10 = bVar5;
                        obj2 = new Function1() { // from class: androidx.navigation3.ui.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj7) {
                                v vVar;
                                v vVar2;
                                v vVar3;
                                androidx.compose.animation.l lVar = (androidx.compose.animation.l) obj7;
                                boolean z15 = z9;
                                androidx.navigation3.scene.b bVar11 = bVar10;
                                if (z15) {
                                    Object obj8 = bVar11.h().get(c.b.toString());
                                    if (obj8 == null) {
                                        obj8 = null;
                                    }
                                    Function2 function10 = u.H(2, obj8) ? (Function2) obj8 : null;
                                    int i18 = i17;
                                    return (function10 == null || (vVar3 = (v) function10.invoke(lVar, Integer.valueOf(i18))) == null) ? (v) function4.invoke(lVar, Integer.valueOf(i18)) : vVar3;
                                }
                                if (z11) {
                                    Object obj9 = bVar11.h().get(c.f11172a.toString());
                                    if (obj9 == null) {
                                        obj9 = null;
                                    }
                                    Function1 function11 = u.H(1, obj9) ? (Function1) obj9 : null;
                                    return (function11 == null || (vVar2 = (v) function11.invoke(lVar)) == null) ? (v) function5.invoke(lVar) : vVar2;
                                }
                                Object obj10 = bVar11.h().get(c.f11173c.toString());
                                if (obj10 == null) {
                                    obj10 = null;
                                }
                                Function1 function12 = u.H(1, obj10) ? (Function1) obj10 : null;
                                return (function12 == null || (vVar = (v) function12.invoke(lVar)) == null) ? (v) function6.invoke(lVar) : vVar;
                            }
                        };
                        i0Var.t0(obj2);
                    }
                    function7 = (Function1) obj2;
                    ref$ObjectRef = new Ref$ObjectRef();
                    zG = i0Var.g(function7) | i0Var.d(f5) | i0Var.i(obj);
                    objU = i0Var.U();
                    if (zG) {
                        objU = new o1(function7, f5, 4);
                        i0Var.t0(objU);
                    } else {
                        objU = new o1(function7, f5, 4);
                        i0Var.t0(objU);
                    }
                    Function1 function10 = (Function1) objU;
                    objU2 = i0Var.U();
                    if (objU2 == obj5) {
                        objU2 = new r0(21);
                        i0Var.t0(objU2);
                    }
                    snapshotStateList2 = snapshotStateList;
                    r9 = i0Var;
                    androidx.compose.animation.f.a(q1VarI, qVar, function10, cVar, (Function1) objU2, androidx.compose.runtime.internal.g.d(-1167420988, new in.swiggy.android.feature.landing.service.e(q1VarI, snapshotStateList2, ref$ObjectRef, map, 2), i0Var), r9, ((i6 >> 3) & 112) | 221184 | (i6 & 7168));
                    zG2 = r9.g(q1VarI) | r9.i(r14);
                    objU3 = r9.U();
                    if (zG2) {
                        objU3 = new NavDisplayKt__NavDisplayKt$NavDisplay$16$1(q1VarI, sVar, r14, obj);
                        r9.t0(objU3);
                    } else {
                        objU3 = new NavDisplayKt__NavDisplayKt$NavDisplay$16$1(q1VarI, sVar, r14, obj);
                        r9.t0(objU3);
                    }
                    androidx.compose.runtime.j.g(r9, q1VarI, (Function2) objU3);
                    size = snapshotStateList2.size() - 1;
                    if (size >= 0) {
                        while (true) {
                            i4 = size - 1;
                            r4Var = (r4) snapshotStateList2.get(size);
                            r9.g0(43486632, r4Var);
                            if (Intrinsics.e(CollectionsKt.firstOrNull(arrayList7), r4Var)) {
                                state = Lifecycle.State.RESUMED;
                            } else {
                                state = Lifecycle.State.STARTED;
                            }
                            w1VarA = LocalLifecycleOwnerKt.getLocalLifecycleOwner().a(RememberLifecycleOwnerKt.rememberLifecycleOwner(state, obj, r9, z2, 2));
                            x xVar4 = androidx.navigation3.scene.e.f11142a;
                            a aVar6 = new a(r4Var);
                            obj3 = r4Var.f35499c;
                            w1VarA2 = xVar4.a(p0.d(map, aVar6));
                            w1VarA3 = androidx.navigation3.scene.h.f11146a.a(r4Var);
                            xVar = b.f11171a;
                            obj4 = ref$ObjectRef.f87429a;
                            if (obj4 != null) {
                                Intrinsics.l("animatedContentScope");
                                throw obj;
                            }
                            androidx.compose.runtime.j.b(new w1[]{w1VarA, w1VarA2, w1VarA3, xVar.a((androidx.compose.animation.h) obj4)}, androidx.compose.runtime.internal.g.d(-1656080439, new androidx.compose.animation.core.g0(r4Var, 15), r9), r9, 56);
                            r9.s(z2);
                            arrayList = new ArrayList(arrayList7.size());
                            size2 = arrayList7.size();
                            while (r10 < size2) {
                                arrayList.add(((r4) arrayList7.get(r10)).f35499c);
                            }
                            arrayList2 = arrayList7;
                            if (arrayList.contains(obj3)) {
                                r9.j0(1349048764);
                                zG3 = r9.g(r4Var);
                                objU4 = r9.U();
                                if (zG3) {
                                    objU4 = new NavDisplayKt__NavDisplayKt$NavDisplay$17$3$1(r4Var, snapshotStateList2, obj);
                                    r9.t0(objU4);
                                } else {
                                    objU4 = new NavDisplayKt__NavDisplayKt$NavDisplay$17$3$1(r4Var, snapshotStateList2, obj);
                                    r9.t0(objU4);
                                }
                                androidx.compose.runtime.j.g(r9, obj3, (Function2) objU4);
                                r9.s(z2);
                            } else {
                                r9.j0(1349212134);
                                r9.s(z2);
                            }
                            if (i4 < 0) {
                                break;
                                break;
                            } else {
                                size = i4;
                                arrayList7 = arrayList2;
                            }
                        }
                    }
                } else {
                    function6 = function1;
                }
                if ((i6 & 196608) != 131072) {
                    z7 = z2;
                }
                z5 = z14 | z7;
                Object objU17 = i0Var.U();
                if (z5) {
                    final int i18 = i3;
                    final androidx.navigation3.scene.b bVar11 = bVar5;
                    obj2 = new Function1() { // from class: androidx.navigation3.ui.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj7) {
                            v vVar;
                            v vVar2;
                            v vVar3;
                            androidx.compose.animation.l lVar = (androidx.compose.animation.l) obj7;
                            boolean z15 = z9;
                            androidx.navigation3.scene.b bVar12 = bVar11;
                            if (z15) {
                                Object obj8 = bVar12.h().get(c.b.toString());
                                if (obj8 == null) {
                                    obj8 = null;
                                }
                                Function2 function11 = u.H(2, obj8) ? (Function2) obj8 : null;
                                int i19 = i18;
                                return (function11 == null || (vVar3 = (v) function11.invoke(lVar, Integer.valueOf(i19))) == null) ? (v) function4.invoke(lVar, Integer.valueOf(i19)) : vVar3;
                            }
                            if (z11) {
                                Object obj9 = bVar12.h().get(c.f11172a.toString());
                                if (obj9 == null) {
                                    obj9 = null;
                                }
                                Function1 function12 = u.H(1, obj9) ? (Function1) obj9 : null;
                                return (function12 == null || (vVar2 = (v) function12.invoke(lVar)) == null) ? (v) function5.invoke(lVar) : vVar2;
                            }
                            Object obj10 = bVar12.h().get(c.f11173c.toString());
                            if (obj10 == null) {
                                obj10 = null;
                            }
                            Function1 function13 = u.H(1, obj10) ? (Function1) obj10 : null;
                            return (function13 == null || (vVar = (v) function13.invoke(lVar)) == null) ? (v) function6.invoke(lVar) : vVar;
                        }
                    };
                    i0Var.t0(obj2);
                } else {
                    final int i19 = i3;
                    final androidx.navigation3.scene.b bVar12 = bVar5;
                    obj2 = new Function1() { // from class: androidx.navigation3.ui.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj7) {
                            v vVar;
                            v vVar2;
                            v vVar3;
                            androidx.compose.animation.l lVar = (androidx.compose.animation.l) obj7;
                            boolean z15 = z9;
                            androidx.navigation3.scene.b bVar13 = bVar12;
                            if (z15) {
                                Object obj8 = bVar13.h().get(c.b.toString());
                                if (obj8 == null) {
                                    obj8 = null;
                                }
                                Function2 function11 = u.H(2, obj8) ? (Function2) obj8 : null;
                                int i110 = i19;
                                return (function11 == null || (vVar3 = (v) function11.invoke(lVar, Integer.valueOf(i110))) == null) ? (v) function4.invoke(lVar, Integer.valueOf(i110)) : vVar3;
                            }
                            if (z11) {
                                Object obj9 = bVar13.h().get(c.f11172a.toString());
                                if (obj9 == null) {
                                    obj9 = null;
                                }
                                Function1 function12 = u.H(1, obj9) ? (Function1) obj9 : null;
                                return (function12 == null || (vVar2 = (v) function12.invoke(lVar)) == null) ? (v) function5.invoke(lVar) : vVar2;
                            }
                            Object obj10 = bVar13.h().get(c.f11173c.toString());
                            if (obj10 == null) {
                                obj10 = null;
                            }
                            Function1 function13 = u.H(1, obj10) ? (Function1) obj10 : null;
                            return (function13 == null || (vVar = (v) function13.invoke(lVar)) == null) ? (v) function6.invoke(lVar) : vVar;
                        }
                    };
                    i0Var.t0(obj2);
                }
                function7 = (Function1) obj2;
                ref$ObjectRef = new Ref$ObjectRef();
                zG = i0Var.g(function7) | i0Var.d(f5) | i0Var.i(obj);
                objU = i0Var.U();
                if (zG) {
                    objU = new o1(function7, f5, 4);
                    i0Var.t0(objU);
                } else {
                    objU = new o1(function7, f5, 4);
                    i0Var.t0(objU);
                }
                Function1 function11 = (Function1) objU;
                objU2 = i0Var.U();
                if (objU2 == obj5) {
                    objU2 = new r0(21);
                    i0Var.t0(objU2);
                }
                snapshotStateList2 = snapshotStateList;
                r9 = i0Var;
                androidx.compose.animation.f.a(q1VarI, qVar, function11, cVar, (Function1) objU2, androidx.compose.runtime.internal.g.d(-1167420988, new in.swiggy.android.feature.landing.service.e(q1VarI, snapshotStateList2, ref$ObjectRef, map, 2), i0Var), r9, ((i6 >> 3) & 112) | 221184 | (i6 & 7168));
                zG2 = r9.g(q1VarI) | r9.i(r14);
                objU3 = r9.U();
                if (zG2) {
                    objU3 = new NavDisplayKt__NavDisplayKt$NavDisplay$16$1(q1VarI, sVar, r14, obj);
                    r9.t0(objU3);
                } else {
                    objU3 = new NavDisplayKt__NavDisplayKt$NavDisplay$16$1(q1VarI, sVar, r14, obj);
                    r9.t0(objU3);
                }
                androidx.compose.runtime.j.g(r9, q1VarI, (Function2) objU3);
                size = snapshotStateList2.size() - 1;
                if (size >= 0) {
                    while (true) {
                        i4 = size - 1;
                        r4Var = (r4) snapshotStateList2.get(size);
                        r9.g0(43486632, r4Var);
                        if (Intrinsics.e(CollectionsKt.firstOrNull(arrayList7), r4Var)) {
                            state = Lifecycle.State.RESUMED;
                        } else {
                            state = Lifecycle.State.STARTED;
                        }
                        w1VarA = LocalLifecycleOwnerKt.getLocalLifecycleOwner().a(RememberLifecycleOwnerKt.rememberLifecycleOwner(state, obj, r9, z2, 2));
                        x xVar5 = androidx.navigation3.scene.e.f11142a;
                        a aVar7 = new a(r4Var);
                        obj3 = r4Var.f35499c;
                        w1VarA2 = xVar5.a(p0.d(map, aVar7));
                        w1VarA3 = androidx.navigation3.scene.h.f11146a.a(r4Var);
                        xVar = b.f11171a;
                        obj4 = ref$ObjectRef.f87429a;
                        if (obj4 != null) {
                            Intrinsics.l("animatedContentScope");
                            throw obj;
                        }
                        androidx.compose.runtime.j.b(new w1[]{w1VarA, w1VarA2, w1VarA3, xVar.a((androidx.compose.animation.h) obj4)}, androidx.compose.runtime.internal.g.d(-1656080439, new androidx.compose.animation.core.g0(r4Var, 15), r9), r9, 56);
                        r9.s(z2);
                        arrayList = new ArrayList(arrayList7.size());
                        size2 = arrayList7.size();
                        while (r10 < size2) {
                            arrayList.add(((r4) arrayList7.get(r10)).f35499c);
                        }
                        arrayList2 = arrayList7;
                        if (arrayList.contains(obj3)) {
                            r9.j0(1349048764);
                            zG3 = r9.g(r4Var);
                            objU4 = r9.U();
                            if (zG3) {
                                objU4 = new NavDisplayKt__NavDisplayKt$NavDisplay$17$3$1(r4Var, snapshotStateList2, obj);
                                r9.t0(objU4);
                            } else {
                                objU4 = new NavDisplayKt__NavDisplayKt$NavDisplay$17$3$1(r4Var, snapshotStateList2, obj);
                                r9.t0(objU4);
                            }
                            androidx.compose.runtime.j.g(r9, obj3, (Function2) objU4);
                            r9.s(z2);
                        } else {
                            r9.j0(1349212134);
                            r9.s(z2);
                        }
                        if (i4 < 0) {
                            break;
                            break;
                        } else {
                            size = i4;
                            arrayList7 = arrayList2;
                        }
                    }
                }
            } else {
                function4 = function3;
            }
            if ((i6 & 12582912) == 8388608) {
                z3 = true;
            } else {
                z3 = z2;
            }
            boolean zH3 = zH | z3 | i0Var.h(z11);
            if (((i6 & 3670016) ^ 1572864) > 1048576) {
                function5 = function2;
                if (!i0Var.g(function5)) {
                    z4 = true;
                }
                boolean z15 = zH3 | z4;
                if (((i6 & 458752) ^ 196608) > 131072) {
                    function6 = function1;
                    if (!i0Var.g(function6)) {
                    }
                    z5 = z15 | z7;
                    Object objU18 = i0Var.U();
                    if (z5) {
                        final int i110 = i3;
                        final androidx.navigation3.scene.b bVar13 = bVar5;
                        obj2 = new Function1() { // from class: androidx.navigation3.ui.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj7) {
                                v vVar;
                                v vVar2;
                                v vVar3;
                                androidx.compose.animation.l lVar = (androidx.compose.animation.l) obj7;
                                boolean z16 = z9;
                                androidx.navigation3.scene.b bVar14 = bVar13;
                                if (z16) {
                                    Object obj8 = bVar14.h().get(c.b.toString());
                                    if (obj8 == null) {
                                        obj8 = null;
                                    }
                                    Function2 function12 = u.H(2, obj8) ? (Function2) obj8 : null;
                                    int i111 = i110;
                                    return (function12 == null || (vVar3 = (v) function12.invoke(lVar, Integer.valueOf(i111))) == null) ? (v) function4.invoke(lVar, Integer.valueOf(i111)) : vVar3;
                                }
                                if (z11) {
                                    Object obj9 = bVar14.h().get(c.f11172a.toString());
                                    if (obj9 == null) {
                                        obj9 = null;
                                    }
                                    Function1 function13 = u.H(1, obj9) ? (Function1) obj9 : null;
                                    return (function13 == null || (vVar2 = (v) function13.invoke(lVar)) == null) ? (v) function5.invoke(lVar) : vVar2;
                                }
                                Object obj10 = bVar14.h().get(c.f11173c.toString());
                                if (obj10 == null) {
                                    obj10 = null;
                                }
                                Function1 function14 = u.H(1, obj10) ? (Function1) obj10 : null;
                                return (function14 == null || (vVar = (v) function14.invoke(lVar)) == null) ? (v) function6.invoke(lVar) : vVar;
                            }
                        };
                        i0Var.t0(obj2);
                    } else {
                        final int i111 = i3;
                        final androidx.navigation3.scene.b bVar14 = bVar5;
                        obj2 = new Function1() { // from class: androidx.navigation3.ui.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj7) {
                                v vVar;
                                v vVar2;
                                v vVar3;
                                androidx.compose.animation.l lVar = (androidx.compose.animation.l) obj7;
                                boolean z16 = z9;
                                androidx.navigation3.scene.b bVar15 = bVar14;
                                if (z16) {
                                    Object obj8 = bVar15.h().get(c.b.toString());
                                    if (obj8 == null) {
                                        obj8 = null;
                                    }
                                    Function2 function12 = u.H(2, obj8) ? (Function2) obj8 : null;
                                    int i112 = i111;
                                    return (function12 == null || (vVar3 = (v) function12.invoke(lVar, Integer.valueOf(i112))) == null) ? (v) function4.invoke(lVar, Integer.valueOf(i112)) : vVar3;
                                }
                                if (z11) {
                                    Object obj9 = bVar15.h().get(c.f11172a.toString());
                                    if (obj9 == null) {
                                        obj9 = null;
                                    }
                                    Function1 function13 = u.H(1, obj9) ? (Function1) obj9 : null;
                                    return (function13 == null || (vVar2 = (v) function13.invoke(lVar)) == null) ? (v) function5.invoke(lVar) : vVar2;
                                }
                                Object obj10 = bVar15.h().get(c.f11173c.toString());
                                if (obj10 == null) {
                                    obj10 = null;
                                }
                                Function1 function14 = u.H(1, obj10) ? (Function1) obj10 : null;
                                return (function14 == null || (vVar = (v) function14.invoke(lVar)) == null) ? (v) function6.invoke(lVar) : vVar;
                            }
                        };
                        i0Var.t0(obj2);
                    }
                    function7 = (Function1) obj2;
                    ref$ObjectRef = new Ref$ObjectRef();
                    zG = i0Var.g(function7) | i0Var.d(f5) | i0Var.i(obj);
                    objU = i0Var.U();
                    if (zG) {
                        objU = new o1(function7, f5, 4);
                        i0Var.t0(objU);
                    } else {
                        objU = new o1(function7, f5, 4);
                        i0Var.t0(objU);
                    }
                    Function1 function12 = (Function1) objU;
                    objU2 = i0Var.U();
                    if (objU2 == obj5) {
                        objU2 = new r0(21);
                        i0Var.t0(objU2);
                    }
                    snapshotStateList2 = snapshotStateList;
                    r9 = i0Var;
                    androidx.compose.animation.f.a(q1VarI, qVar, function12, cVar, (Function1) objU2, androidx.compose.runtime.internal.g.d(-1167420988, new in.swiggy.android.feature.landing.service.e(q1VarI, snapshotStateList2, ref$ObjectRef, map, 2), i0Var), r9, ((i6 >> 3) & 112) | 221184 | (i6 & 7168));
                    zG2 = r9.g(q1VarI) | r9.i(r14);
                    objU3 = r9.U();
                    if (zG2) {
                        objU3 = new NavDisplayKt__NavDisplayKt$NavDisplay$16$1(q1VarI, sVar, r14, obj);
                        r9.t0(objU3);
                    } else {
                        objU3 = new NavDisplayKt__NavDisplayKt$NavDisplay$16$1(q1VarI, sVar, r14, obj);
                        r9.t0(objU3);
                    }
                    androidx.compose.runtime.j.g(r9, q1VarI, (Function2) objU3);
                    size = snapshotStateList2.size() - 1;
                    if (size >= 0) {
                        while (true) {
                            i4 = size - 1;
                            r4Var = (r4) snapshotStateList2.get(size);
                            r9.g0(43486632, r4Var);
                            if (Intrinsics.e(CollectionsKt.firstOrNull(arrayList7), r4Var)) {
                                state = Lifecycle.State.RESUMED;
                            } else {
                                state = Lifecycle.State.STARTED;
                            }
                            w1VarA = LocalLifecycleOwnerKt.getLocalLifecycleOwner().a(RememberLifecycleOwnerKt.rememberLifecycleOwner(state, obj, r9, z2, 2));
                            x xVar6 = androidx.navigation3.scene.e.f11142a;
                            a aVar8 = new a(r4Var);
                            obj3 = r4Var.f35499c;
                            w1VarA2 = xVar6.a(p0.d(map, aVar8));
                            w1VarA3 = androidx.navigation3.scene.h.f11146a.a(r4Var);
                            xVar = b.f11171a;
                            obj4 = ref$ObjectRef.f87429a;
                            if (obj4 != null) {
                                Intrinsics.l("animatedContentScope");
                                throw obj;
                            }
                            androidx.compose.runtime.j.b(new w1[]{w1VarA, w1VarA2, w1VarA3, xVar.a((androidx.compose.animation.h) obj4)}, androidx.compose.runtime.internal.g.d(-1656080439, new androidx.compose.animation.core.g0(r4Var, 15), r9), r9, 56);
                            r9.s(z2);
                            arrayList = new ArrayList(arrayList7.size());
                            size2 = arrayList7.size();
                            while (r10 < size2) {
                                arrayList.add(((r4) arrayList7.get(r10)).f35499c);
                            }
                            arrayList2 = arrayList7;
                            if (arrayList.contains(obj3)) {
                                r9.j0(1349048764);
                                zG3 = r9.g(r4Var);
                                objU4 = r9.U();
                                if (zG3) {
                                    objU4 = new NavDisplayKt__NavDisplayKt$NavDisplay$17$3$1(r4Var, snapshotStateList2, obj);
                                    r9.t0(objU4);
                                } else {
                                    objU4 = new NavDisplayKt__NavDisplayKt$NavDisplay$17$3$1(r4Var, snapshotStateList2, obj);
                                    r9.t0(objU4);
                                }
                                androidx.compose.runtime.j.g(r9, obj3, (Function2) objU4);
                                r9.s(z2);
                            } else {
                                r9.j0(1349212134);
                                r9.s(z2);
                            }
                            if (i4 < 0) {
                                break;
                                break;
                            } else {
                                size = i4;
                                arrayList7 = arrayList2;
                            }
                        }
                    }
                } else {
                    function6 = function1;
                }
                if ((i6 & 196608) != 131072) {
                    z7 = z2;
                }
                z5 = z15 | z7;
                Object objU19 = i0Var.U();
                if (z5) {
                    final int i112 = i3;
                    final androidx.navigation3.scene.b bVar15 = bVar5;
                    obj2 = new Function1() { // from class: androidx.navigation3.ui.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj7) {
                            v vVar;
                            v vVar2;
                            v vVar3;
                            androidx.compose.animation.l lVar = (androidx.compose.animation.l) obj7;
                            boolean z16 = z9;
                            androidx.navigation3.scene.b bVar16 = bVar15;
                            if (z16) {
                                Object obj8 = bVar16.h().get(c.b.toString());
                                if (obj8 == null) {
                                    obj8 = null;
                                }
                                Function2 function13 = u.H(2, obj8) ? (Function2) obj8 : null;
                                int i113 = i112;
                                return (function13 == null || (vVar3 = (v) function13.invoke(lVar, Integer.valueOf(i113))) == null) ? (v) function4.invoke(lVar, Integer.valueOf(i113)) : vVar3;
                            }
                            if (z11) {
                                Object obj9 = bVar16.h().get(c.f11172a.toString());
                                if (obj9 == null) {
                                    obj9 = null;
                                }
                                Function1 function14 = u.H(1, obj9) ? (Function1) obj9 : null;
                                return (function14 == null || (vVar2 = (v) function14.invoke(lVar)) == null) ? (v) function5.invoke(lVar) : vVar2;
                            }
                            Object obj10 = bVar16.h().get(c.f11173c.toString());
                            if (obj10 == null) {
                                obj10 = null;
                            }
                            Function1 function15 = u.H(1, obj10) ? (Function1) obj10 : null;
                            return (function15 == null || (vVar = (v) function15.invoke(lVar)) == null) ? (v) function6.invoke(lVar) : vVar;
                        }
                    };
                    i0Var.t0(obj2);
                } else {
                    final int i113 = i3;
                    final androidx.navigation3.scene.b bVar16 = bVar5;
                    obj2 = new Function1() { // from class: androidx.navigation3.ui.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj7) {
                            v vVar;
                            v vVar2;
                            v vVar3;
                            androidx.compose.animation.l lVar = (androidx.compose.animation.l) obj7;
                            boolean z16 = z9;
                            androidx.navigation3.scene.b bVar17 = bVar16;
                            if (z16) {
                                Object obj8 = bVar17.h().get(c.b.toString());
                                if (obj8 == null) {
                                    obj8 = null;
                                }
                                Function2 function13 = u.H(2, obj8) ? (Function2) obj8 : null;
                                int i114 = i113;
                                return (function13 == null || (vVar3 = (v) function13.invoke(lVar, Integer.valueOf(i114))) == null) ? (v) function4.invoke(lVar, Integer.valueOf(i114)) : vVar3;
                            }
                            if (z11) {
                                Object obj9 = bVar17.h().get(c.f11172a.toString());
                                if (obj9 == null) {
                                    obj9 = null;
                                }
                                Function1 function14 = u.H(1, obj9) ? (Function1) obj9 : null;
                                return (function14 == null || (vVar2 = (v) function14.invoke(lVar)) == null) ? (v) function5.invoke(lVar) : vVar2;
                            }
                            Object obj10 = bVar17.h().get(c.f11173c.toString());
                            if (obj10 == null) {
                                obj10 = null;
                            }
                            Function1 function15 = u.H(1, obj10) ? (Function1) obj10 : null;
                            return (function15 == null || (vVar = (v) function15.invoke(lVar)) == null) ? (v) function6.invoke(lVar) : vVar;
                        }
                    };
                    i0Var.t0(obj2);
                }
                function7 = (Function1) obj2;
                ref$ObjectRef = new Ref$ObjectRef();
                zG = i0Var.g(function7) | i0Var.d(f5) | i0Var.i(obj);
                objU = i0Var.U();
                if (zG) {
                    objU = new o1(function7, f5, 4);
                    i0Var.t0(objU);
                } else {
                    objU = new o1(function7, f5, 4);
                    i0Var.t0(objU);
                }
                Function1 function13 = (Function1) objU;
                objU2 = i0Var.U();
                if (objU2 == obj5) {
                    objU2 = new r0(21);
                    i0Var.t0(objU2);
                }
                snapshotStateList2 = snapshotStateList;
                r9 = i0Var;
                androidx.compose.animation.f.a(q1VarI, qVar, function13, cVar, (Function1) objU2, androidx.compose.runtime.internal.g.d(-1167420988, new in.swiggy.android.feature.landing.service.e(q1VarI, snapshotStateList2, ref$ObjectRef, map, 2), i0Var), r9, ((i6 >> 3) & 112) | 221184 | (i6 & 7168));
                zG2 = r9.g(q1VarI) | r9.i(r14);
                objU3 = r9.U();
                if (zG2) {
                    objU3 = new NavDisplayKt__NavDisplayKt$NavDisplay$16$1(q1VarI, sVar, r14, obj);
                    r9.t0(objU3);
                } else {
                    objU3 = new NavDisplayKt__NavDisplayKt$NavDisplay$16$1(q1VarI, sVar, r14, obj);
                    r9.t0(objU3);
                }
                androidx.compose.runtime.j.g(r9, q1VarI, (Function2) objU3);
                size = snapshotStateList2.size() - 1;
                if (size >= 0) {
                    while (true) {
                        i4 = size - 1;
                        r4Var = (r4) snapshotStateList2.get(size);
                        r9.g0(43486632, r4Var);
                        if (Intrinsics.e(CollectionsKt.firstOrNull(arrayList7), r4Var)) {
                            state = Lifecycle.State.RESUMED;
                        } else {
                            state = Lifecycle.State.STARTED;
                        }
                        w1VarA = LocalLifecycleOwnerKt.getLocalLifecycleOwner().a(RememberLifecycleOwnerKt.rememberLifecycleOwner(state, obj, r9, z2, 2));
                        x xVar7 = androidx.navigation3.scene.e.f11142a;
                        a aVar9 = new a(r4Var);
                        obj3 = r4Var.f35499c;
                        w1VarA2 = xVar7.a(p0.d(map, aVar9));
                        w1VarA3 = androidx.navigation3.scene.h.f11146a.a(r4Var);
                        xVar = b.f11171a;
                        obj4 = ref$ObjectRef.f87429a;
                        if (obj4 != null) {
                            Intrinsics.l("animatedContentScope");
                            throw obj;
                        }
                        androidx.compose.runtime.j.b(new w1[]{w1VarA, w1VarA2, w1VarA3, xVar.a((androidx.compose.animation.h) obj4)}, androidx.compose.runtime.internal.g.d(-1656080439, new androidx.compose.animation.core.g0(r4Var, 15), r9), r9, 56);
                        r9.s(z2);
                        arrayList = new ArrayList(arrayList7.size());
                        size2 = arrayList7.size();
                        while (r10 < size2) {
                            arrayList.add(((r4) arrayList7.get(r10)).f35499c);
                        }
                        arrayList2 = arrayList7;
                        if (arrayList.contains(obj3)) {
                            r9.j0(1349048764);
                            zG3 = r9.g(r4Var);
                            objU4 = r9.U();
                            if (zG3) {
                                objU4 = new NavDisplayKt__NavDisplayKt$NavDisplay$17$3$1(r4Var, snapshotStateList2, obj);
                                r9.t0(objU4);
                            } else {
                                objU4 = new NavDisplayKt__NavDisplayKt$NavDisplay$17$3$1(r4Var, snapshotStateList2, obj);
                                r9.t0(objU4);
                            }
                            androidx.compose.runtime.j.g(r9, obj3, (Function2) objU4);
                            r9.s(z2);
                        } else {
                            r9.j0(1349212134);
                            r9.s(z2);
                        }
                        if (i4 < 0) {
                            break;
                            break;
                        } else {
                            size = i4;
                            arrayList7 = arrayList2;
                        }
                    }
                }
            } else {
                function5 = function2;
            }
            if ((i6 & 1572864) == 1048576) {
                z4 = true;
            } else {
                z4 = z2;
            }
            boolean z16 = zH3 | z4;
            if (((i6 & 458752) ^ 196608) > 131072) {
                function6 = function1;
                if (!i0Var.g(function6)) {
                }
                z5 = z16 | z7;
                Object objU110 = i0Var.U();
                if (z5) {
                    final int i114 = i3;
                    final androidx.navigation3.scene.b bVar17 = bVar5;
                    obj2 = new Function1() { // from class: androidx.navigation3.ui.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj7) {
                            v vVar;
                            v vVar2;
                            v vVar3;
                            androidx.compose.animation.l lVar = (androidx.compose.animation.l) obj7;
                            boolean z17 = z9;
                            androidx.navigation3.scene.b bVar18 = bVar17;
                            if (z17) {
                                Object obj8 = bVar18.h().get(c.b.toString());
                                if (obj8 == null) {
                                    obj8 = null;
                                }
                                Function2 function14 = u.H(2, obj8) ? (Function2) obj8 : null;
                                int i115 = i114;
                                return (function14 == null || (vVar3 = (v) function14.invoke(lVar, Integer.valueOf(i115))) == null) ? (v) function4.invoke(lVar, Integer.valueOf(i115)) : vVar3;
                            }
                            if (z11) {
                                Object obj9 = bVar18.h().get(c.f11172a.toString());
                                if (obj9 == null) {
                                    obj9 = null;
                                }
                                Function1 function15 = u.H(1, obj9) ? (Function1) obj9 : null;
                                return (function15 == null || (vVar2 = (v) function15.invoke(lVar)) == null) ? (v) function5.invoke(lVar) : vVar2;
                            }
                            Object obj10 = bVar18.h().get(c.f11173c.toString());
                            if (obj10 == null) {
                                obj10 = null;
                            }
                            Function1 function16 = u.H(1, obj10) ? (Function1) obj10 : null;
                            return (function16 == null || (vVar = (v) function16.invoke(lVar)) == null) ? (v) function6.invoke(lVar) : vVar;
                        }
                    };
                    i0Var.t0(obj2);
                } else {
                    final int i115 = i3;
                    final androidx.navigation3.scene.b bVar18 = bVar5;
                    obj2 = new Function1() { // from class: androidx.navigation3.ui.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj7) {
                            v vVar;
                            v vVar2;
                            v vVar3;
                            androidx.compose.animation.l lVar = (androidx.compose.animation.l) obj7;
                            boolean z17 = z9;
                            androidx.navigation3.scene.b bVar19 = bVar18;
                            if (z17) {
                                Object obj8 = bVar19.h().get(c.b.toString());
                                if (obj8 == null) {
                                    obj8 = null;
                                }
                                Function2 function14 = u.H(2, obj8) ? (Function2) obj8 : null;
                                int i116 = i115;
                                return (function14 == null || (vVar3 = (v) function14.invoke(lVar, Integer.valueOf(i116))) == null) ? (v) function4.invoke(lVar, Integer.valueOf(i116)) : vVar3;
                            }
                            if (z11) {
                                Object obj9 = bVar19.h().get(c.f11172a.toString());
                                if (obj9 == null) {
                                    obj9 = null;
                                }
                                Function1 function15 = u.H(1, obj9) ? (Function1) obj9 : null;
                                return (function15 == null || (vVar2 = (v) function15.invoke(lVar)) == null) ? (v) function5.invoke(lVar) : vVar2;
                            }
                            Object obj10 = bVar19.h().get(c.f11173c.toString());
                            if (obj10 == null) {
                                obj10 = null;
                            }
                            Function1 function16 = u.H(1, obj10) ? (Function1) obj10 : null;
                            return (function16 == null || (vVar = (v) function16.invoke(lVar)) == null) ? (v) function6.invoke(lVar) : vVar;
                        }
                    };
                    i0Var.t0(obj2);
                }
                function7 = (Function1) obj2;
                ref$ObjectRef = new Ref$ObjectRef();
                zG = i0Var.g(function7) | i0Var.d(f5) | i0Var.i(obj);
                objU = i0Var.U();
                if (zG) {
                    objU = new o1(function7, f5, 4);
                    i0Var.t0(objU);
                } else {
                    objU = new o1(function7, f5, 4);
                    i0Var.t0(objU);
                }
                Function1 function14 = (Function1) objU;
                objU2 = i0Var.U();
                if (objU2 == obj5) {
                    objU2 = new r0(21);
                    i0Var.t0(objU2);
                }
                snapshotStateList2 = snapshotStateList;
                r9 = i0Var;
                androidx.compose.animation.f.a(q1VarI, qVar, function14, cVar, (Function1) objU2, androidx.compose.runtime.internal.g.d(-1167420988, new in.swiggy.android.feature.landing.service.e(q1VarI, snapshotStateList2, ref$ObjectRef, map, 2), i0Var), r9, ((i6 >> 3) & 112) | 221184 | (i6 & 7168));
                zG2 = r9.g(q1VarI) | r9.i(r14);
                objU3 = r9.U();
                if (zG2) {
                    objU3 = new NavDisplayKt__NavDisplayKt$NavDisplay$16$1(q1VarI, sVar, r14, obj);
                    r9.t0(objU3);
                } else {
                    objU3 = new NavDisplayKt__NavDisplayKt$NavDisplay$16$1(q1VarI, sVar, r14, obj);
                    r9.t0(objU3);
                }
                androidx.compose.runtime.j.g(r9, q1VarI, (Function2) objU3);
                size = snapshotStateList2.size() - 1;
                if (size >= 0) {
                    while (true) {
                        i4 = size - 1;
                        r4Var = (r4) snapshotStateList2.get(size);
                        r9.g0(43486632, r4Var);
                        if (Intrinsics.e(CollectionsKt.firstOrNull(arrayList7), r4Var)) {
                            state = Lifecycle.State.RESUMED;
                        } else {
                            state = Lifecycle.State.STARTED;
                        }
                        w1VarA = LocalLifecycleOwnerKt.getLocalLifecycleOwner().a(RememberLifecycleOwnerKt.rememberLifecycleOwner(state, obj, r9, z2, 2));
                        x xVar8 = androidx.navigation3.scene.e.f11142a;
                        a aVar10 = new a(r4Var);
                        obj3 = r4Var.f35499c;
                        w1VarA2 = xVar8.a(p0.d(map, aVar10));
                        w1VarA3 = androidx.navigation3.scene.h.f11146a.a(r4Var);
                        xVar = b.f11171a;
                        obj4 = ref$ObjectRef.f87429a;
                        if (obj4 != null) {
                            Intrinsics.l("animatedContentScope");
                            throw obj;
                        }
                        androidx.compose.runtime.j.b(new w1[]{w1VarA, w1VarA2, w1VarA3, xVar.a((androidx.compose.animation.h) obj4)}, androidx.compose.runtime.internal.g.d(-1656080439, new androidx.compose.animation.core.g0(r4Var, 15), r9), r9, 56);
                        r9.s(z2);
                        arrayList = new ArrayList(arrayList7.size());
                        size2 = arrayList7.size();
                        while (r10 < size2) {
                            arrayList.add(((r4) arrayList7.get(r10)).f35499c);
                        }
                        arrayList2 = arrayList7;
                        if (arrayList.contains(obj3)) {
                            r9.j0(1349048764);
                            zG3 = r9.g(r4Var);
                            objU4 = r9.U();
                            if (zG3) {
                                objU4 = new NavDisplayKt__NavDisplayKt$NavDisplay$17$3$1(r4Var, snapshotStateList2, obj);
                                r9.t0(objU4);
                            } else {
                                objU4 = new NavDisplayKt__NavDisplayKt$NavDisplay$17$3$1(r4Var, snapshotStateList2, obj);
                                r9.t0(objU4);
                            }
                            androidx.compose.runtime.j.g(r9, obj3, (Function2) objU4);
                            r9.s(z2);
                        } else {
                            r9.j0(1349212134);
                            r9.s(z2);
                        }
                        if (i4 < 0) {
                            break;
                            break;
                        } else {
                            size = i4;
                            arrayList7 = arrayList2;
                        }
                    }
                }
            } else {
                function6 = function1;
            }
            if ((i6 & 196608) != 131072) {
                z7 = z2;
            }
            z5 = z16 | z7;
            Object objU111 = i0Var.U();
            if (z5) {
                final int i116 = i3;
                final androidx.navigation3.scene.b bVar19 = bVar5;
                obj2 = new Function1() { // from class: androidx.navigation3.ui.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj7) {
                        v vVar;
                        v vVar2;
                        v vVar3;
                        androidx.compose.animation.l lVar = (androidx.compose.animation.l) obj7;
                        boolean z17 = z9;
                        androidx.navigation3.scene.b bVar110 = bVar19;
                        if (z17) {
                            Object obj8 = bVar110.h().get(c.b.toString());
                            if (obj8 == null) {
                                obj8 = null;
                            }
                            Function2 function15 = u.H(2, obj8) ? (Function2) obj8 : null;
                            int i117 = i116;
                            return (function15 == null || (vVar3 = (v) function15.invoke(lVar, Integer.valueOf(i117))) == null) ? (v) function4.invoke(lVar, Integer.valueOf(i117)) : vVar3;
                        }
                        if (z11) {
                            Object obj9 = bVar110.h().get(c.f11172a.toString());
                            if (obj9 == null) {
                                obj9 = null;
                            }
                            Function1 function16 = u.H(1, obj9) ? (Function1) obj9 : null;
                            return (function16 == null || (vVar2 = (v) function16.invoke(lVar)) == null) ? (v) function5.invoke(lVar) : vVar2;
                        }
                        Object obj10 = bVar110.h().get(c.f11173c.toString());
                        if (obj10 == null) {
                            obj10 = null;
                        }
                        Function1 function17 = u.H(1, obj10) ? (Function1) obj10 : null;
                        return (function17 == null || (vVar = (v) function17.invoke(lVar)) == null) ? (v) function6.invoke(lVar) : vVar;
                    }
                };
                i0Var.t0(obj2);
            } else {
                final int i117 = i3;
                final androidx.navigation3.scene.b bVar110 = bVar5;
                obj2 = new Function1() { // from class: androidx.navigation3.ui.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj7) {
                        v vVar;
                        v vVar2;
                        v vVar3;
                        androidx.compose.animation.l lVar = (androidx.compose.animation.l) obj7;
                        boolean z17 = z9;
                        androidx.navigation3.scene.b bVar111 = bVar110;
                        if (z17) {
                            Object obj8 = bVar111.h().get(c.b.toString());
                            if (obj8 == null) {
                                obj8 = null;
                            }
                            Function2 function15 = u.H(2, obj8) ? (Function2) obj8 : null;
                            int i118 = i117;
                            return (function15 == null || (vVar3 = (v) function15.invoke(lVar, Integer.valueOf(i118))) == null) ? (v) function4.invoke(lVar, Integer.valueOf(i118)) : vVar3;
                        }
                        if (z11) {
                            Object obj9 = bVar111.h().get(c.f11172a.toString());
                            if (obj9 == null) {
                                obj9 = null;
                            }
                            Function1 function16 = u.H(1, obj9) ? (Function1) obj9 : null;
                            return (function16 == null || (vVar2 = (v) function16.invoke(lVar)) == null) ? (v) function5.invoke(lVar) : vVar2;
                        }
                        Object obj10 = bVar111.h().get(c.f11173c.toString());
                        if (obj10 == null) {
                            obj10 = null;
                        }
                        Function1 function17 = u.H(1, obj10) ? (Function1) obj10 : null;
                        return (function17 == null || (vVar = (v) function17.invoke(lVar)) == null) ? (v) function6.invoke(lVar) : vVar;
                    }
                };
                i0Var.t0(obj2);
            }
            function7 = (Function1) obj2;
            ref$ObjectRef = new Ref$ObjectRef();
            zG = i0Var.g(function7) | i0Var.d(f5) | i0Var.i(obj);
            objU = i0Var.U();
            if (zG) {
                objU = new o1(function7, f5, 4);
                i0Var.t0(objU);
            } else {
                objU = new o1(function7, f5, 4);
                i0Var.t0(objU);
            }
            Function1 function15 = (Function1) objU;
            objU2 = i0Var.U();
            if (objU2 == obj5) {
                objU2 = new r0(21);
                i0Var.t0(objU2);
            }
            snapshotStateList2 = snapshotStateList;
            r9 = i0Var;
            androidx.compose.animation.f.a(q1VarI, qVar, function15, cVar, (Function1) objU2, androidx.compose.runtime.internal.g.d(-1167420988, new in.swiggy.android.feature.landing.service.e(q1VarI, snapshotStateList2, ref$ObjectRef, map, 2), i0Var), r9, ((i6 >> 3) & 112) | 221184 | (i6 & 7168));
            zG2 = r9.g(q1VarI) | r9.i(r14);
            objU3 = r9.U();
            if (zG2) {
                objU3 = new NavDisplayKt__NavDisplayKt$NavDisplay$16$1(q1VarI, sVar, r14, obj);
                r9.t0(objU3);
            } else {
                objU3 = new NavDisplayKt__NavDisplayKt$NavDisplay$16$1(q1VarI, sVar, r14, obj);
                r9.t0(objU3);
            }
            androidx.compose.runtime.j.g(r9, q1VarI, (Function2) objU3);
            size = snapshotStateList2.size() - 1;
            if (size >= 0) {
                while (true) {
                    i4 = size - 1;
                    r4Var = (r4) snapshotStateList2.get(size);
                    r9.g0(43486632, r4Var);
                    if (Intrinsics.e(CollectionsKt.firstOrNull(arrayList7), r4Var)) {
                        state = Lifecycle.State.RESUMED;
                    } else {
                        state = Lifecycle.State.STARTED;
                    }
                    w1VarA = LocalLifecycleOwnerKt.getLocalLifecycleOwner().a(RememberLifecycleOwnerKt.rememberLifecycleOwner(state, obj, r9, z2, 2));
                    x xVar9 = androidx.navigation3.scene.e.f11142a;
                    a aVar11 = new a(r4Var);
                    obj3 = r4Var.f35499c;
                    w1VarA2 = xVar9.a(p0.d(map, aVar11));
                    w1VarA3 = androidx.navigation3.scene.h.f11146a.a(r4Var);
                    xVar = b.f11171a;
                    obj4 = ref$ObjectRef.f87429a;
                    if (obj4 != null) {
                        Intrinsics.l("animatedContentScope");
                        throw obj;
                    }
                    androidx.compose.runtime.j.b(new w1[]{w1VarA, w1VarA2, w1VarA3, xVar.a((androidx.compose.animation.h) obj4)}, androidx.compose.runtime.internal.g.d(-1656080439, new androidx.compose.animation.core.g0(r4Var, 15), r9), r9, 56);
                    r9.s(z2);
                    arrayList = new ArrayList(arrayList7.size());
                    size2 = arrayList7.size();
                    while (r10 < size2) {
                        arrayList.add(((r4) arrayList7.get(r10)).f35499c);
                    }
                    arrayList2 = arrayList7;
                    if (arrayList.contains(obj3)) {
                        r9.j0(1349048764);
                        zG3 = r9.g(r4Var);
                        objU4 = r9.U();
                        if (zG3) {
                            objU4 = new NavDisplayKt__NavDisplayKt$NavDisplay$17$3$1(r4Var, snapshotStateList2, obj);
                            r9.t0(objU4);
                        } else {
                            objU4 = new NavDisplayKt__NavDisplayKt$NavDisplay$17$3$1(r4Var, snapshotStateList2, obj);
                            r9.t0(objU4);
                        }
                        androidx.compose.runtime.j.g(r9, obj3, (Function2) objU4);
                        r9.s(z2);
                    } else {
                        r9.j0(1349212134);
                        r9.s(z2);
                    }
                    if (i4 < 0) {
                        break;
                        break;
                    } else {
                        size = i4;
                        arrayList7 = arrayList2;
                    }
                }
            }
        } else {
            r9 = i0Var;
            r9.c0();
        }
        y1 y1VarW = r9.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new h(fVar, fVar2, qVar, cVar, function1, function2, function3, i2, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0117  */
    /* JADX WARN: Code duplicated, block: B:106:0x011f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0128  */
    /* JADX WARN: Code duplicated, block: B:111:0x012f  */
    /* JADX WARN: Code duplicated, block: B:115:0x013b A[PHI: r3 r5
  0x013b: PHI (r3v34 androidx.compose.ui.q) = (r3v8 androidx.compose.ui.q), (r3v36 androidx.compose.ui.q) binds: [B:122:0x0149, B:114:0x0136] A[DONT_GENERATE, DONT_INLINE]
  0x013b: PHI (r5v22 androidx.compose.ui.c) = (r5v4 androidx.compose.ui.c), (r5v23 androidx.compose.ui.c) binds: [B:122:0x0149, B:114:0x0136] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:116:0x013d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x013f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0142  */
    /* JADX WARN: Code duplicated, block: B:120:0x0145  */
    /* JADX WARN: Code duplicated, block: B:121:0x0148  */
    /* JADX WARN: Code duplicated, block: B:123:0x014b  */
    /* JADX WARN: Code duplicated, block: B:126:0x0156  */
    /* JADX WARN: Code duplicated, block: B:128:0x0182  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:132:0x0200 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:135:0x0208  */
    /* JADX WARN: Code duplicated, block: B:138:0x0226  */
    /* JADX WARN: Code duplicated, block: B:139:0x0229  */
    /* JADX WARN: Code duplicated, block: B:141:0x022d  */
    /* JADX WARN: Code duplicated, block: B:142:0x0230  */
    /* JADX WARN: Code duplicated, block: B:144:0x0234  */
    /* JADX WARN: Code duplicated, block: B:146:0x023e  */
    /* JADX WARN: Code duplicated, block: B:152:0x0269 A[LOOP:2: B:151:0x0267->B:152:0x0269, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:156:0x029d  */
    /* JADX WARN: Code duplicated, block: B:157:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:160:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:162:0x02af  */
    /* JADX WARN: Code duplicated, block: B:165:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:173:0x02f5 A[LOOP:0: B:171:0x02ef->B:173:0x02f5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:176:0x030d  */
    /* JADX WARN: Code duplicated, block: B:179:0x032d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:180:0x032f  */
    /* JADX WARN: Code duplicated, block: B:183:0x0362  */
    /* JADX WARN: Code duplicated, block: B:184:0x0365  */
    /* JADX WARN: Code duplicated, block: B:187:0x036f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:188:0x0371  */
    /* JADX WARN: Code duplicated, block: B:191:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:193:0x03be  */
    /* JADX WARN: Code duplicated, block: B:196:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:199:0x0246 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x02c9 A[ADDED_TO_REGION, EDGE_INSN: B:202:0x02c9->B:169:0x02c9 BREAK  A[LOOP:3: B:154:0x0295->B:168:0x02c6], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0046  */
    /* JADX WARN: Code duplicated, block: B:27:0x004a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0091  */
    /* JADX WARN: Code duplicated, block: B:57:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x009a  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:82:0x00db  */
    /* JADX WARN: Code duplicated, block: B:83:0x00de  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:94:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:96:0x0101  */
    /* JADX WARN: Code duplicated, block: B:97:0x0104  */
    /* JADX WARN: Code duplicated, block: B:99:0x0109  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(final ArrayList arrayList, q qVar, androidx.compose.ui.c cVar, final List list, List list2, final Function1 function1, final Function1 function2, final Function2 function3, final Function0 function0, m mVar, final int i2, final int i3, final int i4) {
        q qVar2;
        int i5;
        androidx.compose.ui.c cVar2;
        int i6;
        int i7;
        List list3;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z;
        final q qVar3;
        final androidx.compose.ui.c cVar3;
        final List list4;
        y1 y1VarW;
        q qVar4;
        androidx.compose.ui.c cVar4;
        List list5;
        Object objU;
        w0 w0Var;
        ArrayList arrayListH;
        boolean zG;
        Object objU2;
        in.swiggy.android.commonsui.ui.fragment.e eVar;
        ArrayList arrayListL;
        Object objC0;
        r4 r4Var;
        List list6;
        List listQ;
        ArrayList arrayList2;
        int size;
        int i12;
        ArrayList arrayListL2;
        androidx.navigation3.scene.b bVar;
        List listI;
        List list7;
        androidx.navigation3.scene.b bVar2;
        androidx.navigation3.scene.c cVar5;
        ArrayList arrayList3;
        Iterator it;
        EmptyList emptyList;
        Object objU3;
        androidx.navigationevent.compose.f fVar;
        boolean zI;
        Object objU4;
        boolean z2;
        boolean z3;
        Object objU5;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1914095277);
        int i18 = (i2 & 6) == 0 ? (i0Var.i(arrayList) ? 4 : 2) | i2 : i2;
        int i19 = i4 & 2;
        if (i19 == 0) {
            if ((i2 & 48) == 0) {
                qVar2 = qVar;
                i18 |= i0Var.g(qVar2) ? 32 : 16;
            }
            i5 = i4 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    cVar2 = cVar;
                    if (i0Var.g(cVar2)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i18 |= i6;
                }
                if ((i2 & 3072) == 0) {
                    if (i0Var.i(list)) {
                        i17 = Barcode.FORMAT_PDF417;
                    } else {
                        i17 = 1024;
                    }
                    i18 |= i17;
                }
                i7 = i4 & 16;
                if (i7 != 0) {
                    if ((i2 & 24576) == 0) {
                        list3 = list2;
                        if (i0Var.i(list3)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i18 |= i8;
                    }
                    if ((i4 & 32) != 0) {
                        i18 |= 196608;
                    } else if ((i2 & 196608) == 0) {
                        if (i0Var.g(null)) {
                            i9 = 131072;
                        } else {
                            i9 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i18 |= i9;
                    }
                    if ((i4 & 64) != 0) {
                        i18 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (i0Var.i(null)) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
                        }
                        i18 |= i10;
                    }
                    if ((12582912 & i2) != 0) {
                        if (i0Var.i(function1)) {
                            i16 = 8388608;
                        } else {
                            i16 = 4194304;
                        }
                        i18 |= i16;
                    }
                    if ((i2 & 100663296) == 0) {
                        if (i0Var.i(function2)) {
                            i15 = 67108864;
                        } else {
                            i15 = 33554432;
                        }
                        i18 |= i15;
                    }
                    if ((i2 & 805306368) == 0) {
                        if (i0Var.i(function3)) {
                            i14 = 536870912;
                        } else {
                            i14 = 268435456;
                        }
                        i18 |= i14;
                    }
                    if ((i3 & 6) == 0) {
                        if (i0Var.i(function0)) {
                            i13 = 4;
                        } else {
                            i13 = 2;
                        }
                        i11 = i3 | i13;
                    } else {
                        i11 = i3;
                    }
                    if ((i18 & 306783379) == 306783378 || (i11 & 3) != 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i0Var.Z(i18 & 1, z)) {
                        i0Var.e0();
                        if ((i2 & 1) != 0 || i0Var.F()) {
                            if (i19 != 0) {
                                qVar4 = androidx.compose.ui.n.b;
                            } else {
                                qVar4 = qVar2;
                            }
                            if (i5 != 0) {
                                cVar4 = androidx.compose.ui.b.f6879a;
                            } else {
                                cVar4 = cVar2;
                            }
                            if (i7 != 0) {
                                list5 = EmptyList.f87280a;
                            }
                            i0Var.t();
                            if (arrayList.isEmpty()) {
                                com.google.gson.internal.c.t("NavDisplay entries cannot be empty");
                                return;
                            }
                            int i20 = i18 >> 6;
                            int i21 = (i18 & 14) | (i20 & 112) | (i20 & 896) | (i20 & 7168) | ((i11 << 12) & 57344);
                            t.w(function0, i0Var);
                            i0Var.j0(-984503628);
                            i0Var.s(false);
                            x xVar = androidx.navigation3.scene.e.f11142a;
                            objU = i0Var.U();
                            w0Var = l.f6605a;
                            if (objU == w0Var) {
                                s sVar = new s();
                                objU = new androidx.navigation3.scene.d(new androidx.compose.foundation.o1(sVar, 28), new androidx.compose.runtime.internal.f(new androidx.compose.foundation.gestures.v(sVar, 6), true, -1714993007));
                                i0Var.t0(objU);
                            }
                            arrayListH = in.swiggy.android.swiggylynx.utils.f.H(arrayList, kotlin.collections.x.v(new androidx.navigation3.runtime.h[]{null, (androidx.navigation3.scene.d) objU, new androidx.navigation3.runtime.h(new r0(19), androidx.compose.runtime.internal.g.d(1077673004, new androidx.compose.foundation.gestures.v(t.w(arrayList, i0Var), 5), i0Var))}), i0Var, i21 & 14);
                            zG = i0Var.g(CollectionsKt.E0(list)) | i0Var.g(arrayListH);
                            objU2 = i0Var.U();
                            if (zG || objU2 == w0Var) {
                                eVar = new in.swiggy.android.commonsui.ui.fragment.e(13);
                                arrayListL = a0.l(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, arrayListH, list, list5));
                                do {
                                    objC0 = CollectionsKt.c0(arrayListL);
                                    if (objC0 instanceof r4) {
                                        r4Var = (r4) objC0;
                                    } else {
                                        r4Var = null;
                                    }
                                    if (r4Var != null) {
                                        list6 = r4Var.b;
                                    } else {
                                        list6 = null;
                                    }
                                    if (list6 != null) {
                                        if (list6.isEmpty()) {
                                            d2.h(r4Var, "Overlaid entries from ", " must not be empty");
                                            return;
                                        }
                                        arrayListL.add(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, list6, list, list5));
                                    }
                                } while (list6 != null);
                                listQ = CollectionsKt.Q(arrayListL);
                                arrayList2 = new ArrayList(listQ.size());
                                i12 = 0;
                                for (size = listQ.size(); i12 < size; size = size) {
                                    androidx.navigation3.scene.b bVar3 = (androidx.navigation3.scene.b) listQ.get(i12);
                                    bVar3.getClass();
                                    arrayList2.add((r4) bVar3);
                                    i12++;
                                }
                                androidx.navigation3.scene.b bVar4 = (androidx.navigation3.scene.b) CollectionsKt.c0(arrayListL);
                                arrayListL2 = a0.l(CollectionsKt.U(arrayListL));
                                while (true) {
                                    bVar = (androidx.navigation3.scene.b) CollectionsKt.firstOrNull(arrayListL2);
                                    if (bVar != null) {
                                        listI = bVar.i();
                                    } else {
                                        listI = null;
                                    }
                                    list7 = listI;
                                    if (list7 == null && !list7.isEmpty()) {
                                        arrayListL2.add(0, in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, listI, list, list5));
                                    }
                                    if (list7 == null || list7.isEmpty()) {
                                        break;
                                    } else {
                                        eVar = eVar;
                                    }
                                }
                                arrayListL2.remove(bVar4);
                                androidx.navigation3.scene.f fVar2 = new androidx.navigation3.scene.f(arrayListH, arrayList2, bVar4, arrayListL2);
                                i0Var.t0(fVar2);
                                objU2 = fVar2;
                            }
                            androidx.navigation3.scene.f fVar3 = (androidx.navigation3.scene.f) objU2;
                            bVar2 = fVar3.f11144c;
                            cVar5 = new androidx.navigation3.scene.c(bVar2);
                            ArrayList arrayList4 = fVar3.f11145d;
                            arrayList3 = new ArrayList(b0.q(arrayList4, 10));
                            it = arrayList4.iterator();
                            while (it.hasNext()) {
                                arrayList3.add(new androidx.navigation3.scene.c((androidx.navigation3.scene.b) it.next()));
                            }
                            emptyList = EmptyList.f87280a;
                            objU3 = i0Var.U();
                            if (objU3 == w0Var) {
                                objU3 = new androidx.navigationevent.compose.f(cVar5, arrayList3, emptyList);
                                i0Var.t0(objU3);
                            }
                            fVar = (androidx.navigationevent.compose.f) objU3;
                            zI = i0Var.i(cVar5) | i0Var.i(arrayList3) | i0Var.i(emptyList);
                            objU4 = i0Var.U();
                            if (zI || objU4 == w0Var) {
                                objU4 = new j0(fVar, cVar5, arrayList3, emptyList, 3);
                                i0Var.t0(objU4);
                            }
                            androidx.compose.runtime.j.k((Function0) objU4, i0Var);
                            boolean z4 = !bVar2.i().isEmpty();
                            boolean zI2 = i0Var.i(arrayList) | i0Var.g(bVar2);
                            if ((i11 & 14) == 4) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            z3 = zI2 | z2;
                            objU5 = i0Var.U();
                            if (z3 || objU5 == w0Var) {
                                objU5 = new androidx.compose.foundation.gestures.h(5, arrayList, bVar2, function0);
                                i0Var.t0(objU5);
                            }
                            in.swiggy.android.widget.list.label.di.a.e(fVar, z4, null, (Function0) objU5, i0Var, 0);
                            q qVar5 = qVar4;
                            androidx.compose.ui.c cVar6 = cVar4;
                            a(fVar3, fVar, qVar5, cVar6, function1, function2, function3, i0Var, ((i18 << 3) & 8064) | (i20 & 57344) | (458752 & i20) | (3670016 & i20) | (29360128 & i20));
                            i0Var = i0Var;
                            list4 = list5;
                            qVar3 = qVar5;
                            cVar3 = cVar6;
                        } else {
                            i0Var.c0();
                            qVar4 = qVar2;
                            cVar4 = cVar2;
                        }
                        list5 = list3;
                        i0Var.t();
                        if (arrayList.isEmpty()) {
                            com.google.gson.internal.c.t("NavDisplay entries cannot be empty");
                            return;
                        }
                        int i22 = i18 >> 6;
                        int i23 = (i18 & 14) | (i22 & 112) | (i22 & 896) | (i22 & 7168) | ((i11 << 12) & 57344);
                        t.w(function0, i0Var);
                        i0Var.j0(-984503628);
                        i0Var.s(false);
                        x xVar2 = androidx.navigation3.scene.e.f11142a;
                        objU = i0Var.U();
                        w0Var = l.f6605a;
                        if (objU == w0Var) {
                            s sVar2 = new s();
                            objU = new androidx.navigation3.scene.d(new androidx.compose.foundation.o1(sVar2, 28), new androidx.compose.runtime.internal.f(new androidx.compose.foundation.gestures.v(sVar2, 6), true, -1714993007));
                            i0Var.t0(objU);
                        }
                        arrayListH = in.swiggy.android.swiggylynx.utils.f.H(arrayList, kotlin.collections.x.v(new androidx.navigation3.runtime.h[]{null, (androidx.navigation3.scene.d) objU, new androidx.navigation3.runtime.h(new r0(19), androidx.compose.runtime.internal.g.d(1077673004, new androidx.compose.foundation.gestures.v(t.w(arrayList, i0Var), 5), i0Var))}), i0Var, i23 & 14);
                        zG = i0Var.g(CollectionsKt.E0(list)) | i0Var.g(arrayListH);
                        objU2 = i0Var.U();
                        if (zG) {
                            eVar = new in.swiggy.android.commonsui.ui.fragment.e(13);
                            arrayListL = a0.l(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, arrayListH, list, list5));
                            do {
                                objC0 = CollectionsKt.c0(arrayListL);
                                if (objC0 instanceof r4) {
                                    r4Var = (r4) objC0;
                                } else {
                                    r4Var = null;
                                }
                                if (r4Var != null) {
                                    list6 = r4Var.b;
                                } else {
                                    list6 = null;
                                }
                                if (list6 != null) {
                                    if (list6.isEmpty()) {
                                        d2.h(r4Var, "Overlaid entries from ", " must not be empty");
                                        return;
                                    }
                                    arrayListL.add(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, list6, list, list5));
                                }
                            } while (list6 != null);
                            listQ = CollectionsKt.Q(arrayListL);
                            arrayList2 = new ArrayList(listQ.size());
                            i12 = 0;
                            while (i12 < size) {
                                androidx.navigation3.scene.b bVar5 = (androidx.navigation3.scene.b) listQ.get(i12);
                                bVar5.getClass();
                                arrayList2.add((r4) bVar5);
                                i12++;
                            }
                            androidx.navigation3.scene.b bVar6 = (androidx.navigation3.scene.b) CollectionsKt.c0(arrayListL);
                            arrayListL2 = a0.l(CollectionsKt.U(arrayListL));
                            while (true) {
                                bVar = (androidx.navigation3.scene.b) CollectionsKt.firstOrNull(arrayListL2);
                                if (bVar != null) {
                                    listI = bVar.i();
                                } else {
                                    listI = null;
                                }
                                list7 = listI;
                                if (list7 == null) {
                                }
                                if (list7 == null) {
                                    break;
                                    break;
                                } else {
                                    break;
                                    break;
                                }
                                eVar = eVar;
                            }
                            arrayListL2.remove(bVar6);
                            androidx.navigation3.scene.f fVar4 = new androidx.navigation3.scene.f(arrayListH, arrayList2, bVar6, arrayListL2);
                            i0Var.t0(fVar4);
                            objU2 = fVar4;
                        } else {
                            eVar = new in.swiggy.android.commonsui.ui.fragment.e(13);
                            arrayListL = a0.l(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, arrayListH, list, list5));
                            do {
                                objC0 = CollectionsKt.c0(arrayListL);
                                if (objC0 instanceof r4) {
                                    r4Var = (r4) objC0;
                                } else {
                                    r4Var = null;
                                }
                                if (r4Var != null) {
                                    list6 = r4Var.b;
                                } else {
                                    list6 = null;
                                }
                                if (list6 != null) {
                                    if (list6.isEmpty()) {
                                        d2.h(r4Var, "Overlaid entries from ", " must not be empty");
                                        return;
                                    }
                                    arrayListL.add(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, list6, list, list5));
                                }
                            } while (list6 != null);
                            listQ = CollectionsKt.Q(arrayListL);
                            arrayList2 = new ArrayList(listQ.size());
                            i12 = 0;
                            while (i12 < size) {
                                androidx.navigation3.scene.b bVar7 = (androidx.navigation3.scene.b) listQ.get(i12);
                                bVar7.getClass();
                                arrayList2.add((r4) bVar7);
                                i12++;
                            }
                            androidx.navigation3.scene.b bVar8 = (androidx.navigation3.scene.b) CollectionsKt.c0(arrayListL);
                            arrayListL2 = a0.l(CollectionsKt.U(arrayListL));
                            while (true) {
                                bVar = (androidx.navigation3.scene.b) CollectionsKt.firstOrNull(arrayListL2);
                                if (bVar != null) {
                                    listI = bVar.i();
                                } else {
                                    listI = null;
                                }
                                list7 = listI;
                                if (list7 == null) {
                                }
                                if (list7 == null) {
                                    break;
                                }
                                break;
                                break;
                                eVar = eVar;
                            }
                            arrayListL2.remove(bVar8);
                            androidx.navigation3.scene.f fVar5 = new androidx.navigation3.scene.f(arrayListH, arrayList2, bVar8, arrayListL2);
                            i0Var.t0(fVar5);
                            objU2 = fVar5;
                        }
                        androidx.navigation3.scene.f fVar6 = (androidx.navigation3.scene.f) objU2;
                        bVar2 = fVar6.f11144c;
                        cVar5 = new androidx.navigation3.scene.c(bVar2);
                        ArrayList arrayList5 = fVar6.f11145d;
                        arrayList3 = new ArrayList(b0.q(arrayList5, 10));
                        it = arrayList5.iterator();
                        while (it.hasNext()) {
                            arrayList3.add(new androidx.navigation3.scene.c((androidx.navigation3.scene.b) it.next()));
                        }
                        emptyList = EmptyList.f87280a;
                        objU3 = i0Var.U();
                        if (objU3 == w0Var) {
                            objU3 = new androidx.navigationevent.compose.f(cVar5, arrayList3, emptyList);
                            i0Var.t0(objU3);
                        }
                        fVar = (androidx.navigationevent.compose.f) objU3;
                        zI = i0Var.i(cVar5) | i0Var.i(arrayList3) | i0Var.i(emptyList);
                        objU4 = i0Var.U();
                        if (zI) {
                            objU4 = new j0(fVar, cVar5, arrayList3, emptyList, 3);
                            i0Var.t0(objU4);
                        } else {
                            objU4 = new j0(fVar, cVar5, arrayList3, emptyList, 3);
                            i0Var.t0(objU4);
                        }
                        androidx.compose.runtime.j.k((Function0) objU4, i0Var);
                        boolean z5 = !bVar2.i().isEmpty();
                        boolean zI3 = i0Var.i(arrayList) | i0Var.g(bVar2);
                        if ((i11 & 14) == 4) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = zI3 | z2;
                        objU5 = i0Var.U();
                        if (z3) {
                            objU5 = new androidx.compose.foundation.gestures.h(5, arrayList, bVar2, function0);
                            i0Var.t0(objU5);
                        } else {
                            objU5 = new androidx.compose.foundation.gestures.h(5, arrayList, bVar2, function0);
                            i0Var.t0(objU5);
                        }
                        in.swiggy.android.widget.list.label.di.a.e(fVar, z5, null, (Function0) objU5, i0Var, 0);
                        q qVar6 = qVar4;
                        androidx.compose.ui.c cVar7 = cVar4;
                        a(fVar6, fVar, qVar6, cVar7, function1, function2, function3, i0Var, ((i18 << 3) & 8064) | (i22 & 57344) | (458752 & i22) | (3670016 & i22) | (29360128 & i22));
                        i0Var = i0Var;
                        list4 = list5;
                        qVar3 = qVar6;
                        cVar3 = cVar7;
                    } else {
                        i0Var.c0();
                        qVar3 = qVar2;
                        cVar3 = cVar2;
                        list4 = list3;
                    }
                    y1VarW = i0Var.w();
                    if (y1VarW != null) {
                        y1VarW.f6839d = new Function2() { // from class: androidx.navigation3.ui.f
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                d.b(arrayList, qVar3, cVar3, list, list4, function1, function2, function3, function0, (m) obj, androidx.compose.runtime.j.t(i2 | 1), androidx.compose.runtime.j.t(i3), i4);
                                return Unit.f87273a;
                            }
                        };
                    }
                }
                i18 |= 24576;
                list3 = list2;
                if ((i4 & 32) != 0) {
                    i18 |= 196608;
                } else if ((i2 & 196608) == 0) {
                    if (i0Var.g(null)) {
                        i9 = 131072;
                    } else {
                        i9 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i18 |= i9;
                }
                if ((i4 & 64) != 0) {
                    i18 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (i0Var.i(null)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i18 |= i10;
                }
                if ((12582912 & i2) != 0) {
                    if (i0Var.i(function1)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i18 |= i16;
                }
                if ((i2 & 100663296) == 0) {
                    if (i0Var.i(function2)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i18 |= i15;
                }
                if ((i2 & 805306368) == 0) {
                    if (i0Var.i(function3)) {
                        i14 = 536870912;
                    } else {
                        i14 = 268435456;
                    }
                    i18 |= i14;
                }
                if ((i3 & 6) == 0) {
                    if (i0Var.i(function0)) {
                        i13 = 4;
                    } else {
                        i13 = 2;
                    }
                    i11 = i3 | i13;
                } else {
                    i11 = i3;
                }
                if ((i18 & 306783379) == 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (i0Var.Z(i18 & 1, z)) {
                    i0Var.e0();
                    if ((i2 & 1) != 0) {
                        if (i19 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i5 != 0) {
                            cVar4 = androidx.compose.ui.b.f6879a;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i7 != 0) {
                            list5 = EmptyList.f87280a;
                        } else {
                            list5 = list3;
                        }
                    } else {
                        if (i19 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i5 != 0) {
                            cVar4 = androidx.compose.ui.b.f6879a;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i7 != 0) {
                            list5 = EmptyList.f87280a;
                        } else {
                            list5 = list3;
                        }
                    }
                    i0Var.t();
                    if (arrayList.isEmpty()) {
                        com.google.gson.internal.c.t("NavDisplay entries cannot be empty");
                        return;
                    }
                    int i24 = i18 >> 6;
                    int i25 = (i18 & 14) | (i24 & 112) | (i24 & 896) | (i24 & 7168) | ((i11 << 12) & 57344);
                    t.w(function0, i0Var);
                    i0Var.j0(-984503628);
                    i0Var.s(false);
                    x xVar3 = androidx.navigation3.scene.e.f11142a;
                    objU = i0Var.U();
                    w0Var = l.f6605a;
                    if (objU == w0Var) {
                        s sVar3 = new s();
                        objU = new androidx.navigation3.scene.d(new androidx.compose.foundation.o1(sVar3, 28), new androidx.compose.runtime.internal.f(new androidx.compose.foundation.gestures.v(sVar3, 6), true, -1714993007));
                        i0Var.t0(objU);
                    }
                    arrayListH = in.swiggy.android.swiggylynx.utils.f.H(arrayList, kotlin.collections.x.v(new androidx.navigation3.runtime.h[]{null, (androidx.navigation3.scene.d) objU, new androidx.navigation3.runtime.h(new r0(19), androidx.compose.runtime.internal.g.d(1077673004, new androidx.compose.foundation.gestures.v(t.w(arrayList, i0Var), 5), i0Var))}), i0Var, i25 & 14);
                    zG = i0Var.g(CollectionsKt.E0(list)) | i0Var.g(arrayListH);
                    objU2 = i0Var.U();
                    if (zG) {
                        eVar = new in.swiggy.android.commonsui.ui.fragment.e(13);
                        arrayListL = a0.l(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, arrayListH, list, list5));
                        do {
                            objC0 = CollectionsKt.c0(arrayListL);
                            if (objC0 instanceof r4) {
                                r4Var = (r4) objC0;
                            } else {
                                r4Var = null;
                            }
                            if (r4Var != null) {
                                list6 = r4Var.b;
                            } else {
                                list6 = null;
                            }
                            if (list6 != null) {
                                if (list6.isEmpty()) {
                                    d2.h(r4Var, "Overlaid entries from ", " must not be empty");
                                    return;
                                }
                                arrayListL.add(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, list6, list, list5));
                            }
                        } while (list6 != null);
                        listQ = CollectionsKt.Q(arrayListL);
                        arrayList2 = new ArrayList(listQ.size());
                        i12 = 0;
                        while (i12 < size) {
                            androidx.navigation3.scene.b bVar9 = (androidx.navigation3.scene.b) listQ.get(i12);
                            bVar9.getClass();
                            arrayList2.add((r4) bVar9);
                            i12++;
                        }
                        androidx.navigation3.scene.b bVar10 = (androidx.navigation3.scene.b) CollectionsKt.c0(arrayListL);
                        arrayListL2 = a0.l(CollectionsKt.U(arrayListL));
                        while (true) {
                            bVar = (androidx.navigation3.scene.b) CollectionsKt.firstOrNull(arrayListL2);
                            if (bVar != null) {
                                listI = bVar.i();
                            } else {
                                listI = null;
                            }
                            list7 = listI;
                            if (list7 == null) {
                            }
                            if (list7 == null) {
                                break;
                                break;
                            } else {
                                break;
                                break;
                            }
                            eVar = eVar;
                        }
                        arrayListL2.remove(bVar10);
                        androidx.navigation3.scene.f fVar7 = new androidx.navigation3.scene.f(arrayListH, arrayList2, bVar10, arrayListL2);
                        i0Var.t0(fVar7);
                        objU2 = fVar7;
                    } else {
                        eVar = new in.swiggy.android.commonsui.ui.fragment.e(13);
                        arrayListL = a0.l(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, arrayListH, list, list5));
                        do {
                            objC0 = CollectionsKt.c0(arrayListL);
                            if (objC0 instanceof r4) {
                                r4Var = (r4) objC0;
                            } else {
                                r4Var = null;
                            }
                            if (r4Var != null) {
                                list6 = r4Var.b;
                            } else {
                                list6 = null;
                            }
                            if (list6 != null) {
                                if (list6.isEmpty()) {
                                    d2.h(r4Var, "Overlaid entries from ", " must not be empty");
                                    return;
                                }
                                arrayListL.add(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, list6, list, list5));
                            }
                        } while (list6 != null);
                        listQ = CollectionsKt.Q(arrayListL);
                        arrayList2 = new ArrayList(listQ.size());
                        i12 = 0;
                        while (i12 < size) {
                            androidx.navigation3.scene.b bVar11 = (androidx.navigation3.scene.b) listQ.get(i12);
                            bVar11.getClass();
                            arrayList2.add((r4) bVar11);
                            i12++;
                        }
                        androidx.navigation3.scene.b bVar12 = (androidx.navigation3.scene.b) CollectionsKt.c0(arrayListL);
                        arrayListL2 = a0.l(CollectionsKt.U(arrayListL));
                        while (true) {
                            bVar = (androidx.navigation3.scene.b) CollectionsKt.firstOrNull(arrayListL2);
                            if (bVar != null) {
                                listI = bVar.i();
                            } else {
                                listI = null;
                            }
                            list7 = listI;
                            if (list7 == null) {
                            }
                            if (list7 == null) {
                                break;
                                break;
                            } else {
                                break;
                                break;
                            }
                            eVar = eVar;
                        }
                        arrayListL2.remove(bVar12);
                        androidx.navigation3.scene.f fVar8 = new androidx.navigation3.scene.f(arrayListH, arrayList2, bVar12, arrayListL2);
                        i0Var.t0(fVar8);
                        objU2 = fVar8;
                    }
                    androidx.navigation3.scene.f fVar9 = (androidx.navigation3.scene.f) objU2;
                    bVar2 = fVar9.f11144c;
                    cVar5 = new androidx.navigation3.scene.c(bVar2);
                    ArrayList arrayList6 = fVar9.f11145d;
                    arrayList3 = new ArrayList(b0.q(arrayList6, 10));
                    it = arrayList6.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(new androidx.navigation3.scene.c((androidx.navigation3.scene.b) it.next()));
                    }
                    emptyList = EmptyList.f87280a;
                    objU3 = i0Var.U();
                    if (objU3 == w0Var) {
                        objU3 = new androidx.navigationevent.compose.f(cVar5, arrayList3, emptyList);
                        i0Var.t0(objU3);
                    }
                    fVar = (androidx.navigationevent.compose.f) objU3;
                    zI = i0Var.i(cVar5) | i0Var.i(arrayList3) | i0Var.i(emptyList);
                    objU4 = i0Var.U();
                    if (zI) {
                        objU4 = new j0(fVar, cVar5, arrayList3, emptyList, 3);
                        i0Var.t0(objU4);
                    } else {
                        objU4 = new j0(fVar, cVar5, arrayList3, emptyList, 3);
                        i0Var.t0(objU4);
                    }
                    androidx.compose.runtime.j.k((Function0) objU4, i0Var);
                    boolean z6 = !bVar2.i().isEmpty();
                    boolean zI4 = i0Var.i(arrayList) | i0Var.g(bVar2);
                    if ((i11 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = zI4 | z2;
                    objU5 = i0Var.U();
                    if (z3) {
                        objU5 = new androidx.compose.foundation.gestures.h(5, arrayList, bVar2, function0);
                        i0Var.t0(objU5);
                    } else {
                        objU5 = new androidx.compose.foundation.gestures.h(5, arrayList, bVar2, function0);
                        i0Var.t0(objU5);
                    }
                    in.swiggy.android.widget.list.label.di.a.e(fVar, z6, null, (Function0) objU5, i0Var, 0);
                    q qVar7 = qVar4;
                    androidx.compose.ui.c cVar8 = cVar4;
                    a(fVar9, fVar, qVar7, cVar8, function1, function2, function3, i0Var, ((i18 << 3) & 8064) | (i24 & 57344) | (458752 & i24) | (3670016 & i24) | (29360128 & i24));
                    i0Var = i0Var;
                    list4 = list5;
                    qVar3 = qVar7;
                    cVar3 = cVar8;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    cVar3 = cVar2;
                    list4 = list3;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.navigation3.ui.f
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            d.b(arrayList, qVar3, cVar3, list, list4, function1, function2, function3, function0, (m) obj, androidx.compose.runtime.j.t(i2 | 1), androidx.compose.runtime.j.t(i3), i4);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i18 |= 384;
            cVar2 = cVar;
            if ((i2 & 3072) == 0) {
                if (i0Var.i(list)) {
                    i17 = Barcode.FORMAT_PDF417;
                } else {
                    i17 = 1024;
                }
                i18 |= i17;
            }
            i7 = i4 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    list3 = list2;
                    if (i0Var.i(list3)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i18 |= i8;
                }
                if ((i4 & 32) != 0) {
                    i18 |= 196608;
                } else if ((i2 & 196608) == 0) {
                    if (i0Var.g(null)) {
                        i9 = 131072;
                    } else {
                        i9 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i18 |= i9;
                }
                if ((i4 & 64) != 0) {
                    i18 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (i0Var.i(null)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i18 |= i10;
                }
                if ((12582912 & i2) != 0) {
                    if (i0Var.i(function1)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i18 |= i16;
                }
                if ((i2 & 100663296) == 0) {
                    if (i0Var.i(function2)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i18 |= i15;
                }
                if ((i2 & 805306368) == 0) {
                    if (i0Var.i(function3)) {
                        i14 = 536870912;
                    } else {
                        i14 = 268435456;
                    }
                    i18 |= i14;
                }
                if ((i3 & 6) == 0) {
                    if (i0Var.i(function0)) {
                        i13 = 4;
                    } else {
                        i13 = 2;
                    }
                    i11 = i3 | i13;
                } else {
                    i11 = i3;
                }
                if ((i18 & 306783379) == 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (i0Var.Z(i18 & 1, z)) {
                    i0Var.e0();
                    if ((i2 & 1) != 0) {
                        if (i19 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i5 != 0) {
                            cVar4 = androidx.compose.ui.b.f6879a;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i7 != 0) {
                            list5 = EmptyList.f87280a;
                        } else {
                            list5 = list3;
                        }
                    } else {
                        if (i19 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i5 != 0) {
                            cVar4 = androidx.compose.ui.b.f6879a;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i7 != 0) {
                            list5 = EmptyList.f87280a;
                        } else {
                            list5 = list3;
                        }
                    }
                    i0Var.t();
                    if (arrayList.isEmpty()) {
                        com.google.gson.internal.c.t("NavDisplay entries cannot be empty");
                        return;
                    }
                    int i26 = i18 >> 6;
                    int i27 = (i18 & 14) | (i26 & 112) | (i26 & 896) | (i26 & 7168) | ((i11 << 12) & 57344);
                    t.w(function0, i0Var);
                    i0Var.j0(-984503628);
                    i0Var.s(false);
                    x xVar4 = androidx.navigation3.scene.e.f11142a;
                    objU = i0Var.U();
                    w0Var = l.f6605a;
                    if (objU == w0Var) {
                        s sVar4 = new s();
                        objU = new androidx.navigation3.scene.d(new androidx.compose.foundation.o1(sVar4, 28), new androidx.compose.runtime.internal.f(new androidx.compose.foundation.gestures.v(sVar4, 6), true, -1714993007));
                        i0Var.t0(objU);
                    }
                    arrayListH = in.swiggy.android.swiggylynx.utils.f.H(arrayList, kotlin.collections.x.v(new androidx.navigation3.runtime.h[]{null, (androidx.navigation3.scene.d) objU, new androidx.navigation3.runtime.h(new r0(19), androidx.compose.runtime.internal.g.d(1077673004, new androidx.compose.foundation.gestures.v(t.w(arrayList, i0Var), 5), i0Var))}), i0Var, i27 & 14);
                    zG = i0Var.g(CollectionsKt.E0(list)) | i0Var.g(arrayListH);
                    objU2 = i0Var.U();
                    if (zG) {
                        eVar = new in.swiggy.android.commonsui.ui.fragment.e(13);
                        arrayListL = a0.l(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, arrayListH, list, list5));
                        do {
                            objC0 = CollectionsKt.c0(arrayListL);
                            if (objC0 instanceof r4) {
                                r4Var = (r4) objC0;
                            } else {
                                r4Var = null;
                            }
                            if (r4Var != null) {
                                list6 = r4Var.b;
                            } else {
                                list6 = null;
                            }
                            if (list6 != null) {
                                if (list6.isEmpty()) {
                                    d2.h(r4Var, "Overlaid entries from ", " must not be empty");
                                    return;
                                }
                                arrayListL.add(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, list6, list, list5));
                            }
                        } while (list6 != null);
                        listQ = CollectionsKt.Q(arrayListL);
                        arrayList2 = new ArrayList(listQ.size());
                        i12 = 0;
                        while (i12 < size) {
                            androidx.navigation3.scene.b bVar13 = (androidx.navigation3.scene.b) listQ.get(i12);
                            bVar13.getClass();
                            arrayList2.add((r4) bVar13);
                            i12++;
                        }
                        androidx.navigation3.scene.b bVar14 = (androidx.navigation3.scene.b) CollectionsKt.c0(arrayListL);
                        arrayListL2 = a0.l(CollectionsKt.U(arrayListL));
                        while (true) {
                            bVar = (androidx.navigation3.scene.b) CollectionsKt.firstOrNull(arrayListL2);
                            if (bVar != null) {
                                listI = bVar.i();
                            } else {
                                listI = null;
                            }
                            list7 = listI;
                            if (list7 == null) {
                            }
                            if (list7 == null) {
                                break;
                                break;
                            } else {
                                break;
                                break;
                            }
                            eVar = eVar;
                        }
                        arrayListL2.remove(bVar14);
                        androidx.navigation3.scene.f fVar10 = new androidx.navigation3.scene.f(arrayListH, arrayList2, bVar14, arrayListL2);
                        i0Var.t0(fVar10);
                        objU2 = fVar10;
                    } else {
                        eVar = new in.swiggy.android.commonsui.ui.fragment.e(13);
                        arrayListL = a0.l(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, arrayListH, list, list5));
                        do {
                            objC0 = CollectionsKt.c0(arrayListL);
                            if (objC0 instanceof r4) {
                                r4Var = (r4) objC0;
                            } else {
                                r4Var = null;
                            }
                            if (r4Var != null) {
                                list6 = r4Var.b;
                            } else {
                                list6 = null;
                            }
                            if (list6 != null) {
                                if (list6.isEmpty()) {
                                    d2.h(r4Var, "Overlaid entries from ", " must not be empty");
                                    return;
                                }
                                arrayListL.add(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, list6, list, list5));
                            }
                        } while (list6 != null);
                        listQ = CollectionsKt.Q(arrayListL);
                        arrayList2 = new ArrayList(listQ.size());
                        i12 = 0;
                        while (i12 < size) {
                            androidx.navigation3.scene.b bVar15 = (androidx.navigation3.scene.b) listQ.get(i12);
                            bVar15.getClass();
                            arrayList2.add((r4) bVar15);
                            i12++;
                        }
                        androidx.navigation3.scene.b bVar16 = (androidx.navigation3.scene.b) CollectionsKt.c0(arrayListL);
                        arrayListL2 = a0.l(CollectionsKt.U(arrayListL));
                        while (true) {
                            bVar = (androidx.navigation3.scene.b) CollectionsKt.firstOrNull(arrayListL2);
                            if (bVar != null) {
                                listI = bVar.i();
                            } else {
                                listI = null;
                            }
                            list7 = listI;
                            if (list7 == null) {
                            }
                            if (list7 == null) {
                                break;
                                break;
                            } else {
                                break;
                                break;
                            }
                            eVar = eVar;
                        }
                        arrayListL2.remove(bVar16);
                        androidx.navigation3.scene.f fVar11 = new androidx.navigation3.scene.f(arrayListH, arrayList2, bVar16, arrayListL2);
                        i0Var.t0(fVar11);
                        objU2 = fVar11;
                    }
                    androidx.navigation3.scene.f fVar12 = (androidx.navigation3.scene.f) objU2;
                    bVar2 = fVar12.f11144c;
                    cVar5 = new androidx.navigation3.scene.c(bVar2);
                    ArrayList arrayList7 = fVar12.f11145d;
                    arrayList3 = new ArrayList(b0.q(arrayList7, 10));
                    it = arrayList7.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(new androidx.navigation3.scene.c((androidx.navigation3.scene.b) it.next()));
                    }
                    emptyList = EmptyList.f87280a;
                    objU3 = i0Var.U();
                    if (objU3 == w0Var) {
                        objU3 = new androidx.navigationevent.compose.f(cVar5, arrayList3, emptyList);
                        i0Var.t0(objU3);
                    }
                    fVar = (androidx.navigationevent.compose.f) objU3;
                    zI = i0Var.i(cVar5) | i0Var.i(arrayList3) | i0Var.i(emptyList);
                    objU4 = i0Var.U();
                    if (zI) {
                        objU4 = new j0(fVar, cVar5, arrayList3, emptyList, 3);
                        i0Var.t0(objU4);
                    } else {
                        objU4 = new j0(fVar, cVar5, arrayList3, emptyList, 3);
                        i0Var.t0(objU4);
                    }
                    androidx.compose.runtime.j.k((Function0) objU4, i0Var);
                    boolean z7 = !bVar2.i().isEmpty();
                    boolean zI5 = i0Var.i(arrayList) | i0Var.g(bVar2);
                    if ((i11 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = zI5 | z2;
                    objU5 = i0Var.U();
                    if (z3) {
                        objU5 = new androidx.compose.foundation.gestures.h(5, arrayList, bVar2, function0);
                        i0Var.t0(objU5);
                    } else {
                        objU5 = new androidx.compose.foundation.gestures.h(5, arrayList, bVar2, function0);
                        i0Var.t0(objU5);
                    }
                    in.swiggy.android.widget.list.label.di.a.e(fVar, z7, null, (Function0) objU5, i0Var, 0);
                    q qVar8 = qVar4;
                    androidx.compose.ui.c cVar9 = cVar4;
                    a(fVar12, fVar, qVar8, cVar9, function1, function2, function3, i0Var, ((i18 << 3) & 8064) | (i26 & 57344) | (458752 & i26) | (3670016 & i26) | (29360128 & i26));
                    i0Var = i0Var;
                    list4 = list5;
                    qVar3 = qVar8;
                    cVar3 = cVar9;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    cVar3 = cVar2;
                    list4 = list3;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.navigation3.ui.f
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            d.b(arrayList, qVar3, cVar3, list, list4, function1, function2, function3, function0, (m) obj, androidx.compose.runtime.j.t(i2 | 1), androidx.compose.runtime.j.t(i3), i4);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i18 |= 24576;
            list3 = list2;
            if ((i4 & 32) != 0) {
                i18 |= 196608;
            } else if ((i2 & 196608) == 0) {
                if (i0Var.g(null)) {
                    i9 = 131072;
                } else {
                    i9 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i18 |= i9;
            }
            if ((i4 & 64) != 0) {
                i18 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (i0Var.i(null)) {
                    i10 = 1048576;
                } else {
                    i10 = 524288;
                }
                i18 |= i10;
            }
            if ((12582912 & i2) != 0) {
                if (i0Var.i(function1)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i18 |= i16;
            }
            if ((i2 & 100663296) == 0) {
                if (i0Var.i(function2)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i18 |= i15;
            }
            if ((i2 & 805306368) == 0) {
                if (i0Var.i(function3)) {
                    i14 = 536870912;
                } else {
                    i14 = 268435456;
                }
                i18 |= i14;
            }
            if ((i3 & 6) == 0) {
                if (i0Var.i(function0)) {
                    i13 = 4;
                } else {
                    i13 = 2;
                }
                i11 = i3 | i13;
            } else {
                i11 = i3;
            }
            if ((i18 & 306783379) == 306783378) {
                z = true;
            } else {
                z = true;
            }
            if (i0Var.Z(i18 & 1, z)) {
                i0Var.e0();
                if ((i2 & 1) != 0) {
                    if (i19 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i5 != 0) {
                        cVar4 = androidx.compose.ui.b.f6879a;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i7 != 0) {
                        list5 = EmptyList.f87280a;
                    } else {
                        list5 = list3;
                    }
                } else {
                    if (i19 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i5 != 0) {
                        cVar4 = androidx.compose.ui.b.f6879a;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i7 != 0) {
                        list5 = EmptyList.f87280a;
                    } else {
                        list5 = list3;
                    }
                }
                i0Var.t();
                if (arrayList.isEmpty()) {
                    com.google.gson.internal.c.t("NavDisplay entries cannot be empty");
                    return;
                }
                int i28 = i18 >> 6;
                int i29 = (i18 & 14) | (i28 & 112) | (i28 & 896) | (i28 & 7168) | ((i11 << 12) & 57344);
                t.w(function0, i0Var);
                i0Var.j0(-984503628);
                i0Var.s(false);
                x xVar5 = androidx.navigation3.scene.e.f11142a;
                objU = i0Var.U();
                w0Var = l.f6605a;
                if (objU == w0Var) {
                    s sVar5 = new s();
                    objU = new androidx.navigation3.scene.d(new androidx.compose.foundation.o1(sVar5, 28), new androidx.compose.runtime.internal.f(new androidx.compose.foundation.gestures.v(sVar5, 6), true, -1714993007));
                    i0Var.t0(objU);
                }
                arrayListH = in.swiggy.android.swiggylynx.utils.f.H(arrayList, kotlin.collections.x.v(new androidx.navigation3.runtime.h[]{null, (androidx.navigation3.scene.d) objU, new androidx.navigation3.runtime.h(new r0(19), androidx.compose.runtime.internal.g.d(1077673004, new androidx.compose.foundation.gestures.v(t.w(arrayList, i0Var), 5), i0Var))}), i0Var, i29 & 14);
                zG = i0Var.g(CollectionsKt.E0(list)) | i0Var.g(arrayListH);
                objU2 = i0Var.U();
                if (zG) {
                    eVar = new in.swiggy.android.commonsui.ui.fragment.e(13);
                    arrayListL = a0.l(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, arrayListH, list, list5));
                    do {
                        objC0 = CollectionsKt.c0(arrayListL);
                        if (objC0 instanceof r4) {
                            r4Var = (r4) objC0;
                        } else {
                            r4Var = null;
                        }
                        if (r4Var != null) {
                            list6 = r4Var.b;
                        } else {
                            list6 = null;
                        }
                        if (list6 != null) {
                            if (list6.isEmpty()) {
                                d2.h(r4Var, "Overlaid entries from ", " must not be empty");
                                return;
                            }
                            arrayListL.add(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, list6, list, list5));
                        }
                    } while (list6 != null);
                    listQ = CollectionsKt.Q(arrayListL);
                    arrayList2 = new ArrayList(listQ.size());
                    i12 = 0;
                    while (i12 < size) {
                        androidx.navigation3.scene.b bVar17 = (androidx.navigation3.scene.b) listQ.get(i12);
                        bVar17.getClass();
                        arrayList2.add((r4) bVar17);
                        i12++;
                    }
                    androidx.navigation3.scene.b bVar18 = (androidx.navigation3.scene.b) CollectionsKt.c0(arrayListL);
                    arrayListL2 = a0.l(CollectionsKt.U(arrayListL));
                    while (true) {
                        bVar = (androidx.navigation3.scene.b) CollectionsKt.firstOrNull(arrayListL2);
                        if (bVar != null) {
                            listI = bVar.i();
                        } else {
                            listI = null;
                        }
                        list7 = listI;
                        if (list7 == null) {
                        }
                        if (list7 == null) {
                            break;
                            break;
                        } else {
                            break;
                            break;
                        }
                        eVar = eVar;
                    }
                    arrayListL2.remove(bVar18);
                    androidx.navigation3.scene.f fVar13 = new androidx.navigation3.scene.f(arrayListH, arrayList2, bVar18, arrayListL2);
                    i0Var.t0(fVar13);
                    objU2 = fVar13;
                } else {
                    eVar = new in.swiggy.android.commonsui.ui.fragment.e(13);
                    arrayListL = a0.l(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, arrayListH, list, list5));
                    do {
                        objC0 = CollectionsKt.c0(arrayListL);
                        if (objC0 instanceof r4) {
                            r4Var = (r4) objC0;
                        } else {
                            r4Var = null;
                        }
                        if (r4Var != null) {
                            list6 = r4Var.b;
                        } else {
                            list6 = null;
                        }
                        if (list6 != null) {
                            if (list6.isEmpty()) {
                                d2.h(r4Var, "Overlaid entries from ", " must not be empty");
                                return;
                            }
                            arrayListL.add(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, list6, list, list5));
                        }
                    } while (list6 != null);
                    listQ = CollectionsKt.Q(arrayListL);
                    arrayList2 = new ArrayList(listQ.size());
                    i12 = 0;
                    while (i12 < size) {
                        androidx.navigation3.scene.b bVar19 = (androidx.navigation3.scene.b) listQ.get(i12);
                        bVar19.getClass();
                        arrayList2.add((r4) bVar19);
                        i12++;
                    }
                    androidx.navigation3.scene.b bVar110 = (androidx.navigation3.scene.b) CollectionsKt.c0(arrayListL);
                    arrayListL2 = a0.l(CollectionsKt.U(arrayListL));
                    while (true) {
                        bVar = (androidx.navigation3.scene.b) CollectionsKt.firstOrNull(arrayListL2);
                        if (bVar != null) {
                            listI = bVar.i();
                        } else {
                            listI = null;
                        }
                        list7 = listI;
                        if (list7 == null) {
                        }
                        if (list7 == null) {
                            break;
                            break;
                        } else {
                            break;
                            break;
                        }
                        eVar = eVar;
                    }
                    arrayListL2.remove(bVar110);
                    androidx.navigation3.scene.f fVar14 = new androidx.navigation3.scene.f(arrayListH, arrayList2, bVar110, arrayListL2);
                    i0Var.t0(fVar14);
                    objU2 = fVar14;
                }
                androidx.navigation3.scene.f fVar15 = (androidx.navigation3.scene.f) objU2;
                bVar2 = fVar15.f11144c;
                cVar5 = new androidx.navigation3.scene.c(bVar2);
                ArrayList arrayList8 = fVar15.f11145d;
                arrayList3 = new ArrayList(b0.q(arrayList8, 10));
                it = arrayList8.iterator();
                while (it.hasNext()) {
                    arrayList3.add(new androidx.navigation3.scene.c((androidx.navigation3.scene.b) it.next()));
                }
                emptyList = EmptyList.f87280a;
                objU3 = i0Var.U();
                if (objU3 == w0Var) {
                    objU3 = new androidx.navigationevent.compose.f(cVar5, arrayList3, emptyList);
                    i0Var.t0(objU3);
                }
                fVar = (androidx.navigationevent.compose.f) objU3;
                zI = i0Var.i(cVar5) | i0Var.i(arrayList3) | i0Var.i(emptyList);
                objU4 = i0Var.U();
                if (zI) {
                    objU4 = new j0(fVar, cVar5, arrayList3, emptyList, 3);
                    i0Var.t0(objU4);
                } else {
                    objU4 = new j0(fVar, cVar5, arrayList3, emptyList, 3);
                    i0Var.t0(objU4);
                }
                androidx.compose.runtime.j.k((Function0) objU4, i0Var);
                boolean z8 = !bVar2.i().isEmpty();
                boolean zI6 = i0Var.i(arrayList) | i0Var.g(bVar2);
                if ((i11 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = zI6 | z2;
                objU5 = i0Var.U();
                if (z3) {
                    objU5 = new androidx.compose.foundation.gestures.h(5, arrayList, bVar2, function0);
                    i0Var.t0(objU5);
                } else {
                    objU5 = new androidx.compose.foundation.gestures.h(5, arrayList, bVar2, function0);
                    i0Var.t0(objU5);
                }
                in.swiggy.android.widget.list.label.di.a.e(fVar, z8, null, (Function0) objU5, i0Var, 0);
                q qVar9 = qVar4;
                androidx.compose.ui.c cVar10 = cVar4;
                a(fVar15, fVar, qVar9, cVar10, function1, function2, function3, i0Var, ((i18 << 3) & 8064) | (i28 & 57344) | (458752 & i28) | (3670016 & i28) | (29360128 & i28));
                i0Var = i0Var;
                list4 = list5;
                qVar3 = qVar9;
                cVar3 = cVar10;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                cVar3 = cVar2;
                list4 = list3;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.navigation3.ui.f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        d.b(arrayList, qVar3, cVar3, list, list4, function1, function2, function3, function0, (m) obj, androidx.compose.runtime.j.t(i2 | 1), androidx.compose.runtime.j.t(i3), i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i18 |= 48;
        qVar2 = qVar;
        i5 = i4 & 4;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                cVar2 = cVar;
                if (i0Var.g(cVar2)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i18 |= i6;
            }
            if ((i2 & 3072) == 0) {
                if (i0Var.i(list)) {
                    i17 = Barcode.FORMAT_PDF417;
                } else {
                    i17 = 1024;
                }
                i18 |= i17;
            }
            i7 = i4 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    list3 = list2;
                    if (i0Var.i(list3)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i18 |= i8;
                }
                if ((i4 & 32) != 0) {
                    i18 |= 196608;
                } else if ((i2 & 196608) == 0) {
                    if (i0Var.g(null)) {
                        i9 = 131072;
                    } else {
                        i9 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i18 |= i9;
                }
                if ((i4 & 64) != 0) {
                    i18 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (i0Var.i(null)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i18 |= i10;
                }
                if ((12582912 & i2) != 0) {
                    if (i0Var.i(function1)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i18 |= i16;
                }
                if ((i2 & 100663296) == 0) {
                    if (i0Var.i(function2)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i18 |= i15;
                }
                if ((i2 & 805306368) == 0) {
                    if (i0Var.i(function3)) {
                        i14 = 536870912;
                    } else {
                        i14 = 268435456;
                    }
                    i18 |= i14;
                }
                if ((i3 & 6) == 0) {
                    if (i0Var.i(function0)) {
                        i13 = 4;
                    } else {
                        i13 = 2;
                    }
                    i11 = i3 | i13;
                } else {
                    i11 = i3;
                }
                if ((i18 & 306783379) == 306783378) {
                    z = true;
                } else {
                    z = true;
                }
                if (i0Var.Z(i18 & 1, z)) {
                    i0Var.e0();
                    if ((i2 & 1) != 0) {
                        if (i19 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i5 != 0) {
                            cVar4 = androidx.compose.ui.b.f6879a;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i7 != 0) {
                            list5 = EmptyList.f87280a;
                        } else {
                            list5 = list3;
                        }
                    } else {
                        if (i19 != 0) {
                            qVar4 = androidx.compose.ui.n.b;
                        } else {
                            qVar4 = qVar2;
                        }
                        if (i5 != 0) {
                            cVar4 = androidx.compose.ui.b.f6879a;
                        } else {
                            cVar4 = cVar2;
                        }
                        if (i7 != 0) {
                            list5 = EmptyList.f87280a;
                        } else {
                            list5 = list3;
                        }
                    }
                    i0Var.t();
                    if (arrayList.isEmpty()) {
                        com.google.gson.internal.c.t("NavDisplay entries cannot be empty");
                        return;
                    }
                    int i210 = i18 >> 6;
                    int i211 = (i18 & 14) | (i210 & 112) | (i210 & 896) | (i210 & 7168) | ((i11 << 12) & 57344);
                    t.w(function0, i0Var);
                    i0Var.j0(-984503628);
                    i0Var.s(false);
                    x xVar6 = androidx.navigation3.scene.e.f11142a;
                    objU = i0Var.U();
                    w0Var = l.f6605a;
                    if (objU == w0Var) {
                        s sVar6 = new s();
                        objU = new androidx.navigation3.scene.d(new androidx.compose.foundation.o1(sVar6, 28), new androidx.compose.runtime.internal.f(new androidx.compose.foundation.gestures.v(sVar6, 6), true, -1714993007));
                        i0Var.t0(objU);
                    }
                    arrayListH = in.swiggy.android.swiggylynx.utils.f.H(arrayList, kotlin.collections.x.v(new androidx.navigation3.runtime.h[]{null, (androidx.navigation3.scene.d) objU, new androidx.navigation3.runtime.h(new r0(19), androidx.compose.runtime.internal.g.d(1077673004, new androidx.compose.foundation.gestures.v(t.w(arrayList, i0Var), 5), i0Var))}), i0Var, i211 & 14);
                    zG = i0Var.g(CollectionsKt.E0(list)) | i0Var.g(arrayListH);
                    objU2 = i0Var.U();
                    if (zG) {
                        eVar = new in.swiggy.android.commonsui.ui.fragment.e(13);
                        arrayListL = a0.l(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, arrayListH, list, list5));
                        do {
                            objC0 = CollectionsKt.c0(arrayListL);
                            if (objC0 instanceof r4) {
                                r4Var = (r4) objC0;
                            } else {
                                r4Var = null;
                            }
                            if (r4Var != null) {
                                list6 = r4Var.b;
                            } else {
                                list6 = null;
                            }
                            if (list6 != null) {
                                if (list6.isEmpty()) {
                                    d2.h(r4Var, "Overlaid entries from ", " must not be empty");
                                    return;
                                }
                                arrayListL.add(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, list6, list, list5));
                            }
                        } while (list6 != null);
                        listQ = CollectionsKt.Q(arrayListL);
                        arrayList2 = new ArrayList(listQ.size());
                        i12 = 0;
                        while (i12 < size) {
                            androidx.navigation3.scene.b bVar111 = (androidx.navigation3.scene.b) listQ.get(i12);
                            bVar111.getClass();
                            arrayList2.add((r4) bVar111);
                            i12++;
                        }
                        androidx.navigation3.scene.b bVar112 = (androidx.navigation3.scene.b) CollectionsKt.c0(arrayListL);
                        arrayListL2 = a0.l(CollectionsKt.U(arrayListL));
                        while (true) {
                            bVar = (androidx.navigation3.scene.b) CollectionsKt.firstOrNull(arrayListL2);
                            if (bVar != null) {
                                listI = bVar.i();
                            } else {
                                listI = null;
                            }
                            list7 = listI;
                            if (list7 == null) {
                            }
                            if (list7 == null) {
                                break;
                                break;
                            } else {
                                break;
                                break;
                            }
                            eVar = eVar;
                        }
                        arrayListL2.remove(bVar112);
                        androidx.navigation3.scene.f fVar16 = new androidx.navigation3.scene.f(arrayListH, arrayList2, bVar112, arrayListL2);
                        i0Var.t0(fVar16);
                        objU2 = fVar16;
                    } else {
                        eVar = new in.swiggy.android.commonsui.ui.fragment.e(13);
                        arrayListL = a0.l(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, arrayListH, list, list5));
                        do {
                            objC0 = CollectionsKt.c0(arrayListL);
                            if (objC0 instanceof r4) {
                                r4Var = (r4) objC0;
                            } else {
                                r4Var = null;
                            }
                            if (r4Var != null) {
                                list6 = r4Var.b;
                            } else {
                                list6 = null;
                            }
                            if (list6 != null) {
                                if (list6.isEmpty()) {
                                    d2.h(r4Var, "Overlaid entries from ", " must not be empty");
                                    return;
                                }
                                arrayListL.add(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, list6, list, list5));
                            }
                        } while (list6 != null);
                        listQ = CollectionsKt.Q(arrayListL);
                        arrayList2 = new ArrayList(listQ.size());
                        i12 = 0;
                        while (i12 < size) {
                            androidx.navigation3.scene.b bVar113 = (androidx.navigation3.scene.b) listQ.get(i12);
                            bVar113.getClass();
                            arrayList2.add((r4) bVar113);
                            i12++;
                        }
                        androidx.navigation3.scene.b bVar114 = (androidx.navigation3.scene.b) CollectionsKt.c0(arrayListL);
                        arrayListL2 = a0.l(CollectionsKt.U(arrayListL));
                        while (true) {
                            bVar = (androidx.navigation3.scene.b) CollectionsKt.firstOrNull(arrayListL2);
                            if (bVar != null) {
                                listI = bVar.i();
                            } else {
                                listI = null;
                            }
                            list7 = listI;
                            if (list7 == null) {
                            }
                            if (list7 == null) {
                                break;
                                break;
                            } else {
                                break;
                                break;
                            }
                            eVar = eVar;
                        }
                        arrayListL2.remove(bVar114);
                        androidx.navigation3.scene.f fVar17 = new androidx.navigation3.scene.f(arrayListH, arrayList2, bVar114, arrayListL2);
                        i0Var.t0(fVar17);
                        objU2 = fVar17;
                    }
                    androidx.navigation3.scene.f fVar18 = (androidx.navigation3.scene.f) objU2;
                    bVar2 = fVar18.f11144c;
                    cVar5 = new androidx.navigation3.scene.c(bVar2);
                    ArrayList arrayList9 = fVar18.f11145d;
                    arrayList3 = new ArrayList(b0.q(arrayList9, 10));
                    it = arrayList9.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(new androidx.navigation3.scene.c((androidx.navigation3.scene.b) it.next()));
                    }
                    emptyList = EmptyList.f87280a;
                    objU3 = i0Var.U();
                    if (objU3 == w0Var) {
                        objU3 = new androidx.navigationevent.compose.f(cVar5, arrayList3, emptyList);
                        i0Var.t0(objU3);
                    }
                    fVar = (androidx.navigationevent.compose.f) objU3;
                    zI = i0Var.i(cVar5) | i0Var.i(arrayList3) | i0Var.i(emptyList);
                    objU4 = i0Var.U();
                    if (zI) {
                        objU4 = new j0(fVar, cVar5, arrayList3, emptyList, 3);
                        i0Var.t0(objU4);
                    } else {
                        objU4 = new j0(fVar, cVar5, arrayList3, emptyList, 3);
                        i0Var.t0(objU4);
                    }
                    androidx.compose.runtime.j.k((Function0) objU4, i0Var);
                    boolean z9 = !bVar2.i().isEmpty();
                    boolean zI7 = i0Var.i(arrayList) | i0Var.g(bVar2);
                    if ((i11 & 14) == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = zI7 | z2;
                    objU5 = i0Var.U();
                    if (z3) {
                        objU5 = new androidx.compose.foundation.gestures.h(5, arrayList, bVar2, function0);
                        i0Var.t0(objU5);
                    } else {
                        objU5 = new androidx.compose.foundation.gestures.h(5, arrayList, bVar2, function0);
                        i0Var.t0(objU5);
                    }
                    in.swiggy.android.widget.list.label.di.a.e(fVar, z9, null, (Function0) objU5, i0Var, 0);
                    q qVar10 = qVar4;
                    androidx.compose.ui.c cVar11 = cVar4;
                    a(fVar18, fVar, qVar10, cVar11, function1, function2, function3, i0Var, ((i18 << 3) & 8064) | (i210 & 57344) | (458752 & i210) | (3670016 & i210) | (29360128 & i210));
                    i0Var = i0Var;
                    list4 = list5;
                    qVar3 = qVar10;
                    cVar3 = cVar11;
                } else {
                    i0Var.c0();
                    qVar3 = qVar2;
                    cVar3 = cVar2;
                    list4 = list3;
                }
                y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2() { // from class: androidx.navigation3.ui.f
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            d.b(arrayList, qVar3, cVar3, list, list4, function1, function2, function3, function0, (m) obj, androidx.compose.runtime.j.t(i2 | 1), androidx.compose.runtime.j.t(i3), i4);
                            return Unit.f87273a;
                        }
                    };
                }
            }
            i18 |= 24576;
            list3 = list2;
            if ((i4 & 32) != 0) {
                i18 |= 196608;
            } else if ((i2 & 196608) == 0) {
                if (i0Var.g(null)) {
                    i9 = 131072;
                } else {
                    i9 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i18 |= i9;
            }
            if ((i4 & 64) != 0) {
                i18 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (i0Var.i(null)) {
                    i10 = 1048576;
                } else {
                    i10 = 524288;
                }
                i18 |= i10;
            }
            if ((12582912 & i2) != 0) {
                if (i0Var.i(function1)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i18 |= i16;
            }
            if ((i2 & 100663296) == 0) {
                if (i0Var.i(function2)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i18 |= i15;
            }
            if ((i2 & 805306368) == 0) {
                if (i0Var.i(function3)) {
                    i14 = 536870912;
                } else {
                    i14 = 268435456;
                }
                i18 |= i14;
            }
            if ((i3 & 6) == 0) {
                if (i0Var.i(function0)) {
                    i13 = 4;
                } else {
                    i13 = 2;
                }
                i11 = i3 | i13;
            } else {
                i11 = i3;
            }
            if ((i18 & 306783379) == 306783378) {
                z = true;
            } else {
                z = true;
            }
            if (i0Var.Z(i18 & 1, z)) {
                i0Var.e0();
                if ((i2 & 1) != 0) {
                    if (i19 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i5 != 0) {
                        cVar4 = androidx.compose.ui.b.f6879a;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i7 != 0) {
                        list5 = EmptyList.f87280a;
                    } else {
                        list5 = list3;
                    }
                } else {
                    if (i19 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i5 != 0) {
                        cVar4 = androidx.compose.ui.b.f6879a;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i7 != 0) {
                        list5 = EmptyList.f87280a;
                    } else {
                        list5 = list3;
                    }
                }
                i0Var.t();
                if (arrayList.isEmpty()) {
                    com.google.gson.internal.c.t("NavDisplay entries cannot be empty");
                    return;
                }
                int i212 = i18 >> 6;
                int i213 = (i18 & 14) | (i212 & 112) | (i212 & 896) | (i212 & 7168) | ((i11 << 12) & 57344);
                t.w(function0, i0Var);
                i0Var.j0(-984503628);
                i0Var.s(false);
                x xVar7 = androidx.navigation3.scene.e.f11142a;
                objU = i0Var.U();
                w0Var = l.f6605a;
                if (objU == w0Var) {
                    s sVar7 = new s();
                    objU = new androidx.navigation3.scene.d(new androidx.compose.foundation.o1(sVar7, 28), new androidx.compose.runtime.internal.f(new androidx.compose.foundation.gestures.v(sVar7, 6), true, -1714993007));
                    i0Var.t0(objU);
                }
                arrayListH = in.swiggy.android.swiggylynx.utils.f.H(arrayList, kotlin.collections.x.v(new androidx.navigation3.runtime.h[]{null, (androidx.navigation3.scene.d) objU, new androidx.navigation3.runtime.h(new r0(19), androidx.compose.runtime.internal.g.d(1077673004, new androidx.compose.foundation.gestures.v(t.w(arrayList, i0Var), 5), i0Var))}), i0Var, i213 & 14);
                zG = i0Var.g(CollectionsKt.E0(list)) | i0Var.g(arrayListH);
                objU2 = i0Var.U();
                if (zG) {
                    eVar = new in.swiggy.android.commonsui.ui.fragment.e(13);
                    arrayListL = a0.l(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, arrayListH, list, list5));
                    do {
                        objC0 = CollectionsKt.c0(arrayListL);
                        if (objC0 instanceof r4) {
                            r4Var = (r4) objC0;
                        } else {
                            r4Var = null;
                        }
                        if (r4Var != null) {
                            list6 = r4Var.b;
                        } else {
                            list6 = null;
                        }
                        if (list6 != null) {
                            if (list6.isEmpty()) {
                                d2.h(r4Var, "Overlaid entries from ", " must not be empty");
                                return;
                            }
                            arrayListL.add(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, list6, list, list5));
                        }
                    } while (list6 != null);
                    listQ = CollectionsKt.Q(arrayListL);
                    arrayList2 = new ArrayList(listQ.size());
                    i12 = 0;
                    while (i12 < size) {
                        androidx.navigation3.scene.b bVar115 = (androidx.navigation3.scene.b) listQ.get(i12);
                        bVar115.getClass();
                        arrayList2.add((r4) bVar115);
                        i12++;
                    }
                    androidx.navigation3.scene.b bVar116 = (androidx.navigation3.scene.b) CollectionsKt.c0(arrayListL);
                    arrayListL2 = a0.l(CollectionsKt.U(arrayListL));
                    while (true) {
                        bVar = (androidx.navigation3.scene.b) CollectionsKt.firstOrNull(arrayListL2);
                        if (bVar != null) {
                            listI = bVar.i();
                        } else {
                            listI = null;
                        }
                        list7 = listI;
                        if (list7 == null) {
                        }
                        if (list7 == null) {
                            break;
                            break;
                        } else {
                            break;
                            break;
                        }
                        eVar = eVar;
                    }
                    arrayListL2.remove(bVar116);
                    androidx.navigation3.scene.f fVar19 = new androidx.navigation3.scene.f(arrayListH, arrayList2, bVar116, arrayListL2);
                    i0Var.t0(fVar19);
                    objU2 = fVar19;
                } else {
                    eVar = new in.swiggy.android.commonsui.ui.fragment.e(13);
                    arrayListL = a0.l(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, arrayListH, list, list5));
                    do {
                        objC0 = CollectionsKt.c0(arrayListL);
                        if (objC0 instanceof r4) {
                            r4Var = (r4) objC0;
                        } else {
                            r4Var = null;
                        }
                        if (r4Var != null) {
                            list6 = r4Var.b;
                        } else {
                            list6 = null;
                        }
                        if (list6 != null) {
                            if (list6.isEmpty()) {
                                d2.h(r4Var, "Overlaid entries from ", " must not be empty");
                                return;
                            }
                            arrayListL.add(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, list6, list, list5));
                        }
                    } while (list6 != null);
                    listQ = CollectionsKt.Q(arrayListL);
                    arrayList2 = new ArrayList(listQ.size());
                    i12 = 0;
                    while (i12 < size) {
                        androidx.navigation3.scene.b bVar117 = (androidx.navigation3.scene.b) listQ.get(i12);
                        bVar117.getClass();
                        arrayList2.add((r4) bVar117);
                        i12++;
                    }
                    androidx.navigation3.scene.b bVar118 = (androidx.navigation3.scene.b) CollectionsKt.c0(arrayListL);
                    arrayListL2 = a0.l(CollectionsKt.U(arrayListL));
                    while (true) {
                        bVar = (androidx.navigation3.scene.b) CollectionsKt.firstOrNull(arrayListL2);
                        if (bVar != null) {
                            listI = bVar.i();
                        } else {
                            listI = null;
                        }
                        list7 = listI;
                        if (list7 == null) {
                        }
                        if (list7 == null) {
                            break;
                            break;
                        } else {
                            break;
                            break;
                        }
                        eVar = eVar;
                    }
                    arrayListL2.remove(bVar118);
                    androidx.navigation3.scene.f fVar110 = new androidx.navigation3.scene.f(arrayListH, arrayList2, bVar118, arrayListL2);
                    i0Var.t0(fVar110);
                    objU2 = fVar110;
                }
                androidx.navigation3.scene.f fVar111 = (androidx.navigation3.scene.f) objU2;
                bVar2 = fVar111.f11144c;
                cVar5 = new androidx.navigation3.scene.c(bVar2);
                ArrayList arrayList10 = fVar111.f11145d;
                arrayList3 = new ArrayList(b0.q(arrayList10, 10));
                it = arrayList10.iterator();
                while (it.hasNext()) {
                    arrayList3.add(new androidx.navigation3.scene.c((androidx.navigation3.scene.b) it.next()));
                }
                emptyList = EmptyList.f87280a;
                objU3 = i0Var.U();
                if (objU3 == w0Var) {
                    objU3 = new androidx.navigationevent.compose.f(cVar5, arrayList3, emptyList);
                    i0Var.t0(objU3);
                }
                fVar = (androidx.navigationevent.compose.f) objU3;
                zI = i0Var.i(cVar5) | i0Var.i(arrayList3) | i0Var.i(emptyList);
                objU4 = i0Var.U();
                if (zI) {
                    objU4 = new j0(fVar, cVar5, arrayList3, emptyList, 3);
                    i0Var.t0(objU4);
                } else {
                    objU4 = new j0(fVar, cVar5, arrayList3, emptyList, 3);
                    i0Var.t0(objU4);
                }
                androidx.compose.runtime.j.k((Function0) objU4, i0Var);
                boolean z10 = !bVar2.i().isEmpty();
                boolean zI8 = i0Var.i(arrayList) | i0Var.g(bVar2);
                if ((i11 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = zI8 | z2;
                objU5 = i0Var.U();
                if (z3) {
                    objU5 = new androidx.compose.foundation.gestures.h(5, arrayList, bVar2, function0);
                    i0Var.t0(objU5);
                } else {
                    objU5 = new androidx.compose.foundation.gestures.h(5, arrayList, bVar2, function0);
                    i0Var.t0(objU5);
                }
                in.swiggy.android.widget.list.label.di.a.e(fVar, z10, null, (Function0) objU5, i0Var, 0);
                q qVar11 = qVar4;
                androidx.compose.ui.c cVar12 = cVar4;
                a(fVar111, fVar, qVar11, cVar12, function1, function2, function3, i0Var, ((i18 << 3) & 8064) | (i212 & 57344) | (458752 & i212) | (3670016 & i212) | (29360128 & i212));
                i0Var = i0Var;
                list4 = list5;
                qVar3 = qVar11;
                cVar3 = cVar12;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                cVar3 = cVar2;
                list4 = list3;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.navigation3.ui.f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        d.b(arrayList, qVar3, cVar3, list, list4, function1, function2, function3, function0, (m) obj, androidx.compose.runtime.j.t(i2 | 1), androidx.compose.runtime.j.t(i3), i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i18 |= 384;
        cVar2 = cVar;
        if ((i2 & 3072) == 0) {
            if (i0Var.i(list)) {
                i17 = Barcode.FORMAT_PDF417;
            } else {
                i17 = 1024;
            }
            i18 |= i17;
        }
        i7 = i4 & 16;
        if (i7 != 0) {
            if ((i2 & 24576) == 0) {
                list3 = list2;
                if (i0Var.i(list3)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i18 |= i8;
            }
            if ((i4 & 32) != 0) {
                i18 |= 196608;
            } else if ((i2 & 196608) == 0) {
                if (i0Var.g(null)) {
                    i9 = 131072;
                } else {
                    i9 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i18 |= i9;
            }
            if ((i4 & 64) != 0) {
                i18 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (i0Var.i(null)) {
                    i10 = 1048576;
                } else {
                    i10 = 524288;
                }
                i18 |= i10;
            }
            if ((12582912 & i2) != 0) {
                if (i0Var.i(function1)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i18 |= i16;
            }
            if ((i2 & 100663296) == 0) {
                if (i0Var.i(function2)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i18 |= i15;
            }
            if ((i2 & 805306368) == 0) {
                if (i0Var.i(function3)) {
                    i14 = 536870912;
                } else {
                    i14 = 268435456;
                }
                i18 |= i14;
            }
            if ((i3 & 6) == 0) {
                if (i0Var.i(function0)) {
                    i13 = 4;
                } else {
                    i13 = 2;
                }
                i11 = i3 | i13;
            } else {
                i11 = i3;
            }
            if ((i18 & 306783379) == 306783378) {
                z = true;
            } else {
                z = true;
            }
            if (i0Var.Z(i18 & 1, z)) {
                i0Var.e0();
                if ((i2 & 1) != 0) {
                    if (i19 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i5 != 0) {
                        cVar4 = androidx.compose.ui.b.f6879a;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i7 != 0) {
                        list5 = EmptyList.f87280a;
                    } else {
                        list5 = list3;
                    }
                } else {
                    if (i19 != 0) {
                        qVar4 = androidx.compose.ui.n.b;
                    } else {
                        qVar4 = qVar2;
                    }
                    if (i5 != 0) {
                        cVar4 = androidx.compose.ui.b.f6879a;
                    } else {
                        cVar4 = cVar2;
                    }
                    if (i7 != 0) {
                        list5 = EmptyList.f87280a;
                    } else {
                        list5 = list3;
                    }
                }
                i0Var.t();
                if (arrayList.isEmpty()) {
                    com.google.gson.internal.c.t("NavDisplay entries cannot be empty");
                    return;
                }
                int i214 = i18 >> 6;
                int i215 = (i18 & 14) | (i214 & 112) | (i214 & 896) | (i214 & 7168) | ((i11 << 12) & 57344);
                t.w(function0, i0Var);
                i0Var.j0(-984503628);
                i0Var.s(false);
                x xVar8 = androidx.navigation3.scene.e.f11142a;
                objU = i0Var.U();
                w0Var = l.f6605a;
                if (objU == w0Var) {
                    s sVar8 = new s();
                    objU = new androidx.navigation3.scene.d(new androidx.compose.foundation.o1(sVar8, 28), new androidx.compose.runtime.internal.f(new androidx.compose.foundation.gestures.v(sVar8, 6), true, -1714993007));
                    i0Var.t0(objU);
                }
                arrayListH = in.swiggy.android.swiggylynx.utils.f.H(arrayList, kotlin.collections.x.v(new androidx.navigation3.runtime.h[]{null, (androidx.navigation3.scene.d) objU, new androidx.navigation3.runtime.h(new r0(19), androidx.compose.runtime.internal.g.d(1077673004, new androidx.compose.foundation.gestures.v(t.w(arrayList, i0Var), 5), i0Var))}), i0Var, i215 & 14);
                zG = i0Var.g(CollectionsKt.E0(list)) | i0Var.g(arrayListH);
                objU2 = i0Var.U();
                if (zG) {
                    eVar = new in.swiggy.android.commonsui.ui.fragment.e(13);
                    arrayListL = a0.l(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, arrayListH, list, list5));
                    do {
                        objC0 = CollectionsKt.c0(arrayListL);
                        if (objC0 instanceof r4) {
                            r4Var = (r4) objC0;
                        } else {
                            r4Var = null;
                        }
                        if (r4Var != null) {
                            list6 = r4Var.b;
                        } else {
                            list6 = null;
                        }
                        if (list6 != null) {
                            if (list6.isEmpty()) {
                                d2.h(r4Var, "Overlaid entries from ", " must not be empty");
                                return;
                            }
                            arrayListL.add(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, list6, list, list5));
                        }
                    } while (list6 != null);
                    listQ = CollectionsKt.Q(arrayListL);
                    arrayList2 = new ArrayList(listQ.size());
                    i12 = 0;
                    while (i12 < size) {
                        androidx.navigation3.scene.b bVar119 = (androidx.navigation3.scene.b) listQ.get(i12);
                        bVar119.getClass();
                        arrayList2.add((r4) bVar119);
                        i12++;
                    }
                    androidx.navigation3.scene.b bVar1110 = (androidx.navigation3.scene.b) CollectionsKt.c0(arrayListL);
                    arrayListL2 = a0.l(CollectionsKt.U(arrayListL));
                    while (true) {
                        bVar = (androidx.navigation3.scene.b) CollectionsKt.firstOrNull(arrayListL2);
                        if (bVar != null) {
                            listI = bVar.i();
                        } else {
                            listI = null;
                        }
                        list7 = listI;
                        if (list7 == null) {
                        }
                        if (list7 == null) {
                            break;
                            break;
                        } else {
                            break;
                            break;
                        }
                        eVar = eVar;
                    }
                    arrayListL2.remove(bVar1110);
                    androidx.navigation3.scene.f fVar112 = new androidx.navigation3.scene.f(arrayListH, arrayList2, bVar1110, arrayListL2);
                    i0Var.t0(fVar112);
                    objU2 = fVar112;
                } else {
                    eVar = new in.swiggy.android.commonsui.ui.fragment.e(13);
                    arrayListL = a0.l(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, arrayListH, list, list5));
                    do {
                        objC0 = CollectionsKt.c0(arrayListL);
                        if (objC0 instanceof r4) {
                            r4Var = (r4) objC0;
                        } else {
                            r4Var = null;
                        }
                        if (r4Var != null) {
                            list6 = r4Var.b;
                        } else {
                            list6 = null;
                        }
                        if (list6 != null) {
                            if (list6.isEmpty()) {
                                d2.h(r4Var, "Overlaid entries from ", " must not be empty");
                                return;
                            }
                            arrayListL.add(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, list6, list, list5));
                        }
                    } while (list6 != null);
                    listQ = CollectionsKt.Q(arrayListL);
                    arrayList2 = new ArrayList(listQ.size());
                    i12 = 0;
                    while (i12 < size) {
                        androidx.navigation3.scene.b bVar1111 = (androidx.navigation3.scene.b) listQ.get(i12);
                        bVar1111.getClass();
                        arrayList2.add((r4) bVar1111);
                        i12++;
                    }
                    androidx.navigation3.scene.b bVar1112 = (androidx.navigation3.scene.b) CollectionsKt.c0(arrayListL);
                    arrayListL2 = a0.l(CollectionsKt.U(arrayListL));
                    while (true) {
                        bVar = (androidx.navigation3.scene.b) CollectionsKt.firstOrNull(arrayListL2);
                        if (bVar != null) {
                            listI = bVar.i();
                        } else {
                            listI = null;
                        }
                        list7 = listI;
                        if (list7 == null) {
                        }
                        if (list7 == null) {
                            break;
                            break;
                        } else {
                            break;
                            break;
                        }
                        eVar = eVar;
                    }
                    arrayListL2.remove(bVar1112);
                    androidx.navigation3.scene.f fVar113 = new androidx.navigation3.scene.f(arrayListH, arrayList2, bVar1112, arrayListL2);
                    i0Var.t0(fVar113);
                    objU2 = fVar113;
                }
                androidx.navigation3.scene.f fVar114 = (androidx.navigation3.scene.f) objU2;
                bVar2 = fVar114.f11144c;
                cVar5 = new androidx.navigation3.scene.c(bVar2);
                ArrayList arrayList11 = fVar114.f11145d;
                arrayList3 = new ArrayList(b0.q(arrayList11, 10));
                it = arrayList11.iterator();
                while (it.hasNext()) {
                    arrayList3.add(new androidx.navigation3.scene.c((androidx.navigation3.scene.b) it.next()));
                }
                emptyList = EmptyList.f87280a;
                objU3 = i0Var.U();
                if (objU3 == w0Var) {
                    objU3 = new androidx.navigationevent.compose.f(cVar5, arrayList3, emptyList);
                    i0Var.t0(objU3);
                }
                fVar = (androidx.navigationevent.compose.f) objU3;
                zI = i0Var.i(cVar5) | i0Var.i(arrayList3) | i0Var.i(emptyList);
                objU4 = i0Var.U();
                if (zI) {
                    objU4 = new j0(fVar, cVar5, arrayList3, emptyList, 3);
                    i0Var.t0(objU4);
                } else {
                    objU4 = new j0(fVar, cVar5, arrayList3, emptyList, 3);
                    i0Var.t0(objU4);
                }
                androidx.compose.runtime.j.k((Function0) objU4, i0Var);
                boolean z11 = !bVar2.i().isEmpty();
                boolean zI9 = i0Var.i(arrayList) | i0Var.g(bVar2);
                if ((i11 & 14) == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = zI9 | z2;
                objU5 = i0Var.U();
                if (z3) {
                    objU5 = new androidx.compose.foundation.gestures.h(5, arrayList, bVar2, function0);
                    i0Var.t0(objU5);
                } else {
                    objU5 = new androidx.compose.foundation.gestures.h(5, arrayList, bVar2, function0);
                    i0Var.t0(objU5);
                }
                in.swiggy.android.widget.list.label.di.a.e(fVar, z11, null, (Function0) objU5, i0Var, 0);
                q qVar12 = qVar4;
                androidx.compose.ui.c cVar13 = cVar4;
                a(fVar114, fVar, qVar12, cVar13, function1, function2, function3, i0Var, ((i18 << 3) & 8064) | (i214 & 57344) | (458752 & i214) | (3670016 & i214) | (29360128 & i214));
                i0Var = i0Var;
                list4 = list5;
                qVar3 = qVar12;
                cVar3 = cVar13;
            } else {
                i0Var.c0();
                qVar3 = qVar2;
                cVar3 = cVar2;
                list4 = list3;
            }
            y1VarW = i0Var.w();
            if (y1VarW != null) {
                y1VarW.f6839d = new Function2() { // from class: androidx.navigation3.ui.f
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        d.b(arrayList, qVar3, cVar3, list, list4, function1, function2, function3, function0, (m) obj, androidx.compose.runtime.j.t(i2 | 1), androidx.compose.runtime.j.t(i3), i4);
                        return Unit.f87273a;
                    }
                };
            }
        }
        i18 |= 24576;
        list3 = list2;
        if ((i4 & 32) != 0) {
            i18 |= 196608;
        } else if ((i2 & 196608) == 0) {
            if (i0Var.g(null)) {
                i9 = 131072;
            } else {
                i9 = Streams.DEFAULT_BUFFER_SIZE;
            }
            i18 |= i9;
        }
        if ((i4 & 64) != 0) {
            i18 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            if (i0Var.i(null)) {
                i10 = 1048576;
            } else {
                i10 = 524288;
            }
            i18 |= i10;
        }
        if ((12582912 & i2) != 0) {
            if (i0Var.i(function1)) {
                i16 = 8388608;
            } else {
                i16 = 4194304;
            }
            i18 |= i16;
        }
        if ((i2 & 100663296) == 0) {
            if (i0Var.i(function2)) {
                i15 = 67108864;
            } else {
                i15 = 33554432;
            }
            i18 |= i15;
        }
        if ((i2 & 805306368) == 0) {
            if (i0Var.i(function3)) {
                i14 = 536870912;
            } else {
                i14 = 268435456;
            }
            i18 |= i14;
        }
        if ((i3 & 6) == 0) {
            if (i0Var.i(function0)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i11 = i3 | i13;
        } else {
            i11 = i3;
        }
        if ((i18 & 306783379) == 306783378) {
            z = true;
        } else {
            z = true;
        }
        if (i0Var.Z(i18 & 1, z)) {
            i0Var.e0();
            if ((i2 & 1) != 0) {
                if (i19 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                if (i5 != 0) {
                    cVar4 = androidx.compose.ui.b.f6879a;
                } else {
                    cVar4 = cVar2;
                }
                if (i7 != 0) {
                    list5 = EmptyList.f87280a;
                } else {
                    list5 = list3;
                }
            } else {
                if (i19 != 0) {
                    qVar4 = androidx.compose.ui.n.b;
                } else {
                    qVar4 = qVar2;
                }
                if (i5 != 0) {
                    cVar4 = androidx.compose.ui.b.f6879a;
                } else {
                    cVar4 = cVar2;
                }
                if (i7 != 0) {
                    list5 = EmptyList.f87280a;
                } else {
                    list5 = list3;
                }
            }
            i0Var.t();
            if (arrayList.isEmpty()) {
                com.google.gson.internal.c.t("NavDisplay entries cannot be empty");
                return;
            }
            int i216 = i18 >> 6;
            int i217 = (i18 & 14) | (i216 & 112) | (i216 & 896) | (i216 & 7168) | ((i11 << 12) & 57344);
            t.w(function0, i0Var);
            i0Var.j0(-984503628);
            i0Var.s(false);
            x xVar9 = androidx.navigation3.scene.e.f11142a;
            objU = i0Var.U();
            w0Var = l.f6605a;
            if (objU == w0Var) {
                s sVar9 = new s();
                objU = new androidx.navigation3.scene.d(new androidx.compose.foundation.o1(sVar9, 28), new androidx.compose.runtime.internal.f(new androidx.compose.foundation.gestures.v(sVar9, 6), true, -1714993007));
                i0Var.t0(objU);
            }
            arrayListH = in.swiggy.android.swiggylynx.utils.f.H(arrayList, kotlin.collections.x.v(new androidx.navigation3.runtime.h[]{null, (androidx.navigation3.scene.d) objU, new androidx.navigation3.runtime.h(new r0(19), androidx.compose.runtime.internal.g.d(1077673004, new androidx.compose.foundation.gestures.v(t.w(arrayList, i0Var), 5), i0Var))}), i0Var, i217 & 14);
            zG = i0Var.g(CollectionsKt.E0(list)) | i0Var.g(arrayListH);
            objU2 = i0Var.U();
            if (zG) {
                eVar = new in.swiggy.android.commonsui.ui.fragment.e(13);
                arrayListL = a0.l(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, arrayListH, list, list5));
                do {
                    objC0 = CollectionsKt.c0(arrayListL);
                    if (objC0 instanceof r4) {
                        r4Var = (r4) objC0;
                    } else {
                        r4Var = null;
                    }
                    if (r4Var != null) {
                        list6 = r4Var.b;
                    } else {
                        list6 = null;
                    }
                    if (list6 != null) {
                        if (list6.isEmpty()) {
                            d2.h(r4Var, "Overlaid entries from ", " must not be empty");
                            return;
                        }
                        arrayListL.add(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, list6, list, list5));
                    }
                } while (list6 != null);
                listQ = CollectionsKt.Q(arrayListL);
                arrayList2 = new ArrayList(listQ.size());
                i12 = 0;
                while (i12 < size) {
                    androidx.navigation3.scene.b bVar1113 = (androidx.navigation3.scene.b) listQ.get(i12);
                    bVar1113.getClass();
                    arrayList2.add((r4) bVar1113);
                    i12++;
                }
                androidx.navigation3.scene.b bVar1114 = (androidx.navigation3.scene.b) CollectionsKt.c0(arrayListL);
                arrayListL2 = a0.l(CollectionsKt.U(arrayListL));
                while (true) {
                    bVar = (androidx.navigation3.scene.b) CollectionsKt.firstOrNull(arrayListL2);
                    if (bVar != null) {
                        listI = bVar.i();
                    } else {
                        listI = null;
                    }
                    list7 = listI;
                    if (list7 == null) {
                    }
                    if (list7 == null) {
                        break;
                        break;
                    } else {
                        break;
                        break;
                    }
                    eVar = eVar;
                }
                arrayListL2.remove(bVar1114);
                androidx.navigation3.scene.f fVar115 = new androidx.navigation3.scene.f(arrayListH, arrayList2, bVar1114, arrayListL2);
                i0Var.t0(fVar115);
                objU2 = fVar115;
            } else {
                eVar = new in.swiggy.android.commonsui.ui.fragment.e(13);
                arrayListL = a0.l(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, arrayListH, list, list5));
                do {
                    objC0 = CollectionsKt.c0(arrayListL);
                    if (objC0 instanceof r4) {
                        r4Var = (r4) objC0;
                    } else {
                        r4Var = null;
                    }
                    if (r4Var != null) {
                        list6 = r4Var.b;
                    } else {
                        list6 = null;
                    }
                    if (list6 != null) {
                        if (list6.isEmpty()) {
                            d2.h(r4Var, "Overlaid entries from ", " must not be empty");
                            return;
                        }
                        arrayListL.add(in.swiggy.android.widget.grid.rxcards.view.di.b.Y(eVar, list6, list, list5));
                    }
                } while (list6 != null);
                listQ = CollectionsKt.Q(arrayListL);
                arrayList2 = new ArrayList(listQ.size());
                i12 = 0;
                while (i12 < size) {
                    androidx.navigation3.scene.b bVar1115 = (androidx.navigation3.scene.b) listQ.get(i12);
                    bVar1115.getClass();
                    arrayList2.add((r4) bVar1115);
                    i12++;
                }
                androidx.navigation3.scene.b bVar1116 = (androidx.navigation3.scene.b) CollectionsKt.c0(arrayListL);
                arrayListL2 = a0.l(CollectionsKt.U(arrayListL));
                while (true) {
                    bVar = (androidx.navigation3.scene.b) CollectionsKt.firstOrNull(arrayListL2);
                    if (bVar != null) {
                        listI = bVar.i();
                    } else {
                        listI = null;
                    }
                    list7 = listI;
                    if (list7 == null) {
                    }
                    if (list7 == null) {
                        break;
                        break;
                    } else {
                        break;
                        break;
                    }
                    eVar = eVar;
                }
                arrayListL2.remove(bVar1116);
                androidx.navigation3.scene.f fVar116 = new androidx.navigation3.scene.f(arrayListH, arrayList2, bVar1116, arrayListL2);
                i0Var.t0(fVar116);
                objU2 = fVar116;
            }
            androidx.navigation3.scene.f fVar117 = (androidx.navigation3.scene.f) objU2;
            bVar2 = fVar117.f11144c;
            cVar5 = new androidx.navigation3.scene.c(bVar2);
            ArrayList arrayList12 = fVar117.f11145d;
            arrayList3 = new ArrayList(b0.q(arrayList12, 10));
            it = arrayList12.iterator();
            while (it.hasNext()) {
                arrayList3.add(new androidx.navigation3.scene.c((androidx.navigation3.scene.b) it.next()));
            }
            emptyList = EmptyList.f87280a;
            objU3 = i0Var.U();
            if (objU3 == w0Var) {
                objU3 = new androidx.navigationevent.compose.f(cVar5, arrayList3, emptyList);
                i0Var.t0(objU3);
            }
            fVar = (androidx.navigationevent.compose.f) objU3;
            zI = i0Var.i(cVar5) | i0Var.i(arrayList3) | i0Var.i(emptyList);
            objU4 = i0Var.U();
            if (zI) {
                objU4 = new j0(fVar, cVar5, arrayList3, emptyList, 3);
                i0Var.t0(objU4);
            } else {
                objU4 = new j0(fVar, cVar5, arrayList3, emptyList, 3);
                i0Var.t0(objU4);
            }
            androidx.compose.runtime.j.k((Function0) objU4, i0Var);
            boolean z12 = !bVar2.i().isEmpty();
            boolean zI10 = i0Var.i(arrayList) | i0Var.g(bVar2);
            if ((i11 & 14) == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = zI10 | z2;
            objU5 = i0Var.U();
            if (z3) {
                objU5 = new androidx.compose.foundation.gestures.h(5, arrayList, bVar2, function0);
                i0Var.t0(objU5);
            } else {
                objU5 = new androidx.compose.foundation.gestures.h(5, arrayList, bVar2, function0);
                i0Var.t0(objU5);
            }
            in.swiggy.android.widget.list.label.di.a.e(fVar, z12, null, (Function0) objU5, i0Var, 0);
            q qVar13 = qVar4;
            androidx.compose.ui.c cVar14 = cVar4;
            a(fVar117, fVar, qVar13, cVar14, function1, function2, function3, i0Var, ((i18 << 3) & 8064) | (i216 & 57344) | (458752 & i216) | (3670016 & i216) | (29360128 & i216));
            i0Var = i0Var;
            list4 = list5;
            qVar3 = qVar13;
            cVar3 = cVar14;
        } else {
            i0Var.c0();
            qVar3 = qVar2;
            cVar3 = cVar2;
            list4 = list3;
        }
        y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2() { // from class: androidx.navigation3.ui.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    d.b(arrayList, qVar3, cVar3, list, list4, function1, function2, function3, function0, (m) obj, androidx.compose.runtime.j.t(i2 | 1), androidx.compose.runtime.j.t(i3), i4);
                    return Unit.f87273a;
                }
            };
        }
    }

    public static final void c(List list, q qVar, androidx.compose.ui.c cVar, Function0 function0, List list2, List list3, List list4, Function1 function1, Function1 function2, Function2 function3, androidx.compose.foundation.o1 o1Var, m mVar, int i2) {
        i0 i0Var;
        q qVar2;
        androidx.compose.ui.c cVar2;
        List list5;
        androidx.compose.ui.c cVar3;
        List list6;
        q qVar3;
        i0 i0Var2 = (i0) mVar;
        i0Var2.l0(1398581072);
        int i3 = i2 | (i0Var2.i(list) ? 4 : 2) | 432 | (i0Var2.i(function0) ? Barcode.FORMAT_PDF417 : 1024) | (i0Var2.i(list2) ? 16384 : 8192) | 114819072;
        int i4 = (i0Var2.i(o1Var) ? 256 : 128) | 54;
        if (i0Var2.Z(i3 & 1, ((306783379 & i3) == 306783378 && (i4 & 147) == 146) ? false : true)) {
            i0Var2.e0();
            if ((i2 & 1) == 0 || i0Var2.F()) {
                cVar3 = androidx.compose.ui.b.f6879a;
                list6 = EmptyList.f87280a;
                qVar3 = androidx.compose.ui.n.b;
            } else {
                i0Var2.c0();
                qVar3 = qVar;
                cVar3 = cVar;
                list6 = list4;
            }
            i0Var2.t();
            if (list.isEmpty()) {
                com.google.gson.internal.c.t("NavDisplay backstack cannot be empty");
                return;
            }
            int i5 = i3 & 14;
            int i6 = i3 >> 9;
            i0Var = i0Var2;
            b(in.swiggy.android.swiggylynx.utils.f.G(list, list2, o1Var, i0Var2, (i4 & 896) | i5 | (i6 & 112)), qVar3, cVar3, list3, list6, function1, function2, function3, function0, i0Var, 920350128, i6 & 14, 0);
            qVar2 = qVar3;
            cVar2 = cVar3;
            list5 = list6;
        } else {
            i0Var = i0Var2;
            i0Var.c0();
            qVar2 = qVar;
            cVar2 = cVar;
            list5 = list4;
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new e(list, qVar2, cVar2, function0, list2, list3, list5, function1, function2, function3, o1Var, i2);
        }
    }
}
