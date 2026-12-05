package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f57296a;
    public final BusinessLine b;

    public i(boolean z, BusinessLine businessLine) {
        businessLine.getClass();
        this.f57296a = z;
        this.b = businessLine;
    }

    public final BusinessLine a() {
        return this.b;
    }

    public final boolean b() {
        return this.f57296a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f57296a == iVar.f57296a && this.b == iVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.f57296a) * 31);
    }

    public final String toString() {
        return "ChangeLocation(canShowShareUi=" + this.f57296a + ", businessLine=" + this.b + ")";
    }
}
