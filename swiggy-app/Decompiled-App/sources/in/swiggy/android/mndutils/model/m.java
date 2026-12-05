package in.swiggy.android.mndutils.model;

import androidx.appcompat.widget.a1;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57221a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f57222c;

    public m(String str, String str2, Integer num) {
        str.getClass();
        this.f57221a = str;
        this.b = str2;
        this.f57222c = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f57221a, mVar.f57221a) && Intrinsics.e(this.b, mVar.b) && Intrinsics.e(this.f57222c, mVar.f57222c);
    }

    public final int hashCode() {
        int iHashCode = this.f57221a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f57222c;
        return ((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31) + 87966493;
    }

    public final String toString() {
        return a1.l(w.w("ToolbarData(title=", this.f57221a, ", subtitle=", this.b, ", icon="), this.f57222c, ", searchDeeplink=swiggy://stores/instamart/search)");
    }
}
