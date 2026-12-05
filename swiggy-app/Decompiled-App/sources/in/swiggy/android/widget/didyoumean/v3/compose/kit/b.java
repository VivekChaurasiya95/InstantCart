package in.swiggy.android.widget.didyoumean.v3.compose.kit;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k2;
import in.swiggy.android.widget.compose.kit.l2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f70260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f70261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f70262e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f70263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f70264g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextStyleV2 f70265h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextColor f70266i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final TextStyleV2 f70267j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final TextColor f70268k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f70269l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f70270m;
    public final boolean n;
    public final in.swiggy.android.widget.griddishfirst.view.di.a o;
    public final in.swiggy.android.widget.griddishfirst.view.di.a p;
    public final String q;

    public b(String str, ArrayList arrayList, ArrayList arrayList2, String str2, String str3, TextStyleV2 textStyleV2, TextColor textColor, TextStyleV2 textStyleV3, TextColor textColor2, int i2, int i3, boolean z) {
        k2 k2Var = new k2(1.0f);
        textStyleV2.getClass();
        textColor.getClass();
        textStyleV3.getClass();
        textColor2.getClass();
        this.f70260c = str;
        this.f70261d = arrayList;
        this.f70262e = arrayList2;
        this.f70263f = str2;
        this.f70264g = str3;
        this.f70265h = textStyleV2;
        this.f70266i = textColor;
        this.f70267j = textStyleV3;
        this.f70268k = textColor2;
        this.f70269l = i2;
        this.f70270m = i3;
        this.n = z;
        this.o = k2Var;
        this.p = l2.b;
        this.q = "did_you_mean_v3";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f70260c, bVar.f70260c) && Intrinsics.e(this.f70261d, bVar.f70261d) && Intrinsics.e(this.f70262e, bVar.f70262e) && Intrinsics.e(this.f70263f, bVar.f70263f) && Intrinsics.e(this.f70264g, bVar.f70264g) && this.f70265h == bVar.f70265h && this.f70266i == bVar.f70266i && this.f70267j == bVar.f70267j && this.f70268k == bVar.f70268k && this.f70269l == bVar.f70269l && this.f70270m == bVar.f70270m && this.n == bVar.n && Intrinsics.e(this.o, bVar.o) && Intrinsics.e(this.p, bVar.p);
    }

    public final int hashCode() {
        return this.p.hashCode() + h.c(this.o, w.c(l.b(this.f70270m, l.b(this.f70269l, x0.c(this.f70268k, h.b(this.f70267j, x0.c(this.f70266i, h.b(this.f70265h, w.b(w.b(androidx.activity.a.c(this.f70262e, androidx.activity.a.c(this.f70261d, this.f70260c.hashCode() * 31, 31), 31), 31, this.f70263f), 31, this.f70264g), 31), 31), 31), 31), 31), 31), 31, this.n), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.q;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.p;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f70260c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.o;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DidYouMeanV3UiItem(id=");
        sb.append(this.f70260c);
        sb.append(", title=");
        sb.append(this.f70261d);
        sb.append(", subtitle=");
        sb.append(this.f70262e);
        sb.append(", titleAccessibilityText=");
        sb.append(this.f70263f);
        sb.append(", subtitleAccessibilityText=");
        sb.append(this.f70264g);
        sb.append(", titleTextStyle=");
        sb.append(this.f70265h);
        sb.append(", titleTextColor=");
        in.swiggy.android.widget.deal.and.offer.compose.kit.b.e(this.f70266i, this.f70267j, ", subtitleTextStyle=", ", subtitleTextColor=", sb);
        sb.append(this.f70268k);
        sb.append(", topPaddingPx=");
        sb.append(this.f70269l);
        sb.append(", subtitleTopPaddingPx=");
        h.B(sb, this.f70270m, ", isSubtitleVisible=", this.n, ", widthDimension=");
        sb.append(this.o);
        sb.append(", heightDimension=");
        sb.append(this.p);
        sb.append(")");
        return sb.toString();
    }
}
