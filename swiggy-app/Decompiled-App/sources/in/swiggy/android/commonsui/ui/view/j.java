package in.swiggy.android.commonsui.ui.view;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f32505a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextStyleV2 f32506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f32507d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f32508e;

    public j(ArrayList arrayList, TextColor textColor, TextStyleV2 textStyleV2, long j2, long j3) {
        arrayList.getClass();
        this.f32505a = arrayList;
        this.b = textColor;
        this.f32506c = textStyleV2;
        this.f32507d = j2;
        this.f32508e = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f32505a, jVar.f32505a) && this.b == jVar.b && this.f32506c == jVar.f32506c && this.f32507d == jVar.f32507d && this.f32508e == jVar.f32508e;
    }

    public final int hashCode() {
        int iHashCode = this.f32505a.hashCode() * 31;
        TextColor textColor = this.b;
        int iHashCode2 = (iHashCode + (textColor == null ? 0 : textColor.hashCode())) * 31;
        TextStyleV2 textStyleV2 = this.f32506c;
        return Long.hashCode(1000L) + androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c((iHashCode2 + (textStyleV2 != null ? textStyleV2.hashCode() : 0)) * 31, 31, this.f32507d), 31, this.f32508e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HorizontalTextData(texts=");
        sb.append(this.f32505a);
        sb.append(", textColor=");
        sb.append(this.b);
        sb.append(", textStyle=");
        sb.append(this.f32506c);
        sb.append(", totalCycleMs=");
        sb.append(this.f32507d);
        return androidx.compose.ui.unit.a.k(this.f32508e, ", initialDelayMs=", ", postAnimDelayMs=1000)", sb);
    }
}
