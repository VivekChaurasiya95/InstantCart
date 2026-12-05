package in.swiggy.android.commons.utils;

import java.util.Comparator;
import kotlin.Pair;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return kotlin.comparisons.a.b((Integer) ((Pair) obj2).b, (Integer) ((Pair) obj).b);
    }
}
