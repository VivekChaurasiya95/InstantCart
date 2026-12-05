package in.swiggy.android.tejas.commons.listing.grid.transformer.v2;

import com.swiggy.gandalf.widgets.v2.FontName;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/transformer/v2/FontTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "<init>", "()V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/FontName;)Lin/swiggy/android/tejas/commons/model/LabelFont;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FontTransformer implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public LabelFont transform(@NotNull FontName t) {
        t.getClass();
        if (Intrinsics.e(t, FontName.FONT_NAME_BLACK.INSTANCE)) {
            return LabelFont.BlackFont;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_BOLD.INSTANCE)) {
            return LabelFont.Bold;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_EXTRA_BOLD.INSTANCE)) {
            return LabelFont.ExtraBold;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_LIGHT.INSTANCE)) {
            return LabelFont.Light;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_MEDIUM.INSTANCE)) {
            return LabelFont.Medium;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_REGULAR.INSTANCE)) {
            return LabelFont.Regular;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_SEMI_BOLD.INSTANCE)) {
            return LabelFont.SemiBold;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_HEADER_H5.INSTANCE)) {
            return LabelFont.DlsHeader5;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_HEADER_H1.INSTANCE)) {
            return LabelFont.DlsHeader1;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_HEADER_H2.INSTANCE)) {
            return LabelFont.DlsHeader2;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_HEADER_H3.INSTANCE)) {
            return LabelFont.DlsHeader3;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_HEADER_H4.INSTANCE)) {
            return LabelFont.DlsHeader4;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_BUTTON_BT2.INSTANCE)) {
            return LabelFont.DlsButtonBT2;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_HEADER_H3_REG.INSTANCE)) {
            return LabelFont.DlsHeader3Regular;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_HEADER_H3_MED.INSTANCE)) {
            return LabelFont.DlsHeader3Medium;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_SUB_HEADER_S1_REG.INSTANCE)) {
            return LabelFont.DlsSubHeader1Regular;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_SUB_HEADER_S1_BOLD.INSTANCE)) {
            return LabelFont.DlsSubHeader1Bold;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_BODY_B1_REG.INSTANCE)) {
            return LabelFont.DlsBody1Regular;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_BODY_B1_MED.INSTANCE)) {
            return LabelFont.DlsBody1Medium;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_BODY_B1_BOLD.INSTANCE)) {
            return LabelFont.DlsBody1Bold;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_BODY_B2_REG.INSTANCE)) {
            return LabelFont.DlsBody2Regular;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_BODY_B2_MED.INSTANCE)) {
            return LabelFont.DlsBody2Medium;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_BODY_B2_BOLD.INSTANCE)) {
            return LabelFont.DlsBody2Bold;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_BODY_B3_REG.INSTANCE)) {
            return LabelFont.DlsBody3Regular;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_BODY_B3_MED.INSTANCE)) {
            return LabelFont.DlsBody3Medium;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_ALL_CAPS_AC1.INSTANCE)) {
            return LabelFont.DlsAC1;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_BUTTON_TEXT_ACB_T1.INSTANCE)) {
            return LabelFont.DlsButtonBT1;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_BUTTON_TEXT_BT3.INSTANCE)) {
            return LabelFont.DlsButtonBT3;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_BUTTON_TEXT_BT4.INSTANCE)) {
            return LabelFont.DlsButtonBT4;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_BUTTON_TEXT_BT5.INSTANCE)) {
            return LabelFont.DlsButtonBT5;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_TAG_TEXT.INSTANCE)) {
            return LabelFont.DlsTagtext;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_DISCOUNT_HEADER_H1.INSTANCE)) {
            return LabelFont.DlsDiscountHeader1;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_DISCOUNT_SUB_HEADER_S1.INSTANCE)) {
            return LabelFont.DlsDiscountSubHeader1;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_DISCOUNT_HEADER_H2.INSTANCE)) {
            return LabelFont.DlsDiscountHeader2;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_DISCOUNT_HEADER_H3.INSTANCE)) {
            return LabelFont.DlsDiscountHeader3;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_DISCOUNT_HEADER_H4.INSTANCE)) {
            return LabelFont.DlsDiscountHeader4;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_DISCOUNT_SUB_HEADER_S2.INSTANCE)) {
            return LabelFont.DlsDiscountSubHeader2;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE.INSTANCE)) {
            return LabelFont.DlsDiscountOneSubtextLarge;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_DISCOUNT_INACTIVE.INSTANCE)) {
            return LabelFont.DlsDiscountInactive;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_DISCOUNT_BODY_B1.INSTANCE)) {
            return LabelFont.DlsDiscountBody1;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_DISCOUNT_MAIN.INSTANCE)) {
            return LabelFont.DlsDiscountMain;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_DISCOUNT_SUBTEXT.INSTANCE)) {
            return LabelFont.DlsDiscountSubtext;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_DISCOUNT_ONE_TITLE_LARGE.INSTANCE)) {
            return LabelFont.DlsDiscountOneTitleLarge;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_DISCOUNT_ONE_TITLE_SMALL.INSTANCE)) {
            return LabelFont.DlsDiscountOneTitleSmall;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL.INSTANCE)) {
            return LabelFont.DlsDiscountOneSubtextSmall;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_CAPTION_TEXT.INSTANCE)) {
            return LabelFont.DlsCaptiontext;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_HERO_NEUTRAL_BLACK.INSTANCE)) {
            return LabelFont.V2HeroNeutralBlack;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_HERO_NEUTRAL_BOLD.INSTANCE)) {
            return LabelFont.V2HeroNeutralBold;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_HEADER1_NEUTRAL_BLACK.INSTANCE)) {
            return LabelFont.V2Header1NeutralBlack;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_HEADER1_NEUTRAL_BOLD.INSTANCE)) {
            return LabelFont.V2Header1NeutralBold;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_HEADER2_NEUTRAL_BLACK.INSTANCE)) {
            return LabelFont.V2Header2NeutralBlack;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_HEADER2_NEUTRAL_BOLD.INSTANCE)) {
            return LabelFont.V2Header2NeutralBold;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_SUBHEADING1_NEUTRAL_BOLD.INSTANCE)) {
            return LabelFont.V2Subheading1NeutralBlack;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_SUBHEADING1_NEUTRAL_MEDIUM.INSTANCE)) {
            return LabelFont.V2Subheading1NeutralMedium;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_BODY1_NEUTRAL_BLACK.INSTANCE)) {
            return LabelFont.V2Body1NeutralBlack;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_BODY1_NEUTRAL_MEDIUM.INSTANCE)) {
            return LabelFont.V2Body1NeutralMedium;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_BODY1_NEUTRAL_REGULAR.INSTANCE)) {
            return LabelFont.V2Body1NeutralRegular;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_BODY2_NEUTRAL_BOLD.INSTANCE)) {
            return LabelFont.V2Body2NeutralBold;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_BODY2_NEUTRAL_MEDIUM.INSTANCE)) {
            return LabelFont.V2Body2NeutralMedium;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_BODY2_NEUTRAL_REGULAR.INSTANCE)) {
            return LabelFont.V2Body2NeutralRegular;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_BODY3_NEUTRAL_BLACK.INSTANCE)) {
            return LabelFont.V2Body3NeutralBlack;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_BODY3_NEUTRAL_MEDIUM.INSTANCE)) {
            return LabelFont.V2Body3NeutralMedium;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_BODY3_NEUTRAL_REGULAR.INSTANCE)) {
            return LabelFont.V2Body3NeutralRegular;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_OVERLINE_NEUTRAL_BLACK.INSTANCE)) {
            return LabelFont.V2OverlineNeutralBlack;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_CAPTION_NEUTRAL_BLACK.INSTANCE)) {
            return LabelFont.V2CaptionNeutralBlack;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_CAPTION_NEUTRAL_BOLD.INSTANCE)) {
            return LabelFont.V2CaptionNeutralBold;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_CAPTION_NEUTRAL_MEDIUM.INSTANCE)) {
            return LabelFont.V2CaptionNeutralMedium;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_BODY3_NEUTRAL_BOLD.INSTANCE)) {
            return LabelFont.V2Body3NeutralBold;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_BODY1_NEUTRAL_BOLD.INSTANCE)) {
            return LabelFont.V2Body1NeutralBold;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD_SPACED.INSTANCE)) {
            return LabelFont.V2OverlineNeutralBoldSpaced;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_OVERLINE_MEDIUM.INSTANCE)) {
            return LabelFont.V2OverlineNeutralMedium;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD.INSTANCE)) {
            return LabelFont.V2OverlineNeutralBold;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_OVERLINE_NEUTRAL_MEDIUM.INSTANCE)) {
            return LabelFont.V2OverlineNeutralMedium;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_V2_OVERLINE_NEUTRAL_REGULAR.INSTANCE)) {
            return LabelFont.V2OverlineNeutralRegular;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_HEADER_H5_BLACK.INSTANCE)) {
            return LabelFont.DlsHeader5Black;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_HEADER_H2_BIGGER.INSTANCE)) {
            return LabelFont.V2HeaderH2BiggerBlack;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_HEADER_H3_BIGGER.INSTANCE)) {
            return LabelFont.V2HeaderH3BiggerBlack;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_HEADER_H4_BIGGER.INSTANCE)) {
            return LabelFont.V2HeaderH4BiggerBlack;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_SUBHEADING2_NEUTRAL_BLACK.INSTANCE)) {
            return LabelFont.V2Subheading2NeutralBlack;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_SUBHEADING2_NEUTRAL_MEDIUM.INSTANCE)) {
            return LabelFont.V2Subheading2NeutralMedium;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_SUBHEADING2_NEUTRAL_BOLD.INSTANCE)) {
            return LabelFont.V2Subheading2NeutralBold;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_OVERLINE_SMALL_NEUTRAL_BLACK.INSTANCE)) {
            return LabelFont.V2OverlineSmallNeutralBlack;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_OVERLINE_SMALL_NEUTRAL_MEDIUM.INSTANCE)) {
            return LabelFont.V2OverlineSmallNeutralMedium;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_OVERLINE_SMALL_NEUTRAL_BOLD_SPACED.INSTANCE)) {
            return LabelFont.V2OverlineSmallNeutralBoldSpaced;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_OVERLINE_SMALL_NEUTRAL_BOLD.INSTANCE)) {
            return LabelFont.V2OverlineSmallNeutralBold;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_OVERLINE_SMALL_NEUTRAL_REGULAR.INSTANCE)) {
            return LabelFont.V2OverlineSmallNeutralRegular;
        }
        if (Intrinsics.e(t, FontName.FONT_NAME_OVERLINE_TIGHT_BOLD_NEUTRAL.INSTANCE)) {
            return LabelFont.V2OverlineTightBoldNeutral;
        }
        Intrinsics.e(t, FontName.FONT_NAME_INVALID.INSTANCE);
        return null;
    }
}
