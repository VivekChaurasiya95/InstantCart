package in.swiggy.android.searchresults.aisearchloader;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.collections.w;
import kotlin.sequences.s;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    public static final Map a(Set set, LinkedHashMap linkedHashMap) {
        set.getClass();
        Set set2 = set;
        Bitmap bitmap = (Bitmap) s.h(s.m(new w(set2, 1), new AiSearchLoaderBindingAdaptersKt$getBundledFallbackAssignments$fallbackBitmap$1(1, linkedHashMap, Map.class, "get", "get(Ljava/lang/Object;)Ljava/lang/Object;", 0)));
        if (bitmap == null) {
            return p0.c();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : set2) {
            if (linkedHashMap.get((String) obj) == null) {
                arrayList.add(obj);
            }
        }
        int iA = o0.a(b0.q(arrayList, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA);
        for (Object obj2 : arrayList) {
            linkedHashMap2.put(obj2, bitmap);
        }
        return linkedHashMap2;
    }
}
