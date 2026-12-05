package in.swiggy.android.widget.compact.item.v2.compose.kit;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69810a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f69811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f69812d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextColor f69813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f69814f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f69815g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f69816h;

    public g(int i2, int i3, int i4, TextColor textColor, String str, String str2, String str3, boolean z) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        textColor.getClass();
        this.f69810a = str;
        this.b = str2;
        this.f69811c = str3;
        this.f69812d = z;
        this.f69813e = textColor;
        this.f69814f = i2;
        this.f69815g = i3;
        this.f69816h = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f69810a, gVar.f69810a) && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f69811c, gVar.f69811c) && this.f69812d == gVar.f69812d && this.f69813e == gVar.f69813e && this.f69814f == gVar.f69814f && this.f69815g == gVar.f69815g && this.f69816h == gVar.f69816h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f69816h) + l.b(this.f69815g, l.b(this.f69814f, x0.c(this.f69813e, w.c(w.b(w.b(this.f69810a.hashCode() * 31, 31, this.b), 31, this.f69811c), 31, this.f69812d), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("CompactItemV2ExtraOfferUiModel(amount=", this.f69810a, ", lockedMessage=", this.b, ", unlockedMessage=");
        androidx.compose.ui.unit.a.A(sbW, this.f69811c, ", isOneBlack=", this.f69812d, ", textColor=");
        sbW.append(this.f69813e);
        sbW.append(", lockIconColorAttr=");
        sbW.append(this.f69814f);
        sbW.append(", gradientStartColorRes=");
        return androidx.compose.ui.unit.a.h(this.f69815g, this.f69816h, ", gradientEndColorRes=", ")", sbW);
    }
}
