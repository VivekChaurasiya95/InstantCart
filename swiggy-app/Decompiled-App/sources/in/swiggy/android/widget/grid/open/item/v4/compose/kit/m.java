package in.swiggy.android.widget.grid.open.item.v4.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f72666a;
    public final String b;

    public m(boolean z, String str) {
        this.f72666a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f72666a == mVar.f72666a && Intrinsics.e(this.b, mVar.b);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.f72666a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return com.appsflyer.internal.k.h("OpenItemV4AvailabilityUiModel(isAvailable=", ", slotMessage=", this.b, this.f72666a, ")");
    }
}
