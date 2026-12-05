package in.swiggy.android.blpathways.datamodel;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30581a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f30582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f30583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextStyleV2 f30584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f30585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f30586g;

    public e(String str, String str2, int i2, String str3, TextStyleV2 textStyleV2, float f2, boolean z) {
        str3.getClass();
        textStyleV2.getClass();
        this.f30581a = str;
        this.b = str2;
        this.f30582c = i2;
        this.f30583d = str3;
        this.f30584e = textStyleV2;
        this.f30585f = f2;
        this.f30586g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f30581a.equals(eVar.f30581a) && Intrinsics.e(this.b, eVar.b) && this.f30582c == eVar.f30582c && Intrinsics.e(this.f30583d, eVar.f30583d) && this.f30584e == eVar.f30584e && Float.compare(this.f30585f, eVar.f30585f) == 0 && this.f30586g == eVar.f30586g;
    }

    public final int hashCode() {
        int iHashCode = this.f30581a.hashCode() * 31;
        String str = this.b;
        return Boolean.hashCode(this.f30586g) + a1.c(this.f30585f, com.swiggy.gandalf.widgets.v2.h.b(this.f30584e, w.b(l.b(this.f30582c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31, this.f30583d), 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("BlPathwaysText(text=", this.f30581a, ", collapsedText=", this.b, ", maxTextLength=");
        androidx.compose.ui.unit.a.x(sbW, this.f30582c, ", color=", this.f30583d, ", style=");
        sbW.append(this.f30584e);
        sbW.append(", alpha=");
        sbW.append(this.f30585f);
        sbW.append(", isFtue=");
        return w.q(sbW, this.f30586g, ")");
    }
}
