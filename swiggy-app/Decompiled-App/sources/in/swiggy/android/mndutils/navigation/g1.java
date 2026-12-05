package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g1 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dishkit.model.a f57281a;

    public g1(in.swiggy.android.dishkit.model.a aVar) {
        aVar.getClass();
        this.f57281a = aVar;
    }

    public final in.swiggy.android.dishkit.model.a a() {
        return this.f57281a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g1) && Intrinsics.e(this.f57281a, ((g1) obj).f57281a);
    }

    public final int hashCode() {
        return this.f57281a.hashCode();
    }

    public final String toString() {
        return "LaunchMenuDetailBottomSheet(launchMenuDetailBottomsheetData=" + this.f57281a + ")";
    }
}
