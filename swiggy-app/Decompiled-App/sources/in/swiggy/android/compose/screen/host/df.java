package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.feature.home.model.progressivebanner.Banner;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class df {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Banner f34832a;
    public final String b;

    public df(Banner banner, String str) {
        banner.getClass();
        this.f34832a = banner;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof df)) {
            return false;
        }
        df dfVar = (df) obj;
        return Intrinsics.e(this.f34832a, dfVar.f34832a) && this.b.equals(dfVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f34832a.hashCode() * 31);
    }

    public final String toString() {
        return "MenuProgressiveProfilingContent(banner=" + this.f34832a + ", widgetId=" + this.b + ")";
    }
}
