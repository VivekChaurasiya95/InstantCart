package in.swiggy.android.widget.removefilter.v3.compose.kit;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.compose.kit.c2;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f76756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f76757e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextStyleV2 f76758f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TextStyleV2 f76759g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextColor f76760h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextColor f76761i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f76762j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f76763k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f76764l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f76765m;
    public final int n;
    public final int o;

    public b(String str, ArrayList arrayList, String str2, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, TextColor textColor, TextColor textColor2, int i2, int i3, int i4, int i5, int i6, int i7) {
        textStyleV2.getClass();
        textStyleV3.getClass();
        textColor.getClass();
        textColor2.getClass();
        this.f76755c = str;
        this.f76756d = arrayList;
        this.f76757e = str2;
        this.f76758f = textStyleV2;
        this.f76759g = textStyleV3;
        this.f76760h = textColor;
        this.f76761i = textColor2;
        this.f76762j = i2;
        this.f76763k = i3;
        this.f76764l = i4;
        this.f76765m = i5;
        this.n = i6;
        this.o = i7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f76755c, bVar.f76755c) && Intrinsics.e(this.f76756d, bVar.f76756d) && Intrinsics.e(this.f76757e, bVar.f76757e) && this.f76758f == bVar.f76758f && this.f76759g == bVar.f76759g && this.f76760h == bVar.f76760h && this.f76761i == bVar.f76761i && this.f76762j == bVar.f76762j && this.f76763k == bVar.f76763k && this.f76764l == bVar.f76764l && this.f76765m == bVar.f76765m && this.n == bVar.n && this.o == bVar.o;
    }

    public final int hashCode() {
        int iC = androidx.activity.a.c(this.f76756d, this.f76755c.hashCode() * 31, 31);
        String str = this.f76757e;
        return Integer.hashCode(this.o) + l.b(this.n, l.b(this.f76765m, l.b(this.f76764l, l.b(this.f76763k, l.b(this.f76762j, x0.c(this.f76761i, x0.c(this.f76760h, h.b(this.f76759g, h.b(this.f76758f, (iC + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return "remove_filter_v3";
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f76755c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RemoveFilterV3UiItem(id=");
        sb.append(this.f76755c);
        sb.append(", title=");
        sb.append(this.f76756d);
        sb.append(", ctaText=");
        sb.append(this.f76757e);
        sb.append(", titleTextStyle=");
        sb.append(this.f76758f);
        sb.append(", ctaTextStyle=");
        j4.s(this.f76760h, this.f76759g, ", titleColor=", ", ctaColor=", sb);
        sb.append(this.f76761i);
        sb.append(", paddingStartPx=");
        sb.append(this.f76762j);
        sb.append(", paddingTopPx=");
        l.B(this.f76763k, this.f76764l, ", paddingEndPx=", ", paddingBottomPx=", sb);
        l.B(this.f76765m, this.n, ", titleTopPaddingPx=", ", ctaTopPaddingPx=", sb);
        return l.r(sb, this.o, ")");
    }
}
