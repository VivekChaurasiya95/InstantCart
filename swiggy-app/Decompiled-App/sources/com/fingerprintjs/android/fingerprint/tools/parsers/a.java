package com.fingerprintjs.android.fingerprint.tools.parsers;

import com.fingerprintjs.android.fingerprint.info_providers.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.k;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final g a(String str) {
        Iterable iterableC;
        Pair pair;
        String strSubstring;
        String strSubstring2;
        str.getClass();
        List listC = z.c("");
        k kVar = new k(str);
        if (kVar.hasNext()) {
            Object next = kVar.next();
            if (kVar.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (kVar.hasNext()) {
                    arrayList.add(kVar.next());
                }
                iterableC = arrayList;
            } else {
                iterableC = z.c(next);
            }
        } else {
            iterableC = EmptyList.f87280a;
        }
        ArrayList arrayListJ0 = CollectionsKt.j0(z.c(""), CollectionsKt.j0(iterableC, listC));
        ArrayList arrayList2 = new ArrayList(b0.q(arrayListJ0, 10));
        int i2 = 0;
        for (Object obj : arrayListJ0) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            arrayList2.add(new Pair((String) obj, Integer.valueOf(i2)));
            i2 = i3;
        }
        ArrayList arrayListS = CollectionsKt.S(CollectionsKt.J0(arrayList2, CpuInfoParserKt$parseCpuInfo$repeatedBlankLinesIndices$2.b));
        final ArrayList arrayList3 = new ArrayList();
        int i4 = 0;
        for (Object obj2 : arrayListJ0) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                a0.p();
                throw null;
            }
            if (!arrayListS.contains(Integer.valueOf(i4))) {
                arrayList3.add(obj2);
            }
            i4 = i5;
        }
        ArrayList arrayList4 = new ArrayList(b0.q(arrayList3, 10));
        int i6 = 0;
        for (Object obj3 : arrayList3) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                a0.p();
                throw null;
            }
            Integer numValueOf = Integer.valueOf(i6);
            if (!StringsKt.T((String) obj3)) {
                numValueOf = null;
            }
            arrayList4.add(numValueOf);
            i6 = i7;
        }
        ArrayList<List> arrayListJ1 = CollectionsKt.J0(CollectionsKt.S(arrayList4), new Function1<List<? extends Integer>, List<? extends String>>() { // from class: com.fingerprintjs.android.fingerprint.tools.parsers.CpuInfoParserKt$parseCpuInfo$sectionsOfLines$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj4) {
                List list = (List) obj4;
                list.getClass();
                return CollectionsKt.q0(arrayList3, new IntRange(((Number) list.get(0)).intValue() + 1, ((Number) list.get(1)).intValue() - 1, 1));
            }
        });
        ArrayList arrayList5 = new ArrayList(b0.q(arrayListJ1, 10));
        for (List list : arrayListJ1) {
            ArrayList arrayList6 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                List listSplit$default = StringsKt__StringsKt.split$default((String) it.next(), new String[]{":"}, false, 2, 2, null);
                if (listSplit$default.size() != 2) {
                    listSplit$default = null;
                }
                if (listSplit$default != null) {
                    List<String> list2 = listSplit$default;
                    ArrayList arrayList7 = new ArrayList(b0.q(list2, 10));
                    for (String str2 : list2) {
                        int length = str2.length();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= length) {
                                strSubstring = "";
                                break;
                            }
                            if (!CharsKt.c(str2.charAt(i8))) {
                                strSubstring = str2.substring(i8);
                                break;
                            }
                            i8++;
                        }
                        int length2 = strSubstring.length() - 1;
                        while (true) {
                            if (-1 >= length2) {
                                strSubstring2 = "";
                                break;
                            }
                            if (!CharsKt.c(strSubstring.charAt(length2))) {
                                strSubstring2 = strSubstring.substring(0, length2 + 1);
                                break;
                            }
                            length2--;
                        }
                        arrayList7.add(strSubstring2);
                    }
                    pair = new Pair(arrayList7.get(0), arrayList7.get(1));
                } else {
                    pair = null;
                }
                if (pair != null) {
                    arrayList6.add(pair);
                }
            }
            arrayList5.add(arrayList6);
        }
        ArrayList<List> arrayList8 = new ArrayList();
        for (Object obj4 : arrayList5) {
            if (!((List) obj4).isEmpty()) {
                arrayList8.add(obj4);
            }
        }
        ArrayList arrayList9 = new ArrayList(b0.q(arrayList8, 10));
        for (List list3 : arrayList8) {
            ArrayList arrayList10 = new ArrayList();
            boolean z = false;
            for (Object obj5 : list3) {
                if (z) {
                    arrayList10.add(obj5);
                } else if (b((Pair) obj5)) {
                    arrayList10.add(obj5);
                    z = true;
                }
            }
            arrayList9.add(arrayList10);
        }
        ArrayList<List> arrayList11 = new ArrayList();
        for (Object obj6 : arrayList9) {
            if (!((List) obj6).isEmpty()) {
                arrayList11.add(obj6);
            }
        }
        ArrayList arrayList12 = new ArrayList(b0.q(arrayList11, 10));
        for (List list4 : arrayList11) {
            ArrayList arrayList13 = new ArrayList();
            for (Object obj7 : list4) {
                if (!b((Pair) obj7)) {
                    arrayList13.add(obj7);
                }
            }
            arrayList12.add(arrayList13);
        }
        ArrayList arrayList14 = new ArrayList(b0.q(arrayList8, 10));
        for (List list5 : arrayList8) {
            ArrayList arrayList15 = new ArrayList();
            for (Object obj8 : list5) {
                if (b((Pair) obj8)) {
                    break;
                }
                arrayList15.add(obj8);
            }
            arrayList14.add(arrayList15);
        }
        ArrayList arrayList16 = new ArrayList();
        for (Object obj9 : arrayList14) {
            if (!((List) obj9).isEmpty()) {
                arrayList16.add(obj9);
            }
        }
        return new g(b0.r(arrayList16), arrayList12);
    }

    public static final boolean b(Pair pair) {
        if (Intrinsics.e(pair.f87263a, "processor")) {
            CharSequence charSequence = (CharSequence) pair.b;
            for (int i2 = 0; i2 < charSequence.length(); i2++) {
                if (Character.isDigit(charSequence.charAt(i2))) {
                }
            }
            return true;
        }
        return false;
    }
}
