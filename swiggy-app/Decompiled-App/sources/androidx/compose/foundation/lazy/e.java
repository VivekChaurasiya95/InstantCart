package androidx.compose.foundation.lazy;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.o0;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3768a;
    public final /* synthetic */ d0 b;

    public /* synthetic */ e(d0 d0Var, int i2) {
        this.f3768a = i2;
        this.b = d0Var;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x02b1  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        Object next;
        Object next2;
        int i2 = this.f3768a;
        numValueOf = null;
        numValueOf = null;
        Integer numValueOf = null;
        boolean z2 = false;
        d0 d0Var = this.b;
        switch (i2) {
            case 0:
                return Integer.valueOf(d0Var.i().n);
            case 1:
                int iA = d0Var.f3759e.a();
                int iB = d0Var.f3759e.b();
                float fC = 1.0f;
                if (iA == 0) {
                    v vVar = (v) CollectionsKt.firstOrNull(d0Var.i().f4270k);
                    float f2 = vVar != null ? vVar.p : 1000;
                    int i3 = (int) (0.6f * f2);
                    int i4 = (int) (f2 * 0.8f);
                    if (iB < i3) {
                        fC = 0.0f;
                    } else if (iB <= i4) {
                        fC = kotlin.ranges.r.c((iB - i3) / (i4 - i3), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
                    }
                }
                return Float.valueOf(fC);
            case 2:
                return Boolean.valueOf(d0Var.f3759e.a() > 0 || d0Var.f3759e.b() > 0);
            case 3:
                return Boolean.valueOf(d0Var.f3759e.a() > 0);
            case 4:
                return Boolean.valueOf(d0Var.d());
            case 5:
                return Boolean.valueOf(d0Var.f3764j.a());
            case 6:
                return Boolean.valueOf(d0Var.f3759e.a() == 0);
            case 7:
                return Boolean.valueOf(d0Var.f3759e.a() == 0);
            case 8:
                return Boolean.valueOf(d0Var.f3759e.a() > 0 || d0Var.f3759e.b() > 0);
            case 9:
                v vVar2 = (v) CollectionsKt.d0(d0Var.i().f4270k);
                if (vVar2 != null) {
                    return Integer.valueOf(vVar2.f4273a);
                }
                return null;
            case 10:
                u uVarI = d0Var.i();
                z zVar = d0Var.f3759e;
                int iA2 = zVar.a();
                int iB2 = zVar.b();
                List list = uVarI.f4270k;
                List<v> list2 = list;
                int iA3 = o0.a(kotlin.collections.b0.q(list2, 10));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iA3 >= 16 ? iA3 : 16);
                for (v vVar3 : list2) {
                    linkedHashMap.put(vVar3.f4282k, Integer.valueOf(vVar3.o));
                }
                v vVar4 = (v) CollectionsKt.firstOrNull(list);
                Object obj = vVar4 != null ? vVar4.f4282k : null;
                v vVar5 = (v) CollectionsKt.firstOrNull(list);
                if (vVar5 == null || vVar5.f4273a != 0) {
                    z = false;
                } else {
                    int i5 = vVar5.o;
                    int i6 = uVarI.f4271l;
                    if (i5 < i6 + (-i6) || i5 + vVar5.p > uVarI.f4272m - uVarI.p) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
                return new in.swiggy.android.compose.search.screen.c(iA2, iB2, linkedHashMap, obj, z);
            case 11:
                return new Triple(Integer.valueOf(d0Var.f3759e.a()), Integer.valueOf(d0Var.f3759e.b()), Boolean.valueOf(d0Var.f3764j.a()));
            case 12:
                u uVarI2 = d0Var.i();
                z zVar2 = d0Var.f3759e;
                int iA4 = zVar2.a();
                int iB3 = zVar2.b();
                List<v> list3 = uVarI2.f4270k;
                int iA5 = o0.a(kotlin.collections.b0.q(list3, 10));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA5 >= 16 ? iA5 : 16);
                for (v vVar6 : list3) {
                    linkedHashMap2.put(vVar6.f4282k, Integer.valueOf(vVar6.o));
                }
                v vVar7 = (v) CollectionsKt.firstOrNull(uVarI2.f4270k);
                return new in.swiggy.android.compose.search.screen.c(iA4, iB3, linkedHashMap2, vVar7 != null ? vVar7.f4282k : null, false);
            case 13:
                d0Var.getClass();
                v vVar8 = (v) CollectionsKt.d0(d0Var.i().f4270k);
                if (vVar8 != null && vVar8.f4273a == d0Var.i().n - 1) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 14:
                v vVar9 = (v) CollectionsKt.d0(d0Var.i().f4270k);
                if (vVar9 != null) {
                    return Integer.valueOf(vVar9.f4273a);
                }
                return null;
            case 15:
                return Boolean.valueOf(d0Var.f3764j.a());
            case 16:
                return d0Var.i();
            case 17:
                return new Triple(Integer.valueOf(d0Var.f3759e.a()), Integer.valueOf(d0Var.f3759e.b()), Boolean.valueOf(d0Var.f3764j.a()));
            case 18:
                return Boolean.valueOf(d0Var.f3764j.a());
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                u uVarI3 = d0Var.i();
                uVarI3.getClass();
                List list4 = uVarI3.f4270k;
                if (!list4.isEmpty()) {
                    int i7 = uVarI3.f4271l;
                    int i8 = i7 + (-i7);
                    List list5 = list4;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list5) {
                        if (((v) obj2).o >= i8 - 1) {
                            arrayList.add(obj2);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj3 : list5) {
                            if (((v) obj3).o < i8) {
                                arrayList2.add(obj3);
                            }
                        }
                        Iterator it = arrayList2.iterator();
                        if (it.hasNext()) {
                            next = it.next();
                            if (it.hasNext()) {
                                v vVar10 = (v) next;
                                int i9 = vVar10.o + vVar10.p;
                                do {
                                    Object next3 = it.next();
                                    v vVar11 = (v) next3;
                                    int i10 = vVar11.o + vVar11.p;
                                    if (i9 < i10) {
                                        next = next3;
                                        i9 = i10;
                                    }
                                } while (it.hasNext());
                            }
                        } else {
                            next = null;
                        }
                        v vVar12 = (v) next;
                        if (vVar12 != null) {
                            numValueOf = Integer.valueOf(vVar12.f4273a);
                        }
                    } else {
                        Iterator it2 = arrayList.iterator();
                        if (it2.hasNext()) {
                            next2 = it2.next();
                            if (it2.hasNext()) {
                                int i11 = ((v) next2).o - i8;
                                do {
                                    Object next4 = it2.next();
                                    int i12 = ((v) next4).o - i8;
                                    if (i11 > i12) {
                                        next2 = next4;
                                        i11 = i12;
                                    }
                                } while (it2.hasNext());
                            }
                        } else {
                            next2 = null;
                        }
                        v vVar13 = (v) next2;
                        if (vVar13 != null) {
                            numValueOf = Integer.valueOf(vVar13.f4273a);
                        }
                    }
                }
                return Integer.valueOf(numValueOf != null ? numValueOf.intValue() : d0Var.f3759e.a());
            case 20:
                return Boolean.valueOf(d0Var.f3764j.a());
            case 21:
                return Boolean.valueOf(d0Var.f3764j.a());
            case 22:
                return new in.swiggy.android.widget.menu.filter.badge.compose.s(d0Var.f3759e.a(), d0Var.f3759e.b());
            case 23:
                u uVarI4 = d0Var.i();
                uVarI4.getClass();
                v vVarL = in.swiggy.android.widget.clustercard.di.a.l(uVarI4);
                Integer numValueOf2 = vVarL != null ? Integer.valueOf(vVarL.f4273a) : null;
                return Integer.valueOf(numValueOf2 != null ? numValueOf2.intValue() : d0Var.f3759e.a());
            case 24:
                return Boolean.valueOf(d0Var.f3764j.a());
            default:
                return Integer.valueOf(d0Var.i().n);
        }
    }
}
