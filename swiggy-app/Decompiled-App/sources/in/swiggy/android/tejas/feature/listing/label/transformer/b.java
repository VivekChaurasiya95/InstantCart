package in.swiggy.android.tejas.feature.listing.label.transformer;

import com.swiggy.gandalf.widgets.v2.Label;
import in.swiggy.android.tejas.commons.model.LabelFont;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {
    public static LabelFont a(Label.FontName fontName) {
        fontName.getClass();
        if (fontName.equals(Label.FontName.FONT_NAME_BLACK.INSTANCE)) {
            return LabelFont.BlackFont;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_INVALID.INSTANCE)) {
            return LabelFont.Regular;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_BOLD.INSTANCE)) {
            return LabelFont.Bold;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_EXTRA_BOLD.INSTANCE)) {
            return LabelFont.ExtraBold;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_LIGHT.INSTANCE)) {
            return LabelFont.Light;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_MEDIUM.INSTANCE)) {
            return LabelFont.Medium;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_REGULAR.INSTANCE)) {
            return LabelFont.Regular;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_SEMI_BOLD.INSTANCE)) {
            return LabelFont.SemiBold;
        }
        if (fontName instanceof Label.FontName.Unrecognized) {
            return LabelFont.Regular;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_HEADER_H5.INSTANCE)) {
            return LabelFont.DlsHeader5;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_BUTTON_BT2.INSTANCE)) {
            return LabelFont.DlsButtonBT2;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_HEADER_H1.INSTANCE)) {
            return LabelFont.DlsHeader1;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_HEADER_H2.INSTANCE)) {
            return LabelFont.DlsHeader2;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_HEADER_H3.INSTANCE)) {
            return LabelFont.DlsHeader3;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_HEADER_H3_REG.INSTANCE)) {
            return LabelFont.DlsHeader3Regular;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_HEADER_H3_MED.INSTANCE)) {
            return LabelFont.DlsHeader3Medium;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_HEADER_H4.INSTANCE)) {
            return LabelFont.DlsHeader4;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_SUB_HEADER_S1_REG.INSTANCE)) {
            return LabelFont.DlsSubHeader1Regular;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_SUB_HEADER_S1_BOLD.INSTANCE)) {
            return LabelFont.DlsSubHeader1Bold;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_BODY_B1_REG.INSTANCE)) {
            return LabelFont.DlsBody1Regular;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_BODY_B1_MED.INSTANCE)) {
            return LabelFont.DlsBody1Medium;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_BODY_B1_BOLD.INSTANCE)) {
            return LabelFont.DlsBody1Bold;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_BODY_B2_REG.INSTANCE)) {
            return LabelFont.DlsBody2Regular;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_BODY_B2_MED.INSTANCE)) {
            return LabelFont.DlsBody2Medium;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_BODY_B2_BOLD.INSTANCE)) {
            return LabelFont.DlsBody2Bold;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_BODY_B3_REG.INSTANCE)) {
            return LabelFont.DlsBody3Regular;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_BODY_B3_MED.INSTANCE)) {
            return LabelFont.DlsBody3Medium;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_ALL_CAPS_AC1.INSTANCE)) {
            return LabelFont.DlsAC1;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_BUTTON_TEXT_ACB_T1.INSTANCE)) {
            return LabelFont.DlsButtonBT1;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_BUTTON_TEXT_BT3.INSTANCE)) {
            return LabelFont.DlsButtonBT3;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_BUTTON_TEXT_BT4.INSTANCE)) {
            return LabelFont.DlsButtonBT4;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_BUTTON_TEXT_BT5.INSTANCE)) {
            return LabelFont.DlsButtonBT5;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_TAG_TEXT.INSTANCE)) {
            return LabelFont.DlsTagtext;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_DISCOUNT_HEADER_H1.INSTANCE)) {
            return LabelFont.DlsDiscountHeader1;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_DISCOUNT_SUB_HEADER_S1.INSTANCE)) {
            return LabelFont.DlsDiscountSubHeader1;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_DISCOUNT_HEADER_H2.INSTANCE)) {
            return LabelFont.DlsDiscountHeader2;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_DISCOUNT_HEADER_H3.INSTANCE)) {
            return LabelFont.DlsDiscountHeader3;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_DISCOUNT_HEADER_H4.INSTANCE)) {
            return LabelFont.DlsDiscountHeader4;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_DISCOUNT_SUB_HEADER_S2.INSTANCE)) {
            return LabelFont.DlsDiscountSubHeader2;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE.INSTANCE)) {
            return LabelFont.DlsDiscountOneSubtextLarge;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_DISCOUNT_INACTIVE.INSTANCE)) {
            return LabelFont.DlsDiscountInactive;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_DISCOUNT_BODY_B1.INSTANCE)) {
            return LabelFont.DlsDiscountBody1;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_DISCOUNT_MAIN.INSTANCE)) {
            return LabelFont.DlsDiscountMain;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_DISCOUNT_SUBTEXT.INSTANCE)) {
            return LabelFont.DlsDiscountSubtext;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_DISCOUNT_ONE_TITLE_LARGE.INSTANCE)) {
            return LabelFont.DlsDiscountOneTitleLarge;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_DISCOUNT_ONE_TITLE_SMALL.INSTANCE)) {
            return LabelFont.DlsDiscountOneTitleSmall;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL.INSTANCE)) {
            return LabelFont.DlsDiscountOneSubtextSmall;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_CAPTION_TEXT.INSTANCE)) {
            return LabelFont.DlsCaptiontext;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_V2_BODY2_NEUTRAL_REGULAR.INSTANCE)) {
            return LabelFont.V2Body2NeutralRegular;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_V2_BODY2_NEUTRAL_BOLD.INSTANCE)) {
            return LabelFont.V2Body2NeutralBold;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_V2_BODY3_NEUTRAL_BOLD.INSTANCE)) {
            return LabelFont.V2Body3NeutralBold;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_V2_BODY3_NEUTRAL_MEDIUM.INSTANCE)) {
            return LabelFont.V2Body3NeutralMedium;
        }
        if (fontName.equals(Label.FontName.FONT_NAME_V2_BODY3_NEUTRAL_REGULAR.INSTANCE)) {
            return LabelFont.V2Body3NeutralRegular;
        }
        return fontName.equals(Label.FontName.FONT_NAME_V2_BODY2_NEUTRAL_MEDIUM.INSTANCE) ? LabelFont.V2Body2NeutralMedium : LabelFont.Regular;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((Label.FontName) obj);
    }
}
