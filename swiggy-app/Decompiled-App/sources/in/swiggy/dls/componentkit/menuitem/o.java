package in.swiggy.dls.componentkit.menuitem;

/* JADX INFO: loaded from: classes8.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81105a;

    public o(String str) {
        this.f81105a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && this.f81105a.equals(((o) obj).f81105a);
    }

    public final int hashCode() {
        return this.f81105a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("ItemInfo(itemInfoDescription=", this.f81105a, ")");
    }
}
