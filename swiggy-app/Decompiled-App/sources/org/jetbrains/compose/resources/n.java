package org.jetbrains.compose.resources;

import androidx.compose.runtime.z2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.v;

/* JADX INFO: loaded from: classes8.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f90139a = new m();
    public static final z2 b = new z2(new v(23));

    static {
        int i2 = ResourceEnvironmentKt$getResourceEnvironment$1.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r6v0 */
    public static final o a(d dVar, l lVar) {
        i iVar;
        dVar.getClass();
        lVar.getClass();
        List listE0 = CollectionsKt.E0(dVar.b);
        h hVar = lVar.f90136a;
        j jVar = lVar.b;
        List list = listE0;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Set set = ((o) obj).f90140a;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.e((i) it.next(), hVar)) {
                        arrayList.add(obj);
                        break;
                    }
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            Set set2 = ((o) obj2).f90140a;
            if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                Iterator it2 = set2.iterator();
                while (it2.hasNext()) {
                    if (Intrinsics.e((i) it2.next(), jVar)) {
                        arrayList2.add(obj2);
                        break;
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = new ArrayList();
            for (Object obj3 : arrayList) {
                Set set3 = ((o) obj3).f90140a;
                if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                    Iterator it3 = set3.iterator();
                    do {
                        if (it3.hasNext()) {
                        }
                    } while (!(((i) it3.next()) instanceof j));
                }
                arrayList2.add(obj3);
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = new ArrayList();
                for (Object obj4 : list) {
                    Set set4 = ((o) obj4).f90140a;
                    if (!(set4 instanceof Collection) || !set4.isEmpty()) {
                        Iterator it4 = set4.iterator();
                        do {
                            if (it4.hasNext()) {
                                iVar = (i) it4.next();
                                if (iVar instanceof h) {
                                    break;
                                }
                            }
                        } while (!(iVar instanceof j));
                    }
                    arrayList2.add(obj4);
                }
            }
        }
        if (arrayList2.size() == 1) {
            return (o) CollectionsKt.U(arrayList2);
        }
        ThemeQualifier themeQualifier = lVar.f90137c;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj5 : arrayList2) {
            Set set5 = ((o) obj5).f90140a;
            if (!(set5 instanceof Collection) || !set5.isEmpty()) {
                Iterator it5 = set5.iterator();
                while (it5.hasNext()) {
                    if (Intrinsics.e((i) it5.next(), themeQualifier)) {
                        arrayList3.add(obj5);
                        break;
                    }
                }
            }
        }
        if (arrayList3.isEmpty()) {
            arrayList3 = new ArrayList();
            for (Object obj6 : arrayList2) {
                Set set6 = ((o) obj6).f90140a;
                if (!(set6 instanceof Collection) || !set6.isEmpty()) {
                    Iterator it6 = set6.iterator();
                    do {
                        if (it6.hasNext()) {
                        }
                    } while (((i) it6.next()).getClass() != themeQualifier.getClass());
                }
                arrayList3.add(obj6);
            }
        }
        if (arrayList3.size() == 1) {
            return (o) CollectionsKt.U(arrayList3);
        }
        DensityQualifier densityQualifier = lVar.f90138d;
        EmptyList emptyList = EmptyList.f87280a;
        kotlin.enums.a entries = DensityQualifier.getEntries();
        ArrayList arrayList4 = new ArrayList();
        for (Object obj7 : entries) {
            if (((DensityQualifier) obj7).getDpi() >= densityQualifier.getDpi()) {
                arrayList4.add(obj7);
            }
        }
        ?? arrayList5 = emptyList;
        for (DensityQualifier densityQualifier2 : CollectionsKt.s0(new in.swiggy.koordinates.addressDefaulting.impl.c(4), arrayList4)) {
            ArrayList arrayList6 = new ArrayList();
            for (Object obj8 : arrayList3) {
                Set set7 = ((o) obj8).f90140a;
                if (!(set7 instanceof Collection) || !set7.isEmpty()) {
                    Iterator it7 = set7.iterator();
                    while (it7.hasNext()) {
                        if (((i) it7.next()) == densityQualifier2) {
                            arrayList6.add(obj8);
                            break;
                        }
                    }
                }
            }
            if (!arrayList6.isEmpty()) {
                arrayList5 = arrayList6;
                break;
            }
            arrayList5 = arrayList6;
        }
        if (((Collection) arrayList5).isEmpty()) {
            ArrayList arrayListH0 = CollectionsKt.h0(DensityQualifier.getEntries(), DensityQualifier.LDPI);
            ArrayList arrayList7 = new ArrayList();
            for (Object obj9 : arrayListH0) {
                if (((DensityQualifier) obj9).getDpi() < densityQualifier.getDpi()) {
                    arrayList7.add(obj9);
                }
            }
            arrayList5 = arrayList5;
            for (DensityQualifier densityQualifier3 : CollectionsKt.s0(new in.swiggy.koordinates.addressDefaulting.impl.c(5), arrayList7)) {
                ArrayList arrayList8 = new ArrayList();
                for (Object obj10 : arrayList3) {
                    Set set8 = ((o) obj10).f90140a;
                    if (!(set8 instanceof Collection) || !set8.isEmpty()) {
                        Iterator it8 = set8.iterator();
                        while (it8.hasNext()) {
                            if (((i) it8.next()) == densityQualifier3) {
                                arrayList8.add(obj10);
                                break;
                            }
                        }
                    }
                }
                if (!arrayList8.isEmpty()) {
                    arrayList5 = arrayList8;
                    break;
                }
                arrayList5 = arrayList8;
            }
            if (((Collection) arrayList5).isEmpty()) {
                arrayList5 = new ArrayList();
                for (Object obj11 : arrayList3) {
                    Set set9 = ((o) obj11).f90140a;
                    if (!(set9 instanceof Collection) || !set9.isEmpty()) {
                        Iterator it9 = set9.iterator();
                        do {
                            if (it9.hasNext()) {
                            }
                        } while (!(((i) it9.next()) instanceof DensityQualifier));
                    }
                    arrayList5.add(obj11);
                }
                if (arrayList5.isEmpty()) {
                    arrayList5 = new ArrayList();
                    for (Object obj12 : arrayList3) {
                        Set set10 = ((o) obj12).f90140a;
                        if (!(set10 instanceof Collection) || !set10.isEmpty()) {
                            Iterator it10 = set10.iterator();
                            while (it10.hasNext()) {
                                if (((i) it10.next()) == DensityQualifier.LDPI) {
                                    arrayList5.add(obj12);
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
        if (arrayList5.size() == 1) {
            return (o) CollectionsKt.U(arrayList5);
        }
        boolean zIsEmpty = arrayList5.isEmpty();
        String str = dVar.f90127a;
        if (zIsEmpty) {
            in.swiggy.android.widget.dish.compose.factory.d.h(str, "Resource with ID='", "' not found");
            return null;
        }
        throw new IllegalStateException(("Resource with ID='" + str + "' has more than one file: " + CollectionsKt.b0((Iterable) arrayList5, null, null, null, new kotlinx.datetime.internal.format.parser.k(4), 31)).toString());
    }
}
