package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.tejas.commons.listing.grid.model.PopupInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class t1 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PopupInfo f57384a;
    public final String b;

    public t1(PopupInfo popupInfo, String str) {
        str.getClass();
        this.f57384a = popupInfo;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t1)) {
            return false;
        }
        t1 t1Var = (t1) obj;
        return Intrinsics.e(this.f57384a, t1Var.f57384a) && Intrinsics.e(this.b, t1Var.b);
    }

    public final int hashCode() {
        PopupInfo popupInfo = this.f57384a;
        return this.b.hashCode() + ((popupInfo == null ? 0 : popupInfo.hashCode()) * 31);
    }

    public final String toString() {
        return "LaunchThemeDropPopupDialog(popupInfo=" + this.f57384a + ", sourceScreen=" + this.b + ")";
    }
}
