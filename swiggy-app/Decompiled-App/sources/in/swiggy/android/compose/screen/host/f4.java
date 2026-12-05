package in.swiggy.android.compose.screen.host;

import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
public final class f4 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e4 f34895a;

    public f4(e4 e4Var) {
        this.f34895a = e4Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = this.f34895a.compare(obj, obj2);
        return iCompare != 0 ? iCompare : Integer.valueOf(((b) obj).b).compareTo(Integer.valueOf(((b) obj2).b));
    }
}
