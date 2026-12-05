package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class v3 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup.a f57407a;

    public v3(in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup.a aVar) {
        this.f57407a = aVar;
    }

    public final in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup.a a() {
        return this.f57407a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v3) && Intrinsics.e(this.f57407a, ((v3) obj).f57407a);
    }

    public final int hashCode() {
        in.swiggy.android.tejas.feature.home.model.pageconfig.multictapopup.a aVar = this.f57407a;
        if (aVar == null) {
            return 0;
        }
        return aVar.hashCode();
    }

    public final String toString() {
        return "ShowMultiCTAPopupOverlay(multiCTAPopUpWidget=" + this.f57407a + ")";
    }
}
