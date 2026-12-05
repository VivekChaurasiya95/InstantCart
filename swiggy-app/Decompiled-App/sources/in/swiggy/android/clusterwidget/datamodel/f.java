package in.swiggy.android.clusterwidget.datamodel;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.base.a f31152a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ThemeType f31153c;

    public f(in.swiggy.android.mvvm.base.a aVar, int i2, ThemeType themeType) {
        themeType.getClass();
        this.f31152a = aVar;
        this.b = i2;
        this.f31153c = themeType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f31152a.equals(fVar.f31152a) && this.b == fVar.b && this.f31153c == fVar.f31153c;
    }

    public final int hashCode() {
        return this.f31153c.hashCode() + l.b(this.b, this.f31152a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "ClusterChildViewModelInfo(viewModel=" + this.f31152a + ", layoutId=" + this.b + ", theme=" + this.f31153c + ")";
    }
}
