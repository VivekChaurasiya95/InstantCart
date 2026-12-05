package in.swiggy.android.tejas.feature.home.model.pageconfig;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class m {
    private boolean isEnabled;
    private l themeDrop;

    public m(l lVar, int i2) {
        lVar = (i2 & 2) != 0 ? null : lVar;
        this.isEnabled = false;
        this.themeDrop = lVar;
    }

    public final l a() {
        return this.themeDrop;
    }

    public final boolean b() {
        return this.isEnabled;
    }

    public final void c(boolean z) {
        this.isEnabled = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.isEnabled == mVar.isEnabled && Intrinsics.e(this.themeDrop, mVar.themeDrop);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.isEnabled) * 31;
        l lVar = this.themeDrop;
        return iHashCode + (lVar == null ? 0 : lVar.hashCode());
    }

    public final String toString() {
        return "ThemeDropUpdate(isEnabled=" + this.isEnabled + ", themeDrop=" + this.themeDrop + ")";
    }

    public m() {
        this(null, 3);
    }
}
