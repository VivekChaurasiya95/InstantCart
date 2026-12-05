package in.swiggy.android.widget.list.paging;

import androidx.compose.runtime.g1;
import androidx.compose.runtime.s2;
import in.swiggy.android.widget.compose.kit.b1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f74690a;
    public final /* synthetic */ androidx.compose.foundation.lazy.grid.y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f74691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f74692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f74693e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function0 f74694f;

    public l(c0 c0Var, androidx.compose.foundation.lazy.grid.y yVar, c0 c0Var2, Function0 function0, Map map, Function0 function1) {
        this.f74690a = c0Var;
        this.b = yVar;
        this.f74691c = c0Var2;
        this.f74692d = function0;
        this.f74693e = map;
        this.f74694f = function1;
    }

    /* JADX WARN: Code duplicated, block: B:172:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00dd A[PHI: r0 r1 r2
  0x00dd: PHI (r0v35 int) = (r0v34 int), (r0v45 int) binds: [B:48:0x00d9, B:20:0x004d] A[DONT_GENERATE, DONT_INLINE]
  0x00dd: PHI (r1v14 int) = (r1v13 int), (r1v16 int) binds: [B:48:0x00d9, B:20:0x004d] A[DONT_GENERATE, DONT_INLINE]
  0x00dd: PHI (r2v18 java.lang.Object) = (r2v17 java.lang.Object), (r2v1 java.lang.Object) binds: [B:48:0x00d9, B:20:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:52:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:64:0x0117  */
    /* JADX WARN: Code duplicated, block: B:70:0x0128 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x032c, code lost:
    
        if (r0 == r4) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0342, code lost:
    
        if (r12.j(0, 0, r3) == r4) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0174, code lost:
    
        if (androidx.compose.foundation.gestures.d0.d(r12, r5, androidx.compose.animation.core.c.h(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 7), r3) == r4) goto L167;
     */
    @Override // kotlinx.coroutines.flow.h
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(d dVar, kotlin.coroutines.d dVar2) {
        WidgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1 widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1;
        int iL0;
        Object objJ;
        int i2;
        int i3;
        int i4;
        Iterator it;
        Object next;
        androidx.compose.foundation.lazy.grid.q qVar;
        Iterator it2;
        Object next2;
        if (dVar2 instanceof WidgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1) {
            widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1 = (WidgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1) dVar2;
            int i5 = widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1.f74624e;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1.f74624e = i5 - Integer.MIN_VALUE;
            } else {
                widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1 = new WidgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1(this, dVar2);
            }
        } else {
            widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1 = new WidgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1(this, dVar2);
        }
        Object objA = widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1.f74622c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i6 = widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1.f74624e;
        androidx.compose.foundation.lazy.grid.y yVar = this.b;
        if (i6 != 0) {
            if (i6 == 1) {
                i3 = widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1.b;
                i4 = widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1.f74621a;
                kotlin.l.b(objA);
                widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1.f74621a = i4;
                widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1.b = i3;
                widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1.f74624e = 2;
                objA = m.a(yVar, i4, widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1);
                if (objA != coroutineSingletons) {
                    if (!((Boolean) objA).booleanValue()) {
                        return Unit.f87273a;
                    }
                    androidx.compose.foundation.lazy.grid.p pVarH = yVar.h();
                    it = pVarH.f3849m.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((androidx.compose.foundation.lazy.grid.q) next).f3850a != i4);
                    qVar = (androidx.compose.foundation.lazy.grid.q) next;
                    it2 = pVarH.f3849m.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                    } while (((androidx.compose.foundation.lazy.grid.q) next2).f3850a != i3);
                    androidx.compose.foundation.lazy.grid.q qVar2 = (androidx.compose.foundation.lazy.grid.q) next2;
                    if (qVar != null) {
                    }
                    return Unit.f87273a;
                }
                return coroutineSingletons;
            }
            if (i6 == 2) {
                i3 = widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1.b;
                i4 = widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1.f74621a;
                kotlin.l.b(objA);
                if (!((Boolean) objA).booleanValue()) {
                    return Unit.f87273a;
                }
                androidx.compose.foundation.lazy.grid.p pVarH2 = yVar.h();
                it = pVarH2.f3849m.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((androidx.compose.foundation.lazy.grid.q) next).f3850a != i4);
                qVar = (androidx.compose.foundation.lazy.grid.q) next;
                it2 = pVarH2.f3849m.iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (((androidx.compose.foundation.lazy.grid.q) next2).f3850a != i3);
                androidx.compose.foundation.lazy.grid.q qVar3 = (androidx.compose.foundation.lazy.grid.q) next2;
                if (qVar != null || qVar3 == null) {
                    return Unit.f87273a;
                }
                float fMax = ((Math.max(((int) (qVar.t & 4294967295L)) + ((int) (qVar.s & 4294967295L)), ((int) (qVar3.t & 4294967295L)) + ((int) (qVar3.s & 4294967295L))) + Math.min((int) (qVar.t & 4294967295L), (int) (qVar3.t & 4294967295L))) / 2.0f) - ((pVarH2.n + pVarH2.o) / 2.0f);
                widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1.f74621a = i4;
                widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1.b = i3;
                widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1.f74624e = 3;
            } else {
                if (i6 != 3) {
                    if (i6 == 4) {
                        kotlin.l.b(objA);
                        return Unit.f87273a;
                    }
                    if (i6 == 5) {
                        kotlin.l.b(objA);
                        return Unit.f87273a;
                    }
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(objA);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(objA);
        if (dVar instanceof a) {
            kotlinx.collections.immutable.b bVar = (kotlinx.collections.immutable.b) this.f74690a.A.f87960a.getValue();
            Iterator it3 = bVar.iterator();
            int i7 = 0;
            while (true) {
                if (!it3.hasNext()) {
                    i7 = -1;
                    break;
                }
                if (Intrinsics.e(((in.swiggy.android.widget.compose.kit.h0) it3.next()).f69891d, ((a) dVar).f74638a)) {
                    break;
                }
                i7++;
            }
            Iterator it4 = bVar.iterator();
            int i8 = 0;
            while (true) {
                if (!it4.hasNext()) {
                    i2 = -1;
                    break;
                }
                if (Intrinsics.e(((in.swiggy.android.widget.compose.kit.h0) it4.next()).f69891d, "compose-similar-restaurants")) {
                    i2 = i8;
                    break;
                }
                i8++;
            }
            if (i7 < 0 || i2 < 0) {
                return Unit.f87273a;
            }
            widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1.f74621a = i7;
            widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1.b = i2;
            widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1.f74624e = 1;
            androidx.work.impl.model.e eVar = androidx.compose.foundation.lazy.grid.y.w;
            if (yVar.f(i7, 0, widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1) != coroutineSingletons) {
                i3 = i2;
                i4 = i7;
                widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1.f74621a = i4;
                widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1.b = i3;
                widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1.f74624e = 2;
                objA = m.a(yVar, i4, widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1);
                if (objA != coroutineSingletons) {
                    if (!((Boolean) objA).booleanValue()) {
                        return Unit.f87273a;
                    }
                    androidx.compose.foundation.lazy.grid.p pVarH3 = yVar.h();
                    it = pVarH3.f3849m.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (((androidx.compose.foundation.lazy.grid.q) next).f3850a != i4);
                    qVar = (androidx.compose.foundation.lazy.grid.q) next;
                    it2 = pVarH3.f3849m.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                    } while (((androidx.compose.foundation.lazy.grid.q) next2).f3850a != i3);
                    androidx.compose.foundation.lazy.grid.q qVar4 = (androidx.compose.foundation.lazy.grid.q) next2;
                    if (qVar != null) {
                    }
                    return Unit.f87273a;
                }
            }
        } else if (dVar instanceof b) {
            String str = ((b) dVar).f74642a;
            int iIntValue = ((Number) this.f74692d.invoke()).intValue();
            if (iIntValue < 0) {
                iIntValue = 0;
            }
            androidx.compose.ui.unit.d dVar3 = (androidx.compose.ui.unit.d) this.f74694f.invoke();
            widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1.f74624e = 4;
            c0 c0Var = this.f74691c;
            ArrayList arrayListH = in.swiggy.android.widget.compose.kit.e.h((List) c0Var.A.f87960a.getValue());
            int iV0 = iIntValue - ((int) dVar3.v0(2.0f));
            Iterator it5 = ((List) c0Var.A.f87960a.getValue()).iterator();
            int i9 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    i9 = -1;
                    break;
                }
                if (Intrinsics.e(((in.swiggy.android.widget.compose.kit.h0) it5.next()).f69891d, str)) {
                    break;
                }
                i9++;
            }
            if (i9 < 0) {
                objJ = Unit.f87273a;
            } else {
                Map map = this.f74693e;
                LinkedHashMap linkedHashMap = new LinkedHashMap(o0.a(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), new Integer(((s2) ((g1) entry.getValue())).i()));
                }
                if (i9 <= 0) {
                    iL0 = 0;
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : arrayListH) {
                        if (((b1) obj).b < i9) {
                            arrayList.add(obj);
                        }
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Object obj2 : arrayList) {
                        String str2 = ((b1) obj2).f69852d;
                        Object arrayList2 = linkedHashMap2.get(str2);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            linkedHashMap2.put(str2, arrayList2);
                        }
                        ((List) arrayList2).add(obj2);
                    }
                    ArrayList arrayList3 = new ArrayList(linkedHashMap2.size());
                    Iterator it6 = linkedHashMap2.entrySet().iterator();
                    while (it6.hasNext()) {
                        Iterator it7 = ((List) ((Map.Entry) it6.next()).getValue()).iterator();
                        if (!it7.hasNext()) {
                            retrofit2.b.a();
                            return null;
                        }
                        Object next3 = it7.next();
                        if (it7.hasNext()) {
                            int i10 = ((b1) next3).b;
                            do {
                                Object next4 = it7.next();
                                int i11 = ((b1) next4).b;
                                if (i10 < i11) {
                                    i10 = i11;
                                    next3 = next4;
                                }
                            } while (it7.hasNext());
                        }
                        arrayList3.add((b1) next3);
                    }
                    Iterator it8 = arrayList3.iterator();
                    int i12 = 0;
                    while (it8.hasNext()) {
                        Integer num = (Integer) linkedHashMap.get(((b1) it8.next()).f69851c);
                        int iIntValue2 = num != null ? num.intValue() : 0;
                        if (iIntValue2 < 0) {
                            iIntValue2 = 0;
                        }
                        i12 += iIntValue2;
                    }
                    b1 b1Var = (b1) CollectionsKt.p0(arrayList3);
                    iL0 = i12 + (b1Var != null ? (int) (dVar3.l0() * (arrayList3.size() == 1 ? b1Var.f69853e : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) : 0);
                }
                objJ = yVar.j(i9, -(iV0 + (iL0 >= 0 ? iL0 : 0)), widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1);
                if (objJ != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    objJ = Unit.f87273a;
                }
            }
        } else {
            if (!Intrinsics.e(dVar, c.f74644a)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            widgetLazyItemsKt$collectAsWidgetLazyItems$5$1$1$emit$1.f74624e = 5;
            androidx.work.impl.model.e eVar2 = androidx.compose.foundation.lazy.grid.y.w;
        }
        return coroutineSingletons;
    }
}
