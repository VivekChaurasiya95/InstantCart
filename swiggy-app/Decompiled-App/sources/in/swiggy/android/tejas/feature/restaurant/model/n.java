package in.swiggy.android.tejas.feature.restaurant.model;

import com.swiggy.gandalf.widgets.v2.Label;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class n {

    @NotNull
    private final Label.Alignment alignment;

    @NotNull
    private final String backgroundColor;

    @NotNull
    private final String superStatus;

    @NotNull
    private final String superStatusBackgroundColor;

    @NotNull
    private final String superStatusTextColor;

    @NotNull
    private final String textColor;

    @NotNull
    private final String validityMessage;

    public n(String str, String str2, String str3, String str4, Label.Alignment alignment, String str5, String str6) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        alignment.getClass();
        str5.getClass();
        str6.getClass();
        this.superStatus = str;
        this.validityMessage = str2;
        this.backgroundColor = str3;
        this.textColor = str4;
        this.alignment = alignment;
        this.superStatusTextColor = str5;
        this.superStatusBackgroundColor = str6;
    }

    public final Label.Alignment a() {
        return this.alignment;
    }

    public final String b() {
        return this.backgroundColor;
    }

    public final String c() {
        return this.superStatus;
    }

    public final String d() {
        return this.superStatusBackgroundColor;
    }

    public final String e() {
        return this.superStatusTextColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.superStatus, nVar.superStatus) && Intrinsics.e(this.validityMessage, nVar.validityMessage) && Intrinsics.e(this.backgroundColor, nVar.backgroundColor) && Intrinsics.e(this.textColor, nVar.textColor) && Intrinsics.e(this.alignment, nVar.alignment) && Intrinsics.e(this.superStatusTextColor, nVar.superStatusTextColor) && Intrinsics.e(this.superStatusBackgroundColor, nVar.superStatusBackgroundColor);
    }

    public final String f() {
        return this.textColor;
    }

    public final String g() {
        return this.validityMessage;
    }

    public final int hashCode() {
        return this.superStatusBackgroundColor.hashCode() + w.b((this.alignment.hashCode() + w.b(w.b(w.b(this.superStatus.hashCode() * 31, 31, this.validityMessage), 31, this.backgroundColor), 31, this.textColor)) * 31, 31, this.superStatusTextColor);
    }

    public final String toString() {
        String str = this.superStatus;
        String str2 = this.validityMessage;
        String str3 = this.backgroundColor;
        String str4 = this.textColor;
        Label.Alignment alignment = this.alignment;
        String str5 = this.superStatusTextColor;
        String str6 = this.superStatusBackgroundColor;
        StringBuilder sbW = w.w("SuperPlanValidityWidget(superStatus=", str, ", validityMessage=", str2, ", backgroundColor=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", textColor=", str4, ", alignment=");
        sbW.append(alignment);
        sbW.append(", superStatusTextColor=");
        sbW.append(str5);
        sbW.append(", superStatusBackgroundColor=");
        return androidx.camera.camera2.internal.l.v(sbW, str6, ")");
    }
}
