package in.swiggy.android.widget.discovery.card.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f70494a;
    public final in.swiggy.android.widget.discovery.card.compose.kit.l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f70495c;

    public l(int i2, in.swiggy.android.widget.discovery.card.compose.kit.l lVar) {
        lVar.getClass();
        this.f70494a = i2;
        this.b = lVar;
        this.f70495c = lVar.f70435a;
    }

    @Override // in.swiggy.android.widget.discovery.card.compose.n
    public final String a() {
        return this.f70495c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f70494a == lVar.f70494a && Intrinsics.e(this.b, lVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f70494a) * 31);
    }

    public final String toString() {
        return "Card(cardIndex=" + this.f70494a + ", card=" + this.b + ")";
    }
}
