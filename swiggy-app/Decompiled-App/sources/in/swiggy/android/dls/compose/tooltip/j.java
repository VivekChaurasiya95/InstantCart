package in.swiggy.android.dls.compose.tooltip;

import defpackage.w;
import in.swiggy.android.dls.icon.IconColor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.icon.compose.b f44931a;
    public final IconColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f44932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f44933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f44934e;

    public j(in.swiggy.android.dls.icon.compose.b bVar, IconColor iconColor, boolean z, String str, Function1 function1) {
        function1.getClass();
        this.f44931a = bVar;
        this.b = iconColor;
        this.f44932c = z;
        this.f44933d = str;
        this.f44934e = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f44931a, jVar.f44931a) && this.b == jVar.b && this.f44932c == jVar.f44932c && Intrinsics.e(this.f44933d, jVar.f44933d) && Intrinsics.e(this.f44934e, jVar.f44934e);
    }

    public final int hashCode() {
        int iHashCode = this.f44931a.hashCode() * 31;
        IconColor iconColor = this.b;
        int iC = w.c((iHashCode + (iconColor == null ? 0 : iconColor.hashCode())) * 31, 31, this.f44932c);
        String str = this.f44933d;
        return this.f44934e.hashCode() + ((iC + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TooltipIconConfig(icon=");
        sb.append(this.f44931a);
        sb.append(", iconTint=");
        sb.append(this.b);
        sb.append(", applyTint=");
        androidx.compose.ui.unit.a.B(sb, this.f44932c, ", contentDescription=", this.f44933d, ", onIconClick=");
        return androidx.activity.a.q(sb, this.f44934e, ")");
    }
}
