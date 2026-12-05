package in.swiggy.android.ondevicellm.food;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.sequences.s;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f61126a = new c();
    public static final Regex b = new Regex("[Cc](\\d+)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Regex f61127c = new Regex("\\d+");

    public static List a(String str, int i2, List list) {
        str.getClass();
        list.getClass();
        if (StringsKt.T(str) || list.isEmpty() || i2 <= 0) {
            return EmptyList.f87280a;
        }
        List listO = s.o(s.m(Regex.c(b, str), new in.swiggy.android.mxn.feature.reels.analytics.a(23)));
        if (listO.isEmpty()) {
            listO = s.o(s.m(Regex.c(f61127c, str), new in.swiggy.android.mxn.feature.reels.analytics.a(24)));
        }
        if (listO.isEmpty()) {
            return EmptyList.f87280a;
        }
        int size = listO.size();
        if (i2 <= size) {
            size = i2;
        }
        ArrayList arrayList = new ArrayList(size);
        HashSet hashSet = new HashSet();
        Iterator it = listO.iterator();
        while (it.hasNext()) {
            f fVar = (f) CollectionsKt.W(((Number) it.next()).intValue() - 1, list);
            if (fVar != null && hashSet.add(fVar.f61130a)) {
                arrayList.add(fVar);
                if (arrayList.size() >= i2) {
                    break;
                }
            }
        }
        return arrayList;
    }
}
