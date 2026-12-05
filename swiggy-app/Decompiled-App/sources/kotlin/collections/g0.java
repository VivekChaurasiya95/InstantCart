package kotlin.collections;

import java.util.List;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes3.dex */
public class g0 extends f0 {
    public static final int E(int i2, List list) {
        if (i2 >= 0 && i2 <= list.size() - 1) {
            return (list.size() - 1) - i2;
        }
        StringBuilder sbR = defpackage.w.r(i2, "Element index ", " must be in range [");
        sbR.append(new IntRange(0, list.size() - 1, 1));
        sbR.append("].");
        throw new IndexOutOfBoundsException(sbR.toString());
    }

    public static final int F(int i2, List list) {
        if (i2 >= 0 && i2 <= list.size()) {
            return list.size() - i2;
        }
        StringBuilder sbR = defpackage.w.r(i2, "Position index ", " must be in range [");
        sbR.append(new IntRange(0, list.size(), 1));
        sbR.append("].");
        throw new IndexOutOfBoundsException(sbR.toString());
    }

    public static u0 G(List list) {
        list.getClass();
        return new u0(list);
    }

    public static s0 H(List list) {
        list.getClass();
        return new s0(list);
    }
}
