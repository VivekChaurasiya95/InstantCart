package in.swiggy.android.widget.grid.open.item.v4.compose.kit;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72661a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextStyleV2 f72662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextColor f72663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f72664e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f72665f;

    public l(String str, String str2, TextStyleV2 textStyleV2, TextColor textColor, Integer num, boolean z) {
        textStyleV2.getClass();
        textColor.getClass();
        this.f72661a = str;
        this.b = str2;
        this.f72662c = textStyleV2;
        this.f72663d = textColor;
        this.f72664e = num;
        this.f72665f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f72661a.equals(lVar.f72661a) && Intrinsics.e(this.b, lVar.b) && this.f72662c == lVar.f72662c && this.f72663d == lVar.f72663d && Intrinsics.e(this.f72664e, lVar.f72664e) && this.f72665f == lVar.f72665f;
    }

    public final int hashCode() {
        int iHashCode = this.f72661a.hashCode() * 31;
        String str = this.b;
        int iC = x0.c(this.f72663d, com.swiggy.gandalf.widgets.v2.h.b(this.f72662c, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
        Integer num = this.f72664e;
        return Boolean.hashCode(this.f72665f) + ((iC + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("OpenItemV4AttributeUiModel(text=", this.f72661a, ", iconUrl=", this.b, ", textStyle=");
        j4.s(this.f72663d, this.f72662c, ", textColor=", ", backgroundColorArgb=", sbW);
        sbW.append(this.f72664e);
        sbW.append(", isSwitchStyled=");
        sbW.append(this.f72665f);
        sbW.append(")");
        return sbW.toString();
    }
}
