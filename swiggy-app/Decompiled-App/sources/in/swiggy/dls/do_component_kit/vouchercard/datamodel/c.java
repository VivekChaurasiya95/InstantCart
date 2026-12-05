package in.swiggy.dls.do_component_kit.vouchercard.datamodel;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.nux.loginlimit.h;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends h {
    public final in.swiggy.android.dls.imageloading.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f83298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f83299d;

    public c(in.swiggy.android.dls.imageloading.e eVar, TextColor textColor, String str) {
        this.b = eVar;
        this.f83298c = str;
        this.f83299d = textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f83298c, cVar.f83298c) && this.f83299d == cVar.f83299d;
    }

    public final int hashCode() {
        in.swiggy.android.dls.imageloading.e eVar = this.b;
        int iHashCode = (eVar == null ? 0 : eVar.hashCode()) * 31;
        String str = this.f83298c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        TextColor textColor = this.f83299d;
        return iHashCode2 + (textColor != null ? textColor.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Status(statusIcon=");
        sb.append(this.b);
        sb.append(", statusText=");
        sb.append(this.f83298c);
        sb.append(", statusTextColor=");
        return o6.p(sb, this.f83299d, ")");
    }
}
