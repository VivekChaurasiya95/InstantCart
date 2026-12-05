package in.swiggy.android.dls.filterchip.dropdown;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.facebook.appevents.codeless.i f45062a;
    public final f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f45063c;

    public k(com.facebook.appevents.codeless.i iVar, f fVar, l lVar) {
        iVar.getClass();
        fVar.getClass();
        this.f45062a = iVar;
        this.b = fVar;
        this.f45063c = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f45062a, kVar.f45062a) && Intrinsics.e(this.b, kVar.b) && this.f45063c.equals(kVar.f45063c);
    }

    public final int hashCode() {
        return this.f45063c.hashCode() + ((this.b.hashCode() + (this.f45062a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DropdownChipDataModel(state=" + this.f45062a + ", chip=" + this.b + ", delegate=" + this.f45063c + ")";
    }
}
