package in.swiggy.android.widget.discovery.card.compose;

import in.swiggy.android.widget.discovery.card.compose.kit.t;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f70496a;
    public final String b;

    public m(t tVar) {
        tVar.getClass();
        this.f70496a = tVar;
        this.b = tVar.f70483a;
    }

    @Override // in.swiggy.android.widget.discovery.card.compose.n
    public final String a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && Intrinsics.e(this.f70496a, ((m) obj).f70496a);
    }

    public final int hashCode() {
        return this.f70496a.hashCode();
    }

    public final String toString() {
        return "ViewMore(card=" + this.f70496a + ")";
    }
}
