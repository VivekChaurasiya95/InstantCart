package androidx.recyclerview.widget;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class y implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11602a;

    public /* synthetic */ y(int i2) {
        this.f11602a = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
    
        if (r4 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
    
        if (r4 != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        return 1;
     */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        switch (this.f11602a) {
            case 0:
                z zVar = (z) obj;
                z zVar2 = (z) obj2;
                RecyclerView recyclerView = zVar.f11606d;
                if ((recyclerView == null) == (zVar2.f11606d == null)) {
                    boolean z = zVar.f11604a;
                    if (z == zVar2.f11604a) {
                        int i2 = zVar2.b - zVar.b;
                        if (i2 == 0 && (i2 = zVar.f11605c - zVar2.f11605c) == 0) {
                            return 0;
                        }
                        return i2;
                    }
                }
                break;
            case 1:
                return Integer.valueOf(((in.swiggy.android.mediabucketizer.datastructure.b) obj).f55627a).compareTo(Integer.valueOf(((in.swiggy.android.mediabucketizer.datastructure.b) obj2).f55627a));
            default:
                return kotlin.comparisons.a.b(((in.swiggy.android.nux.onboarding.a) obj).f60867a.b, ((in.swiggy.android.nux.onboarding.a) obj2).f60867a.b);
        }
    }
}
