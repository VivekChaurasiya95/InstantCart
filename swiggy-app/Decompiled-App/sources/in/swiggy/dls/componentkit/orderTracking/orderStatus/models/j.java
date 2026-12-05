package in.swiggy.dls.componentkit.orderTracking.orderStatus.models;

import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f81326a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f81327c;

    public j(in.swiggy.android.dls.imageloading.e eVar, TextColor textColor, String str) {
        str.getClass();
        textColor.getClass();
        this.f81326a = eVar;
        this.b = str;
        this.f81327c = textColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f81326a, jVar.f81326a) && Intrinsics.e(this.b, jVar.b) && this.f81327c == jVar.f81327c;
    }

    public final int hashCode() {
        in.swiggy.android.dls.imageloading.e eVar = this.f81326a;
        return this.f81327c.hashCode() + w.b((eVar == null ? 0 : eVar.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OrderStatusLabelData(iconImageData=");
        sb.append(this.f81326a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", labelColor=");
        return o6.p(sb, this.f81327c, ")");
    }
}
