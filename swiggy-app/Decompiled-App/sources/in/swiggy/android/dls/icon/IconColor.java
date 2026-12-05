package in.swiggy.android.dls.icon;

import in.swiggy.android.dls.f;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0003\b\u008a\u0001\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_j\u0002\b`j\u0002\baj\u0002\bbj\u0002\bcj\u0002\bdj\u0002\bej\u0002\bfj\u0002\bgj\u0002\bhj\u0002\bij\u0002\bjj\u0002\bkj\u0002\blj\u0002\bmj\u0002\bnj\u0002\boj\u0002\bpj\u0002\bqj\u0002\brj\u0002\bsj\u0002\btj\u0002\buj\u0002\bvj\u0002\bwj\u0002\bxj\u0002\byj\u0002\bzj\u0002\b{j\u0002\b|j\u0002\b}j\u0002\b~j\u0002\b\u007fj\u0003\b\u0080\u0001j\u0003\b\u0081\u0001j\u0003\b\u0082\u0001j\u0003\b\u0083\u0001j\u0003\b\u0084\u0001j\u0003\b\u0085\u0001j\u0003\b\u0086\u0001j\u0003\b\u0087\u0001j\u0003\b\u0088\u0001j\u0003\b\u0089\u0001j\u0003\b\u008a\u0001j\u0003\b\u008b\u0001¨\u0006\u008c\u0001"}, d2 = {"Lin/swiggy/android/dls/icon/IconColor;", "", "", "colorAttr", "<init>", "(Ljava/lang/String;II)V", "I", "getColorAttr", "()I", "Companion", "in/swiggy/android/dls/icon/b", "COLOR_PRIMARY", "COLOR_PRIMARY_SUB", "COLOR_POSITIVE", "COLOR_NEGATIVE", "COLOR_BACKGROUND_PRIMARY", "COLOR_BACKGROUND_SECONDARY", "TEXT_COLOR_HIGHEST_EMPHASIS", "TEXT_COLOR_HIGH_EMPHASIS", "TEXT_COLOR_MED_EMPHASIS", "TEXT_COLOR_LOW_EMPHASIS", "DIVIDER_COLOR", "COLOR_HIGHLIGHT", "COLOR_BACKGROUND_OVERLAY_LIGHT", "COLOR_BACKGROUND_OVERLAY_DARK", "TEXT_COLOR_BUTTON_PRIMARY", "TEXT_COLOR_BUTTON_SECONDARY", "TEXT_COLOR_BUTTON_TERTIARY", "TEXT_COLOR_BUTTON_DISABLED", "COLOR_SWIGGY_ONE", "TEXT_COLOR_OVERLAY_SMALL_HEADING", "TEXT_COLOR_OVERLAY_SMALL_SUBHEADING", "TEXT_COLOR_OVERLAY_HEADING", "TEXT_COLOR_OVERLAY_SUBHEADING", "COLOR_POSITIVE_SUB", "COLOR_NEGATIVE_SUB", "COLOR_HIGHLIGHT_SUB", "COLOR_RAIN", "COLOR_RAIN_SUB", "COLOR_MC_LAVENDER", "COLOR_BACKGROUND_BUTTON_TERTIARY_LOW", "TEXT_COLOR_DISABLED", "TEXT_COLOR_DISABLED_INVERSE", "COLOR_PRIMARY_ACCENT", "COLOR_BACKGROUND_PRIMARY_INVERSE", "TEXT_COLOR_HIGH_EMPHASIS_INVERSE", "COLOR_PRIMARY_INSTAMART", "COLOR_PRIMARY_DINEOUT", "TEXT_COLOR_MED_EMPHASIS_INVERSE", "TEXT_COLOR_LOW_EMPHASIS_INVERSE", "TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE", "COLOR_PRIMARY_ONE_BLCK", "COLOR_SECONDARY_ONE_BLCK", "COLOR_BLUE_YONDER_700", "COLOR_SLATE_75", "COLOR_SLATE_ALPHA_45", "COLOR_PRIMARY_ONE_BLCK_SUB", "COLOR_SECONDARY_ONE_BLCK_SUB", "COLOR_PRIMARY_HANDPICKED", "COLOR_SECONDARY_HANDPICKED", "COLOR_NOTEWORTHY", "TEXT_COLOR_ADD_BUTTON", "COLOR_IPL_ONLY", "COLOR_PRIMARY_POP", "COLOR_PHARMA_GREEN", "COLOR_SLATE_ALPHA_05", "COLOR_PRIMARY_GOURMET", "RATING_EXCELLENT", "RATING_VERY_GOOD", "RATING_MEDIUM", "RATING_LOW", "RATING_NONE", "SPECIAL_POSITIVE", "SPECIAL_PRIMARY", "MAX_SAVER_PRIMARY", "MAX_SAVER_SECONDARY", "MAX_SAVER_TERTIARY", "SUB_BRANDS_DINE_CASH_PRIMARY", "SUB_BRANDS_DINE_CASH_TERTIARY", "SUB_BRANDS_DINE_CASH_SECONDARY", "SPECIAL_BUTTON_TEXT", "COLOR_INFO", "TEXT_COLOR_BUTTON_TERTIARY_LOW", "COLOR_BACKGROUND_TERTIARY", "COLOR_BACKGROUND_VERY_SUB", "COLOR_BACKGROUND_SECONDARY_ALPHA", "COLOR_BACKGROUND_DISABLED", "COLOR_BORDER_SUB_SECONDARY", "COLOR_BORDER_TERTIARY", "COLOR_BORDER_SELECTED", "COLOR_BORDER_PRIMARY_INVERSE", "COLOR_BORDER_SECONDARY_INVERSE", "COLOR_BORDER_TERTIARY_INVERSE", "COLOR_BACKGROUND_BUTTON_TERTIARY_SUB", "CANVAS_PRIMARY", "GIFTABLE_SECONDARY", "GIFTABLE_TERTIARY", "PERISHABLE_DEAL_RUSH_PRIMARY", "COLOR_BOLT", "FOOD_DEAL_RUSH_PRIMARY", "FOOD_DEAL_RUSH_SECONDARY", "INSTAMART_SAMPLING_PRIMARY", "INSTAMART_SAMPLING_SECONDARY", "BRAND_PROTEINATOR_PRIMARY", "SPECIAL_PRICE_TEXT", "SPECIAL_PRICE_BACKGROUND", "SUB_BRANDS_IM_UPGRADE_PRIMARY", "COLOR_WARNING", "COLOR_WARNING_SUB", "ITEM_PASS_PRIMARY", "SPECIAL_PRICE_AIP_TEXT_DARK", "SPECIAL_PRICE_AIP_TEXT_LIGHT", "SUB_BRANDS_SWITCH_PRIMARY_COLOR", "COLOR_SECONDARY", "TEXT_COLOR_BUTTON_SELECTED", "UI_CONSTANT_WHITE_HIGHEST_EMPHASIS", "UI_CONSTANT_WHITE_HIGH_EMPHASIS", "UI_CONSTANT_WHITE_MED_EMPHASIS", "UI_CONSTANT_WHITE_LOW_EMPHASIS", "UI_CONSTANT_BLACK_HIGHEST_EMPHASIS", "UI_CONSTANT_BLACK_HIGH_EMPHASIS", "UI_CONSTANT_BLACK_MED_EMPHASIS", "UI_CONSTANT_BLACK_LOW_EMPHASIS", "GRADIENT_AI_BORDER_H1", "GRADIENT_AI_BORDER_H2", "GRADIENT_AI_TEXT_H1", "GRADIENT_AI_TEXT_H2", "GRADIENT_AI_TEXT_H3", "GRADIENT_AI_CONTAINER_H1", "GRADIENT_AI_CONTAINER_H2", "GRADIENT_AI_CONTAINER_H3", "SUB_BRANDS_DINE_CASH_CONTAINER", "GRADIENT_FADE_BASE", "GRADIENT_FADE_MID", "GRADIENT_FADE_EDGE", "COLOR_BACKGROUND_QUATERNARY", "CANVAS_SECONDARY", "CONTAINER_BORDER_QUATERNARY", "CONTAINER_BORDER_LEXUS_PRIMARY", "CONTAINER_BORDER_PRIMARY_INVERSE", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum IconColor {
    COLOR_PRIMARY(androidx.appcompat.a.colorPrimary),
    COLOR_PRIMARY_SUB(f.colorPrimarySub),
    COLOR_POSITIVE(f.colorPositive),
    COLOR_NEGATIVE(f.colorNegative),
    COLOR_BACKGROUND_PRIMARY(f.colorBackgroundPrimary),
    COLOR_BACKGROUND_SECONDARY(f.colorBackgroundSecondary),
    TEXT_COLOR_HIGHEST_EMPHASIS(f.textColorHighestEmphasis),
    TEXT_COLOR_HIGH_EMPHASIS(f.textColorHighEmphasis),
    TEXT_COLOR_MED_EMPHASIS(f.textColorMedEmphasis),
    TEXT_COLOR_LOW_EMPHASIS(f.textColorLowEmphasis),
    DIVIDER_COLOR(f.dividerColor),
    COLOR_HIGHLIGHT(f.colorHighlight),
    COLOR_BACKGROUND_OVERLAY_LIGHT(f.colorBackgroundOverlayLight),
    COLOR_BACKGROUND_OVERLAY_DARK(f.colorBackgroundOverlayDark),
    TEXT_COLOR_BUTTON_PRIMARY(f.textColorButtonPrimary),
    TEXT_COLOR_BUTTON_SECONDARY(f.textColorButtonSecondary),
    TEXT_COLOR_BUTTON_TERTIARY(f.textColorButtonTertiary),
    TEXT_COLOR_BUTTON_DISABLED(f.textColorButtonDisabled),
    COLOR_SWIGGY_ONE(f.colorSwiggyOne),
    TEXT_COLOR_OVERLAY_SMALL_HEADING(f.textColorOverlaySmallHeading),
    TEXT_COLOR_OVERLAY_SMALL_SUBHEADING(f.textColorOverlaySmallSubheading),
    TEXT_COLOR_OVERLAY_HEADING(f.textColorOverlayHeading),
    TEXT_COLOR_OVERLAY_SUBHEADING(f.textColorOverlaySubheading),
    COLOR_POSITIVE_SUB(f.colorPositiveSub),
    COLOR_NEGATIVE_SUB(f.colorNegativeSub),
    COLOR_HIGHLIGHT_SUB(f.colorHighlightSub),
    COLOR_RAIN(f.colorRain),
    COLOR_RAIN_SUB(f.colorRainSub),
    COLOR_MC_LAVENDER(f.colorMcLavender),
    COLOR_BACKGROUND_BUTTON_TERTIARY_LOW(f.colorBackgroundButtonTertiaryLow),
    TEXT_COLOR_DISABLED(f.textColorDisabled),
    TEXT_COLOR_DISABLED_INVERSE(f.textColorDisabledInverse),
    COLOR_PRIMARY_ACCENT(f.colorPrimaryAccent),
    COLOR_BACKGROUND_PRIMARY_INVERSE(f.colorBackgroundPrimaryInverse),
    TEXT_COLOR_HIGH_EMPHASIS_INVERSE(f.textColorHighEmphasisInverse),
    COLOR_PRIMARY_INSTAMART(f.colorPrimaryInstamart),
    COLOR_PRIMARY_DINEOUT(f.colorPrimaryDineout),
    TEXT_COLOR_MED_EMPHASIS_INVERSE(f.textColorMedEmphasisInverse),
    TEXT_COLOR_LOW_EMPHASIS_INVERSE(f.textColorLowEmphasisInverse),
    TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE(f.textColorHighestEmphasisInverse),
    COLOR_PRIMARY_ONE_BLCK(f.colorPrimaryOneBlck),
    COLOR_SECONDARY_ONE_BLCK(f.colorSecondaryOneBlck),
    COLOR_BLUE_YONDER_700(f.colorBlueYonder700),
    COLOR_SLATE_75(f.colorSlate75),
    COLOR_SLATE_ALPHA_45(f.colorSlateAlpha45),
    COLOR_PRIMARY_ONE_BLCK_SUB(f.colorPrimaryOneBlckSub),
    COLOR_SECONDARY_ONE_BLCK_SUB(f.colorSecondaryOneBlckSub),
    COLOR_PRIMARY_HANDPICKED(f.colorPrimaryHandpicked),
    COLOR_SECONDARY_HANDPICKED(f.colorSecondaryHandpicked),
    COLOR_NOTEWORTHY(f.colorNoteWorthy),
    TEXT_COLOR_ADD_BUTTON(f.textColorAddButton),
    COLOR_IPL_ONLY(f.iplOnly),
    COLOR_PRIMARY_POP(f.textColorPopAddButton),
    COLOR_PHARMA_GREEN(f.colorPharmaGreen),
    COLOR_SLATE_ALPHA_05(f.colorSlateAlpha05),
    COLOR_PRIMARY_GOURMET(f.colorPrimaryGourmet),
    RATING_EXCELLENT(f.ratingExcellent),
    RATING_VERY_GOOD(f.ratingVeryGood),
    RATING_MEDIUM(f.ratingMedium),
    RATING_LOW(f.ratingLow),
    RATING_NONE(f.ratingNone),
    SPECIAL_POSITIVE(f.specialPositive),
    SPECIAL_PRIMARY(f.specialPrimary),
    MAX_SAVER_PRIMARY(f.maxSaverPrimary),
    MAX_SAVER_SECONDARY(f.maxSaverSecondary),
    MAX_SAVER_TERTIARY(f.maxSaverTertiary),
    SUB_BRANDS_DINE_CASH_PRIMARY(f.subBrandsDinecashPrimary),
    SUB_BRANDS_DINE_CASH_TERTIARY(f.subBrandsDinecashTertiary),
    SUB_BRANDS_DINE_CASH_SECONDARY(f.subBrandsDinecashSecondary),
    SPECIAL_BUTTON_TEXT(f.specialButtonText),
    COLOR_INFO(f.colorBlueYonder700),
    TEXT_COLOR_BUTTON_TERTIARY_LOW(f.textColorButtonTertiaryLow),
    COLOR_BACKGROUND_TERTIARY(f.colorBackgroundTertiary),
    COLOR_BACKGROUND_VERY_SUB(f.colorBackgroundVerySub),
    COLOR_BACKGROUND_SECONDARY_ALPHA(f.colorBackgroundSecondaryAlpha),
    COLOR_BACKGROUND_DISABLED(f.colorBackgroundDisabled),
    COLOR_BORDER_SUB_SECONDARY(f.colorBorderSubSecondary),
    COLOR_BORDER_TERTIARY(f.colorBorderTertiary),
    COLOR_BORDER_SELECTED(f.colorBorderSelected),
    COLOR_BORDER_PRIMARY_INVERSE(f.colorBorderPrimaryInverse),
    COLOR_BORDER_SECONDARY_INVERSE(f.colorBorderSecondaryInverse),
    COLOR_BORDER_TERTIARY_INVERSE(f.colorBorderTertiaryInverse),
    COLOR_BACKGROUND_BUTTON_TERTIARY_SUB(f.colorBackgroundButtonTertiarySub),
    CANVAS_PRIMARY(f.canvasPrimary),
    GIFTABLE_SECONDARY(f.giftablesSecondary),
    GIFTABLE_TERTIARY(f.giftablesTertiary),
    PERISHABLE_DEAL_RUSH_PRIMARY(f.perishable_deal_rush_primary),
    COLOR_BOLT(f.colorBolt),
    FOOD_DEAL_RUSH_PRIMARY(f.foodDealRushPrimary),
    FOOD_DEAL_RUSH_SECONDARY(f.foodDealRushSecondary),
    INSTAMART_SAMPLING_PRIMARY(f.instamartSamplingPrimary),
    INSTAMART_SAMPLING_SECONDARY(f.instamartSamplingSecondary),
    BRAND_PROTEINATOR_PRIMARY(f.brandProteinatorPrimary),
    SPECIAL_PRICE_TEXT(f.specialPriceText),
    SPECIAL_PRICE_BACKGROUND(f.specialPriceBackground),
    SUB_BRANDS_IM_UPGRADE_PRIMARY(f.subBrandsImUpgradePrimary),
    COLOR_WARNING(f.colorWarning),
    COLOR_WARNING_SUB(f.colorWarningSub),
    ITEM_PASS_PRIMARY(f.itemPassPrimary),
    SPECIAL_PRICE_AIP_TEXT_DARK(f.specialPriceAipTextDark),
    SPECIAL_PRICE_AIP_TEXT_LIGHT(f.specialPriceAipTextLight),
    SUB_BRANDS_SWITCH_PRIMARY_COLOR(f.subBrandsSwitchPrimaryColor),
    COLOR_SECONDARY(f.colorSecondary),
    TEXT_COLOR_BUTTON_SELECTED(f.textColorButtonSelected),
    UI_CONSTANT_WHITE_HIGHEST_EMPHASIS(f.uiConstantWhiteHighestEmphasis),
    UI_CONSTANT_WHITE_HIGH_EMPHASIS(f.uiConstantWhiteHighEmphasis),
    UI_CONSTANT_WHITE_MED_EMPHASIS(f.uiConstantWhiteMedEmphasis),
    UI_CONSTANT_WHITE_LOW_EMPHASIS(f.uiConstantWhiteLowEmphasis),
    UI_CONSTANT_BLACK_HIGHEST_EMPHASIS(f.uiConstantBlackHighestEmphasis),
    UI_CONSTANT_BLACK_HIGH_EMPHASIS(f.uiConstantBlackHighEmphasis),
    UI_CONSTANT_BLACK_MED_EMPHASIS(f.uiConstantBlackMedEmphasis),
    UI_CONSTANT_BLACK_LOW_EMPHASIS(f.uiConstantBlackLowEmphasis),
    GRADIENT_AI_BORDER_H1(f.gradientAiBorderH1),
    GRADIENT_AI_BORDER_H2(f.gradientAiBorderH2),
    GRADIENT_AI_TEXT_H1(f.gradientAiTextH1),
    GRADIENT_AI_TEXT_H2(f.gradientAiTextH2),
    GRADIENT_AI_TEXT_H3(f.gradientAiTextH3),
    GRADIENT_AI_CONTAINER_H1(f.gradientAiContainerH1),
    GRADIENT_AI_CONTAINER_H2(f.gradientAiContainerH2),
    GRADIENT_AI_CONTAINER_H3(f.gradientAiContainerH3),
    SUB_BRANDS_DINE_CASH_CONTAINER(f.subBrandsDinecashContainer),
    GRADIENT_FADE_BASE(f.gradientFadeBase),
    GRADIENT_FADE_MID(f.gradientFadeMid),
    GRADIENT_FADE_EDGE(f.gradientFadeEdge),
    COLOR_BACKGROUND_QUATERNARY(f.colorBackgroundQuaternary),
    CANVAS_SECONDARY(f.canvasSecondary),
    CONTAINER_BORDER_QUATERNARY(f.containerBorderQuaternary),
    CONTAINER_BORDER_LEXUS_PRIMARY(f.containerBorderLexusPrimary),
    CONTAINER_BORDER_PRIMARY_INVERSE(f.containerBorderPrimaryInverse);

    private final int colorAttr;
    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static final b Companion = new b();

    @NotNull
    private static final IconColor[] VALUES = values();

    IconColor(int i2) {
        this.colorAttr = i2;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public static final IconColor[] getVALUES() {
        Companion.getClass();
        return VALUES;
    }

    public final int getColorAttr() {
        return this.colorAttr;
    }
}
