package in.swiggy.android.dls.compose.superbutton;

import in.swiggy.android.dls.icon.IconColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.icon.compose.b f44515a;
    public final IconColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f44516c;

    public t(in.swiggy.android.dls.icon.compose.b bVar, IconColor iconColor, String str) {
        this.f44515a = bVar;
        this.b = iconColor;
        this.f44516c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (this.f44515a == tVar.f44515a && this.b == tVar.b && Intrinsics.e(this.f44516c, tVar.f44516c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f44515a.hashCode() * 31;
        IconColor iconColor = this.b;
        int iHashCode2 = (iHashCode + (iconColor == null ? 0 : iconColor.hashCode())) * 31;
        String str = this.f44516c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Local(icon=");
        sb.append(this.f44515a);
        sb.append(", tint=");
        sb.append(this.b);
        sb.append(", contentDescription=");
        return androidx.camera.camera2.internal.l.v(sb, this.f44516c, ")");
    }
}
