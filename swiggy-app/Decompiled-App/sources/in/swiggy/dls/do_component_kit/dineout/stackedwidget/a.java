package in.swiggy.dls.do_component_kit.dineout.stackedwidget;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f82831a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f82832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f82833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextStyleV2 f82834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextStyleV2 f82835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f82836g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f82837h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f82838i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f82839j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.stackedwidget.tabs.a f82840k;

    public a(boolean z, String str, TextColor textColor, TextColor textColor2, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, e eVar, int i2, int i3, int i4, in.swiggy.android.mxn.feature.stackedwidget.tabs.a aVar) {
        str.getClass();
        textColor.getClass();
        textColor2.getClass();
        textStyleV2.getClass();
        textStyleV3.getClass();
        this.f82831a = z;
        this.b = str;
        this.f82832c = textColor;
        this.f82833d = textColor2;
        this.f82834e = textStyleV2;
        this.f82835f = textStyleV3;
        this.f82836g = eVar;
        this.f82837h = i2;
        this.f82838i = i3;
        this.f82839j = i4;
        this.f82840k = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return this.f82831a == aVar.f82831a && Intrinsics.e(this.b, aVar.b) && this.f82832c == aVar.f82832c && this.f82833d == aVar.f82833d && this.f82834e == aVar.f82834e && this.f82835f == aVar.f82835f && this.f82836g.equals(aVar.f82836g) && this.f82837h == aVar.f82837h && this.f82838i == aVar.f82838i && this.f82839j == aVar.f82839j && this.f82840k == aVar.f82840k;
        }
        return false;
    }

    public final int hashCode() {
        return this.f82840k.hashCode() + l.b(this.f82839j, l.b(this.f82838i, l.b(this.f82837h, o6.a(h.b(this.f82835f, h.b(this.f82834e, x0.c(this.f82833d, x0.c(this.f82832c, w.b(Boolean.hashCode(this.f82831a) * 31, 31, this.b), 31), 31), 31), 31), 31, this.f82836g), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbH = com.google.android.gms.internal.mlkit_genai_prompt.a.h("DineoutCustomSizeImageTabDataModel(isSelected=", ", title=", this.b, this.f82831a, ", selectedTitleColor=");
        x0.B(sbH, this.f82832c, ", unselectedTitleColor=", this.f82833d, ", selectedTitleStyle=");
        sbH.append(this.f82834e);
        sbH.append(", unselectedTitleStyle=");
        sbH.append(this.f82835f);
        sbH.append(", imageData=");
        sbH.append(this.f82836g);
        sbH.append(", imageWidthPx=");
        sbH.append(this.f82837h);
        sbH.append(", imageHeightPx=");
        l.B(this.f82838i, this.f82839j, ", tabWidthPx=", ", onSelectionChanged=", sbH);
        sbH.append(this.f82840k);
        sbH.append(")");
        return sbH.toString();
    }
}
