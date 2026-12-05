package in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox;

import com.swiggy.gandalf.widgets.v2.TextBoxV2;
import in.swiggy.android.tejas.commons.model.LabelFont;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        TextBoxV2.TextStyle.FontName fontName = (TextBoxV2.TextStyle.FontName) obj;
        fontName.getClass();
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_BLACK.INSTANCE)) {
            return LabelFont.BlackFont;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_BOLD.INSTANCE)) {
            return LabelFont.Bold;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_EXTRA_BOLD.INSTANCE)) {
            return LabelFont.ExtraBold;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_LIGHT.INSTANCE)) {
            return LabelFont.Light;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_MEDIUM.INSTANCE)) {
            return LabelFont.Medium;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_REGULAR.INSTANCE)) {
            return LabelFont.Regular;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_SEMI_BOLD.INSTANCE)) {
            return LabelFont.SemiBold;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_HEADER_H5.INSTANCE)) {
            return LabelFont.DlsHeader5;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_HEADER_H1.INSTANCE)) {
            return LabelFont.DlsHeader1;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_HEADER_H2.INSTANCE)) {
            return LabelFont.DlsHeader2;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_HEADER_H3.INSTANCE)) {
            return LabelFont.DlsHeader3;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_HEADER_H4.INSTANCE)) {
            return LabelFont.DlsHeader4;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_BUTTON_BT2.INSTANCE)) {
            return LabelFont.DlsButtonBT2;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_HEADER_H3_REG.INSTANCE)) {
            return LabelFont.DlsHeader3Regular;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_HEADER_H3_MED.INSTANCE)) {
            return LabelFont.DlsHeader3Medium;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_SUB_HEADER_S1_REG.INSTANCE)) {
            return LabelFont.DlsSubHeader1Regular;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_SUB_HEADER_S1_BOLD.INSTANCE)) {
            return LabelFont.DlsSubHeader1Bold;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_BODY_B1_REG.INSTANCE)) {
            return LabelFont.DlsBody1Regular;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_BODY_B1_MED.INSTANCE)) {
            return LabelFont.DlsBody1Medium;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_BODY_B1_BOLD.INSTANCE)) {
            return LabelFont.DlsBody1Bold;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_BODY_B2_REG.INSTANCE)) {
            return LabelFont.DlsBody2Regular;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_BODY_B2_MED.INSTANCE)) {
            return LabelFont.DlsBody2Medium;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_BODY_B2_BOLD.INSTANCE)) {
            return LabelFont.DlsBody2Bold;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_BODY_B3_REG.INSTANCE)) {
            return LabelFont.DlsBody3Regular;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_BODY_B3_MED.INSTANCE)) {
            return LabelFont.DlsBody3Medium;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_ALL_CAPS_AC1.INSTANCE)) {
            return LabelFont.DlsAC1;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_BUTTON_TEXT_ACB_T1.INSTANCE)) {
            return LabelFont.DlsButtonBT1;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_BUTTON_TEXT_BT3.INSTANCE)) {
            return LabelFont.DlsButtonBT3;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_BUTTON_TEXT_BT4.INSTANCE)) {
            return LabelFont.DlsButtonBT4;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_BUTTON_TEXT_BT5.INSTANCE)) {
            return LabelFont.DlsButtonBT5;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_TAG_TEXT.INSTANCE)) {
            return LabelFont.DlsTagtext;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_DISCOUNT_HEADER_H1.INSTANCE)) {
            return LabelFont.DlsDiscountHeader1;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_DISCOUNT_SUB_HEADER_S1.INSTANCE)) {
            return LabelFont.DlsDiscountSubHeader1;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_DISCOUNT_HEADER_H2.INSTANCE)) {
            return LabelFont.DlsDiscountHeader2;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_DISCOUNT_HEADER_H3.INSTANCE)) {
            return LabelFont.DlsDiscountHeader3;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_DISCOUNT_HEADER_H4.INSTANCE)) {
            return LabelFont.DlsDiscountHeader4;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_DISCOUNT_SUB_HEADER_S2.INSTANCE)) {
            return LabelFont.DlsDiscountSubHeader2;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE.INSTANCE)) {
            return LabelFont.DlsDiscountOneSubtextLarge;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_DISCOUNT_INACTIVE.INSTANCE)) {
            return LabelFont.DlsDiscountInactive;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_DISCOUNT_BODY_B1.INSTANCE)) {
            return LabelFont.DlsDiscountBody1;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_DISCOUNT_MAIN.INSTANCE)) {
            return LabelFont.DlsDiscountMain;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_DISCOUNT_SUBTEXT.INSTANCE)) {
            return LabelFont.DlsDiscountSubtext;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_DISCOUNT_ONE_TITLE_LARGE.INSTANCE)) {
            return LabelFont.DlsDiscountOneTitleLarge;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_DISCOUNT_ONE_TITLE_SMALL.INSTANCE)) {
            return LabelFont.DlsDiscountOneTitleSmall;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL.INSTANCE)) {
            return LabelFont.DlsDiscountOneSubtextSmall;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_CAPTION_TEXT.INSTANCE)) {
            return LabelFont.DlsCaptiontext;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD.INSTANCE)) {
            return LabelFont.V2OverlineNeutralBold;
        }
        if (Intrinsics.e(fontName, TextBoxV2.TextStyle.FontName.FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD_SPACED.INSTANCE)) {
            return LabelFont.V2OverlineNeutralBoldSpaced;
        }
        return null;
    }
}
