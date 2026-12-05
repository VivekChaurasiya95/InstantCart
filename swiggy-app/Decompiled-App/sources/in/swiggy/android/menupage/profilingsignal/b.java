package in.swiggy.android.menupage.profilingsignal;

import defpackage.e;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.error.q;
import in.swiggy.android.tejas.f;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.k0;
import kotlin.collections.o0;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlin.ranges.IntRange;
import kotlin.ranges.j;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f56490a;

    public b(dagger.a aVar) {
        aVar.getClass();
        this.f56490a = aVar;
    }

    public static in.swiggy.android.tejas.feature.home.signal.b b(String str) {
        List listC;
        List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{"&"}, false, 0, 6, null);
        ArrayList<List> arrayList = new ArrayList(b0.q(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt__StringsKt.split$default((String) it.next(), new String[]{"="}, false, 0, 6, null));
        }
        int iA = o0.a(b0.q(arrayList, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (List list : arrayList) {
            linkedHashMap.put(list.get(0), list.get(1));
        }
        Set<String> setKeySet = linkedHashMap.keySet();
        ArrayList arrayList2 = new ArrayList(b0.q(setKeySet, 10));
        for (String str2 : setKeySet) {
            Integer intOrNull = StringsKt.toIntOrNull(StringsKt.l0(str2, "_", str2));
            arrayList2.add(Integer.valueOf(intOrNull != null ? intOrNull.intValue() : 0));
        }
        Integer num = (Integer) CollectionsKt.e0(arrayList2);
        IntRange intRange = new IntRange(1, num != null ? num.intValue() : 0, 1);
        ArrayList arrayList3 = new ArrayList(b0.q(intRange, 10));
        Iterator it2 = intRange.iterator();
        while (((j) it2).f87490c) {
            int iNextInt = ((k0) it2).nextInt();
            String str3 = (String) linkedHashMap.get("attribute_" + iNextInt);
            String str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            String str5 = (String) linkedHashMap.get("attr_val_" + iNextInt);
            if (str5 == null || (listC = z.c(str5)) == null) {
                listC = EmptyList.f87280a;
            }
            String str6 = (String) linkedHashMap.get("attr_op_" + iNextInt);
            if (str6 != null) {
                str4 = str6;
            }
            arrayList3.add(new in.swiggy.android.tejas.feature.home.signal.a(str3, listC, str4));
        }
        return new in.swiggy.android.tejas.feature.home.signal.b(CollectionsKt.E0(arrayList3));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, ContinuationImpl continuationImpl) {
        ProfilingSignalUsecase$callSignalAPI$1 profilingSignalUsecase$callSignalAPI$1;
        String name;
        if (continuationImpl instanceof ProfilingSignalUsecase$callSignalAPI$1) {
            profilingSignalUsecase$callSignalAPI$1 = (ProfilingSignalUsecase$callSignalAPI$1) continuationImpl;
            int i2 = profilingSignalUsecase$callSignalAPI$1.f56488c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                profilingSignalUsecase$callSignalAPI$1.f56488c = i2 - Integer.MIN_VALUE;
            } else {
                profilingSignalUsecase$callSignalAPI$1 = new ProfilingSignalUsecase$callSignalAPI$1(this, continuationImpl);
            }
        } else {
            profilingSignalUsecase$callSignalAPI$1 = new ProfilingSignalUsecase$callSignalAPI$1(this, continuationImpl);
        }
        Object objA = profilingSignalUsecase$callSignalAPI$1.f56487a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = profilingSignalUsecase$callSignalAPI$1.f56488c;
        try {
            if (i3 == 0) {
                l.b(objA);
                in.swiggy.android.tejas.feature.home.signal.b bVarB = b(str);
                a aVar = (a) this.f56490a.get();
                profilingSignalUsecase$callSignalAPI$1.f56488c = 1;
                objA = aVar.a(bVarB, profilingSignalUsecase$callSignalAPI$1);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objA);
            }
            return (f) objA;
        } catch (Exception e2) {
            if (b.class.isAnonymousClass()) {
                name = b.class.getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = b.class.getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            w.l(name, e2);
            return new g(new q(r.MESSAGE_UNSUCCESSFUL_RESPONSE, null, null, null, null, 30), null, null, 30);
        }
    }
}
