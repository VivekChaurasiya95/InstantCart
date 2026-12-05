package in.swiggy.dls.common_component_kit.model;

import android.graphics.drawable.GradientDrawable;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f79650a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final GradientDrawable.Orientation f79651c;

    public i(String str, String str2, GradientDrawable.Orientation orientation) {
        str.getClass();
        str2.getClass();
        orientation.getClass();
        this.f79650a = str;
        this.b = str2;
        this.f79651c = orientation;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f79650a, iVar.f79650a) && Intrinsics.e(this.b, iVar.b) && this.f79651c == iVar.f79651c;
    }

    public final int hashCode() {
        return this.f79651c.hashCode() + w.b(this.f79650a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = w.w("LinearGradient(startColor=", this.f79650a, ", endColor=", this.b, ", gradientDirection=");
        sbW.append(this.f79651c);
        sbW.append(")");
        return sbW.toString();
    }
}
