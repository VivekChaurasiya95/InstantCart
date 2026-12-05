package in.swiggy.android.mndutils.navigation;

/* JADX INFO: loaded from: classes6.dex */
public final class s4 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57380a;

    public s4(String str) {
        this.f57380a = str;
    }

    public final String a() {
        return this.f57380a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s4) && this.f57380a.equals(((s4) obj).f57380a);
    }

    public final int hashCode() {
        return this.f57380a.hashCode() - 1636981197;
    }

    public final String toString() {
        return defpackage.w.D("UpdateNavTabDynamicInfo(key=IM_SLA, value=", this.f57380a, ")");
    }
}
