package in.swiggy.dls.componentkit.vegmode;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final VegModeToggleState f82253a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f82254c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f82255d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f82256e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f82257f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f82258g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f82259h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextStyleV2 f82260i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f82261j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Integer f82262k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f82263l;

    public a(VegModeToggleState vegModeToggleState, String str, Function1 function1, int i2, boolean z, boolean z2, float f2, int i3, TextStyleV2 textStyleV2, int i4, Integer num, boolean z3) {
        vegModeToggleState.getClass();
        str.getClass();
        textStyleV2.getClass();
        this.f82253a = vegModeToggleState;
        this.b = str;
        this.f82254c = function1;
        this.f82255d = i2;
        this.f82256e = z;
        this.f82257f = z2;
        this.f82258g = f2;
        this.f82259h = i3;
        this.f82260i = textStyleV2;
        this.f82261j = i4;
        this.f82262k = num;
        this.f82263l = z3;
    }

    public final int a() {
        return this.f82259h;
    }

    public final Function1 b() {
        return this.f82254c;
    }

    public final boolean c() {
        return this.f82257f;
    }

    public final TextStyleV2 d() {
        return this.f82260i;
    }

    public final String e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f82253a == aVar.f82253a && Intrinsics.e(this.b, aVar.b) && this.f82254c.equals(aVar.f82254c) && this.f82255d == aVar.f82255d && this.f82256e == aVar.f82256e && this.f82257f == aVar.f82257f && Float.compare(this.f82258g, aVar.f82258g) == 0 && this.f82259h == aVar.f82259h && this.f82260i == aVar.f82260i && this.f82261j == aVar.f82261j && Intrinsics.e(this.f82262k, aVar.f82262k) && this.f82263l == aVar.f82263l;
    }

    public final VegModeToggleState f() {
        return this.f82253a;
    }

    public final int g() {
        return this.f82261j;
    }

    public final float h() {
        return this.f82258g;
    }

    public final int hashCode() {
        int iB = l.b(this.f82261j, h.b(this.f82260i, l.b(this.f82259h, a1.c(this.f82258g, w.c(w.c(l.b(this.f82255d, androidx.activity.a.b(w.b(this.f82253a.hashCode() * 31, 31, this.b), 31, this.f82254c), 31), 31, this.f82256e), 31, this.f82257f), 31), 31), 31), 31);
        Integer num = this.f82262k;
        return Boolean.hashCode(this.f82263l) + ((iB + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final boolean i() {
        return this.f82263l;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VegModeDataModel(toggleState=");
        sb.append(this.f82253a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", onClick=");
        sb.append(this.f82254c);
        sb.append(", pulseColor=");
        sb.append(this.f82255d);
        sb.append(", shouldSupportBlinkAnimation=");
        com.airbnb.lottie.compose.a.A(sb, this.f82256e, ", shouldSupportShadowAnimation=", this.f82257f, ", widthMultiplier=");
        sb.append(this.f82258g);
        sb.append(", height=");
        sb.append(this.f82259h);
        sb.append(", textStyle=");
        sb.append(this.f82260i);
        sb.append(", vegModeToggleMargin=");
        sb.append(this.f82261j);
        sb.append(", parentWidth=");
        sb.append(this.f82262k);
        sb.append(", willShowPopup=");
        sb.append(this.f82263l);
        sb.append(")");
        return sb.toString();
    }
}
