package coil3;

import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13770a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f13770a) {
            case 0:
                ((coil3.network.ktor3.internal.b) obj2).getClass();
                Integer num = 1;
                ((coil3.network.ktor3.internal.b) obj).getClass();
                return num.compareTo(num);
            default:
                ((coil3.svg.internal.b) obj2).getClass();
                Integer num2 = 0;
                ((coil3.svg.internal.b) obj).getClass();
                return num2.compareTo(num2);
        }
    }
}
