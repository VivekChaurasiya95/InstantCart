package okio;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.internal.j1;
import kotlinx.serialization.internal.m1;
import kotlinx.serialization.internal.r1;
import kotlinx.serialization.internal.s1;
import kotlinx.serialization.internal.y0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b0 {
    public static void a(long j2, f fVar, int i2, ArrayList arrayList, int i3, int i4, ArrayList arrayList2) {
        int i5;
        int i6;
        ArrayList arrayList3;
        long j3;
        int i7;
        int i8 = i2;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i3 >= i4) {
            com.google.gson.internal.c.t("Failed requirement.");
            return;
        }
        for (int i9 = i3; i9 < i4; i9++) {
            if (((ByteString) arrayList4.get(i9)).e() < i8) {
                com.google.gson.internal.c.t("Failed requirement.");
                return;
            }
        }
        ByteString byteString = (ByteString) arrayList.get(i3);
        ByteString byteString2 = (ByteString) arrayList4.get(i4 - 1);
        if (i8 == byteString.e()) {
            int iIntValue = ((Number) arrayList5.get(i3)).intValue();
            int i10 = i3 + 1;
            ByteString byteString3 = (ByteString) arrayList4.get(i10);
            i5 = i10;
            i6 = iIntValue;
            byteString = byteString3;
        } else {
            i5 = i3;
            i6 = -1;
        }
        if (byteString.j(i8) == byteString2.j(i8)) {
            int iMin = Math.min(byteString.e(), byteString2.e());
            int i11 = 0;
            for (int i12 = i8; i12 < iMin && byteString.j(i12) == byteString2.j(i12); i12++) {
                i11++;
            }
            long j4 = (fVar.b / 4) + j2 + 2 + ((long) i11) + 1;
            fVar.b0(-i11);
            fVar.b0(i6);
            int i13 = i8 + i11;
            while (i8 < i13) {
                fVar.b0(byteString.j(i8) & 255);
                i8++;
            }
            if (i5 + 1 == i4) {
                if (i13 == ((ByteString) arrayList4.get(i5)).e()) {
                    fVar.b0(((Number) arrayList5.get(i5)).intValue());
                    return;
                } else {
                    defpackage.e.f("Check failed.");
                    return;
                }
            }
            f fVar2 = new f();
            fVar.b0(((int) ((fVar2.b / 4) + j4)) * (-1));
            a(j4, fVar2, i13, arrayList4, i5, i4, arrayList5);
            fVar.T(fVar2);
            return;
        }
        int i14 = 1;
        for (int i15 = i5 + 1; i15 < i4; i15++) {
            if (((ByteString) arrayList4.get(i15 - 1)).j(i8) != ((ByteString) arrayList4.get(i15)).j(i8)) {
                i14++;
            }
        }
        long j5 = (fVar.b / 4) + j2 + 2 + ((long) (i14 * 2));
        fVar.b0(i14);
        fVar.b0(i6);
        for (int i16 = i5; i16 < i4; i16++) {
            int iJ = ((ByteString) arrayList4.get(i16)).j(i8);
            if (i16 == i5 || iJ != ((ByteString) arrayList4.get(i16 - 1)).j(i8)) {
                fVar.b0(iJ & 255);
            }
        }
        f fVar3 = new f();
        int i17 = i5;
        while (i17 < i4) {
            byte bJ = ((ByteString) arrayList4.get(i17)).j(i8);
            int i18 = i17 + 1;
            int i19 = i18;
            while (true) {
                if (i19 >= i4) {
                    i19 = i4;
                    break;
                } else if (bJ != ((ByteString) arrayList4.get(i19)).j(i8)) {
                    break;
                } else {
                    i19++;
                }
            }
            if (i18 == i19 && i8 + 1 == ((ByteString) arrayList4.get(i17)).e()) {
                fVar.b0(((Number) arrayList5.get(i17)).intValue());
                arrayList3 = arrayList5;
                j3 = j5;
                i7 = i19;
            } else {
                fVar.b0(((int) ((fVar3.b / 4) + j5)) * (-1));
                arrayList3 = arrayList5;
                j3 = j5;
                i7 = i19;
                a(j3, fVar3, i8 + 1, arrayList, i17, i7, arrayList3);
                arrayList4 = arrayList;
            }
            j5 = j3;
            i17 = i7;
            arrayList5 = arrayList3;
        }
        fVar.T(fVar3);
    }

    public static final KSerializer b(com.google.android.gms.common.api.internal.e0 e0Var, kotlin.jvm.internal.f fVar) {
        e0Var.getClass();
        KSerializer kSerializerB = e0Var.b(fVar, EmptyList.f87280a);
        return kSerializerB == null ? new kotlinx.serialization.d(fVar) : kSerializerB;
    }

    public static final KSerializer c(com.google.android.gms.common.api.internal.e0 e0Var, kotlin.jvm.internal.f fVar) {
        e0Var.getClass();
        KSerializer kSerializerB = e0Var.b(fVar, EmptyList.f87280a);
        if (kSerializerB != null) {
            return kSerializerB;
        }
        throw new SerializationException(j1.f(fVar));
    }

    public static c0 d(ByteString... byteStringArr) {
        if (byteStringArr.length == 0) {
            return new c0(new ByteString[0], new int[]{0, -1});
        }
        ArrayList arrayListT = kotlin.collections.x.T(byteStringArr);
        kotlin.collections.e0.s(arrayListT);
        int size = arrayListT.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(-1);
        }
        int length = byteStringArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            arrayList.set(kotlin.collections.a0.f(arrayListT, byteStringArr[i3]), Integer.valueOf(i4));
            i3++;
            i4++;
        }
        if (((ByteString) arrayListT.get(0)).e() <= 0) {
            com.google.gson.internal.c.t("the empty byte string is not a supported option");
            return null;
        }
        int i5 = 0;
        while (i5 < arrayListT.size()) {
            ByteString byteString = (ByteString) arrayListT.get(i5);
            int i6 = i5 + 1;
            int i7 = i6;
            while (i7 < arrayListT.size()) {
                ByteString byteString2 = (ByteString) arrayListT.get(i7);
                byteString2.getClass();
                byteString.getClass();
                if (!byteString2.m(0, byteString.e(), byteString)) {
                    break;
                }
                if (byteString2.e() == byteString.e()) {
                    kotlinx.io.a.x(byteString2, "duplicate option: ");
                    return null;
                }
                if (((Number) arrayList.get(i7)).intValue() > ((Number) arrayList.get(i5)).intValue()) {
                    arrayListT.remove(i7);
                    ((Number) arrayList.remove(i7)).intValue();
                } else {
                    i7++;
                }
            }
            i5 = i6;
        }
        f fVar = new f();
        a(0L, fVar, 0, arrayListT, 0, arrayListT.size(), arrayList);
        int i8 = (int) (fVar.b / 4);
        int[] iArr = new int[i8];
        for (int i9 = 0; i9 < i8; i9++) {
            iArr[i9] = fVar.readInt();
        }
        return new c0((ByteString[]) Arrays.copyOf(byteStringArr, byteStringArr.length), iArr);
    }

    public static final KSerializer e(kotlin.reflect.c cVar, ArrayList arrayList, Function0 function0) {
        KSerializer eVar;
        KSerializer s1Var;
        cVar.getClass();
        if (cVar.equals(kotlin.jvm.internal.q.a(Collection.class)) || cVar.equals(kotlin.jvm.internal.q.a(List.class)) || cVar.equals(kotlin.jvm.internal.q.a(List.class)) || cVar.equals(kotlin.jvm.internal.q.a(ArrayList.class))) {
            eVar = new kotlinx.serialization.internal.e((KSerializer) arrayList.get(0), 0);
        } else if (cVar.equals(kotlin.jvm.internal.q.a(HashSet.class))) {
            eVar = new kotlinx.serialization.internal.i0((KSerializer) arrayList.get(0));
        } else if (cVar.equals(kotlin.jvm.internal.q.a(Set.class)) || cVar.equals(kotlin.jvm.internal.q.a(Set.class)) || cVar.equals(kotlin.jvm.internal.q.a(LinkedHashSet.class))) {
            eVar = new kotlinx.serialization.internal.e((KSerializer) arrayList.get(0), 1);
        } else if (cVar.equals(kotlin.jvm.internal.q.a(HashMap.class))) {
            eVar = new kotlinx.serialization.internal.h0((KSerializer) arrayList.get(0), (KSerializer) arrayList.get(1));
        } else if (cVar.equals(kotlin.jvm.internal.q.a(Map.class)) || cVar.equals(kotlin.jvm.internal.q.a(Map.class)) || cVar.equals(kotlin.jvm.internal.q.a(LinkedHashMap.class))) {
            eVar = new kotlinx.serialization.internal.r0((KSerializer) arrayList.get(0), (KSerializer) arrayList.get(1));
        } else {
            if (cVar.equals(kotlin.jvm.internal.q.a(Map.Entry.class))) {
                KSerializer kSerializer = (KSerializer) arrayList.get(0);
                KSerializer kSerializer2 = (KSerializer) arrayList.get(1);
                kSerializer.getClass();
                kSerializer2.getClass();
                s1Var = new y0(kSerializer, kSerializer2, 0);
            } else if (cVar.equals(kotlin.jvm.internal.q.a(Pair.class))) {
                KSerializer kSerializer3 = (KSerializer) arrayList.get(0);
                KSerializer kSerializer4 = (KSerializer) arrayList.get(1);
                kSerializer3.getClass();
                kSerializer4.getClass();
                s1Var = new y0(kSerializer3, kSerializer4, 1);
            } else if (cVar.equals(kotlin.jvm.internal.q.a(Triple.class))) {
                KSerializer kSerializer5 = (KSerializer) arrayList.get(0);
                KSerializer kSerializer6 = (KSerializer) arrayList.get(1);
                KSerializer kSerializer7 = (KSerializer) arrayList.get(2);
                kSerializer5.getClass();
                kSerializer6.getClass();
                kSerializer7.getClass();
                eVar = new kotlinx.serialization.a(kSerializer5, kSerializer6, kSerializer7);
            } else if (com.facebook.appevents.internal.e.u(cVar).isArray()) {
                Object objInvoke = function0.invoke();
                objInvoke.getClass();
                KSerializer kSerializer8 = (KSerializer) arrayList.get(0);
                kSerializer8.getClass();
                s1Var = new s1((kotlin.reflect.c) objInvoke, kSerializer8);
            } else {
                eVar = null;
            }
            eVar = s1Var;
        }
        if (eVar != null) {
            return eVar;
        }
        KSerializer[] kSerializerArr = (KSerializer[]) arrayList.toArray(new KSerializer[0]);
        KSerializer[] kSerializerArr2 = (KSerializer[]) Arrays.copyOf(kSerializerArr, kSerializerArr.length);
        return m1.b(com.facebook.appevents.internal.e.u(cVar), (KSerializer[]) Arrays.copyOf(kSerializerArr2, kSerializerArr2.length));
    }

    public static final KSerializer f(com.google.android.gms.common.api.internal.e0 e0Var, kotlin.reflect.l lVar) {
        e0Var.getClass();
        lVar.getClass();
        KSerializer kSerializerX = com.facebook.appevents.cloudbridge.c.X(e0Var, lVar, true);
        if (kSerializerX != null) {
            return kSerializerX;
        }
        throw new SerializationException(j1.f(j1.e(lVar)));
    }

    public static final KSerializer g(kotlin.jvm.internal.f fVar) {
        fVar.getClass();
        KSerializer kSerializerH = h(fVar);
        if (kSerializerH != null) {
            return kSerializerH;
        }
        throw new SerializationException(j1.f(fVar));
    }

    public static final KSerializer h(kotlin.reflect.c cVar) {
        cVar.getClass();
        KSerializer kSerializerB = m1.b(com.facebook.appevents.internal.e.u(cVar), (KSerializer[]) Arrays.copyOf(new KSerializer[0], 0));
        return kSerializerB == null ? (KSerializer) r1.f88569a.get(cVar) : kSerializerB;
    }

    public static final ArrayList i(com.google.android.gms.common.api.internal.e0 e0Var, List list, boolean z) {
        e0Var.getClass();
        list.getClass();
        if (z) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(f(e0Var, (kotlin.reflect.l) it.next()));
            }
            return arrayList;
        }
        List<kotlin.reflect.l> list3 = list;
        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(list3, 10));
        for (kotlin.reflect.l lVar : list3) {
            lVar.getClass();
            KSerializer kSerializerX = com.facebook.appevents.cloudbridge.c.X(e0Var, lVar, false);
            if (kSerializerX == null) {
                return null;
            }
            arrayList2.add(kSerializerX);
        }
        return arrayList2;
    }
}
