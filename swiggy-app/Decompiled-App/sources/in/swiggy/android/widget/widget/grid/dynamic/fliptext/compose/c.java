package in.swiggy.android.widget.widget.grid.dynamic.fliptext.compose;

import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f78978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f78979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f78980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f78981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f78982g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f78983h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f78984i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f78985j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final DynamicFlipTextAlignment f78986k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f78987l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.widget.griddishfirst.view.di.a f78988m;

    public c(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, DynamicFlipTextAlignment dynamicFlipTextAlignment, in.swiggy.android.widget.griddishfirst.view.di.a aVar, in.swiggy.android.widget.griddishfirst.view.di.a aVar2) {
        dynamicFlipTextAlignment.getClass();
        this.f78978c = str;
        this.f78979d = str2;
        this.f78980e = str3;
        this.f78981f = str4;
        this.f78982g = str5;
        this.f78983h = str6;
        this.f78984i = str7;
        this.f78985j = str8;
        this.f78986k = dynamicFlipTextAlignment;
        this.f78987l = aVar;
        this.f78988m = aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f78978c, cVar.f78978c) && Intrinsics.e(this.f78979d, cVar.f78979d) && Intrinsics.e(this.f78980e, cVar.f78980e) && Intrinsics.e(this.f78981f, cVar.f78981f) && Intrinsics.e(this.f78982g, cVar.f78982g) && Intrinsics.e(this.f78983h, cVar.f78983h) && Intrinsics.e(this.f78984i, cVar.f78984i) && Intrinsics.e(this.f78985j, cVar.f78985j) && this.f78986k == cVar.f78986k && Intrinsics.e(this.f78987l, cVar.f78987l) && Intrinsics.e(this.f78988m, cVar.f78988m);
    }

    public final int hashCode() {
        int iHashCode = this.f78978c.hashCode() * 31;
        String str = this.f78979d;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f78980e;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f78981f;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f78982g;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f78983h;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f78984i;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f78985j;
        return this.f78988m.hashCode() + h.c(this.f78987l, (this.f78986k.hashCode() + ((iHashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31)) * 31, 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.f78988m;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f78978c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.f78987l;
    }

    public final String toString() {
        StringBuilder sbW = w.w("WidgetGridDynamicFliptextUiItem(id=", this.f78978c, ", logoLottieUrl=", this.f78979d, ", logoImage=");
        androidx.compose.ui.unit.a.z(sbW, this.f78980e, ", ctaLottieUrl=", this.f78981f, ", ctaImage=");
        androidx.compose.ui.unit.a.z(sbW, this.f78982g, ", bgImage=", this.f78983h, ", title=");
        androidx.compose.ui.unit.a.z(sbW, this.f78984i, ", titleColor=", this.f78985j, ", textAlignment=");
        sbW.append(this.f78986k);
        sbW.append(", widthDimension=");
        sbW.append(this.f78987l);
        sbW.append(", heightDimension=");
        sbW.append(this.f78988m);
        sbW.append(")");
        return sbW.toString();
    }
}
