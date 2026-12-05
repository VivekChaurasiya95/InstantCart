package com.swiggy.android.dw.renderer.compose.theme.typography;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'HERO_NEUTRAL_BLACK' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b1\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B%\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5¨\u00066"}, d2 = {"Lcom/swiggy/android/dw/renderer/compose/theme/typography/TextStyleV2;", "", "multiplier", "Lcom/swiggy/android/dw/renderer/compose/theme/typography/FontMultiplier;", "lineHeightMultiplier", "", "characterSpacing", "<init>", "(Ljava/lang/String;ILcom/swiggy/android/dw/renderer/compose/theme/typography/FontMultiplier;FF)V", "getMultiplier", "()Lcom/swiggy/android/dw/renderer/compose/theme/typography/FontMultiplier;", "getLineHeightMultiplier", "()F", "getCharacterSpacing", "HERO_NEUTRAL_BLACK", "HERO_NEUTRAL_BOLD", "HEADER1_NEUTRAL_BLACK", "HEADER1_NEUTRAL_BOLD", "HEADER2_NEUTRAL_BLACK", "HEADER2_NEUTRAL_BOLD", "SUBHEADING1_NEUTRAL_BOLD", "SUBHEADING1_NEUTRAL_MEDIUM", "SUBHEADING1_NEUTRAL_BLACK", "SUBHEADING2_NEUTRAL_BOLD", "SUBHEADING2_NEUTRAL_MEDIUM", "SUBHEADING2_NEUTRAL_BLACK", "BODY1_NEUTRAL_BLACK", "BODY1_NEUTRAL_BOLD", "BODY1_NEUTRAL_MEDIUM", "BODY1_NEUTRAL_REGULAR", "BODY2_NEUTRAL_BOLD", "BODY2_NEUTRAL_MEDIUM", "BODY2_NEUTRAL_REGULAR", "BODY2_NEUTRAL_BLACK", "BODY3_NEUTRAL_MEDIUM", "BODY3_NEUTRAL_REGULAR", "BODY3_NEUTRAL_BOLD", "OVERLINE_NEUTRAL_BLACK", "OVERLINE_NEUTRAL_MEDIUM", "OVERLINE_NEUTRAL_BOLD_SPACED", "OVERLINE_NEUTRAL_BOLD", "OVERLINE_NEUTRAL_REGULAR", "OVERLINE_SMALL_NEUTRAL_BLACK", "OVERLINE_SMALL_NEUTRAL_MEDIUM", "OVERLINE_SMALL_NEUTRAL_BOLD_SPACED", "OVERLINE_SMALL_NEUTRAL_BOLD", "OVERLINE_SMALL_NEUTRAL_REGULAR", "OVERLINE_TIGHT_NEUTRAL_BOLD", "CAPTION_NEUTRAL_BLACK", "CAPTION_NEUTRAL_BOLD", "CAPTION_NEUTRAL_MEDIUM", "HEADER_H2_BIGGER", "HEADER_H3_BIGGER", "HEADER_H4_BIGGER", "renderer-compose-beta"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TextStyleV2 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ TextStyleV2[] $VALUES;
    public static final TextStyleV2 BODY1_NEUTRAL_BLACK;
    public static final TextStyleV2 BODY1_NEUTRAL_BOLD;
    public static final TextStyleV2 BODY1_NEUTRAL_MEDIUM;
    public static final TextStyleV2 BODY1_NEUTRAL_REGULAR;
    public static final TextStyleV2 BODY2_NEUTRAL_BLACK;
    public static final TextStyleV2 BODY2_NEUTRAL_BOLD;
    public static final TextStyleV2 BODY2_NEUTRAL_MEDIUM;
    public static final TextStyleV2 BODY2_NEUTRAL_REGULAR;
    public static final TextStyleV2 BODY3_NEUTRAL_BOLD;
    public static final TextStyleV2 BODY3_NEUTRAL_MEDIUM;
    public static final TextStyleV2 BODY3_NEUTRAL_REGULAR;
    public static final TextStyleV2 CAPTION_NEUTRAL_BLACK;
    public static final TextStyleV2 CAPTION_NEUTRAL_BOLD;
    public static final TextStyleV2 CAPTION_NEUTRAL_MEDIUM;
    public static final TextStyleV2 HEADER1_NEUTRAL_BLACK;
    public static final TextStyleV2 HEADER1_NEUTRAL_BOLD;
    public static final TextStyleV2 HEADER2_NEUTRAL_BLACK;
    public static final TextStyleV2 HEADER2_NEUTRAL_BOLD;
    public static final TextStyleV2 HEADER_H2_BIGGER;
    public static final TextStyleV2 HEADER_H3_BIGGER;
    public static final TextStyleV2 HEADER_H4_BIGGER;
    public static final TextStyleV2 HERO_NEUTRAL_BLACK;
    public static final TextStyleV2 HERO_NEUTRAL_BOLD;
    public static final TextStyleV2 OVERLINE_NEUTRAL_BLACK;
    public static final TextStyleV2 OVERLINE_NEUTRAL_BOLD;
    public static final TextStyleV2 OVERLINE_NEUTRAL_BOLD_SPACED;
    public static final TextStyleV2 OVERLINE_NEUTRAL_MEDIUM;
    public static final TextStyleV2 OVERLINE_NEUTRAL_REGULAR;
    public static final TextStyleV2 OVERLINE_SMALL_NEUTRAL_BLACK;
    public static final TextStyleV2 OVERLINE_SMALL_NEUTRAL_BOLD;
    public static final TextStyleV2 OVERLINE_SMALL_NEUTRAL_BOLD_SPACED;
    public static final TextStyleV2 OVERLINE_SMALL_NEUTRAL_MEDIUM;
    public static final TextStyleV2 OVERLINE_SMALL_NEUTRAL_REGULAR;
    public static final TextStyleV2 OVERLINE_TIGHT_NEUTRAL_BOLD;
    public static final TextStyleV2 SUBHEADING1_NEUTRAL_BLACK;
    public static final TextStyleV2 SUBHEADING1_NEUTRAL_BOLD;
    public static final TextStyleV2 SUBHEADING1_NEUTRAL_MEDIUM;
    public static final TextStyleV2 SUBHEADING2_NEUTRAL_BLACK;
    public static final TextStyleV2 SUBHEADING2_NEUTRAL_BOLD;
    public static final TextStyleV2 SUBHEADING2_NEUTRAL_MEDIUM;
    private final float characterSpacing;
    private final float lineHeightMultiplier;

    @NotNull
    private final FontMultiplier multiplier;

    private static final /* synthetic */ TextStyleV2[] $values() {
        return new TextStyleV2[]{HERO_NEUTRAL_BLACK, HERO_NEUTRAL_BOLD, HEADER1_NEUTRAL_BLACK, HEADER1_NEUTRAL_BOLD, HEADER2_NEUTRAL_BLACK, HEADER2_NEUTRAL_BOLD, SUBHEADING1_NEUTRAL_BOLD, SUBHEADING1_NEUTRAL_MEDIUM, SUBHEADING1_NEUTRAL_BLACK, SUBHEADING2_NEUTRAL_BOLD, SUBHEADING2_NEUTRAL_MEDIUM, SUBHEADING2_NEUTRAL_BLACK, BODY1_NEUTRAL_BLACK, BODY1_NEUTRAL_BOLD, BODY1_NEUTRAL_MEDIUM, BODY1_NEUTRAL_REGULAR, BODY2_NEUTRAL_BOLD, BODY2_NEUTRAL_MEDIUM, BODY2_NEUTRAL_REGULAR, BODY2_NEUTRAL_BLACK, BODY3_NEUTRAL_MEDIUM, BODY3_NEUTRAL_REGULAR, BODY3_NEUTRAL_BOLD, OVERLINE_NEUTRAL_BLACK, OVERLINE_NEUTRAL_MEDIUM, OVERLINE_NEUTRAL_BOLD_SPACED, OVERLINE_NEUTRAL_BOLD, OVERLINE_NEUTRAL_REGULAR, OVERLINE_SMALL_NEUTRAL_BLACK, OVERLINE_SMALL_NEUTRAL_MEDIUM, OVERLINE_SMALL_NEUTRAL_BOLD_SPACED, OVERLINE_SMALL_NEUTRAL_BOLD, OVERLINE_SMALL_NEUTRAL_REGULAR, OVERLINE_TIGHT_NEUTRAL_BOLD, CAPTION_NEUTRAL_BLACK, CAPTION_NEUTRAL_BOLD, CAPTION_NEUTRAL_MEDIUM, HEADER_H2_BIGGER, HEADER_H3_BIGGER, HEADER_H4_BIGGER};
    }

    static {
        FontMultiplier fontMultiplier = FontMultiplier.MULTIPLIER_2;
        LineHeightMultiplier lineHeightMultiplier = LineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_125;
        float multiplier = lineHeightMultiplier.getMultiplier();
        CharacterSpacingFactor characterSpacingFactor = CharacterSpacingFactor.CHARACTER_SPACING_FACTOR_MINUS_40;
        HERO_NEUTRAL_BLACK = new TextStyleV2("HERO_NEUTRAL_BLACK", 0, fontMultiplier, multiplier, characterSpacingFactor.getFactor());
        HERO_NEUTRAL_BOLD = new TextStyleV2("HERO_NEUTRAL_BOLD", 1, fontMultiplier, lineHeightMultiplier.getMultiplier(), characterSpacingFactor.getFactor());
        FontMultiplier fontMultiplier2 = FontMultiplier.MULTIPLIER_1_5;
        LineHeightMultiplier lineHeightMultiplier2 = LineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_0833;
        HEADER1_NEUTRAL_BLACK = new TextStyleV2("HEADER1_NEUTRAL_BLACK", 2, fontMultiplier2, lineHeightMultiplier2.getMultiplier(), characterSpacingFactor.getFactor());
        HEADER1_NEUTRAL_BOLD = new TextStyleV2("HEADER1_NEUTRAL_BOLD", 3, fontMultiplier2, lineHeightMultiplier2.getMultiplier(), characterSpacingFactor.getFactor());
        FontMultiplier fontMultiplier3 = FontMultiplier.MULTIPLIER_1_25;
        LineHeightMultiplier lineHeightMultiplier3 = LineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1;
        float multiplier2 = lineHeightMultiplier3.getMultiplier();
        CharacterSpacingFactor characterSpacingFactor2 = CharacterSpacingFactor.CHARACTER_SPACING_FACTOR_MINUS_50;
        HEADER2_NEUTRAL_BLACK = new TextStyleV2("HEADER2_NEUTRAL_BLACK", 4, fontMultiplier3, multiplier2, characterSpacingFactor2.getFactor());
        HEADER2_NEUTRAL_BOLD = new TextStyleV2("HEADER2_NEUTRAL_BOLD", 5, fontMultiplier3, LineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_2.getMultiplier(), characterSpacingFactor2.getFactor());
        FontMultiplier fontMultiplier4 = FontMultiplier.MULTIPLIER_1_125;
        LineHeightMultiplier lineHeightMultiplier4 = LineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_2222;
        float multiplier3 = lineHeightMultiplier4.getMultiplier();
        CharacterSpacingFactor characterSpacingFactor3 = CharacterSpacingFactor.CHARACTER_SPACING_FACTOR_MINUS_90;
        SUBHEADING1_NEUTRAL_BOLD = new TextStyleV2("SUBHEADING1_NEUTRAL_BOLD", 6, fontMultiplier4, multiplier3, characterSpacingFactor3.getFactor());
        SUBHEADING1_NEUTRAL_MEDIUM = new TextStyleV2("SUBHEADING1_NEUTRAL_MEDIUM", 7, fontMultiplier4, lineHeightMultiplier4.getMultiplier(), characterSpacingFactor3.getFactor());
        SUBHEADING1_NEUTRAL_BLACK = new TextStyleV2("SUBHEADING1_NEUTRAL_BLACK", 8, fontMultiplier4, lineHeightMultiplier4.getMultiplier(), characterSpacingFactor3.getFactor());
        FontMultiplier fontMultiplier5 = FontMultiplier.MULTIPLIER_1_0625;
        LineHeightMultiplier lineHeightMultiplier5 = LineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_2941;
        float multiplier4 = lineHeightMultiplier5.getMultiplier();
        CharacterSpacingFactor characterSpacingFactor4 = CharacterSpacingFactor.CHARACTER_SPACING_FACTOR_MINUS_85;
        SUBHEADING2_NEUTRAL_BOLD = new TextStyleV2("SUBHEADING2_NEUTRAL_BOLD", 9, fontMultiplier5, multiplier4, characterSpacingFactor4.getFactor());
        SUBHEADING2_NEUTRAL_MEDIUM = new TextStyleV2("SUBHEADING2_NEUTRAL_MEDIUM", 10, fontMultiplier5, lineHeightMultiplier5.getMultiplier(), characterSpacingFactor4.getFactor());
        SUBHEADING2_NEUTRAL_BLACK = new TextStyleV2("SUBHEADING2_NEUTRAL_BLACK", 11, fontMultiplier5, lineHeightMultiplier5.getMultiplier(), characterSpacingFactor4.getFactor());
        FontMultiplier fontMultiplier6 = FontMultiplier.MULTIPLIER_1;
        LineHeightMultiplier lineHeightMultiplier6 = LineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_375;
        float multiplier5 = lineHeightMultiplier6.getMultiplier();
        CharacterSpacingFactor characterSpacingFactor5 = CharacterSpacingFactor.CHARACTER_SPACING_FACTOR_MINUS_80;
        BODY1_NEUTRAL_BLACK = new TextStyleV2("BODY1_NEUTRAL_BLACK", 12, fontMultiplier6, multiplier5, characterSpacingFactor5.getFactor());
        BODY1_NEUTRAL_BOLD = new TextStyleV2("BODY1_NEUTRAL_BOLD", 13, fontMultiplier6, lineHeightMultiplier6.getMultiplier(), characterSpacingFactor5.getFactor());
        BODY1_NEUTRAL_MEDIUM = new TextStyleV2("BODY1_NEUTRAL_MEDIUM", 14, fontMultiplier6, lineHeightMultiplier6.getMultiplier(), characterSpacingFactor5.getFactor());
        BODY1_NEUTRAL_REGULAR = new TextStyleV2("BODY1_NEUTRAL_REGULAR", 15, fontMultiplier6, lineHeightMultiplier6.getMultiplier(), characterSpacingFactor5.getFactor());
        FontMultiplier fontMultiplier7 = FontMultiplier.MULTIPLIER_0_875;
        LineHeightMultiplier lineHeightMultiplier7 = LineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_2857;
        float multiplier6 = lineHeightMultiplier7.getMultiplier();
        CharacterSpacingFactor characterSpacingFactor6 = CharacterSpacingFactor.CHARACTER_SPACING_FACTOR_MINUS_93_333;
        BODY2_NEUTRAL_BOLD = new TextStyleV2("BODY2_NEUTRAL_BOLD", 16, fontMultiplier7, multiplier6, characterSpacingFactor6.getFactor());
        BODY2_NEUTRAL_MEDIUM = new TextStyleV2("BODY2_NEUTRAL_MEDIUM", 17, fontMultiplier7, lineHeightMultiplier7.getMultiplier(), characterSpacingFactor6.getFactor());
        BODY2_NEUTRAL_REGULAR = new TextStyleV2("BODY2_NEUTRAL_REGULAR", 18, fontMultiplier7, lineHeightMultiplier7.getMultiplier(), characterSpacingFactor6.getFactor());
        BODY2_NEUTRAL_BLACK = new TextStyleV2("BODY2_NEUTRAL_BLACK", 19, fontMultiplier7, lineHeightMultiplier7.getMultiplier(), characterSpacingFactor6.getFactor());
        FontMultiplier fontMultiplier8 = FontMultiplier.MULTIPLIER_0_8125;
        LineHeightMultiplier lineHeightMultiplier8 = LineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_2308;
        float multiplier7 = lineHeightMultiplier8.getMultiplier();
        CharacterSpacingFactor characterSpacingFactor7 = CharacterSpacingFactor.CHARACTER_SPACING_FACTOR_MINUS_59_09;
        BODY3_NEUTRAL_MEDIUM = new TextStyleV2("BODY3_NEUTRAL_MEDIUM", 20, fontMultiplier8, multiplier7, characterSpacingFactor7.getFactor());
        BODY3_NEUTRAL_REGULAR = new TextStyleV2("BODY3_NEUTRAL_REGULAR", 21, fontMultiplier8, lineHeightMultiplier8.getMultiplier(), characterSpacingFactor7.getFactor());
        BODY3_NEUTRAL_BOLD = new TextStyleV2("BODY3_NEUTRAL_BOLD", 22, fontMultiplier8, lineHeightMultiplier8.getMultiplier(), characterSpacingFactor7.getFactor());
        FontMultiplier fontMultiplier9 = FontMultiplier.MULTIPLIER_0_75;
        LineHeightMultiplier lineHeightMultiplier9 = LineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_1667;
        float multiplier8 = lineHeightMultiplier9.getMultiplier();
        CharacterSpacingFactor characterSpacingFactor8 = CharacterSpacingFactor.CHARACTER_SPACING_FACTOR_0_00001;
        OVERLINE_NEUTRAL_BLACK = new TextStyleV2("OVERLINE_NEUTRAL_BLACK", 23, fontMultiplier9, multiplier8, characterSpacingFactor8.getFactor());
        OVERLINE_NEUTRAL_MEDIUM = new TextStyleV2("OVERLINE_NEUTRAL_MEDIUM", 24, fontMultiplier9, lineHeightMultiplier9.getMultiplier(), characterSpacingFactor8.getFactor());
        float multiplier9 = lineHeightMultiplier9.getMultiplier();
        CharacterSpacingFactor characterSpacingFactor9 = CharacterSpacingFactor.CHARACTER_SPACING_FACTOR_MINUS_8;
        OVERLINE_NEUTRAL_BOLD_SPACED = new TextStyleV2("OVERLINE_NEUTRAL_BOLD_SPACED", 25, fontMultiplier9, multiplier9, characterSpacingFactor9.getFactor());
        OVERLINE_NEUTRAL_BOLD = new TextStyleV2("OVERLINE_NEUTRAL_BOLD", 26, fontMultiplier9, lineHeightMultiplier9.getMultiplier(), characterSpacingFactor8.getFactor());
        OVERLINE_NEUTRAL_REGULAR = new TextStyleV2("OVERLINE_NEUTRAL_REGULAR", 27, fontMultiplier9, lineHeightMultiplier9.getMultiplier(), characterSpacingFactor8.getFactor());
        FontMultiplier fontMultiplier10 = FontMultiplier.MULTIPLIER_0_6875;
        LineHeightMultiplier lineHeightMultiplier10 = LineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_0909;
        OVERLINE_SMALL_NEUTRAL_BLACK = new TextStyleV2("OVERLINE_SMALL_NEUTRAL_BLACK", 28, fontMultiplier10, lineHeightMultiplier10.getMultiplier(), characterSpacingFactor8.getFactor());
        OVERLINE_SMALL_NEUTRAL_MEDIUM = new TextStyleV2("OVERLINE_SMALL_NEUTRAL_MEDIUM", 29, fontMultiplier10, lineHeightMultiplier10.getMultiplier(), characterSpacingFactor8.getFactor());
        OVERLINE_SMALL_NEUTRAL_BOLD_SPACED = new TextStyleV2("OVERLINE_SMALL_NEUTRAL_BOLD_SPACED", 30, fontMultiplier10, lineHeightMultiplier10.getMultiplier(), characterSpacingFactor9.getFactor());
        OVERLINE_SMALL_NEUTRAL_BOLD = new TextStyleV2("OVERLINE_SMALL_NEUTRAL_BOLD", 31, fontMultiplier10, lineHeightMultiplier10.getMultiplier(), characterSpacingFactor8.getFactor());
        OVERLINE_SMALL_NEUTRAL_REGULAR = new TextStyleV2("OVERLINE_SMALL_NEUTRAL_REGULAR", 32, fontMultiplier10, lineHeightMultiplier10.getMultiplier(), characterSpacingFactor8.getFactor());
        OVERLINE_TIGHT_NEUTRAL_BOLD = new TextStyleV2("OVERLINE_TIGHT_NEUTRAL_BOLD", 33, fontMultiplier9, lineHeightMultiplier2.getMultiplier(), characterSpacingFactor8.getFactor());
        FontMultiplier fontMultiplier11 = FontMultiplier.MULTIPLIER_0_625;
        LineHeightMultiplier lineHeightMultiplier11 = LineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_2_CAPTION;
        CAPTION_NEUTRAL_BLACK = new TextStyleV2("CAPTION_NEUTRAL_BLACK", 34, fontMultiplier11, lineHeightMultiplier11.getMultiplier(), characterSpacingFactor8.getFactor());
        CAPTION_NEUTRAL_BOLD = new TextStyleV2("CAPTION_NEUTRAL_BOLD", 35, fontMultiplier11, lineHeightMultiplier11.getMultiplier(), characterSpacingFactor8.getFactor());
        CAPTION_NEUTRAL_MEDIUM = new TextStyleV2("CAPTION_NEUTRAL_MEDIUM", 36, fontMultiplier11, lineHeightMultiplier11.getMultiplier(), characterSpacingFactor8.getFactor());
        HEADER_H2_BIGGER = new TextStyleV2("HEADER_H2_BIGGER", 37, fontMultiplier, lineHeightMultiplier3.getMultiplier(), CharacterSpacingFactor.CHARACTER_SPACING_FACTOR_33_28.getFactor());
        HEADER_H3_BIGGER = new TextStyleV2("HEADER_H3_BIGGER", 38, fontMultiplier2, lineHeightMultiplier3.getMultiplier(), CharacterSpacingFactor.CHARACTER_SPACING_FACTOR_25.getFactor());
        HEADER_H4_BIGGER = new TextStyleV2("HEADER_H4_BIGGER", 39, fontMultiplier3, lineHeightMultiplier3.getMultiplier(), CharacterSpacingFactor.CHARACTER_SPACING_FACTOR_20.getFactor());
        TextStyleV2[] textStyleV2Arr$values = $values();
        $VALUES = textStyleV2Arr$values;
        $ENTRIES = kotlin.enums.b.a(textStyleV2Arr$values);
    }

    public /* synthetic */ TextStyleV2(String str, int i2, FontMultiplier fontMultiplier, float f2, float f3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, fontMultiplier, (i3 & 2) != 0 ? LineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_3.getMultiplier() : f2, (i3 & 4) != 0 ? CharacterSpacingFactor.CHARACTER_SPACING_FACTOR_MINUS_40.getFactor() : f3);
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static TextStyleV2 valueOf(String str) {
        return (TextStyleV2) Enum.valueOf(TextStyleV2.class, str);
    }

    public static TextStyleV2[] values() {
        return (TextStyleV2[]) $VALUES.clone();
    }

    public final float getCharacterSpacing() {
        return this.characterSpacing;
    }

    public final float getLineHeightMultiplier() {
        return this.lineHeightMultiplier;
    }

    @NotNull
    public final FontMultiplier getMultiplier() {
        return this.multiplier;
    }

    private TextStyleV2(String str, int i2, FontMultiplier fontMultiplier, float f2, float f3) {
        super(str, i2);
        this.multiplier = fontMultiplier;
        this.lineHeightMultiplier = f2;
        this.characterSpacing = f3;
    }
}
