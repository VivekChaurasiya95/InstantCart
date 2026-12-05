package in.swiggy.android.searchutils;

import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static SearchEntryPoint a(String str) {
        Object next;
        str.getClass();
        String upperCase = str.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        if (upperCase.equals("HOME")) {
            return SearchEntryPoint.FOOD;
        }
        Iterator<E> it = SearchEntryPoint.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((SearchEntryPoint) next).name(), upperCase));
        SearchEntryPoint searchEntryPoint = (SearchEntryPoint) next;
        return searchEntryPoint == null ? SearchEntryPoint.FOOD : searchEntryPoint;
    }
}
