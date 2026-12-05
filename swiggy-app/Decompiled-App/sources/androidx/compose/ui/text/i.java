package androidx.compose.ui.text;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f8473a = new h("");

    public static final h a(String str, s0 s0Var, c0 c0Var) {
        return new h(str, kotlin.collections.z.c(new f(s0Var, 0, str.length())), c0Var == null ? EmptyList.f87280a : kotlin.collections.z.c(new f(c0Var, 0, str.length())));
    }

    public static final List b(h hVar, int i2, int i3, j0 j0Var) {
        List list;
        if (i2 == i3 || (list = hVar.f8469a) == null) {
            return null;
        }
        if (i2 != 0 || i3 < hVar.b.length()) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                f fVar = (f) list.get(i4);
                if ((j0Var != null ? ((Boolean) j0Var.invoke(fVar.f8400a)).booleanValue() : true) && c(i2, i3, fVar.b, fVar.f8401c)) {
                    arrayList.add(new f(fVar.f8402d, kotlin.ranges.r.d(fVar.b, i2, i3) - i2, kotlin.ranges.r.d(fVar.f8401c, i2, i3) - i2, (b) fVar.f8400a));
                }
            }
            return arrayList;
        }
        if (j0Var == null) {
            return list;
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        int size2 = list.size();
        for (int i5 = 0; i5 < size2; i5++) {
            Object obj = list.get(i5);
            if (((Boolean) j0Var.invoke(((f) obj).f8400a)).booleanValue()) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public static final boolean c(int i2, int i3, int i4, int i5) {
        return ((i2 < i5) & (i4 < i3)) | (((i2 == i3) | (i4 == i5)) & (i2 == i4));
    }
}
