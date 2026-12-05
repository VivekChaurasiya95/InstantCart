package in.swiggy.dls.componentkit.addressSelector.datamodel;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IconType f79948a;

    public b(IconType iconType) {
        iconType.getClass();
        this.f79948a = iconType;
    }

    public final IconType a() {
        return this.f79948a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f79948a == ((b) obj).f79948a;
    }

    public final int hashCode() {
        return this.f79948a.hashCode();
    }

    public final String toString() {
        return "IconInfo(iconType=" + this.f79948a + ")";
    }
}
