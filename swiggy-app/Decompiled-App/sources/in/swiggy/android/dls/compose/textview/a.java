package in.swiggy.android.dls.compose.textview;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.text.s0;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.d f44532a = new androidx.compose.ui.text.d();

    public final void a(TextStyleV2 textStyleV2, TextColor textColor, int i2, int i3, androidx.compose.runtime.m mVar, int i4) {
        int i5;
        TextStyleV2 textStyleV3;
        textStyleV2.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1842279416);
        if ((i4 & 6) == 0) {
            i5 = (i0Var.e(textStyleV2.ordinal()) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= i0Var.e(textColor == null ? -1 : textColor.ordinal()) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= i0Var.e(i2) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= i0Var.e(i3) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= (32768 & i4) == 0 ? i0Var.g(this) : i0Var.i(this) ? 16384 : 8192;
        }
        if ((i5 & 9363) == 9362 && i0Var.I()) {
            i0Var.c0();
            textStyleV3 = textStyleV2;
        } else {
            textStyleV3 = textStyleV2;
            s0 s0VarA = androidx.compose.ui.text.android.k.f(textStyleV3, i0Var).f8379a;
            if (textColor != null) {
                s0VarA = s0.a(s0VarA, androidx.compose.ui.text.android.k.e(textColor, i0Var), 0L, null, null, 0L, null, 65534);
            }
            this.f44532a.a(s0VarA, i2, i3);
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.composer.feature.calendar.c(this, textStyleV3, textColor, i2, i3, i4);
        }
    }

    public final int b() {
        return this.f44532a.f8393a.length();
    }

    public final int c(TextStyle textStyle, TextColor textColor, i0 i0Var, int i2) {
        textStyle.getClass();
        i0Var.j0(790324634);
        s0 s0VarA = androidx.compose.ui.text.android.k.g(textStyle, i0Var).f8379a;
        if (textColor != null) {
            s0VarA = s0.a(s0VarA, androidx.compose.ui.text.android.k.e(textColor, i0Var), 0L, null, null, 0L, null, 65534);
        }
        int i3 = this.f44532a.i(s0VarA);
        i0Var.s(false);
        return i3;
    }

    public final int d(TextStyleV2 textStyleV2, TextColor textColor, i0 i0Var, int i2) {
        textStyleV2.getClass();
        i0Var.j0(468243454);
        s0 s0VarA = androidx.compose.ui.text.android.k.f(textStyleV2, i0Var).f8379a;
        if (textColor != null) {
            s0VarA = s0.a(s0VarA, androidx.compose.ui.text.android.k.e(textColor, i0Var), 0L, null, null, 0L, null, 65534);
        }
        int i3 = this.f44532a.i(s0VarA);
        i0Var.s(false);
        return i3;
    }
}
