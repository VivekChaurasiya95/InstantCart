package in.swiggy.dls.componentkit.orderTracking.orderStatus.models;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends androidx.camera.core.c {
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f81323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f81324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f81325e;

    public i(String str, TextColor textColor, f fVar, in.swiggy.android.tejas.feature.tracking.a aVar) {
        str.getClass();
        textColor.getClass();
        aVar.getClass();
        this.b = str;
        this.f81323c = textColor;
        this.f81324d = fVar;
        this.f81325e = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.b, iVar.b) && this.f81323c == iVar.f81323c && Intrinsics.e(this.f81324d, iVar.f81324d) && Intrinsics.e(this.f81325e, iVar.f81325e);
    }

    public final int hashCode() {
        int iC = x0.c(this.f81323c, this.b.hashCode() * 31, 31);
        f fVar = this.f81324d;
        return this.f81325e.hashCode() + ((iC + (fVar == null ? 0 : fVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbS = com.swiggy.gandalf.widgets.v2.h.s("DataView(title=", this.b, ", titleColor=", this.f81323c, ", subtitleInfo=");
        sbS.append(this.f81324d);
        sbS.append(", getImageSpan=");
        sbS.append(this.f81325e);
        sbS.append(")");
        return sbS.toString();
    }
}
