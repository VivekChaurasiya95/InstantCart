package in.swiggy.android.mxn.coloredChips;

import androidx.appcompat.widget.a1;
import defpackage.w;
import in.swiggy.dls.common_component_kit.model.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f58376a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f58377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f58378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f58379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f58380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f58381g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l f58382h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f58383i;

    public b(String str, Function0 function0, Integer num, boolean z, a aVar, String str2, String str3, l lVar, Integer num2) {
        str.getClass();
        this.f58376a = str;
        this.b = function0;
        this.f58377c = num;
        this.f58378d = z;
        this.f58379e = aVar;
        this.f58380f = str2;
        this.f58381g = str3;
        this.f58382h = lVar;
        this.f58383i = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f58376a, bVar.f58376a) && this.b.equals(bVar.b) && this.f58377c.equals(bVar.f58377c) && this.f58378d == bVar.f58378d && this.f58379e.equals(bVar.f58379e) && Intrinsics.e(this.f58380f, bVar.f58380f) && Intrinsics.e(this.f58381g, bVar.f58381g) && this.f58382h.equals(bVar.f58382h) && Intrinsics.e(this.f58383i, bVar.f58383i);
    }

    public final int hashCode() {
        int iHashCode = (this.f58379e.hashCode() + w.c(com.swiggy.gandalf.widgets.v2.h.d(this.f58377c, androidx.activity.a.e(this.b, this.f58376a.hashCode() * 31, 31), 31), 31, this.f58378d)) * 31;
        String str = this.f58380f;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f58381g;
        int iHashCode3 = (this.f58382h.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        Integer num = this.f58383i;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GradientInlineChipDataModel(labelText=");
        sb.append(this.f58376a);
        sb.append(", onClick=");
        sb.append(this.b);
        sb.append(", borderWidth=");
        sb.append(this.f58377c);
        sb.append(", isBorderWithGradient=");
        sb.append(this.f58378d);
        sb.append(", filterType=");
        sb.append(this.f58379e);
        sb.append(", prefixIconUrl=");
        sb.append(this.f58380f);
        sb.append(", suffixIconUrl=");
        sb.append(this.f58381g);
        sb.append(", labelPadding=");
        sb.append(this.f58382h);
        sb.append(", chipFillColor=");
        return a1.l(sb, this.f58383i, ")");
    }
}
