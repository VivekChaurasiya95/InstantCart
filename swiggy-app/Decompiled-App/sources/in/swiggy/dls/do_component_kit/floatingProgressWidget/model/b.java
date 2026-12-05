package in.swiggy.dls.do_component_kit.floatingProgressWidget.model;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82893a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SecondaryButtonStyle f82895d;

    public b(String str, int i2, String str2, SecondaryButtonStyle secondaryButtonStyle) {
        secondaryButtonStyle.getClass();
        this.f82893a = str;
        this.b = i2;
        this.f82894c = str2;
        this.f82895d = secondaryButtonStyle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f82893a, bVar.f82893a) && this.b == bVar.b && Intrinsics.e(this.f82894c, bVar.f82894c) && this.f82895d == bVar.f82895d;
    }

    public final int hashCode() {
        String str = this.f82893a;
        int iB = l.b(this.b, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.f82894c;
        return this.f82895d.hashCode() + ((iB + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbR = androidx.activity.a.r(this.b, "SecondaryButton(text=", this.f82893a, ", cornerRadius=", ", iconUrl=");
        sbR.append(this.f82894c);
        sbR.append(", style=");
        sbR.append(this.f82895d);
        sbR.append(")");
        return sbR.toString();
    }
}
