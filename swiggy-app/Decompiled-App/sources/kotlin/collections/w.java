package kotlin.collections;

import java.util.Iterator;
import kotlin.sequences.Sequence;

/* JADX INFO: loaded from: classes8.dex */
public final class w implements Sequence {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f87356a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w(Object obj, int i2) {
        this.f87356a = i2;
        this.b = obj;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        int i2 = this.f87356a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return in.swiggy.android.network.interceptors.v.u((Object[]) obj);
            default:
                return ((Iterable) obj).iterator();
        }
    }
}
