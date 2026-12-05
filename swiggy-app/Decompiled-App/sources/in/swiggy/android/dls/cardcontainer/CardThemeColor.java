package in.swiggy.android.dls.cardcontainer;

import in.swiggy.android.dls.icon.IconColor;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0003\b\u0090\u0001\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_j\u0002\b`j\u0002\baj\u0002\bbj\u0002\bcj\u0002\bdj\u0002\bej\u0002\bfj\u0002\bgj\u0002\bhj\u0002\bij\u0002\bjj\u0002\bkj\u0002\blj\u0002\bmj\u0002\bnj\u0002\boj\u0002\bpj\u0002\bqj\u0002\brj\u0002\bsj\u0002\btj\u0002\buj\u0002\bvj\u0002\bwj\u0002\bxj\u0002\byj\u0002\bzj\u0002\b{j\u0002\b|j\u0002\b}j\u0002\b~j\u0002\b\u007fj\u0003\b\u0080\u0001j\u0003\b\u0081\u0001j\u0003\b\u0082\u0001j\u0003\b\u0083\u0001j\u0003\b\u0084\u0001j\u0003\b\u0085\u0001j\u0003\b\u0086\u0001j\u0003\b\u0087\u0001j\u0003\b\u0088\u0001j\u0003\b\u0089\u0001j\u0003\b\u008a\u0001j\u0003\b\u008b\u0001j\u0003\b\u008c\u0001j\u0003\b\u008d\u0001j\u0003\b\u008e\u0001j\u0003\b\u008f\u0001j\u0003\b\u0090\u0001j\u0003\b\u0091\u0001¨\u0006\u0092\u0001"}, d2 = {"Lin/swiggy/android/dls/cardcontainer/CardThemeColor;", "", "", "colorAttr", "<init>", "(Ljava/lang/String;II)V", "I", "getColorAttr", "()I", "Companion", "in/swiggy/android/dls/cardcontainer/b", "COLOR_PRIMARY", "COLOR_PRIMARY_SUB", "COLOR_POSITIVE", "COLOR_NEGATIVE", "COLOR_BACKGROUND_PRIMARY", "COLOR_BACKGROUND_SECONDARY", "TEXT_COLOR_HIGHEST_EMPHASIS", "TEXT_COLOR_HIGH_EMPHASIS", "TEXT_COLOR_MED_EMPHASIS", "TEXT_COLOR_LOW_EMPHASIS", "DIVIDER_COLOR", "COLOR_HIGHLIGHT", "COLOR_BACKGROUND_OVERLAY_LIGHT", "COLOR_BACKGROUND_OVERLAY_DARK", "TEXT_COLOR_BUTTON_PRIMARY", "TEXT_COLOR_BUTTON_SECONDARY", "TEXT_COLOR_BUTTON_TERTIARY", "TEXT_COLOR_BUTTON_DISABLED", "COLOR_SWIGGY_ONE", "TEXT_COLOR_OVERLAY_SMALL_HEADING", "TEXT_COLOR_OVERLAY_SMALL_SUBHEADING", "TEXT_COLOR_OVERLAY_HEADING", "TEXT_COLOR_OVERLAY_SUBHEADING", "COLOR_POSITIVE_SUB", "COLOR_NEGATIVE_SUB", "COLOR_HIGHLIGHT_SUB", "COLOR_RAIN", "COLOR_RAIN_SUB", "COLOR_MC_LAVENDER", "COLOR_BORDER_PRIMARY", "COLOR_BORDER_SECONDARY", "COLOR_BACKGROUND_BUTTON_PRIMARY", "COLOR_BACKGROUND_BUTTON_SECONDARY", "COLOR_BACKGROUND_BUTTON_TERTIARY", "COLOR_BACKGROUND_BUTTON_DISABLED", "COLOR_BACKGROUND_BUTTON_TERTIARY_LOW", "TEXT_COLOR_DISABLED", "TEXT_COLOR_DISABLED_INVERSE", "COLOR_BACKGROUND_ADD_BUTTON", "COLOR_PRIMARY_ACCENT", "COLOR_PRIMARY_INSTAMART", "COLOR_PRIMARY_DINEOUT", "COLOR_BACKGROUND_PRIMARY_INVERSE", "COLOR_PRIMARY_ONE_BLCK", "COLOR_SECONDARY_ONE_BLCK", "COLOR_PRIMARY_ONE_BLCK_SUB", "COLOR_SECONDARY_ONE_BLCK_SUB", "COLOR_PRIMARY_HANDPICKED", "COLOR_SECONDARY_HANDPICKED", "COLOR_NOTEWORTHY", "TEXT_COLOR_BUTTON_PRIMARY_SUB", "COLOR_BACKGROUND_ADD_BUTTON_SUB", "RATING_EXCELLENT", "RATING_VERY_GOOD", "RATING_MEDIUM", "RATING_LOW", "RATING_NONE", "SPECIAL_PRIMARY", "SPECIAL_POSITIVE", "MAX_SAVER_PRIMARY", "MAX_SAVER_SECONDARY", "MAX_SAVER_TERTIARY", "COLOR_WARNING", "COLOR_WARNING_SUB", "COLOR_PRIMARY_ACCENT_SUB", "COLOR_BOLT", "COLOR_INSANELY_GOOD", "COLOR_SECONDARY", "COLOR_PHARMA_GREEN", "COLOR_IPL_ONLY", "COLOR_INDICATOR", "COLOR_TRACK", "SUB_BRANDS_DINE_CASH_PRIMARY", "SUB_BRANDS_DINE_CASH_TERTIARY", "SUB_BRANDS_DINE_CASH_SECONDARY", "CONTAINER_BORDER_TERTIARY", "COLOR_INFO", "TEXT_COLOR_BUTTON_TERTIARY_LOW", "TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE", "TEXT_COLOR_HIGH_EMPHASIS_INVERSE", "TEXT_COLOR_MED_EMPHASIS_INVERSE", "TEXT_COLOR_LOW_EMPHASIS_INVERSE", "COLOR_BACKGROUND_TERTIARY", "COLOR_BACKGROUND_VERY_SUB", "COLOR_BACKGROUND_SECONDARY_ALPHA", "COLOR_BACKGROUND_DISABLED", "COLOR_BORDER_SUB_SECONDARY", "COLOR_BORDER_TERTIARY", "COLOR_BORDER_SELECTED", "COLOR_BORDER_PRIMARY_INVERSE", "COLOR_BORDER_SECONDARY_INVERSE", "COLOR_BORDER_TERTIARY_INVERSE", "COLOR_BACKGROUND_BUTTON_TERTIARY_SUB", "SPECIAL_BUTTON_TEXT", "CANVAS_PRIMARY", "GIFTABLE_SECONDARY", "GIFTABLE_TERTIARY", "COLOR_PERISHABLE_DEAL_RUSH_PRIMARY", "FOOD_DEAL_RUSH_PRIMARY", "FOOD_DEAL_RUSH_SECONDARY", "INSTAMART_SAMPLING_PRIMARY", "INSTAMART_SAMPLING_SECONDARY", "SPECIAL_PRICE_TEXT", "SPECIAL_PRICE_BACKGROUND", "SUB_BRANDS_IM_UPGRADE_PRIMARY", "ITEM_PASS_PRIMARY", "SPECIAL_PRICE_AIP_TEXT_DARK", "SPECIAL_PRICE_AIP_TEXT_LIGHT", "SUB_BRANDS_SWITCH_PRIMARY_COLOR", "UI_CONSTANT_WHITE_HIGHEST_EMPHASIS", "UI_CONSTANT_WHITE_HIGH_EMPHASIS", "UI_CONSTANT_WHITE_MED_EMPHASIS", "UI_CONSTANT_WHITE_LOW_EMPHASIS", "UI_CONSTANT_BLACK_HIGHEST_EMPHASIS", "UI_CONSTANT_BLACK_HIGH_EMPHASIS", "UI_CONSTANT_BLACK_MED_EMPHASIS", "UI_CONSTANT_BLACK_LOW_EMPHASIS", "GRADIENT_AI_BORDER_H1", "GRADIENT_AI_BORDER_H2", "GRADIENT_AI_TEXT_H1", "GRADIENT_AI_TEXT_H2", "GRADIENT_AI_TEXT_H3", "GRADIENT_AI_CONTAINER_H1", "GRADIENT_AI_CONTAINER_H2", "GRADIENT_AI_CONTAINER_H3", "SUB_BRANDS_DINE_CASH_CONTAINER", "GRADIENT_FADE_BASE", "GRADIENT_FADE_MID", "GRADIENT_FADE_EDGE", "CONTAINER_BORDER_QUATERNARY", "CONTAINER_BORDER_LEXUS_PRIMARY", "CONTAINER_BORDER_PRIMARY_INVERSE", "COLOR_BACKGROUND_QUATERNARY", "COLOR_BACKGROUND_SELECTED", "CANVAS_SECONDARY", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum CardThemeColor {
    COLOR_PRIMARY(androidx.appcompat.a.colorPrimary),
    COLOR_PRIMARY_SUB(in.swiggy.android.dls.f.colorPrimarySub),
    COLOR_POSITIVE(in.swiggy.android.dls.f.colorPositive),
    COLOR_NEGATIVE(in.swiggy.android.dls.f.colorNegative),
    COLOR_BACKGROUND_PRIMARY(in.swiggy.android.dls.f.colorBackgroundPrimary),
    COLOR_BACKGROUND_SECONDARY(in.swiggy.android.dls.f.colorBackgroundSecondary),
    TEXT_COLOR_HIGHEST_EMPHASIS(in.swiggy.android.dls.f.textColorHighestEmphasis),
    TEXT_COLOR_HIGH_EMPHASIS(in.swiggy.android.dls.f.textColorHighEmphasis),
    TEXT_COLOR_MED_EMPHASIS(in.swiggy.android.dls.f.textColorMedEmphasis),
    TEXT_COLOR_LOW_EMPHASIS(in.swiggy.android.dls.f.textColorLowEmphasis),
    DIVIDER_COLOR(in.swiggy.android.dls.f.dividerColor),
    COLOR_HIGHLIGHT(in.swiggy.android.dls.f.colorHighlight),
    COLOR_BACKGROUND_OVERLAY_LIGHT(in.swiggy.android.dls.f.colorBackgroundOverlayLight),
    COLOR_BACKGROUND_OVERLAY_DARK(in.swiggy.android.dls.f.colorBackgroundOverlayDark),
    TEXT_COLOR_BUTTON_PRIMARY(in.swiggy.android.dls.f.textColorButtonPrimary),
    TEXT_COLOR_BUTTON_SECONDARY(in.swiggy.android.dls.f.textColorButtonSecondary),
    TEXT_COLOR_BUTTON_TERTIARY(in.swiggy.android.dls.f.textColorButtonTertiary),
    TEXT_COLOR_BUTTON_DISABLED(in.swiggy.android.dls.f.textColorButtonDisabled),
    COLOR_SWIGGY_ONE(in.swiggy.android.dls.f.colorSwiggyOne),
    TEXT_COLOR_OVERLAY_SMALL_HEADING(in.swiggy.android.dls.f.textColorOverlaySmallHeading),
    TEXT_COLOR_OVERLAY_SMALL_SUBHEADING(in.swiggy.android.dls.f.textColorOverlaySmallSubheading),
    TEXT_COLOR_OVERLAY_HEADING(in.swiggy.android.dls.f.textColorOverlayHeading),
    TEXT_COLOR_OVERLAY_SUBHEADING(in.swiggy.android.dls.f.textColorOverlaySubheading),
    COLOR_POSITIVE_SUB(in.swiggy.android.dls.f.colorPositiveSub),
    COLOR_NEGATIVE_SUB(in.swiggy.android.dls.f.colorNegativeSub),
    COLOR_HIGHLIGHT_SUB(in.swiggy.android.dls.f.colorHighlightSub),
    COLOR_RAIN(in.swiggy.android.dls.f.colorRain),
    COLOR_RAIN_SUB(in.swiggy.android.dls.f.colorRainSub),
    COLOR_MC_LAVENDER(in.swiggy.android.dls.f.colorMcLavender),
    COLOR_BORDER_PRIMARY(in.swiggy.android.dls.f.colorBorderPrimary),
    COLOR_BORDER_SECONDARY(in.swiggy.android.dls.f.colorBorderSecondary),
    COLOR_BACKGROUND_BUTTON_PRIMARY(in.swiggy.android.dls.f.colorBackgroundButtonPrimary),
    COLOR_BACKGROUND_BUTTON_SECONDARY(in.swiggy.android.dls.f.colorBackgroundButtonSecondary),
    COLOR_BACKGROUND_BUTTON_TERTIARY(in.swiggy.android.dls.f.colorBackgroundButtonTertiary),
    COLOR_BACKGROUND_BUTTON_DISABLED(in.swiggy.android.dls.f.colorBackgroundButtonDisabled),
    COLOR_BACKGROUND_BUTTON_TERTIARY_LOW(in.swiggy.android.dls.f.colorBackgroundButtonTertiaryLow),
    TEXT_COLOR_DISABLED(in.swiggy.android.dls.f.textColorDisabled),
    TEXT_COLOR_DISABLED_INVERSE(in.swiggy.android.dls.f.textColorDisabledInverse),
    COLOR_BACKGROUND_ADD_BUTTON(in.swiggy.android.dls.f.colorBackgroundAddButton),
    COLOR_PRIMARY_ACCENT(in.swiggy.android.dls.f.colorPrimaryAccent),
    COLOR_PRIMARY_INSTAMART(in.swiggy.android.dls.f.colorPrimaryInstamart),
    COLOR_PRIMARY_DINEOUT(in.swiggy.android.dls.f.colorPrimaryDineout),
    COLOR_BACKGROUND_PRIMARY_INVERSE(in.swiggy.android.dls.f.colorBackgroundPrimaryInverse),
    COLOR_PRIMARY_ONE_BLCK(in.swiggy.android.dls.f.colorPrimaryOneBlck),
    COLOR_SECONDARY_ONE_BLCK(in.swiggy.android.dls.f.colorSecondaryOneBlck),
    COLOR_PRIMARY_ONE_BLCK_SUB(in.swiggy.android.dls.f.colorPrimaryOneBlckSub),
    COLOR_SECONDARY_ONE_BLCK_SUB(in.swiggy.android.dls.f.colorSecondaryOneBlckSub),
    COLOR_PRIMARY_HANDPICKED(in.swiggy.android.dls.f.colorPrimaryHandpicked),
    COLOR_SECONDARY_HANDPICKED(in.swiggy.android.dls.f.colorSecondaryHandpicked),
    COLOR_NOTEWORTHY(in.swiggy.android.dls.f.colorNoteWorthy),
    TEXT_COLOR_BUTTON_PRIMARY_SUB(in.swiggy.android.dls.f.textColorAddButton),
    COLOR_BACKGROUND_ADD_BUTTON_SUB(in.swiggy.android.dls.f.colorBackgroundAddButtonSub),
    RATING_EXCELLENT(in.swiggy.android.dls.f.ratingExcellent),
    RATING_VERY_GOOD(in.swiggy.android.dls.f.ratingVeryGood),
    RATING_MEDIUM(in.swiggy.android.dls.f.ratingMedium),
    RATING_LOW(in.swiggy.android.dls.f.ratingLow),
    RATING_NONE(in.swiggy.android.dls.f.ratingNone),
    SPECIAL_PRIMARY(in.swiggy.android.dls.f.specialPrimary),
    SPECIAL_POSITIVE(in.swiggy.android.dls.f.specialPositive),
    MAX_SAVER_PRIMARY(in.swiggy.android.dls.f.maxSaverPrimary),
    MAX_SAVER_SECONDARY(in.swiggy.android.dls.f.maxSaverSecondary),
    MAX_SAVER_TERTIARY(in.swiggy.android.dls.f.maxSaverTertiary),
    COLOR_WARNING(in.swiggy.android.dls.f.colorWarning),
    COLOR_WARNING_SUB(in.swiggy.android.dls.f.colorWarningSub),
    COLOR_PRIMARY_ACCENT_SUB(in.swiggy.android.dls.f.colorPrimaryAccentSub),
    COLOR_BOLT(in.swiggy.android.dls.f.colorBolt),
    COLOR_INSANELY_GOOD(in.swiggy.android.dls.f.colorInsanelyGood),
    COLOR_SECONDARY(in.swiggy.android.dls.f.colorSecondary),
    COLOR_PHARMA_GREEN(in.swiggy.android.dls.f.colorPharmaGreen),
    COLOR_IPL_ONLY(in.swiggy.android.dls.f.iplOnly),
    COLOR_INDICATOR(in.swiggy.android.dls.f.colorIndicator),
    COLOR_TRACK(in.swiggy.android.dls.f.colorTrack),
    SUB_BRANDS_DINE_CASH_PRIMARY(in.swiggy.android.dls.f.subBrandsDinecashPrimary),
    SUB_BRANDS_DINE_CASH_TERTIARY(in.swiggy.android.dls.f.subBrandsDinecashTertiary),
    SUB_BRANDS_DINE_CASH_SECONDARY(in.swiggy.android.dls.f.subBrandsDinecashSecondary),
    CONTAINER_BORDER_TERTIARY(in.swiggy.android.dls.f.colorBorderTertiary),
    COLOR_INFO(in.swiggy.android.dls.f.colorBlueYonder700),
    TEXT_COLOR_BUTTON_TERTIARY_LOW(in.swiggy.android.dls.f.textColorButtonTertiaryLow),
    TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE(in.swiggy.android.dls.f.textColorHighestEmphasisInverse),
    TEXT_COLOR_HIGH_EMPHASIS_INVERSE(in.swiggy.android.dls.f.textColorHighEmphasisInverse),
    TEXT_COLOR_MED_EMPHASIS_INVERSE(in.swiggy.android.dls.f.textColorMedEmphasisInverse),
    TEXT_COLOR_LOW_EMPHASIS_INVERSE(in.swiggy.android.dls.f.textColorLowEmphasisInverse),
    COLOR_BACKGROUND_TERTIARY(in.swiggy.android.dls.f.colorBackgroundTertiary),
    COLOR_BACKGROUND_VERY_SUB(in.swiggy.android.dls.f.colorBackgroundVerySub),
    COLOR_BACKGROUND_SECONDARY_ALPHA(in.swiggy.android.dls.f.colorBackgroundSecondaryAlpha),
    COLOR_BACKGROUND_DISABLED(in.swiggy.android.dls.f.colorBackgroundDisabled),
    COLOR_BORDER_SUB_SECONDARY(in.swiggy.android.dls.f.colorBorderSubSecondary),
    COLOR_BORDER_TERTIARY(in.swiggy.android.dls.f.colorBorderTertiary),
    COLOR_BORDER_SELECTED(in.swiggy.android.dls.f.colorBorderSelected),
    COLOR_BORDER_PRIMARY_INVERSE(in.swiggy.android.dls.f.colorBorderPrimaryInverse),
    COLOR_BORDER_SECONDARY_INVERSE(in.swiggy.android.dls.f.colorBorderSecondaryInverse),
    COLOR_BORDER_TERTIARY_INVERSE(in.swiggy.android.dls.f.colorBorderTertiaryInverse),
    COLOR_BACKGROUND_BUTTON_TERTIARY_SUB(in.swiggy.android.dls.f.colorBackgroundButtonTertiarySub),
    SPECIAL_BUTTON_TEXT(in.swiggy.android.dls.f.specialButtonText),
    CANVAS_PRIMARY(in.swiggy.android.dls.f.canvasPrimary),
    GIFTABLE_SECONDARY(in.swiggy.android.dls.f.giftablesSecondary),
    GIFTABLE_TERTIARY(in.swiggy.android.dls.f.giftablesTertiary),
    COLOR_PERISHABLE_DEAL_RUSH_PRIMARY(in.swiggy.android.dls.f.perishable_deal_rush_primary),
    FOOD_DEAL_RUSH_PRIMARY(in.swiggy.android.dls.f.foodDealRushPrimary),
    FOOD_DEAL_RUSH_SECONDARY(in.swiggy.android.dls.f.foodDealRushSecondary),
    INSTAMART_SAMPLING_PRIMARY(in.swiggy.android.dls.f.instamartSamplingPrimary),
    INSTAMART_SAMPLING_SECONDARY(in.swiggy.android.dls.f.instamartSamplingSecondary),
    SPECIAL_PRICE_TEXT(in.swiggy.android.dls.f.specialPriceText),
    SPECIAL_PRICE_BACKGROUND(in.swiggy.android.dls.f.specialPriceBackground),
    SUB_BRANDS_IM_UPGRADE_PRIMARY(in.swiggy.android.dls.f.subBrandsImUpgradePrimary),
    ITEM_PASS_PRIMARY(in.swiggy.android.dls.f.itemPassPrimary),
    SPECIAL_PRICE_AIP_TEXT_DARK(in.swiggy.android.dls.f.specialPriceAipTextDark),
    SPECIAL_PRICE_AIP_TEXT_LIGHT(in.swiggy.android.dls.f.specialPriceAipTextLight),
    SUB_BRANDS_SWITCH_PRIMARY_COLOR(in.swiggy.android.dls.f.subBrandsSwitchPrimaryColor),
    UI_CONSTANT_WHITE_HIGHEST_EMPHASIS(in.swiggy.android.dls.f.uiConstantWhiteHighestEmphasis),
    UI_CONSTANT_WHITE_HIGH_EMPHASIS(in.swiggy.android.dls.f.uiConstantWhiteHighEmphasis),
    UI_CONSTANT_WHITE_MED_EMPHASIS(in.swiggy.android.dls.f.uiConstantWhiteMedEmphasis),
    UI_CONSTANT_WHITE_LOW_EMPHASIS(in.swiggy.android.dls.f.uiConstantWhiteLowEmphasis),
    UI_CONSTANT_BLACK_HIGHEST_EMPHASIS(in.swiggy.android.dls.f.uiConstantBlackHighestEmphasis),
    UI_CONSTANT_BLACK_HIGH_EMPHASIS(in.swiggy.android.dls.f.uiConstantBlackHighEmphasis),
    UI_CONSTANT_BLACK_MED_EMPHASIS(in.swiggy.android.dls.f.uiConstantBlackMedEmphasis),
    UI_CONSTANT_BLACK_LOW_EMPHASIS(in.swiggy.android.dls.f.uiConstantBlackLowEmphasis),
    GRADIENT_AI_BORDER_H1(in.swiggy.android.dls.f.gradientAiBorderH1),
    GRADIENT_AI_BORDER_H2(in.swiggy.android.dls.f.gradientAiBorderH2),
    GRADIENT_AI_TEXT_H1(in.swiggy.android.dls.f.gradientAiTextH1),
    GRADIENT_AI_TEXT_H2(in.swiggy.android.dls.f.gradientAiTextH2),
    GRADIENT_AI_TEXT_H3(in.swiggy.android.dls.f.gradientAiTextH3),
    GRADIENT_AI_CONTAINER_H1(in.swiggy.android.dls.f.gradientAiContainerH1),
    GRADIENT_AI_CONTAINER_H2(in.swiggy.android.dls.f.gradientAiContainerH2),
    GRADIENT_AI_CONTAINER_H3(in.swiggy.android.dls.f.gradientAiContainerH3),
    SUB_BRANDS_DINE_CASH_CONTAINER(in.swiggy.android.dls.f.subBrandsDinecashContainer),
    GRADIENT_FADE_BASE(in.swiggy.android.dls.f.gradientFadeBase),
    GRADIENT_FADE_MID(in.swiggy.android.dls.f.gradientFadeMid),
    GRADIENT_FADE_EDGE(in.swiggy.android.dls.f.gradientFadeEdge),
    CONTAINER_BORDER_QUATERNARY(in.swiggy.android.dls.f.containerBorderQuaternary),
    CONTAINER_BORDER_LEXUS_PRIMARY(in.swiggy.android.dls.f.containerBorderLexusPrimary),
    CONTAINER_BORDER_PRIMARY_INVERSE(in.swiggy.android.dls.f.containerBorderPrimaryInverse),
    COLOR_BACKGROUND_QUATERNARY(in.swiggy.android.dls.f.colorBackgroundQuaternary),
    COLOR_BACKGROUND_SELECTED(in.swiggy.android.dls.f.colorBackgroundSelected),
    CANVAS_SECONDARY(in.swiggy.android.dls.f.canvasSecondary);

    private final int colorAttr;
    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static final b Companion = new b();

    @NotNull
    private static final IconColor[] VALUES = IconColor.values();

    CardThemeColor(int i2) {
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
