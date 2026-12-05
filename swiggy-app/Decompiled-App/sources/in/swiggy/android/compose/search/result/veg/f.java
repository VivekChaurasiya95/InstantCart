package in.swiggy.android.compose.search.result.veg;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f37194a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f37196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final SearchVegModeSelection f37197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f37198f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f37199g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f37200h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f37201i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Integer f37202j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f37203k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final TextStyleV2 f37204l;

    public f(boolean z, String str, String str2, int i2, SearchVegModeSelection searchVegModeSelection, boolean z2, boolean z3, float f2, int i3, Integer num, int i4, TextStyleV2 textStyleV2) {
        str.getClass();
        str2.getClass();
        searchVegModeSelection.getClass();
        textStyleV2.getClass();
        this.f37194a = z;
        this.b = str;
        this.f37195c = str2;
        this.f37196d = i2;
        this.f37197e = searchVegModeSelection;
        this.f37198f = z2;
        this.f37199g = z3;
        this.f37200h = f2;
        this.f37201i = i3;
        this.f37202j = num;
        this.f37203k = i4;
        this.f37204l = textStyleV2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f37194a == fVar.f37194a && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f37195c, fVar.f37195c) && this.f37196d == fVar.f37196d && this.f37197e == fVar.f37197e && this.f37198f == fVar.f37198f && this.f37199g == fVar.f37199g && Float.compare(this.f37200h, fVar.f37200h) == 0 && this.f37201i == fVar.f37201i && Intrinsics.e(this.f37202j, fVar.f37202j) && this.f37203k == fVar.f37203k && this.f37204l == fVar.f37204l;
    }

    public final int hashCode() {
        int iB = l.b(this.f37201i, a1.c(this.f37200h, w.c(w.c((this.f37197e.hashCode() + l.b(this.f37196d, w.b(w.b(Boolean.hashCode(this.f37194a) * 31, 31, this.b), 31, this.f37195c), 31)) * 31, 31, this.f37198f), 31, this.f37199g), 31), 31);
        Integer num = this.f37202j;
        return this.f37204l.hashCode() + l.b(this.f37203k, (iB + (num == null ? 0 : num.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("SearchVegModeState(visible=", ", title=", this.b, this.f37194a, ", accessibilityHint=");
        androidx.compose.ui.unit.a.y(sbH, this.f37195c, ", indicatorIconRes=", this.f37196d, ", selection=");
        sbH.append(this.f37197e);
        sbH.append(", enhancementEnabled=");
        sbH.append(this.f37198f);
        sbH.append(", showBlinkAnimation=");
        sbH.append(this.f37199g);
        sbH.append(", widthMultiplier=");
        sbH.append(this.f37200h);
        sbH.append(", innerHeightPx=");
        sbH.append(this.f37201i);
        sbH.append(", parentWidthPx=");
        sbH.append(this.f37202j);
        sbH.append(", toggleMarginPx=");
        sbH.append(this.f37203k);
        sbH.append(", textStyle=");
        sbH.append(this.f37204l);
        sbH.append(")");
        return sbH.toString();
    }
}
