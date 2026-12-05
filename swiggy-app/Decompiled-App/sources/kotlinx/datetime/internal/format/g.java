package kotlinx.datetime.internal.format;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f88366a;

    public g(ArrayList arrayList) {
        this.f88366a = arrayList;
    }

    @Override // kotlinx.datetime.internal.format.p
    public final boolean test(Object obj) {
        ArrayList arrayList = this.f88366a;
        if (arrayList.isEmpty()) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((p) it.next()).test(obj)) {
                return false;
            }
        }
        return true;
    }
}
