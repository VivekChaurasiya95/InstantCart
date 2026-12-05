package in.swiggy.android.track.v4.navigation;

import android.graphics.drawable.GradientDrawable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class l extends o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f66883a;
    public final GradientDrawable.Orientation b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f66884c;

    public l(List list, GradientDrawable.Orientation orientation, boolean z) {
        list.getClass();
        orientation.getClass();
        this.f66883a = list;
        this.b = orientation;
        this.f66884c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f66883a, lVar.f66883a) && this.b == lVar.b && this.f66884c == lVar.f66884c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f66884c) + ((this.b.hashCode() + (this.f66883a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HandleTooltipGradient(colorList=");
        sb.append(this.f66883a);
        sb.append(", gradientOrientation=");
        sb.append(this.b);
        sb.append(", isDarkTheme=");
        return defpackage.w.q(sb, this.f66884c, ")");
    }
}
