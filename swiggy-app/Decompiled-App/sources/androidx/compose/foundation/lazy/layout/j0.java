package androidx.compose.foundation.lazy.layout;

import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4008a;
    public final /* synthetic */ o1 b;

    public /* synthetic */ j0(o1 o1Var, int i2) {
        this.f4008a = i2;
        this.b = o1Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i2 = this.f4008a;
        o1 o1Var = this.b;
        switch (i2) {
            case 0:
                return Integer.valueOf(o1Var.c(((u0) obj).getKey())).compareTo(Integer.valueOf(o1Var.c(((u0) obj2).getKey())));
            case 1:
                return Integer.valueOf(o1Var.c(((u0) obj).getKey())).compareTo(Integer.valueOf(o1Var.c(((u0) obj2).getKey())));
            case 2:
                return Integer.valueOf(o1Var.c(((u0) obj2).getKey())).compareTo(Integer.valueOf(o1Var.c(((u0) obj).getKey())));
            default:
                return Integer.valueOf(o1Var.c(((u0) obj2).getKey())).compareTo(Integer.valueOf(o1Var.c(((u0) obj).getKey())));
        }
    }
}
