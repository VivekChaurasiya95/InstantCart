package in.swiggy.android.compose.screen.host;

import java.util.Comparator;
import java.util.Map;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes5.dex */
public final class e4 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34842a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f34842a) {
            case 0:
                ((b) obj).getClass();
                Integer num = 0;
                ((b) obj2).getClass();
                return num.compareTo(num);
            case 1:
                return Integer.valueOf(((IntRange) obj).f87487a).compareTo(Integer.valueOf(((IntRange) obj2).f87487a));
            default:
                return Boolean.valueOf(((fg) ((Map.Entry) obj2).getKey()).b).compareTo(Boolean.valueOf(((fg) ((Map.Entry) obj).getKey()).b));
        }
    }
}
