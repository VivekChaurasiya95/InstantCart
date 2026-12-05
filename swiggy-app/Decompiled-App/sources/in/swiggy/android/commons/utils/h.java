package in.swiggy.android.commons.utils;

import java.util.Comparator;
import kotlin.Pair;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31977a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f31977a) {
            case 0:
                break;
        }
        return kotlin.comparisons.a.b((Integer) ((Pair) obj2).b, (Integer) ((Pair) obj).b);
    }
}
