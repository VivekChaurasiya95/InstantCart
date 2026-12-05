package in.swiggy.android.widget.rig.compose;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes8.dex */
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f77426a;
    public final LinkedHashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f77427c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public RigToingScrollDirection f77428d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer f77429e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f77430f;

    public a1(List list) {
        list.getClass();
        List list2 = list;
        int iA = kotlin.collections.o0.a(kotlin.collections.b0.q(list2, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (Object obj : list2) {
            linkedHashMap.put(Integer.valueOf(((j1) obj).b), obj);
        }
        this.f77426a = linkedHashMap;
        this.b = new LinkedHashMap();
        this.f77427c = new LinkedHashMap();
    }

    public final void a(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            j1 j1Var = (j1) it.next();
            this.b.put(j1Var.f77623a, Integer.valueOf(j1Var.b));
            this.f77427c.remove(j1Var.f77623a);
        }
    }

    public final void b(long j2, List list) {
        Integer numValueOf;
        Integer numValueOf2;
        int iIntValue;
        List list2 = list;
        Iterator it = list2.iterator();
        if (it.hasNext()) {
            numValueOf = Integer.valueOf(((j1) it.next()).b);
            while (it.hasNext()) {
                Integer numValueOf3 = Integer.valueOf(((j1) it.next()).b);
                if (numValueOf.compareTo(numValueOf3) > 0) {
                    numValueOf = numValueOf3;
                }
            }
        } else {
            numValueOf = null;
        }
        Iterator it2 = list2.iterator();
        if (it2.hasNext()) {
            numValueOf2 = Integer.valueOf(((j1) it2.next()).b);
            while (it2.hasNext()) {
                Integer numValueOf4 = Integer.valueOf(((j1) it2.next()).b);
                if (numValueOf2.compareTo(numValueOf4) < 0) {
                    numValueOf2 = numValueOf4;
                }
            }
        } else {
            numValueOf2 = null;
        }
        Integer num = (Integer) CollectionsKt.g0(kotlin.collections.x.v(new Integer[]{this.f77429e, numValueOf}));
        if (num == null) {
            return;
        }
        int iIntValue2 = num.intValue();
        Integer num2 = (Integer) CollectionsKt.e0(kotlin.collections.x.v(new Integer[]{this.f77430f, numValueOf2}));
        if (num2 == null || iIntValue2 > (iIntValue = num2.intValue())) {
            return;
        }
        while (true) {
            j1 j1Var = (j1) this.f77426a.get(Integer.valueOf(iIntValue2));
            if (j1Var != null) {
                String str = j1Var.f77623a;
                LinkedHashMap linkedHashMap = this.f77427c;
                c1 c1Var = (c1) linkedHashMap.get(str);
                if (c1Var == null) {
                    linkedHashMap.put(str, new c1(j1Var, j2, null));
                } else {
                    linkedHashMap.put(str, new c1(c1Var.f77435a, c1Var.b, Long.valueOf(j2)));
                }
            }
            if (iIntValue2 == iIntValue) {
                return;
            } else {
                iIntValue2++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0094  */
    /* JADX WARN: Code duplicated, block: B:41:0x0098  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a0  */
    public final List c(List list, RigToingVisibilityPhase rigToingVisibilityPhase, long j2) {
        List list2;
        Integer numValueOf;
        RigToingScrollDirection rigToingScrollDirection;
        Integer num;
        list.getClass();
        rigToingVisibilityPhase.getClass();
        boolean zIsEmpty = list.isEmpty();
        LinkedHashMap linkedHashMap = this.b;
        Integer num2 = null;
        LinkedHashMap linkedHashMap2 = this.f77427c;
        if (!zIsEmpty) {
            List list3 = list;
            Iterator it = list3.iterator();
            if (!it.hasNext()) {
                retrofit2.b.a();
                return null;
            }
            int i2 = ((j1) it.next()).b;
            while (it.hasNext()) {
                int i3 = ((j1) it.next()).b;
                if (i2 > i3) {
                    i2 = i3;
                }
            }
            Iterator it2 = list3.iterator();
            if (!it2.hasNext()) {
                retrofit2.b.a();
                return null;
            }
            int i4 = ((j1) it2.next()).b;
            while (it2.hasNext()) {
                int i5 = ((j1) it2.next()).b;
                if (i4 < i5) {
                    i4 = i5;
                }
            }
            RigToingScrollDirection rigToingScrollDirection2 = this.f77428d;
            if (rigToingScrollDirection2 == null) {
                Integer num3 = this.f77429e;
                rigToingScrollDirection = (num3 != null ? num3.intValue() : -1) <= i2 ? RigToingScrollDirection.TOWARD_END : RigToingScrollDirection.TOWARD_START;
            } else {
                RigToingScrollDirection rigToingScrollDirection3 = RigToingScrollDirection.TOWARD_START;
                if (rigToingScrollDirection2 == rigToingScrollDirection3) {
                    Integer num4 = this.f77430f;
                    if ((num4 != null ? num4.intValue() : -1) < i4) {
                        rigToingScrollDirection = RigToingScrollDirection.TOWARD_END;
                    } else if (this.f77428d != RigToingScrollDirection.TOWARD_END) {
                        rigToingScrollDirection = this.f77428d;
                    } else {
                        num = this.f77429e;
                        if ((num != null ? num.intValue() : -1) > i2) {
                            rigToingScrollDirection = rigToingScrollDirection3;
                        } else {
                            rigToingScrollDirection = this.f77428d;
                        }
                    }
                } else if (this.f77428d != RigToingScrollDirection.TOWARD_END) {
                    rigToingScrollDirection = this.f77428d;
                } else {
                    num = this.f77429e;
                    if ((num != null ? num.intValue() : -1) > i2) {
                        rigToingScrollDirection = rigToingScrollDirection3;
                    } else {
                        rigToingScrollDirection = this.f77428d;
                    }
                }
            }
            RigToingScrollDirection rigToingScrollDirection4 = this.f77428d;
            if (rigToingScrollDirection != rigToingScrollDirection4) {
                this.f77428d = rigToingScrollDirection;
                if (rigToingScrollDirection4 != null && rigToingScrollDirection != null) {
                    Iterator it3 = linkedHashMap.entrySet().iterator();
                    while (it3.hasNext()) {
                        int iIntValue = ((Number) ((Map.Entry) it3.next()).getValue()).intValue();
                        int i6 = z0.b[rigToingScrollDirection.ordinal()];
                        if (i6 != 1) {
                            if (i6 != 2) {
                                androidx.work.impl.model.p.j();
                                return null;
                            }
                            if (iIntValue <= i2) {
                                it3.remove();
                            }
                        } else if (iIntValue >= i4) {
                            it3.remove();
                        }
                    }
                    linkedHashMap2.clear();
                }
            }
        }
        int i7 = z0.f77928a[rigToingVisibilityPhase.ordinal()];
        if (i7 == 1) {
            linkedHashMap2.clear();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (!linkedHashMap.containsKey(((j1) obj).f77623a)) {
                    arrayList.add(obj);
                }
            }
            a(arrayList);
            list2 = arrayList;
        } else if (i7 != 2) {
            int i8 = 3;
            if (i7 != 3) {
                androidx.work.impl.model.p.j();
                return null;
            }
            b(j2, list);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : list) {
                if (!linkedHashMap.containsKey(((j1) obj2).f77623a)) {
                    arrayList2.add(obj2);
                }
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                linkedHashSet.add(((j1) it4.next()).f77623a);
            }
            ArrayList arrayListJ0 = CollectionsKt.j0(kotlin.sequences.s.o(new kotlin.sequences.i(new kotlin.sequences.i(kotlin.sequences.s.l(kotlin.sequences.s.f(CollectionsKt.L(linkedHashMap2.values()), new h(this, 14)), new p0(i8)), false, new RigToingFullVisibilityTracker$update$result$livedLongEnough$3(1, this, a1.class, "wasSent", "wasSent(Lin/swiggy/android/widget/rig/compose/RigToingVisibleOccurrence;)Z", 0)), false, new h(linkedHashSet, 15))), arrayList2);
            a(arrayListJ0);
            linkedHashMap2.clear();
            list2 = arrayListJ0;
        } else {
            b(j2, list);
            list2 = EmptyList.f87280a;
        }
        List list4 = list;
        Iterator it5 = list4.iterator();
        if (it5.hasNext()) {
            numValueOf = Integer.valueOf(((j1) it5.next()).b);
            while (it5.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((j1) it5.next()).b);
                if (numValueOf.compareTo(numValueOf2) > 0) {
                    numValueOf = numValueOf2;
                }
            }
        } else {
            numValueOf = null;
        }
        this.f77429e = numValueOf;
        Iterator it6 = list4.iterator();
        if (it6.hasNext()) {
            Integer numValueOf3 = Integer.valueOf(((j1) it6.next()).b);
            loop5: while (true) {
                num2 = numValueOf3;
                do {
                    if (!it6.hasNext()) {
                        break loop5;
                    }
                    numValueOf3 = Integer.valueOf(((j1) it6.next()).b);
                } while (num2.compareTo(numValueOf3) >= 0);
            }
        }
        this.f77430f = num2;
        return list2;
    }
}
