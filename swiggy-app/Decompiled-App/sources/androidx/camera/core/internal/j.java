package androidx.camera.core.internal;

import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.b0;
import androidx.camera.core.g0;
import androidx.camera.core.i0;
import androidx.camera.core.impl.p0;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.w1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1677a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f1679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f1680e;

    public j(u uVar, Size size) {
        Rational rational;
        this.f1678c = uVar;
        this.f1677a = uVar.a();
        this.b = uVar.c();
        if (size != null) {
            rational = new Rational(size.getWidth(), size.getHeight());
        } else {
            List listE = uVar.e(256);
            if (listE.isEmpty()) {
                rational = null;
            } else {
                Size size2 = (Size) Collections.max(listE, new androidx.camera.core.impl.utils.d(false));
                rational = new Rational(size2.getWidth(), size2.getHeight());
            }
        }
        this.f1679d = rational;
        this.f1680e = new k(uVar, rational);
    }

    public static ArrayList a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(androidx.camera.core.impl.utils.b.f1547a);
        arrayList2.add(androidx.camera.core.impl.utils.b.f1548c);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Size size = (Size) it.next();
            Rational rational = new Rational(size.getWidth(), size.getHeight());
            if (!arrayList2.contains(rational)) {
                Iterator it2 = arrayList2.iterator();
                do {
                    if (!it2.hasNext()) {
                        arrayList2.add(rational);
                        break;
                    }
                } while (!androidx.camera.core.impl.utils.b.a((Rational) it2.next(), size));
            }
        }
        return arrayList2;
    }

    public static Rational c(int i2, boolean z) {
        if (i2 == -1) {
            return null;
        }
        if (i2 == 0) {
            return z ? androidx.camera.core.impl.utils.b.f1547a : androidx.camera.core.impl.utils.b.b;
        }
        if (i2 == 1) {
            return z ? androidx.camera.core.impl.utils.b.f1548c : androidx.camera.core.impl.utils.b.f1549d;
        }
        in.swiggy.android.instamart_widgets.di.b.u("SupportedOutputSizesCollector", "Undefined target aspect ratio: " + i2);
        return null;
    }

    public static HashMap d(ArrayList arrayList) {
        HashMap map = new HashMap();
        Iterator it = a(arrayList).iterator();
        while (it.hasNext()) {
            map.put((Rational) it.next(), new ArrayList());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Size size = (Size) it2.next();
            for (Rational rational : map.keySet()) {
                if (androidx.camera.core.impl.utils.b.a(rational, size)) {
                    ((List) map.get(rational)).add(size);
                }
            }
        }
        return map;
    }

    public static void e(List list, Size size, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int size2 = list.size() - 1; size2 >= 0; size2--) {
            Size size3 = (Size) list.get(size2);
            if (size3.getWidth() >= size.getWidth() && size3.getHeight() >= size.getHeight()) {
                break;
            }
            arrayList.add(0, size3);
        }
        list.removeAll(arrayList);
        Collections.reverse(list);
        if (z) {
            list.addAll(arrayList);
        }
    }

    public static void f(List list, Size size, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            Size size2 = (Size) list.get(i2);
            if (size2.getWidth() <= size.getWidth() && size2.getHeight() <= size.getHeight()) {
                break;
            }
            arrayList.add(0, size2);
        }
        list.removeAll(arrayList);
        if (z) {
            list.addAll(arrayList);
        }
    }

    /* JADX WARN: Code duplicated, block: B:175:0x0115 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x0204 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:189:0x01f2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x016f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x016d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:? A[LOOP:5: B:63:0x015b->B:193:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:48:0x0100  */
    /* JADX WARN: Code duplicated, block: B:57:0x0134  */
    /* JADX WARN: Code duplicated, block: B:59:0x013c  */
    /* JADX WARN: Code duplicated, block: B:60:0x014d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0153  */
    /* JADX WARN: Code duplicated, block: B:65:0x0161  */
    /* JADX WARN: Code duplicated, block: B:69:0x017e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0181  */
    /* JADX WARN: Code duplicated, block: B:74:0x0196  */
    /* JADX WARN: Code duplicated, block: B:76:0x019b  */
    /* JADX WARN: Code duplicated, block: B:78:0x019f  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b3 A[LOOP:2: B:81:0x01ad->B:83:0x01b3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:94:0x0209  */
    public ArrayList b(w1 w1Var) {
        Size[] sizeArr;
        Size size;
        Size size2;
        androidx.camera.core.impl.c cVar;
        Size sizeC;
        Rational rational;
        Iterator it;
        Rational rational2;
        ArrayList arrayList;
        HashMap mapD;
        Iterator it2;
        Iterator it3;
        u uVar = (u) this.f1678c;
        p0 p0Var = (p0) w1Var;
        List list = (List) p0Var.i(p0.u0, null);
        ArrayList arrayList2 = list != null ? new ArrayList(list) : null;
        if (arrayList2 != null) {
            return arrayList2;
        }
        androidx.camera.core.resolutionselector.b bVar = (androidx.camera.core.resolutionselector.b) p0Var.i(p0.t0, null);
        List list2 = (List) p0Var.i(p0.s0, null);
        int iL = w1Var.l();
        if (list2 == null) {
            sizeArr = null;
            break;
        }
        Iterator it4 = list2.iterator();
        while (true) {
            if (!it4.hasNext()) {
                sizeArr = null;
                break;
            }
            Pair pair = (Pair) it4.next();
            if (((Integer) pair.first).intValue() == iL) {
                sizeArr = (Size[]) pair.second;
                break;
            }
        }
        List listAsList = sizeArr == null ? null : Arrays.asList(sizeArr);
        if (listAsList == null) {
            listAsList = uVar.e(iL);
        }
        ArrayList arrayList3 = new ArrayList(listAsList);
        Collections.sort(arrayList3, new androidx.camera.core.impl.utils.d(true));
        if (arrayList3.isEmpty()) {
            in.swiggy.android.instamart_widgets.di.b.h0("SupportedOutputSizesCollector", "The retrieved supported resolutions from camera info internal is empty. Format is " + iL + CLConstants.DOT_SALT_DELIMETER);
        }
        if (bVar != null) {
            Size size3 = (Size) ((p0) w1Var).i(p0.r0, null);
            int iO = p0Var.o();
            if (!((Boolean) w1Var.i(w1.E0, Boolean.FALSE)).booleanValue()) {
                w1Var.l();
            }
            androidx.camera.core.resolutionselector.b bVar2 = (androidx.camera.core.resolutionselector.b) p0Var.e(p0.t0);
            Rational rational3 = (Rational) this.f1679d;
            int i2 = this.f1677a;
            int i3 = this.b;
            androidx.camera.core.resolutionselector.a aVar = bVar2.f1873a;
            HashMap mapD2 = d(arrayList3);
            boolean z = rational3 == null || rational3.getNumerator() >= rational3.getDenominator();
            aVar.getClass();
            Rational rationalC = c(0, z);
            ArrayList<Rational> arrayList4 = new ArrayList(mapD2.keySet());
            Collections.sort(arrayList4, new androidx.camera.core.impl.utils.a(rationalC, rational3));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Rational rational4 : arrayList4) {
                linkedHashMap.put(rational4, (List) mapD2.get(rational4));
            }
            if (size3 != null) {
                Size size4 = androidx.camera.core.internal.utils.b.f1684a;
                int height = size3.getHeight() * size3.getWidth();
                Iterator it5 = linkedHashMap.keySet().iterator();
                while (it5.hasNext()) {
                    List<Size> list3 = (List) linkedHashMap.get((Rational) it5.next());
                    ArrayList arrayList5 = new ArrayList();
                    for (Size size5 : list3) {
                        if (androidx.camera.core.internal.utils.b.a(size5) <= height) {
                            arrayList5.add(size5);
                        }
                    }
                    list3.clear();
                    list3.addAll(arrayList5);
                }
            }
            androidx.camera.core.resolutionselector.c cVar2 = bVar2.b;
            if (cVar2 != null) {
                Iterator it6 = linkedHashMap.keySet().iterator();
                while (it6.hasNext()) {
                    List list4 = (List) linkedHashMap.get((Rational) it6.next());
                    if (!list4.isEmpty()) {
                        int i4 = cVar2.b;
                        if (cVar2 != androidx.camera.core.resolutionselector.c.f1875c) {
                            Size size6 = cVar2.f1876a;
                            if (i4 == 0) {
                                boolean zContains = list4.contains(size6);
                                list4.clear();
                                if (zContains) {
                                    list4.add(size6);
                                }
                            } else if (i4 == 1) {
                                e(list4, size6, true);
                            } else if (i4 == 2) {
                                e(list4, size6, false);
                            } else if (i4 == 3) {
                                f(list4, size6, true);
                            } else if (i4 == 4) {
                                f(list4, size6, false);
                            }
                        }
                    }
                }
            }
            ArrayList arrayList6 = new ArrayList();
            Iterator it7 = linkedHashMap.values().iterator();
            while (it7.hasNext()) {
                for (Size size7 : (List) it7.next()) {
                    if (!arrayList6.contains(size7)) {
                        arrayList6.add(size7);
                    }
                }
            }
            b0 b0Var = bVar2.f1874c;
            if (b0Var == null) {
                return arrayList6;
            }
            in.swiggy.android.accounts.utils.b.s(in.swiggy.android.accounts.utils.b.E(iO), i2, i3 == 1);
            ArrayList arrayList7 = new ArrayList(arrayList6);
            Size size8 = (Size) b0Var.b;
            g0 g0Var = i0.u;
            ArrayList arrayList8 = new ArrayList(arrayList7);
            if (arrayList8.contains(size8)) {
                arrayList8.remove(size8);
                arrayList8.add(0, size8);
            }
            if (arrayList6.containsAll(arrayList8)) {
                return arrayList8;
            }
            com.google.gson.internal.c.t("The returned sizes list of the resolution filter must be a subset of the provided sizes list.");
            return null;
        }
        k kVar = (k) this.f1680e;
        kVar.getClass();
        if (arrayList3.isEmpty()) {
            return arrayList3;
        }
        ArrayList<Size> arrayList9 = new ArrayList(arrayList3);
        Collections.sort(arrayList9, new androidx.camera.core.impl.utils.d(true));
        ArrayList arrayList10 = new ArrayList();
        p0 p0Var2 = (p0) w1Var;
        Size size9 = (Size) p0Var2.i(p0.r0, null);
        Size size10 = (Size) arrayList9.get(0);
        if (size9 == null) {
            size = size10;
        } else if (androidx.camera.core.internal.utils.b.a(size10) < size9.getHeight() * size9.getWidth()) {
            size = size10;
        } else {
            size = size9;
        }
        Size sizeC2 = kVar.c(p0Var2);
        Size size11 = androidx.camera.core.internal.utils.b.b;
        int iA = androidx.camera.core.internal.utils.b.a(size11);
        if (androidx.camera.core.internal.utils.b.a(size) >= iA) {
            if (sizeC2 != null) {
                if (sizeC2.getHeight() * sizeC2.getWidth() < iA) {
                    size2 = sizeC2;
                }
            }
            for (Size size12 : arrayList9) {
                if (androidx.camera.core.internal.utils.b.a(size12) <= size.getHeight() * size.getWidth()) {
                    if (size12.getHeight() * size12.getWidth() < androidx.camera.core.internal.utils.b.a(size2) && !arrayList10.contains(size12)) {
                        arrayList10.add(size12);
                    }
                }
            }
            if (!arrayList10.isEmpty()) {
                com.google.android.exoplayer2.extractor.mp3.d.h("All supported output sizes are filtered out according to current resolution selection settings. \nminSize = ", size2, "\nmaxSize = ", size, "\ninitial size list: ", arrayList9);
                return null;
            }
            cVar = p0.k0;
            if (p0Var2.c(cVar)) {
                rational = c(((Integer) p0Var2.e(cVar)).intValue(), kVar.f1682c);
            } else {
                sizeC = kVar.c(p0Var2);
                if (sizeC != null) {
                    it = a(arrayList10).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            rational = new Rational(sizeC.getWidth(), sizeC.getHeight());
                            break;
                        }
                        rational2 = (Rational) it.next();
                        if (androidx.camera.core.impl.utils.b.a(rational2, sizeC)) {
                            rational = rational2;
                            break;
                        }
                    }
                } else {
                    rational = null;
                }
            }
            if (sizeC2 == null) {
                sizeC2 = (Size) p0Var2.i(p0.q0, null);
            }
            arrayList = new ArrayList();
            new HashMap();
            if (rational == null) {
                arrayList.addAll(arrayList10);
                if (sizeC2 != null) {
                    e(arrayList, sizeC2, true);
                    return arrayList;
                }
            } else {
                mapD = d(arrayList10);
                if (sizeC2 != null) {
                    it3 = mapD.keySet().iterator();
                    while (it3.hasNext()) {
                        e((List) mapD.get((Rational) it3.next()), sizeC2, true);
                    }
                }
                ArrayList arrayList11 = new ArrayList(mapD.keySet());
                Collections.sort(arrayList11, new androidx.camera.core.impl.utils.a(rational, (Rational) kVar.f1683d));
                it2 = arrayList11.iterator();
                while (it2.hasNext()) {
                    for (Size size13 : (List) mapD.get((Rational) it2.next())) {
                        if (!arrayList.contains(size13)) {
                            arrayList.add(size13);
                        }
                    }
                }
            }
            return arrayList;
        }
        size11 = androidx.camera.core.internal.utils.b.f1684a;
        size2 = size11;
        while (r2.hasNext()) {
            if (androidx.camera.core.internal.utils.b.a(size12) <= size.getHeight() * size.getWidth()) {
                if (size12.getHeight() * size12.getWidth() < androidx.camera.core.internal.utils.b.a(size2)) {
                }
            }
        }
        if (!arrayList10.isEmpty()) {
            com.google.android.exoplayer2.extractor.mp3.d.h("All supported output sizes are filtered out according to current resolution selection settings. \nminSize = ", size2, "\nmaxSize = ", size, "\ninitial size list: ", arrayList9);
            return null;
        }
        cVar = p0.k0;
        if (p0Var2.c(cVar)) {
            rational = c(((Integer) p0Var2.e(cVar)).intValue(), kVar.f1682c);
        } else {
            sizeC = kVar.c(p0Var2);
            if (sizeC != null) {
                it = a(arrayList10).iterator();
                while (true) {
                    if (it.hasNext()) {
                        rational = new Rational(sizeC.getWidth(), sizeC.getHeight());
                        break;
                    }
                    rational2 = (Rational) it.next();
                    if (androidx.camera.core.impl.utils.b.a(rational2, sizeC)) {
                        rational = rational2;
                        break;
                    }
                }
            } else {
                rational = null;
            }
        }
        if (sizeC2 == null) {
            sizeC2 = (Size) p0Var2.i(p0.q0, null);
        }
        arrayList = new ArrayList();
        new HashMap();
        if (rational == null) {
            arrayList.addAll(arrayList10);
            if (sizeC2 != null) {
                e(arrayList, sizeC2, true);
                return arrayList;
            }
        } else {
            mapD = d(arrayList10);
            if (sizeC2 != null) {
                it3 = mapD.keySet().iterator();
                while (it3.hasNext()) {
                    e((List) mapD.get((Rational) it3.next()), sizeC2, true);
                }
            }
            ArrayList arrayList12 = new ArrayList(mapD.keySet());
            Collections.sort(arrayList12, new androidx.camera.core.impl.utils.a(rational, (Rational) kVar.f1683d));
            it2 = arrayList12.iterator();
            while (it2.hasNext()) {
                while (r1.hasNext()) {
                    if (!arrayList.contains(size13)) {
                        arrayList.add(size13);
                    }
                }
            }
        }
        return arrayList;
    }

    public j(int i2) {
        switch (i2) {
            case 2:
                this.f1678c = new com.google.android.material.internal.l();
                break;
        }
    }
}
