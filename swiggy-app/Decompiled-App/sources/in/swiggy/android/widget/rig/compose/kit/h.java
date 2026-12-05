package in.swiggy.android.widget.rig.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77704a;
    public final RigBaseOfferKind b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f77705c;

    public h(String str, RigBaseOfferKind rigBaseOfferKind, e eVar) {
        str.getClass();
        rigBaseOfferKind.getClass();
        this.f77704a = str;
        this.b = rigBaseOfferKind;
        this.f77705c = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f77704a, hVar.f77704a) && this.b == hVar.b && Intrinsics.e(this.f77705c, hVar.f77705c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f77704a.hashCode() * 31)) * 31;
        e eVar = this.f77705c;
        return iHashCode + (eVar == null ? 0 : eVar.hashCode());
    }

    public final String toString() {
        return "RigBaseOfferUiModel(text=" + this.f77704a + ", kind=" + this.b + ", icon=" + this.f77705c + ")";
    }
}
