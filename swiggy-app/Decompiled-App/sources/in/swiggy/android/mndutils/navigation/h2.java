package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.tejas.feature.home.model.primaryfilter.VegModePopupInfo;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h2 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final VegModePopupInfo f57292a;
    public final Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f57293c;

    public h2(VegModePopupInfo vegModePopupInfo, Function1 function1, boolean z) {
        vegModePopupInfo.getClass();
        this.f57292a = vegModePopupInfo;
        this.b = function1;
        this.f57293c = z;
    }

    public final VegModePopupInfo a() {
        return this.f57292a;
    }

    public final Function1 b() {
        return this.b;
    }

    public final boolean c() {
        return this.f57293c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h2)) {
            return false;
        }
        h2 h2Var = (h2) obj;
        return Intrinsics.e(this.f57292a, h2Var.f57292a) && this.b.equals(h2Var.b) && this.f57293c == h2Var.f57293c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f57293c) + androidx.activity.a.b(this.f57292a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OpenVegToggleSelectionPopup(data=");
        sb.append(this.f57292a);
        sb.append(", refreshPostVegSelect=");
        sb.append(this.b);
        sb.append(", isGourmetDark=");
        return defpackage.w.q(sb, this.f57293c, ")");
    }
}
