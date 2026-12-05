package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.pageconfig.m f57225a;

    public a(in.swiggy.android.tejas.feature.home.model.pageconfig.m mVar) {
        mVar.getClass();
        this.f57225a = mVar;
    }

    public final in.swiggy.android.tejas.feature.home.model.pageconfig.m a() {
        return this.f57225a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && Intrinsics.e(this.f57225a, ((a) obj).f57225a);
    }

    public final int hashCode() {
        return this.f57225a.hashCode();
    }

    public final String toString() {
        return "ActivateThemeDrop(themeDropUpdate=" + this.f57225a + ")";
    }
}
