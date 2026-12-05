package in.swiggy.android.tejas.commons.model;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.b;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.b0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\\\b\u0087\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\¨\u0006]"}, d2 = {"Lin/swiggy/android/tejas/commons/model/LabelFont;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "BlackFont", "Bold", "ExtraBold", "Light", "Medium", "Regular", "SemiBold", "DlsHeader1", "DlsHeader2", "DlsHeader3", "DlsHeader4", "DlsHeader5", "DlsHeader5Black", "DlsHeader3Regular", "DlsHeader3Medium", "DlsSubHeader1Regular", "DlsBody1Regular", "DlsBody2Regular", "DlsBody3Regular", "DlsBody1Medium", "DlsBody2Medium", "DlsBody3Medium", "DlsBody3Bold", "DlsBody1Bold", "DlsBody2Bold", "DlsButtonBT1", "DlsButtonBT2", "DlsButtonBT3", "DlsButtonBT4", "DlsButtonBT5", "DlsDiscountMain", "DlsDiscountSubtext", "DlsDiscountOneTitleLarge", "DlsDiscountOneTitleSmall", "DlsDiscountOneSubtextLarge", "DlsDiscountOneSubtextSmall", "DlsTagtext", "DlsAC1", "DlsCaptiontext", "DlsSubHeader1Bold", "DlsDiscountInactive", "DlsDiscountHeader1", "DlsDiscountHeader2", "DlsDiscountHeader3", "DlsDiscountHeader4", "DlsDiscountSubHeader1", "DlsDiscountSubHeader2", "DlsDiscountBody1", "V2HeroNeutralBlack", "V2HeroNeutralBold", "V2Header1NeutralBlack", "V2Header1NeutralBold", "V2Header2NeutralBlack", "V2Header2NeutralBold", "V2Subheading1NeutralBlack", "V2Subheading1NeutralMedium", "V2Body1NeutralBlack", "V2Body1NeutralMedium", "V2Body1NeutralRegular", "V2Body2NeutralBold", "V2Body2NeutralMedium", "V2Body2NeutralRegular", "V2Body3NeutralBlack", "V2Body3NeutralMedium", "V2Body3NeutralRegular", "V2OverlineNeutralBlack", "V2CaptionNeutralBlack", "V2CaptionNeutralBold", "V2Body1NeutralBold", "V2Body3NeutralBold", "V2OverlineNeutralBoldSpaced", "V2OverlineNeutralMedium", "V2CaptionNeutralMedium", "V2OverlineNeutralRegular", "V2HeaderH2BiggerBlack", "V2HeaderH3BiggerBlack", "V2HeaderH4BiggerBlack", "V2OverlineNeutralBold", "V2Subheading2NeutralBlack", "V2Subheading2NeutralMedium", "V2Subheading2NeutralBold", "V2OverlineSmallNeutralBlack", "V2OverlineSmallNeutralMedium", "V2OverlineSmallNeutralBoldSpaced", "V2OverlineSmallNeutralBold", "V2OverlineSmallNeutralRegular", "V2OverlineTightBoldNeutral", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public enum LabelFont {
    BlackFont,
    Bold,
    ExtraBold,
    Light,
    Medium,
    Regular,
    SemiBold,
    DlsHeader1,
    DlsHeader2,
    DlsHeader3,
    DlsHeader4,
    DlsHeader5,
    DlsHeader5Black,
    DlsHeader3Regular,
    DlsHeader3Medium,
    DlsSubHeader1Regular,
    DlsBody1Regular,
    DlsBody2Regular,
    DlsBody3Regular,
    DlsBody1Medium,
    DlsBody2Medium,
    DlsBody3Medium,
    DlsBody3Bold,
    DlsBody1Bold,
    DlsBody2Bold,
    DlsButtonBT1,
    DlsButtonBT2,
    DlsButtonBT3,
    DlsButtonBT4,
    DlsButtonBT5,
    DlsDiscountMain,
    DlsDiscountSubtext,
    DlsDiscountOneTitleLarge,
    DlsDiscountOneTitleSmall,
    DlsDiscountOneSubtextLarge,
    DlsDiscountOneSubtextSmall,
    DlsTagtext,
    DlsAC1,
    DlsCaptiontext,
    DlsSubHeader1Bold,
    DlsDiscountInactive,
    DlsDiscountHeader1,
    DlsDiscountHeader2,
    DlsDiscountHeader3,
    DlsDiscountHeader4,
    DlsDiscountSubHeader1,
    DlsDiscountSubHeader2,
    DlsDiscountBody1,
    V2HeroNeutralBlack,
    V2HeroNeutralBold,
    V2Header1NeutralBlack,
    V2Header1NeutralBold,
    V2Header2NeutralBlack,
    V2Header2NeutralBold,
    V2Subheading1NeutralBlack,
    V2Subheading1NeutralMedium,
    V2Body1NeutralBlack,
    V2Body1NeutralMedium,
    V2Body1NeutralRegular,
    V2Body2NeutralBold,
    V2Body2NeutralMedium,
    V2Body2NeutralRegular,
    V2Body3NeutralBlack,
    V2Body3NeutralMedium,
    V2Body3NeutralRegular,
    V2OverlineNeutralBlack,
    V2CaptionNeutralBlack,
    V2CaptionNeutralBold,
    V2Body1NeutralBold,
    V2Body3NeutralBold,
    V2OverlineNeutralBoldSpaced,
    V2OverlineNeutralMedium,
    V2CaptionNeutralMedium,
    V2OverlineNeutralRegular,
    V2HeaderH2BiggerBlack,
    V2HeaderH3BiggerBlack,
    V2HeaderH4BiggerBlack,
    V2OverlineNeutralBold,
    V2Subheading2NeutralBlack,
    V2Subheading2NeutralMedium,
    V2Subheading2NeutralBold,
    V2OverlineSmallNeutralBlack,
    V2OverlineSmallNeutralMedium,
    V2OverlineSmallNeutralBoldSpaced,
    V2OverlineSmallNeutralBold,
    V2OverlineSmallNeutralRegular,
    V2OverlineTightBoldNeutral;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = b.a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(0);

    @NotNull
    private static final Lazy<KSerializer> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.nux.feature.fraudDetection.a(24));

    /* JADX INFO: Access modifiers changed from: private */
    public static final KSerializer _init_$_anonymous_() {
        LabelFont[] labelFontArrValues = values();
        labelFontArrValues.getClass();
        return new b0("in.swiggy.android.tejas.commons.model.LabelFont", labelFontArrValues);
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: renamed from: in.swiggy.android.tejas.commons.model.LabelFont$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public static LabelFont a(String str) {
            str.getClass();
            switch (str.hashCode()) {
                case -2107295583:
                    if (str.equals("FONT_NAME_DISCOUNT_HEADER_H1")) {
                        return LabelFont.DlsDiscountHeader1;
                    }
                    return null;
                case -2107295582:
                    if (str.equals("FONT_NAME_DISCOUNT_HEADER_H2")) {
                        return LabelFont.DlsDiscountHeader2;
                    }
                    return null;
                case -2107295581:
                    if (str.equals("FONT_NAME_DISCOUNT_HEADER_H3")) {
                        return LabelFont.DlsDiscountHeader3;
                    }
                    return null;
                case -2107295580:
                    if (str.equals("FONT_NAME_DISCOUNT_HEADER_H4")) {
                        return LabelFont.DlsDiscountHeader4;
                    }
                    return null;
                case -1838899913:
                    if (str.equals("FONT_NAME_V2_HEADER1_NEUTRAL_BOLD")) {
                        return LabelFont.V2Header1NeutralBold;
                    }
                    return null;
                case -1778823338:
                    if (str.equals("FONT_NAME_V2_BODY2_NEUTRAL_REGULAR")) {
                        return LabelFont.V2Body2NeutralRegular;
                    }
                    return null;
                case -1774469192:
                    if (str.equals("FONT_NAME_OVERLINE_SMALL_NEUTRAL_MEDIUM")) {
                        return LabelFont.V2OverlineSmallNeutralMedium;
                    }
                    return null;
                case -1765998030:
                    if (str.equals("FONT_NAME_DISCOUNT_BODY_B1")) {
                        return LabelFont.DlsDiscountBody1;
                    }
                    return null;
                case -1406089285:
                    if (str.equals("FONT_NAME_HEADER_H5_BLACK")) {
                        return LabelFont.DlsHeader5Black;
                    }
                    return null;
                case -1363083272:
                    if (str.equals("FONT_NAME_V2_BODY1_NEUTRAL_BLACK")) {
                        return LabelFont.V2Body1NeutralBlack;
                    }
                    return null;
                case -1319052341:
                    if (str.equals("FONT_NAME_V2_SUBHEADING2_NEUTRAL_BOLD")) {
                        return LabelFont.V2Subheading2NeutralBold;
                    }
                    return null;
                case -1171422355:
                    if (str.equals("FONT_NAME_V2_HEADER1_NEUTRAL_BLACK")) {
                        return LabelFont.V2Header1NeutralBlack;
                    }
                    return null;
                case -857803278:
                    if (str.equals("FONT_NAME_SEMI_BOLD")) {
                        return LabelFont.SemiBold;
                    }
                    return null;
                case -813493716:
                    if (str.equals("FONT_NAME_V2_SUBHEADING1_NEUTRAL_BOLD")) {
                        return LabelFont.V2Subheading1NeutralBlack;
                    }
                    return null;
                case -802692045:
                    if (str.equals("FONT_NAME_ALL_CAPS_AC1")) {
                        return LabelFont.DlsAC1;
                    }
                    return null;
                case -757880447:
                    if (str.equals("FONT_NAME_V2_HERO_NEUTRAL_BLACK")) {
                        return LabelFont.V2HeroNeutralBlack;
                    }
                    return null;
                case -673281988:
                    if (str.equals("FONT_NAME_BODY_B1_BOLD")) {
                        return LabelFont.DlsBody1Bold;
                    }
                    return null;
                case -644652837:
                    if (str.equals("FONT_NAME_BODY_B2_BOLD")) {
                        return LabelFont.DlsBody2Bold;
                    }
                    return null;
                case -625317744:
                    if (str.equals("FONT_NAME_SUBHEADING2_NEUTRAL_BOLD")) {
                        return LabelFont.V2Subheading2NeutralBold;
                    }
                    return null;
                case -590621979:
                    if (str.equals("FONT_NAME_DISCOUNT_INACTIVE")) {
                        return LabelFont.DlsDiscountInactive;
                    }
                    return null;
                case -589976105:
                    if (str.equals("FONT_NAME_BUTTON_BT2")) {
                        return LabelFont.DlsButtonBT2;
                    }
                    return null;
                case -439559114:
                    if (str.equals("FONT_NAME_DISCOUNT_ONE_SUBTEXT_LARGE")) {
                        return LabelFont.DlsDiscountOneSubtextLarge;
                    }
                    return null;
                case -438809883:
                    if (str.equals("FONT_NAME_V2_CAPTION_NEUTRAL_MEDIUM")) {
                        return LabelFont.V2CaptionNeutralMedium;
                    }
                    return null;
                case -432753150:
                    if (str.equals("FONT_NAME_DISCOUNT_ONE_SUBTEXT_SMALL")) {
                        return LabelFont.DlsDiscountOneSubtextSmall;
                    }
                    return null;
                case -425513641:
                    if (str.equals("FONT_NAME_V2_BODY3_NEUTRAL_REGULAR")) {
                        return LabelFont.V2Body3NeutralRegular;
                    }
                    return null;
                case -382448361:
                    if (str.equals("FONT_NAME_HEADER_H1")) {
                        return LabelFont.DlsHeader1;
                    }
                    return null;
                case -382448360:
                    if (str.equals("FONT_NAME_HEADER_H2")) {
                        return LabelFont.DlsHeader2;
                    }
                    return null;
                case -382448359:
                    if (str.equals("FONT_NAME_HEADER_H3")) {
                        return LabelFont.DlsHeader3;
                    }
                    return null;
                case -382448358:
                    if (str.equals("FONT_NAME_HEADER_H4")) {
                        return LabelFont.DlsHeader4;
                    }
                    return null;
                case -382448357:
                    if (str.equals("FONT_NAME_HEADER_H5")) {
                        return LabelFont.DlsHeader5;
                    }
                    return null;
                case -331624141:
                    if (str.equals("FONT_NAME_DISCOUNT_MAIN")) {
                        return LabelFont.DlsDiscountMain;
                    }
                    return null;
                case -288492741:
                    if (str.equals("FONT_NAME_V2_SUBHEADING2_NEUTRAL_MEDIUM")) {
                        return LabelFont.V2Subheading2NeutralMedium;
                    }
                    return null;
                case -287490993:
                    if (str.equals("FONT_NAME_V2_OVERLINE_NEUTRAL_BLACK")) {
                        return LabelFont.V2OverlineNeutralBlack;
                    }
                    return null;
                case -280103956:
                    if (str.equals("FONT_NAME_V2_OVERLINE_NEUTRAL_REGULAR")) {
                        return LabelFont.V2OverlineNeutralRegular;
                    }
                    return null;
                case -219155685:
                    if (str.equals("FONT_NAME_BLACK")) {
                        return LabelFont.BlackFont;
                    }
                    return null;
                case -210003918:
                    if (str.equals("FONT_NAME_LIGHT")) {
                        return LabelFont.Light;
                    }
                    return null;
                case -185542122:
                    if (str.equals("FONT_NAME_TAG_TEXT")) {
                        return LabelFont.DlsTagtext;
                    }
                    return null;
                case -172912712:
                    if (str.equals("FONT_NAME_EXTRA_BOLD")) {
                        return LabelFont.ExtraBold;
                    }
                    return null;
                case -24108433:
                    if (str.equals("FONT_NAME_V2_CAPTION_NEUTRAL_BLACK")) {
                        return LabelFont.V2CaptionNeutralBlack;
                    }
                    return null;
                case -21708523:
                    if (str.equals("FONT_NAME_BODY_B1_MED")) {
                        return LabelFont.DlsBody1Medium;
                    }
                    return null;
                case -21703715:
                    if (str.equals("FONT_NAME_BODY_B1_REG")) {
                        return LabelFont.DlsBody1Regular;
                    }
                    return null;
                case -20785002:
                    if (str.equals("FONT_NAME_BODY_B2_MED")) {
                        return LabelFont.DlsBody2Medium;
                    }
                    return null;
                case -20780194:
                    if (str.equals("FONT_NAME_BODY_B2_REG")) {
                        return LabelFont.DlsBody2Regular;
                    }
                    return null;
                case -19861481:
                    if (str.equals("FONT_NAME_BODY_B3_MED")) {
                        return LabelFont.DlsBody3Medium;
                    }
                    return null;
                case -19856673:
                    if (str.equals("FONT_NAME_BODY_B3_REG")) {
                        return LabelFont.DlsBody3Regular;
                    }
                    return null;
                case -18425286:
                    if (str.equals("FONT_NAME_V2_BODY3_NEUTRAL_MEDIUM")) {
                        return LabelFont.V2Body3NeutralMedium;
                    }
                    return null;
                case -7594312:
                    if (str.equals("FONT_NAME_BUTTON_TEXT_BT3")) {
                        return LabelFont.DlsButtonBT3;
                    }
                    return null;
                case -7594311:
                    if (str.equals("FONT_NAME_BUTTON_TEXT_BT4")) {
                        return LabelFont.DlsButtonBT4;
                    }
                    return null;
                case -7594310:
                    if (str.equals("FONT_NAME_BUTTON_TEXT_BT5")) {
                        return LabelFont.DlsButtonBT5;
                    }
                    return null;
                case 31893111:
                    if (str.equals("FONT_NAME_SUB_HEADER_S1_BOLD")) {
                        return LabelFont.DlsSubHeader1Bold;
                    }
                    return null;
                case 222041436:
                    if (str.equals("FONT_NAME_V2_SUBHEADING1_NEUTRAL_MEDIUM")) {
                        return LabelFont.V2Subheading1NeutralMedium;
                    }
                    return null;
                case 336129454:
                    if (str.equals("FONT_NAME_V2_HEADER2_NEUTRAL_BLACK")) {
                        return LabelFont.V2Header2NeutralBlack;
                    }
                    return null;
                case 492108891:
                    if (str.equals("FONT_NAME_V2_BODY2_NEUTRAL_MEDIUM")) {
                        return LabelFont.V2Body2NeutralMedium;
                    }
                    return null;
                case 499709109:
                    if (str.equals("FONT_NAME_OVERLINE_SMALL_NEUTRAL_BOLD_SPACED")) {
                        return LabelFont.V2OverlineSmallNeutralBoldSpaced;
                    }
                    return null;
                case 533150241:
                    if (str.equals("FONT_NAME_DISCOUNT_ONE_TITLE_LARGE")) {
                        return LabelFont.DlsDiscountOneTitleLarge;
                    }
                    return null;
                case 539956205:
                    if (str.equals("FONT_NAME_DISCOUNT_ONE_TITLE_SMALL")) {
                        return LabelFont.DlsDiscountOneTitleSmall;
                    }
                    return null;
                case 606417299:
                    if (str.equals("FONT_NAME_DISCOUNT_SUBTEXT")) {
                        return LabelFont.DlsDiscountSubtext;
                    }
                    return null;
                case 607483530:
                    if (str.equals("FONT_NAME_V2_BODY3_NEUTRAL_BOLD")) {
                        return LabelFont.V2Body3NeutralBold;
                    }
                    return null;
                case 670524096:
                    if (str.equals("FONT_NAME_SUBHEADING2_NEUTRAL_MEDIUM")) {
                        return LabelFont.V2Subheading2NeutralMedium;
                    }
                    return null;
                case 685670345:
                    if (str.equals("FONT_NAME_BOLD")) {
                        return LabelFont.Bold;
                    }
                    return null;
                case 806839459:
                    if (str.equals("FONT_NAME_V2_HERO_NEUTRAL_BOLD")) {
                        return LabelFont.V2HeroNeutralBold;
                    }
                    return null;
                case 903843720:
                    if (str.equals("FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD_SPACED")) {
                        return LabelFont.V2OverlineNeutralBoldSpaced;
                    }
                    return null;
                case 924154775:
                    if (str.equals("FONT_NAME_DISCOUNT_SUB_HEADER_S1")) {
                        return LabelFont.DlsDiscountSubHeader1;
                    }
                    return null;
                case 924154776:
                    if (str.equals("FONT_NAME_DISCOUNT_SUB_HEADER_S2")) {
                        return LabelFont.DlsDiscountSubHeader2;
                    }
                    return null;
                case 965617592:
                    if (str.equals("FONT_NAME_REGULAR")) {
                        return LabelFont.Regular;
                    }
                    return null;
                case 971700121:
                    if (str.equals("FONT_NAME_OVERLINE_SMALL_NEUTRAL_REGULAR")) {
                        return LabelFont.V2OverlineSmallNeutralRegular;
                    }
                    return null;
                case 1002643068:
                    if (str.equals("FONT_NAME_V2_BODY1_NEUTRAL_MEDIUM")) {
                        return LabelFont.V2Body1NeutralMedium;
                    }
                    return null;
                case 1023755594:
                    if (str.equals("FONT_NAME_CAPTION_TEXT")) {
                        return LabelFont.DlsCaptiontext;
                    }
                    return null;
                case 1113042155:
                    if (str.equals("FONT_NAME_V2_BODY2_NEUTRAL_BOLD")) {
                        return LabelFont.V2Body2NeutralBold;
                    }
                    return null;
                case 1162834261:
                    if (str.equals("FONT_NAME_V2_BODY1_NEUTRAL_REGULAR")) {
                        return LabelFont.V2Body1NeutralRegular;
                    }
                    return null;
                case 1179731772:
                    if (str.equals("FONT_NAME_OVERLINE_SMALL_NEUTRAL_BLACK")) {
                        return LabelFont.V2OverlineSmallNeutralBlack;
                    }
                    return null;
                case 1247969858:
                    if (str.equals("FONT_NAME_SUB_HEADER_S1_REG")) {
                        return LabelFont.DlsSubHeader1Regular;
                    }
                    return null;
                case 1347329701:
                    if (str.equals("FONT_NAME_BUTTON_TEXT_ACB_T1")) {
                        return LabelFont.DlsButtonBT1;
                    }
                    return null;
                case 1486842733:
                    if (str.equals("FONT_NAME_V2_OVERLINE_MEDIUM")) {
                        return LabelFont.V2OverlineNeutralMedium;
                    }
                    return null;
                case 1514749973:
                    if (str.equals("FONT_NAME_V2_OVERLINE_NEUTRAL_BOLD")) {
                        return LabelFont.V2OverlineNeutralBold;
                    }
                    return null;
                case 1618600780:
                    if (str.equals("FONT_NAME_V2_BODY1_NEUTRAL_BOLD")) {
                        return LabelFont.V2Body1NeutralBold;
                    }
                    return null;
                case 1652020346:
                    if (str.equals("FONT_NAME_V2_BODY3_NEUTRAL_BLACK")) {
                        return LabelFont.V2Body3NeutralBlack;
                    }
                    return null;
                case 1814093985:
                    if (str.equals("FONT_NAME_OVERLINE_TIGHT_BOLD_NEUTRAL")) {
                        return LabelFont.V2OverlineTightBoldNeutral;
                    }
                    return null;
                case 1842508166:
                    if (str.equals("FONT_NAME_HEADER_H3_MED")) {
                        return LabelFont.DlsHeader3Medium;
                    }
                    return null;
                case 1842512974:
                    if (str.equals("FONT_NAME_HEADER_H3_REG")) {
                        return LabelFont.DlsHeader3Regular;
                    }
                    return null;
                case 1938888181:
                    if (str.equals("FONT_NAME_V2_CAPTION_NEUTRAL_BOLD")) {
                        return LabelFont.V2CaptionNeutralBold;
                    }
                    return null;
                case 1950508758:
                    if (str.equals("FONT_NAME_V2_HEADER2_NEUTRAL_BOLD")) {
                        return LabelFont.V2Header2NeutralBold;
                    }
                    return null;
                case 1977721736:
                    if (str.equals("FONT_NAME_OVERLINE_SMALL_NEUTRAL_BOLD")) {
                        return LabelFont.V2OverlineSmallNeutralBold;
                    }
                    return null;
                case 2089886516:
                    if (str.equals("FONT_NAME_SUBHEADING2_NEUTRAL_BLACK")) {
                        return LabelFont.V2Subheading2NeutralBlack;
                    }
                    return null;
                case 2104659897:
                    if (str.equals("FONT_NAME_MEDIUM")) {
                        return LabelFont.Medium;
                    }
                    return null;
                default:
                    return null;
            }
        }

        @NotNull
        public final KSerializer serializer() {
            return (KSerializer) LabelFont.$cachedSerializer$delegate.getF87262a();
        }

        private Companion() {
        }
    }
}
