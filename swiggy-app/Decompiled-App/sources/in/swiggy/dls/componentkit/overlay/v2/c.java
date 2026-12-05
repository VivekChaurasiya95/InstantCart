package in.swiggy.dls.componentkit.overlay.v2;

import android.content.Context;
import android.graphics.drawable.Drawable;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextDecoration;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.textview.n;
import in.swiggy.android.dls.textview.o;
import in.swiggy.android.dls.textview.q;
import in.swiggy.android.dls.textview.y;
import in.swiggy.dls.componentkit.f;
import in.swiggy.dls.componentkit.nuggets.imagechicletcard.OfferType;
import in.swiggy.dls.componentkit.nuggets.imagechicletcard.g;
import in.swiggy.dls.componentkit.overlay.i;
import in.swiggy.dls.componentkit.overlay.j;
import java.util.ArrayList;
import kotlin.collections.a0;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static float f81496a = -1.0f;

    public static a a(Context context, g gVar) {
        TextColor textColor;
        int i2;
        int i3;
        int i4;
        Drawable drawableQ;
        context.getClass();
        String str = gVar != null ? gVar.f81230a : null;
        OfferType offerType = gVar != null ? gVar.f81231c : null;
        Integer numValueOf = gVar != null ? Integer.valueOf(gVar.f81232d) : null;
        TextStyleV2 textStyleV2 = gVar != null ? gVar.b : null;
        if (str == null || str.length() == 0) {
            return null;
        }
        int i5 = offerType == null ? -1 : b.f81495a[offerType.ordinal()];
        if (i5 == 1) {
            int i6 = in.swiggy.dls.componentkit.d.dls_ck_cd_offer_overlay_bg;
            int i7 = f.dls_ck_crazy_deal_icon;
            textColor = TextColor.COLOR_NOTEWORTHY;
            i2 = h.spacing_x_small;
            i3 = i6;
            i4 = i7;
        } else if (i5 == 2) {
            i4 = f.dls_ck_ic_cashback_rupee_symbol_new;
            i3 = in.swiggy.dls.componentkit.d.dls_ck_cashback_divider_bg;
            textColor = TextColor.TEXT_COLOR_OVERLAY_HEADING;
            i2 = h.spacing_x_small;
        } else if (i5 != 3) {
            textColor = TextColor.TEXT_COLOR_OVERLAY_SUBHEADING;
            i4 = -1;
            i2 = h.spacing_0;
            i3 = -1;
        } else {
            int i8 = in.swiggy.dls.componentkit.d.dls_ck_cashback_divider_bg;
            TextColor textColor2 = TextColor.TEXT_COLOR_OVERLAY_HEADING;
            i2 = h.spacing_x_small;
            textColor = textColor2;
            i3 = i8;
            i4 = -1;
        }
        if (textStyleV2 == null) {
            textStyleV2 = TextStyleV2.CAPTION_NEUTRAL_BLACK;
        }
        ArrayList arrayListL = a0.l(new o(" ".concat(str), new y(textStyleV2, textColor, TextDecoration.NONE, false)));
        if (i4 != -1 && (drawableQ = com.bumptech.glide.e.q(context, i4)) != null) {
            if (f81496a == -1.0f) {
                f81496a = in.swiggy.android.menupage.fragment.g.j(12.0f, context);
            }
            float intrinsicWidth = drawableQ.getIntrinsicWidth() / drawableQ.getIntrinsicHeight();
            float f2 = f81496a;
            drawableQ.setBounds(0, 0, (int) (intrinsicWidth * f2), (int) f2);
            arrayListL.add(0, new n(drawableQ, (Integer) null, true));
        }
        return new a(new q(arrayListL, 6), i3, i2, numValueOf != null ? numValueOf.intValue() : in.swiggy.dls.componentkit.e.dls_ck_dimen_24dp);
    }

    public static q b(String str, j jVar) {
        if (str == null || str.length() == 0) {
            return null;
        }
        TextStyle textStyle = jVar instanceof in.swiggy.dls.componentkit.overlay.h ? TextStyle.DISCOUNT_SUBHEADER1 : TextStyle.DISCOUNT_SUBHEADER2;
        TextColor textColor = jVar instanceof i ? TextColor.TEXT_COLOR_OVERLAY_SUBHEADING : TextColor.TEXT_COLOR_OVERLAY_SUBHEADING;
        TextStyleV2 textStyleV2I0 = com.facebook.appevents.c.I0(textStyle);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o(str, new y(textStyleV2I0, textColor, TextDecoration.NONE, com.facebook.appevents.c.A(textStyle))));
        return new q(arrayList, 14);
    }

    public static q c(String str, j jVar, boolean z, boolean z2, TextColor textColor, boolean z3) {
        TextStyle textStyle;
        jVar.getClass();
        int i2 = 14;
        if ((str == null || str.length() == 0) && z3) {
            return new q(z.c(new o("", null)), i2);
        }
        if (str == null || str.length() == 0) {
            return null;
        }
        int length = str.length();
        if (jVar instanceof in.swiggy.dls.componentkit.overlay.h) {
            textStyle = (((in.swiggy.dls.componentkit.overlay.h) jVar).f81477c || z2 || (z && length >= 9)) ? TextStyle.DISCOUNT_HEADER2 : TextStyle.DISCOUNT_HEADER1;
        } else if (z2) {
            textStyle = TextStyle.DISCOUNT_HEADER4;
        } else {
            textStyle = (length <= 10 || !z) ? TextStyle.DISCOUNT_HEADER3 : TextStyle.DISCOUNT_HEADER4;
        }
        TextStyleV2 textStyleV2I0 = com.facebook.appevents.c.I0(textStyle);
        if (textColor == null) {
            textColor = TextColor.TEXT_COLOR_OVERLAY_HEADING;
        }
        return new q(z.c(new o(str, new y(textStyleV2I0, textColor, TextDecoration.NONE, com.facebook.appevents.c.A(textStyle)))), i2);
    }

    public static /* synthetic */ q d(String str, j jVar, boolean z, boolean z2, TextColor textColor, boolean z3, int i2) {
        if ((i2 & 16) != 0) {
            textColor = null;
        }
        TextColor textColor2 = textColor;
        if ((i2 & 32) != 0) {
            z3 = false;
        }
        return c(str, jVar, z, z2, textColor2, z3);
    }

    public static q e(String str) {
        q qVar;
        if (str != null) {
            if (str.length() == 0) {
                qVar = null;
            } else {
                TextStyle textStyle = TextStyle.DISCOUNT_HEADER3;
                qVar = new q(z.c(new o(str, new y(com.facebook.appevents.c.I0(textStyle), TextColor.TEXT_COLOR_OVERLAY_HEADING, TextDecoration.NONE, com.facebook.appevents.c.A(textStyle)))), 14);
            }
            if (qVar != null) {
                return qVar;
            }
        }
        return null;
    }
}
