package in.swiggy.android.dls.textview;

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
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b?\b\u0086\u0081\u0002\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001aBA\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\t\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001a\u0010\n\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015j\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bD¨\u0006E"}, d2 = {"Lin/swiggy/android/dls/textview/TextStyleV2;", "", "Lin/swiggy/android/dls/textview/FontMultiplier;", "multiplier", "", "fontStyleAttr", "", "lineHeightMultiplier", "characterSpacing", "firstBaselineToTopHeightDelta", "lastBaselineToBottomHeightDelta", "<init>", "(Ljava/lang/String;ILin/swiggy/android/dls/textview/FontMultiplier;IFFFF)V", "Lin/swiggy/android/dls/textview/FontMultiplier;", "getMultiplier$lib_release", "()Lin/swiggy/android/dls/textview/FontMultiplier;", "I", "getFontStyleAttr", "()I", "F", "getLineHeightMultiplier$lib_release", "()F", "getCharacterSpacing$lib_release", "getFirstBaselineToTopHeightDelta$lib_release", "getLastBaselineToBottomHeightDelta$lib_release", "Companion", "in/swiggy/android/dls/textview/x", "HERO_NEUTRAL_BLACK", "HERO_NEUTRAL_BOLD", "HEADER1_NEUTRAL_BLACK", "HEADER1_NEUTRAL_BOLD", "HEADER2_NEUTRAL_BLACK", "HEADER2_NEUTRAL_BOLD", "SUBHEADING1_NEUTRAL_BOLD", "SUBHEADING1_NEUTRAL_MEDIUM", "SUBHEADING1_NEUTRAL_BLACK", "SUBHEADING2_NEUTRAL_BOLD", "SUBHEADING2_NEUTRAL_MEDIUM", "SUBHEADING2_NEUTRAL_BLACK", "BODY1_NEUTRAL_BLACK", "BODY1_NEUTRAL_BOLD", "BODY1_NEUTRAL_MEDIUM", "BODY1_NEUTRAL_REGULAR", "BODY2_NEUTRAL_BOLD", "BODY2_NEUTRAL_MEDIUM", "BODY2_NEUTRAL_REGULAR", "BODY2_NEUTRAL_BLACK", "BODY3_NEUTRAL_MEDIUM", "BODY3_NEUTRAL_REGULAR", "BODY3_NEUTRAL_BOLD", "OVERLINE_NEUTRAL_BLACK", "OVERLINE_NEUTRAL_MEDIUM", "OVERLINE_NEUTRAL_BOLD_SPACED", "OVERLINE_NEUTRAL_BOLD", "OVERLINE_NEUTRAL_REGULAR", "OVERLINE_TIGHT_NEUTRAL_BOLD", "OVERLINE_SMALL_NEUTRAL_BLACK", "OVERLINE_SMALL_NEUTRAL_MEDIUM", "OVERLINE_SMALL_NEUTRAL_BOLD_SPACED", "OVERLINE_SMALL_NEUTRAL_BOLD", "OVERLINE_SMALL_NEUTRAL_REGULAR", "CAPTION_NEUTRAL_BLACK", "CAPTION_NEUTRAL_BOLD", "CAPTION_NEUTRAL_MEDIUM", "HEADER_H2_BIGGER", "HEADER_H3_BIGGER", "HEADER_H4_BIGGER", "BODY3_NEUTRAL_REGULAR_LIGHT", "CAPTION_TEXT_LIGHT", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
    public static final TextStyleV2 BODY3_NEUTRAL_REGULAR_LIGHT;
    public static final TextStyleV2 CAPTION_NEUTRAL_BLACK;
    public static final TextStyleV2 CAPTION_NEUTRAL_BOLD;
    public static final TextStyleV2 CAPTION_NEUTRAL_MEDIUM;
    public static final TextStyleV2 CAPTION_TEXT_LIGHT;

    @NotNull
    public static final x Companion;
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

    @NotNull
    private static final TextStyleV2[] VALUES;
    private final float characterSpacing;
    private final float firstBaselineToTopHeightDelta;
    private final int fontStyleAttr;
    private final float lastBaselineToBottomHeightDelta;
    private final float lineHeightMultiplier;

    @NotNull
    private final FontMultiplier multiplier;

    private static final /* synthetic */ TextStyleV2[] $values() {
        return new TextStyleV2[]{HERO_NEUTRAL_BLACK, HERO_NEUTRAL_BOLD, HEADER1_NEUTRAL_BLACK, HEADER1_NEUTRAL_BOLD, HEADER2_NEUTRAL_BLACK, HEADER2_NEUTRAL_BOLD, SUBHEADING1_NEUTRAL_BOLD, SUBHEADING1_NEUTRAL_MEDIUM, SUBHEADING1_NEUTRAL_BLACK, SUBHEADING2_NEUTRAL_BOLD, SUBHEADING2_NEUTRAL_MEDIUM, SUBHEADING2_NEUTRAL_BLACK, BODY1_NEUTRAL_BLACK, BODY1_NEUTRAL_BOLD, BODY1_NEUTRAL_MEDIUM, BODY1_NEUTRAL_REGULAR, BODY2_NEUTRAL_BOLD, BODY2_NEUTRAL_MEDIUM, BODY2_NEUTRAL_REGULAR, BODY2_NEUTRAL_BLACK, BODY3_NEUTRAL_MEDIUM, BODY3_NEUTRAL_REGULAR, BODY3_NEUTRAL_BOLD, OVERLINE_NEUTRAL_BLACK, OVERLINE_NEUTRAL_MEDIUM, OVERLINE_NEUTRAL_BOLD_SPACED, OVERLINE_NEUTRAL_BOLD, OVERLINE_NEUTRAL_REGULAR, OVERLINE_TIGHT_NEUTRAL_BOLD, OVERLINE_SMALL_NEUTRAL_BLACK, OVERLINE_SMALL_NEUTRAL_MEDIUM, OVERLINE_SMALL_NEUTRAL_BOLD_SPACED, OVERLINE_SMALL_NEUTRAL_BOLD, OVERLINE_SMALL_NEUTRAL_REGULAR, CAPTION_NEUTRAL_BLACK, CAPTION_NEUTRAL_BOLD, CAPTION_NEUTRAL_MEDIUM, HEADER_H2_BIGGER, HEADER_H3_BIGGER, HEADER_H4_BIGGER, BODY3_NEUTRAL_REGULAR_LIGHT, CAPTION_TEXT_LIGHT};
    }

    static {
        FontMultiplier fontMultiplier = FontMultiplier.MULTIPLIER_2;
        int i2 = in.swiggy.android.dls.f.fontNeutralBlack;
        LineHeightMultiplier lineHeightMultiplier = LineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_125;
        float multiplier = lineHeightMultiplier.getMultiplier();
        CharacterSpacingFactor characterSpacingFactor = CharacterSpacingFactor.CHARACTER_SPACING_FACTOR_MINUS_40;
        float factor = characterSpacingFactor.getFactor();
        FirstBaselineToTopHeightDelta firstBaselineToTopHeightDelta = FirstBaselineToTopHeightDelta.DELTA_3;
        float delta = firstBaselineToTopHeightDelta.getDelta();
        LastBaselineToBottomHeightDelta lastBaselineToBottomHeightDelta = LastBaselineToBottomHeightDelta.DELTA_1;
        HERO_NEUTRAL_BLACK = new TextStyleV2("HERO_NEUTRAL_BLACK", 0, fontMultiplier, i2, multiplier, factor, delta, lastBaselineToBottomHeightDelta.getDelta());
        HERO_NEUTRAL_BOLD = new TextStyleV2("HERO_NEUTRAL_BOLD", 1, fontMultiplier, in.swiggy.android.dls.f.fontNeutralBold, lineHeightMultiplier.getMultiplier(), characterSpacingFactor.getFactor(), firstBaselineToTopHeightDelta.getDelta(), lastBaselineToBottomHeightDelta.getDelta());
        FontMultiplier fontMultiplier2 = FontMultiplier.MULTIPLIER_1_5;
        int i3 = in.swiggy.android.dls.f.fontNeutralBlack;
        LineHeightMultiplier lineHeightMultiplier2 = LineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_0833;
        float multiplier2 = lineHeightMultiplier2.getMultiplier();
        float factor2 = characterSpacingFactor.getFactor();
        FirstBaselineToTopHeightDelta firstBaselineToTopHeightDelta2 = FirstBaselineToTopHeightDelta.DELTA_2;
        HEADER1_NEUTRAL_BLACK = new TextStyleV2("HEADER1_NEUTRAL_BLACK", 2, fontMultiplier2, i3, multiplier2, factor2, firstBaselineToTopHeightDelta2.getDelta(), lastBaselineToBottomHeightDelta.getDelta());
        HEADER1_NEUTRAL_BOLD = new TextStyleV2("HEADER1_NEUTRAL_BOLD", 3, fontMultiplier2, in.swiggy.android.dls.f.fontNeutralBold, lineHeightMultiplier2.getMultiplier(), characterSpacingFactor.getFactor(), firstBaselineToTopHeightDelta2.getDelta(), lastBaselineToBottomHeightDelta.getDelta());
        FontMultiplier fontMultiplier3 = FontMultiplier.MULTIPLIER_1_25;
        int i4 = in.swiggy.android.dls.f.fontNeutralBlack;
        LineHeightMultiplier lineHeightMultiplier3 = LineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1;
        float multiplier3 = lineHeightMultiplier3.getMultiplier();
        CharacterSpacingFactor characterSpacingFactor2 = CharacterSpacingFactor.CHARACTER_SPACING_FACTOR_MINUS_50;
        HEADER2_NEUTRAL_BLACK = new TextStyleV2("HEADER2_NEUTRAL_BLACK", 4, fontMultiplier3, i4, multiplier3, characterSpacingFactor2.getFactor(), firstBaselineToTopHeightDelta.getDelta(), lastBaselineToBottomHeightDelta.getDelta());
        HEADER2_NEUTRAL_BOLD = new TextStyleV2("HEADER2_NEUTRAL_BOLD", 5, fontMultiplier3, in.swiggy.android.dls.f.fontNeutralBold, LineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_2.getMultiplier(), characterSpacingFactor2.getFactor(), firstBaselineToTopHeightDelta.getDelta(), lastBaselineToBottomHeightDelta.getDelta());
        FontMultiplier fontMultiplier4 = FontMultiplier.MULTIPLIER_1_125;
        int i5 = in.swiggy.android.dls.f.fontNeutralBold;
        LineHeightMultiplier lineHeightMultiplier4 = LineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_2222;
        float multiplier4 = lineHeightMultiplier4.getMultiplier();
        CharacterSpacingFactor characterSpacingFactor3 = CharacterSpacingFactor.CHARACTER_SPACING_FACTOR_MINUS_90;
        SUBHEADING1_NEUTRAL_BOLD = new TextStyleV2("SUBHEADING1_NEUTRAL_BOLD", 6, fontMultiplier4, i5, multiplier4, characterSpacingFactor3.getFactor(), firstBaselineToTopHeightDelta.getDelta(), lastBaselineToBottomHeightDelta.getDelta());
        SUBHEADING1_NEUTRAL_MEDIUM = new TextStyleV2("SUBHEADING1_NEUTRAL_MEDIUM", 7, fontMultiplier4, in.swiggy.android.dls.f.fontNeutralMedium, lineHeightMultiplier4.getMultiplier(), characterSpacingFactor3.getFactor(), firstBaselineToTopHeightDelta.getDelta(), lastBaselineToBottomHeightDelta.getDelta());
        SUBHEADING1_NEUTRAL_BLACK = new TextStyleV2("SUBHEADING1_NEUTRAL_BLACK", 8, fontMultiplier4, in.swiggy.android.dls.f.fontNeutralBlack, lineHeightMultiplier4.getMultiplier(), characterSpacingFactor3.getFactor(), firstBaselineToTopHeightDelta.getDelta(), lastBaselineToBottomHeightDelta.getDelta());
        FontMultiplier fontMultiplier5 = FontMultiplier.MULTIPLIER_1_0625;
        int i6 = in.swiggy.android.dls.f.fontNeutralBold;
        LineHeightMultiplier lineHeightMultiplier5 = LineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_2941;
        float multiplier5 = lineHeightMultiplier5.getMultiplier();
        CharacterSpacingFactor characterSpacingFactor4 = CharacterSpacingFactor.CHARACTER_SPACING_FACTOR_MINUS_85;
        SUBHEADING2_NEUTRAL_BOLD = new TextStyleV2("SUBHEADING2_NEUTRAL_BOLD", 9, fontMultiplier5, i6, multiplier5, characterSpacingFactor4.getFactor(), firstBaselineToTopHeightDelta.getDelta(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 32, null);
        int i7 = in.swiggy.android.dls.f.fontNeutralMedium;
        float multiplier6 = lineHeightMultiplier5.getMultiplier();
        float factor3 = characterSpacingFactor4.getFactor();
        float delta2 = firstBaselineToTopHeightDelta.getDelta();
        LastBaselineToBottomHeightDelta lastBaselineToBottomHeightDelta2 = LastBaselineToBottomHeightDelta.DELTA_2;
        SUBHEADING2_NEUTRAL_MEDIUM = new TextStyleV2("SUBHEADING2_NEUTRAL_MEDIUM", 10, fontMultiplier5, i7, multiplier6, factor3, delta2, lastBaselineToBottomHeightDelta2.getDelta());
        SUBHEADING2_NEUTRAL_BLACK = new TextStyleV2("SUBHEADING2_NEUTRAL_BLACK", 11, fontMultiplier5, in.swiggy.android.dls.f.fontNeutralBlack, lineHeightMultiplier5.getMultiplier(), characterSpacingFactor4.getFactor(), firstBaselineToTopHeightDelta.getDelta(), lastBaselineToBottomHeightDelta2.getDelta());
        FontMultiplier fontMultiplier6 = FontMultiplier.MULTIPLIER_1;
        int i8 = in.swiggy.android.dls.f.fontNeutralBlack;
        LineHeightMultiplier lineHeightMultiplier6 = LineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_375;
        float multiplier7 = lineHeightMultiplier6.getMultiplier();
        CharacterSpacingFactor characterSpacingFactor5 = CharacterSpacingFactor.CHARACTER_SPACING_FACTOR_MINUS_80;
        float factor4 = characterSpacingFactor5.getFactor();
        FirstBaselineToTopHeightDelta firstBaselineToTopHeightDelta3 = FirstBaselineToTopHeightDelta.DELTA_4;
        BODY1_NEUTRAL_BLACK = new TextStyleV2("BODY1_NEUTRAL_BLACK", 12, fontMultiplier6, i8, multiplier7, factor4, firstBaselineToTopHeightDelta3.getDelta(), lastBaselineToBottomHeightDelta2.getDelta());
        BODY1_NEUTRAL_BOLD = new TextStyleV2("BODY1_NEUTRAL_BOLD", 13, fontMultiplier6, in.swiggy.android.dls.f.fontNeutralBold, lineHeightMultiplier6.getMultiplier(), characterSpacingFactor5.getFactor(), firstBaselineToTopHeightDelta3.getDelta(), lastBaselineToBottomHeightDelta2.getDelta());
        BODY1_NEUTRAL_MEDIUM = new TextStyleV2("BODY1_NEUTRAL_MEDIUM", 14, fontMultiplier6, in.swiggy.android.dls.f.fontNeutralMedium, lineHeightMultiplier6.getMultiplier(), characterSpacingFactor5.getFactor(), firstBaselineToTopHeightDelta3.getDelta(), lastBaselineToBottomHeightDelta2.getDelta());
        BODY1_NEUTRAL_REGULAR = new TextStyleV2("BODY1_NEUTRAL_REGULAR", 15, fontMultiplier6, in.swiggy.android.dls.f.fontNeutralRegular, lineHeightMultiplier6.getMultiplier(), characterSpacingFactor5.getFactor(), firstBaselineToTopHeightDelta3.getDelta(), lastBaselineToBottomHeightDelta2.getDelta());
        FontMultiplier fontMultiplier7 = FontMultiplier.MULTIPLIER_0_875;
        int i9 = in.swiggy.android.dls.f.fontNeutralBold;
        LineHeightMultiplier lineHeightMultiplier7 = LineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_2857;
        float multiplier8 = lineHeightMultiplier7.getMultiplier();
        CharacterSpacingFactor characterSpacingFactor6 = CharacterSpacingFactor.CHARACTER_SPACING_FACTOR_MINUS_93_333;
        BODY2_NEUTRAL_BOLD = new TextStyleV2("BODY2_NEUTRAL_BOLD", 16, fontMultiplier7, i9, multiplier8, characterSpacingFactor6.getFactor(), firstBaselineToTopHeightDelta2.getDelta(), lastBaselineToBottomHeightDelta.getDelta());
        BODY2_NEUTRAL_MEDIUM = new TextStyleV2("BODY2_NEUTRAL_MEDIUM", 17, fontMultiplier7, in.swiggy.android.dls.f.fontNeutralMedium, lineHeightMultiplier7.getMultiplier(), characterSpacingFactor6.getFactor(), firstBaselineToTopHeightDelta2.getDelta(), lastBaselineToBottomHeightDelta.getDelta());
        BODY2_NEUTRAL_REGULAR = new TextStyleV2("BODY2_NEUTRAL_REGULAR", 18, fontMultiplier7, in.swiggy.android.dls.f.fontNeutralRegular, lineHeightMultiplier7.getMultiplier(), characterSpacingFactor6.getFactor(), firstBaselineToTopHeightDelta2.getDelta(), lastBaselineToBottomHeightDelta.getDelta());
        BODY2_NEUTRAL_BLACK = new TextStyleV2("BODY2_NEUTRAL_BLACK", 19, fontMultiplier7, in.swiggy.android.dls.f.fontNeutralBlack, lineHeightMultiplier7.getMultiplier(), characterSpacingFactor6.getFactor(), firstBaselineToTopHeightDelta2.getDelta(), lastBaselineToBottomHeightDelta.getDelta());
        FontMultiplier fontMultiplier8 = FontMultiplier.MULTIPLIER_0_8125;
        int i10 = in.swiggy.android.dls.f.fontNeutralMedium;
        LineHeightMultiplier lineHeightMultiplier8 = LineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_2308;
        float multiplier9 = lineHeightMultiplier8.getMultiplier();
        CharacterSpacingFactor characterSpacingFactor7 = CharacterSpacingFactor.CHARACTER_SPACING_FACTOR_MINUS_59_09;
        BODY3_NEUTRAL_MEDIUM = new TextStyleV2("BODY3_NEUTRAL_MEDIUM", 20, fontMultiplier8, i10, multiplier9, characterSpacingFactor7.getFactor(), firstBaselineToTopHeightDelta.getDelta(), lastBaselineToBottomHeightDelta.getDelta());
        BODY3_NEUTRAL_REGULAR = new TextStyleV2("BODY3_NEUTRAL_REGULAR", 21, fontMultiplier8, in.swiggy.android.dls.f.fontNeutralRegular, lineHeightMultiplier8.getMultiplier(), characterSpacingFactor7.getFactor(), firstBaselineToTopHeightDelta.getDelta(), lastBaselineToBottomHeightDelta.getDelta());
        BODY3_NEUTRAL_BOLD = new TextStyleV2("BODY3_NEUTRAL_BOLD", 22, fontMultiplier8, in.swiggy.android.dls.f.fontNeutralBold, lineHeightMultiplier8.getMultiplier(), characterSpacingFactor7.getFactor(), firstBaselineToTopHeightDelta.getDelta(), lastBaselineToBottomHeightDelta.getDelta());
        FontMultiplier fontMultiplier9 = FontMultiplier.MULTIPLIER_0_75;
        int i11 = in.swiggy.android.dls.f.fontNeutralBlack;
        LineHeightMultiplier lineHeightMultiplier9 = LineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_1667;
        float multiplier10 = lineHeightMultiplier9.getMultiplier();
        CharacterSpacingFactor characterSpacingFactor8 = CharacterSpacingFactor.CHARACTER_SPACING_FACTOR_0_00001;
        float factor5 = characterSpacingFactor8.getFactor();
        float delta3 = firstBaselineToTopHeightDelta2.getDelta();
        int i12 = 32;
        DefaultConstructorMarker defaultConstructorMarker = null;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        OVERLINE_NEUTRAL_BLACK = new TextStyleV2("OVERLINE_NEUTRAL_BLACK", 23, fontMultiplier9, i11, multiplier10, factor5, delta3, f2, i12, defaultConstructorMarker);
        int i13 = in.swiggy.android.dls.f.fontNeutralMedium;
        float multiplier11 = lineHeightMultiplier9.getMultiplier();
        float factor6 = characterSpacingFactor8.getFactor();
        float delta4 = firstBaselineToTopHeightDelta2.getDelta();
        int i14 = 32;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        OVERLINE_NEUTRAL_MEDIUM = new TextStyleV2("OVERLINE_NEUTRAL_MEDIUM", 24, fontMultiplier9, i13, multiplier11, factor6, delta4, f3, i14, defaultConstructorMarker2);
        int i15 = in.swiggy.android.dls.f.fontNeutralBold;
        float multiplier12 = lineHeightMultiplier9.getMultiplier();
        CharacterSpacingFactor characterSpacingFactor9 = CharacterSpacingFactor.CHARACTER_SPACING_FACTOR_MINUS_8;
        OVERLINE_NEUTRAL_BOLD_SPACED = new TextStyleV2("OVERLINE_NEUTRAL_BOLD_SPACED", 25, fontMultiplier9, i15, multiplier12, characterSpacingFactor9.getFactor(), firstBaselineToTopHeightDelta2.getDelta(), f3, i14, defaultConstructorMarker2);
        OVERLINE_NEUTRAL_BOLD = new TextStyleV2("OVERLINE_NEUTRAL_BOLD", 26, fontMultiplier9, in.swiggy.android.dls.f.fontNeutralBold, lineHeightMultiplier9.getMultiplier(), characterSpacingFactor8.getFactor(), firstBaselineToTopHeightDelta2.getDelta(), f3, i14, defaultConstructorMarker2);
        OVERLINE_NEUTRAL_REGULAR = new TextStyleV2("OVERLINE_NEUTRAL_REGULAR", 27, fontMultiplier9, in.swiggy.android.dls.f.fontNeutralRegular, lineHeightMultiplier9.getMultiplier(), characterSpacingFactor8.getFactor(), firstBaselineToTopHeightDelta2.getDelta(), f3, i14, defaultConstructorMarker2);
        OVERLINE_TIGHT_NEUTRAL_BOLD = new TextStyleV2("OVERLINE_TIGHT_NEUTRAL_BOLD", 28, fontMultiplier9, in.swiggy.android.dls.f.fontNeutralBold, lineHeightMultiplier2.getMultiplier(), characterSpacingFactor8.getFactor(), firstBaselineToTopHeightDelta2.getDelta(), f3, i14, defaultConstructorMarker2);
        FontMultiplier fontMultiplier10 = FontMultiplier.MULTIPLIER_0_6875;
        int i16 = in.swiggy.android.dls.f.fontNeutralBlack;
        LineHeightMultiplier lineHeightMultiplier10 = LineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_0909;
        DefaultConstructorMarker defaultConstructorMarker3 = null;
        OVERLINE_SMALL_NEUTRAL_BLACK = new TextStyleV2("OVERLINE_SMALL_NEUTRAL_BLACK", 29, fontMultiplier10, i16, lineHeightMultiplier10.getMultiplier(), characterSpacingFactor8.getFactor(), firstBaselineToTopHeightDelta2.getDelta(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 32, defaultConstructorMarker3);
        OVERLINE_SMALL_NEUTRAL_MEDIUM = new TextStyleV2("OVERLINE_SMALL_NEUTRAL_MEDIUM", 30, fontMultiplier10, in.swiggy.android.dls.f.fontNeutralMedium, lineHeightMultiplier10.getMultiplier(), characterSpacingFactor8.getFactor(), firstBaselineToTopHeightDelta2.getDelta(), f2, i12, defaultConstructorMarker);
        OVERLINE_SMALL_NEUTRAL_BOLD_SPACED = new TextStyleV2("OVERLINE_SMALL_NEUTRAL_BOLD_SPACED", 31, fontMultiplier10, in.swiggy.android.dls.f.fontNeutralBold, lineHeightMultiplier10.getMultiplier(), characterSpacingFactor9.getFactor(), firstBaselineToTopHeightDelta2.getDelta(), f2, i12, defaultConstructorMarker);
        OVERLINE_SMALL_NEUTRAL_BOLD = new TextStyleV2("OVERLINE_SMALL_NEUTRAL_BOLD", 32, fontMultiplier10, in.swiggy.android.dls.f.fontNeutralBold, lineHeightMultiplier10.getMultiplier(), characterSpacingFactor8.getFactor(), firstBaselineToTopHeightDelta2.getDelta(), f2, i12, defaultConstructorMarker);
        OVERLINE_SMALL_NEUTRAL_REGULAR = new TextStyleV2("OVERLINE_SMALL_NEUTRAL_REGULAR", 33, fontMultiplier10, in.swiggy.android.dls.f.fontNeutralRegular, lineHeightMultiplier10.getMultiplier(), characterSpacingFactor8.getFactor(), firstBaselineToTopHeightDelta2.getDelta(), f2, i12, defaultConstructorMarker);
        FontMultiplier fontMultiplier11 = FontMultiplier.MULTIPLIER_0_625;
        int i17 = in.swiggy.android.dls.f.fontNeutralBlack;
        LineHeightMultiplier lineHeightMultiplier11 = LineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_2_CAPTION;
        CAPTION_NEUTRAL_BLACK = new TextStyleV2("CAPTION_NEUTRAL_BLACK", 34, fontMultiplier11, i17, lineHeightMultiplier11.getMultiplier(), characterSpacingFactor8.getFactor(), firstBaselineToTopHeightDelta2.getDelta(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 32, null);
        int i18 = in.swiggy.android.dls.f.fontNeutralBold;
        float multiplier13 = lineHeightMultiplier11.getMultiplier();
        float factor7 = characterSpacingFactor8.getFactor();
        float delta5 = firstBaselineToTopHeightDelta2.getDelta();
        int i19 = 32;
        float f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        CAPTION_NEUTRAL_BOLD = new TextStyleV2("CAPTION_NEUTRAL_BOLD", 35, fontMultiplier11, i18, multiplier13, factor7, delta5, f4, i19, defaultConstructorMarker3);
        CAPTION_NEUTRAL_MEDIUM = new TextStyleV2("CAPTION_NEUTRAL_MEDIUM", 36, fontMultiplier11, in.swiggy.android.dls.f.fontNeutralMedium, lineHeightMultiplier11.getMultiplier(), characterSpacingFactor8.getFactor(), firstBaselineToTopHeightDelta2.getDelta(), f4, i19, defaultConstructorMarker3);
        HEADER_H2_BIGGER = new TextStyleV2("HEADER_H2_BIGGER", 37, fontMultiplier, in.swiggy.android.dls.f.fontHeaderH2Bigger, lineHeightMultiplier3.getMultiplier(), CharacterSpacingFactor.CHARACTER_SPACING_FACTOR_33_28.getFactor(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 48, null);
        HEADER_H3_BIGGER = new TextStyleV2("HEADER_H3_BIGGER", 38, fontMultiplier2, in.swiggy.android.dls.f.fontHeaderH3Bigger, lineHeightMultiplier3.getMultiplier(), CharacterSpacingFactor.CHARACTER_SPACING_FACTOR_25.getFactor(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 48, null);
        HEADER_H4_BIGGER = new TextStyleV2("HEADER_H4_BIGGER", 39, fontMultiplier3, in.swiggy.android.dls.f.fontHeaderH4Bigger, lineHeightMultiplier3.getMultiplier(), CharacterSpacingFactor.CHARACTER_SPACING_FACTOR_20.getFactor(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 48, null);
        BODY3_NEUTRAL_REGULAR_LIGHT = new TextStyleV2("BODY3_NEUTRAL_REGULAR_LIGHT", 40, fontMultiplier8, in.swiggy.android.dls.f.fontNeutralRegularLight, lineHeightMultiplier8.getMultiplier(), characterSpacingFactor7.getFactor(), firstBaselineToTopHeightDelta.getDelta(), lastBaselineToBottomHeightDelta.getDelta());
        CAPTION_TEXT_LIGHT = new TextStyleV2("CAPTION_TEXT_LIGHT", 41, fontMultiplier11, in.swiggy.android.dls.f.fontNeutralRegularLight, lineHeightMultiplier11.getMultiplier(), characterSpacingFactor8.getFactor(), firstBaselineToTopHeightDelta2.getDelta(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 32, null);
        TextStyleV2[] textStyleV2Arr$values = $values();
        $VALUES = textStyleV2Arr$values;
        $ENTRIES = kotlin.enums.b.a(textStyleV2Arr$values);
        Companion = new x();
        VALUES = values();
    }

    public /* synthetic */ TextStyleV2(String str, int i2, FontMultiplier fontMultiplier, int i3, float f2, float f3, float f4, float f5, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, fontMultiplier, i3, (i4 & 4) != 0 ? LineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_3.getMultiplier() : f2, (i4 & 8) != 0 ? CharacterSpacingFactor.CHARACTER_SPACING_FACTOR_MINUS_40.getFactor() : f3, (i4 & 16) != 0 ? FirstBaselineToTopHeightDelta.DELTA_0.getDelta() : f4, (i4 & 32) != 0 ? LastBaselineToBottomHeightDelta.DELTA_0.getDelta() : f5);
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public static final TextStyleV2[] getVALUES() {
        Companion.getClass();
        return VALUES;
    }

    public static TextStyleV2 valueOf(String str) {
        return (TextStyleV2) Enum.valueOf(TextStyleV2.class, str);
    }

    public static TextStyleV2[] values() {
        return (TextStyleV2[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: getCharacterSpacing$lib_release, reason: from getter */
    public final float getCharacterSpacing() {
        return this.characterSpacing;
    }

    /* JADX INFO: renamed from: getFirstBaselineToTopHeightDelta$lib_release, reason: from getter */
    public final float getFirstBaselineToTopHeightDelta() {
        return this.firstBaselineToTopHeightDelta;
    }

    public final int getFontStyleAttr() {
        return this.fontStyleAttr;
    }

    /* JADX INFO: renamed from: getLastBaselineToBottomHeightDelta$lib_release, reason: from getter */
    public final float getLastBaselineToBottomHeightDelta() {
        return this.lastBaselineToBottomHeightDelta;
    }

    /* JADX INFO: renamed from: getLineHeightMultiplier$lib_release, reason: from getter */
    public final float getLineHeightMultiplier() {
        return this.lineHeightMultiplier;
    }

    @NotNull
    /* JADX INFO: renamed from: getMultiplier$lib_release, reason: from getter */
    public final FontMultiplier getMultiplier() {
        return this.multiplier;
    }

    private TextStyleV2(String str, int i2, FontMultiplier fontMultiplier, int i3, float f2, float f3, float f4, float f5) {
        super(str, i2);
        this.multiplier = fontMultiplier;
        this.fontStyleAttr = i3;
        this.lineHeightMultiplier = f2;
        this.characterSpacing = f3;
        this.firstBaselineToTopHeightDelta = f4;
        this.lastBaselineToBottomHeightDelta = f5;
    }
}
