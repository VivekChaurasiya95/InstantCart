package in.swiggy.android.widget.supersavings.card.compose;

import in.swiggy.android.widget.compose.kit.c2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f78793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f78794d;

    public e(String str, d dVar) {
        this.f78793c = str;
        this.f78794d = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f78793c, eVar.f78793c) && Intrinsics.e(this.f78794d, eVar.f78794d);
    }

    public final int hashCode() {
        return this.f78794d.hashCode() + (this.f78793c.hashCode() * 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f78793c;
    }

    public final String toString() {
        return "SuperSavingsCardUiItem(id=" + this.f78793c + ", data=" + this.f78794d + ")";
    }
}
