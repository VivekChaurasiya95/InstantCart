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
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b0\b\u0087\u0081\u0002\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0016B-\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5¨\u00066"}, d2 = {"Lin/swiggy/android/dls/textview/LegacyTextStyleV2;", "", "Lin/swiggy/android/dls/textview/LegacyFontMultiplier;", "multiplier", "", "fontStyleAttr", "", "lineHeightMultiplier", "characterSpacing", "<init>", "(Ljava/lang/String;ILin/swiggy/android/dls/textview/LegacyFontMultiplier;IFF)V", "Lin/swiggy/android/dls/textview/LegacyFontMultiplier;", "getMultiplier$lib_release", "()Lin/swiggy/android/dls/textview/LegacyFontMultiplier;", "I", "getFontStyleAttr", "()I", "F", "getLineHeightMultiplier$lib_release", "()F", "getCharacterSpacing$lib_release", "Companion", "in/swiggy/android/dls/textview/l", "HERO_NEUTRAL_BLACK", "HERO_NEUTRAL_BOLD", "HEADER1_NEUTRAL_BLACK", "HEADER1_NEUTRAL_BOLD", "HEADER2_NEUTRAL_BLACK", "HEADER2_NEUTRAL_BOLD", "SUBHEADING1_NEUTRAL_BOLD", "SUBHEADING1_NEUTRAL_MEDIUM", "SUBHEADING1_NEUTRAL_BLACK", "BODY1_NEUTRAL_BLACK", "BODY1_NEUTRAL_BOLD", "BODY1_NEUTRAL_MEDIUM", "BODY1_NEUTRAL_REGULAR", "BODY2_NEUTRAL_BOLD", "BODY2_NEUTRAL_MEDIUM", "BODY2_NEUTRAL_REGULAR", "BODY2_NEUTRAL_BLACK", "BODY3_NEUTRAL_MEDIUM", "BODY3_NEUTRAL_REGULAR", "BODY3_NEUTRAL_BOLD", "OVERLINE_NEUTRAL_BLACK", "OVERLINE_NEUTRAL_MEDIUM", "OVERLINE_NEUTRAL_BOLD_SPACED", "OVERLINE_NEUTRAL_BOLD", "OVERLINE_NEUTRAL_REGULAR", "CAPTION_NEUTRAL_BLACK", "CAPTION_NEUTRAL_BOLD", "CAPTION_NEUTRAL_MEDIUM", "HEADER_H2_BIGGER", "HEADER_H3_BIGGER", "HEADER_H4_BIGGER", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@kotlin.d
public final class LegacyTextStyleV2 {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ LegacyTextStyleV2[] $VALUES;
    public static final LegacyTextStyleV2 BODY1_NEUTRAL_BLACK;
    public static final LegacyTextStyleV2 BODY1_NEUTRAL_BOLD;
    public static final LegacyTextStyleV2 BODY1_NEUTRAL_MEDIUM;
    public static final LegacyTextStyleV2 BODY1_NEUTRAL_REGULAR;
    public static final LegacyTextStyleV2 BODY2_NEUTRAL_BLACK;
    public static final LegacyTextStyleV2 BODY2_NEUTRAL_BOLD;
    public static final LegacyTextStyleV2 BODY2_NEUTRAL_MEDIUM;
    public static final LegacyTextStyleV2 BODY2_NEUTRAL_REGULAR;
    public static final LegacyTextStyleV2 BODY3_NEUTRAL_BOLD;
    public static final LegacyTextStyleV2 BODY3_NEUTRAL_MEDIUM;
    public static final LegacyTextStyleV2 BODY3_NEUTRAL_REGULAR;
    public static final LegacyTextStyleV2 CAPTION_NEUTRAL_BLACK;
    public static final LegacyTextStyleV2 CAPTION_NEUTRAL_BOLD;
    public static final LegacyTextStyleV2 CAPTION_NEUTRAL_MEDIUM;

    @NotNull
    public static final l Companion;
    public static final LegacyTextStyleV2 HEADER1_NEUTRAL_BLACK;
    public static final LegacyTextStyleV2 HEADER1_NEUTRAL_BOLD;
    public static final LegacyTextStyleV2 HEADER2_NEUTRAL_BLACK;
    public static final LegacyTextStyleV2 HEADER2_NEUTRAL_BOLD;
    public static final LegacyTextStyleV2 HEADER_H2_BIGGER;
    public static final LegacyTextStyleV2 HEADER_H3_BIGGER;
    public static final LegacyTextStyleV2 HEADER_H4_BIGGER;
    public static final LegacyTextStyleV2 HERO_NEUTRAL_BLACK;
    public static final LegacyTextStyleV2 HERO_NEUTRAL_BOLD;
    public static final LegacyTextStyleV2 OVERLINE_NEUTRAL_BLACK;
    public static final LegacyTextStyleV2 OVERLINE_NEUTRAL_BOLD;
    public static final LegacyTextStyleV2 OVERLINE_NEUTRAL_BOLD_SPACED;
    public static final LegacyTextStyleV2 OVERLINE_NEUTRAL_MEDIUM;
    public static final LegacyTextStyleV2 OVERLINE_NEUTRAL_REGULAR;
    public static final LegacyTextStyleV2 SUBHEADING1_NEUTRAL_BLACK;
    public static final LegacyTextStyleV2 SUBHEADING1_NEUTRAL_BOLD;
    public static final LegacyTextStyleV2 SUBHEADING1_NEUTRAL_MEDIUM;

    @NotNull
    private static final LegacyTextStyleV2[] VALUES;
    private final float characterSpacing;
    private final int fontStyleAttr;
    private final float lineHeightMultiplier;

    @NotNull
    private final LegacyFontMultiplier multiplier;

    private static final /* synthetic */ LegacyTextStyleV2[] $values() {
        return new LegacyTextStyleV2[]{HERO_NEUTRAL_BLACK, HERO_NEUTRAL_BOLD, HEADER1_NEUTRAL_BLACK, HEADER1_NEUTRAL_BOLD, HEADER2_NEUTRAL_BLACK, HEADER2_NEUTRAL_BOLD, SUBHEADING1_NEUTRAL_BOLD, SUBHEADING1_NEUTRAL_MEDIUM, SUBHEADING1_NEUTRAL_BLACK, BODY1_NEUTRAL_BLACK, BODY1_NEUTRAL_BOLD, BODY1_NEUTRAL_MEDIUM, BODY1_NEUTRAL_REGULAR, BODY2_NEUTRAL_BOLD, BODY2_NEUTRAL_MEDIUM, BODY2_NEUTRAL_REGULAR, BODY2_NEUTRAL_BLACK, BODY3_NEUTRAL_MEDIUM, BODY3_NEUTRAL_REGULAR, BODY3_NEUTRAL_BOLD, OVERLINE_NEUTRAL_BLACK, OVERLINE_NEUTRAL_MEDIUM, OVERLINE_NEUTRAL_BOLD_SPACED, OVERLINE_NEUTRAL_BOLD, OVERLINE_NEUTRAL_REGULAR, CAPTION_NEUTRAL_BLACK, CAPTION_NEUTRAL_BOLD, CAPTION_NEUTRAL_MEDIUM, HEADER_H2_BIGGER, HEADER_H3_BIGGER, HEADER_H4_BIGGER};
    }

    static {
        LegacyFontMultiplier legacyFontMultiplier = LegacyFontMultiplier.MULTIPLIER_2;
        int i2 = in.swiggy.android.dls.f.fontNeutralBlack;
        LegacyLineHeightMultiplier legacyLineHeightMultiplier = LegacyLineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_26;
        HERO_NEUTRAL_BLACK = new LegacyTextStyleV2("HERO_NEUTRAL_BLACK", 0, legacyFontMultiplier, i2, legacyLineHeightMultiplier.getMultiplier(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8, null);
        HERO_NEUTRAL_BOLD = new LegacyTextStyleV2("HERO_NEUTRAL_BOLD", 1, legacyFontMultiplier, in.swiggy.android.dls.f.fontNeutralBold, legacyLineHeightMultiplier.getMultiplier(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8, null);
        LegacyFontMultiplier legacyFontMultiplier2 = LegacyFontMultiplier.MULTIPLIER_1_5;
        int i3 = in.swiggy.android.dls.f.fontNeutralBlack;
        LegacyLineHeightMultiplier legacyLineHeightMultiplier2 = LegacyLineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_27;
        HEADER1_NEUTRAL_BLACK = new LegacyTextStyleV2("HEADER1_NEUTRAL_BLACK", 2, legacyFontMultiplier2, i3, legacyLineHeightMultiplier2.getMultiplier(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8, null);
        HEADER1_NEUTRAL_BOLD = new LegacyTextStyleV2("HEADER1_NEUTRAL_BOLD", 3, legacyFontMultiplier2, in.swiggy.android.dls.f.fontNeutralBold, legacyLineHeightMultiplier2.getMultiplier(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8, null);
        LegacyFontMultiplier legacyFontMultiplier3 = LegacyFontMultiplier.MULTIPLIER_1_25;
        int i4 = in.swiggy.android.dls.f.fontNeutralBlack;
        LegacyLineHeightMultiplier legacyLineHeightMultiplier3 = LegacyLineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_28;
        HEADER2_NEUTRAL_BLACK = new LegacyTextStyleV2("HEADER2_NEUTRAL_BLACK", 4, legacyFontMultiplier3, i4, legacyLineHeightMultiplier3.getMultiplier(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8, null);
        HEADER2_NEUTRAL_BOLD = new LegacyTextStyleV2("HEADER2_NEUTRAL_BOLD", 5, legacyFontMultiplier3, in.swiggy.android.dls.f.fontNeutralBold, legacyLineHeightMultiplier3.getMultiplier(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8, null);
        LegacyFontMultiplier legacyFontMultiplier4 = LegacyFontMultiplier.MULTIPLIER_1_125;
        int i5 = in.swiggy.android.dls.f.fontNeutralBold;
        LegacyLineHeightMultiplier legacyLineHeightMultiplier4 = LegacyLineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1333;
        float multiplier = legacyLineHeightMultiplier4.getMultiplier();
        LegacyCharacterSpacingFactor legacyCharacterSpacingFactor = LegacyCharacterSpacingFactor.CHARACTER_SPACING_FACTOR_MINUS_2_812;
        SUBHEADING1_NEUTRAL_BOLD = new LegacyTextStyleV2("SUBHEADING1_NEUTRAL_BOLD", 6, legacyFontMultiplier4, i5, multiplier, legacyCharacterSpacingFactor.getFactor());
        SUBHEADING1_NEUTRAL_MEDIUM = new LegacyTextStyleV2("SUBHEADING1_NEUTRAL_MEDIUM", 7, legacyFontMultiplier4, in.swiggy.android.dls.f.fontNeutralMedium, legacyLineHeightMultiplier4.getMultiplier(), legacyCharacterSpacingFactor.getFactor());
        SUBHEADING1_NEUTRAL_BLACK = new LegacyTextStyleV2("SUBHEADING1_NEUTRAL_BLACK", 8, legacyFontMultiplier4, in.swiggy.android.dls.f.fontNeutralBlack, LegacyLineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_32.getMultiplier(), legacyCharacterSpacingFactor.getFactor());
        LegacyFontMultiplier legacyFontMultiplier5 = LegacyFontMultiplier.MULTIPLIER_1;
        int i6 = in.swiggy.android.dls.f.fontNeutralBlack;
        LegacyLineHeightMultiplier legacyLineHeightMultiplier5 = LegacyLineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_375;
        BODY1_NEUTRAL_BLACK = new LegacyTextStyleV2("BODY1_NEUTRAL_BLACK", 9, legacyFontMultiplier5, i6, legacyLineHeightMultiplier5.getMultiplier(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8, null);
        int i7 = in.swiggy.android.dls.f.fontNeutralBold;
        float multiplier2 = legacyLineHeightMultiplier5.getMultiplier();
        int i8 = 8;
        DefaultConstructorMarker defaultConstructorMarker = null;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        BODY1_NEUTRAL_BOLD = new LegacyTextStyleV2("BODY1_NEUTRAL_BOLD", 10, legacyFontMultiplier5, i7, multiplier2, f2, i8, defaultConstructorMarker);
        BODY1_NEUTRAL_MEDIUM = new LegacyTextStyleV2("BODY1_NEUTRAL_MEDIUM", 11, legacyFontMultiplier5, in.swiggy.android.dls.f.fontNeutralMedium, legacyLineHeightMultiplier5.getMultiplier(), f2, i8, defaultConstructorMarker);
        BODY1_NEUTRAL_REGULAR = new LegacyTextStyleV2("BODY1_NEUTRAL_REGULAR", 12, legacyFontMultiplier5, in.swiggy.android.dls.f.fontNeutralRegular, legacyLineHeightMultiplier5.getMultiplier(), f2, i8, defaultConstructorMarker);
        LegacyFontMultiplier legacyFontMultiplier6 = LegacyFontMultiplier.MULTIPLIER_0_875;
        int i9 = in.swiggy.android.dls.f.fontNeutralBold;
        LegacyLineHeightMultiplier legacyLineHeightMultiplier6 = LegacyLineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_3143;
        float multiplier3 = legacyLineHeightMultiplier6.getMultiplier();
        LegacyCharacterSpacingFactor legacyCharacterSpacingFactor2 = LegacyCharacterSpacingFactor.CHARACTER_SPACING_FACTOR_MINUS_2_5;
        BODY2_NEUTRAL_BOLD = new LegacyTextStyleV2("BODY2_NEUTRAL_BOLD", 13, legacyFontMultiplier6, i9, multiplier3, legacyCharacterSpacingFactor2.getFactor());
        BODY2_NEUTRAL_MEDIUM = new LegacyTextStyleV2("BODY2_NEUTRAL_MEDIUM", 14, legacyFontMultiplier6, in.swiggy.android.dls.f.fontNeutralMedium, legacyLineHeightMultiplier6.getMultiplier(), legacyCharacterSpacingFactor2.getFactor());
        BODY2_NEUTRAL_REGULAR = new LegacyTextStyleV2("BODY2_NEUTRAL_REGULAR", 15, legacyFontMultiplier6, in.swiggy.android.dls.f.fontNeutralRegular, legacyLineHeightMultiplier6.getMultiplier(), legacyCharacterSpacingFactor2.getFactor());
        BODY2_NEUTRAL_BLACK = new LegacyTextStyleV2("BODY2_NEUTRAL_BLACK", 16, legacyFontMultiplier6, in.swiggy.android.dls.f.fontNeutralBlack, legacyLineHeightMultiplier6.getMultiplier(), legacyCharacterSpacingFactor2.getFactor());
        LegacyFontMultiplier legacyFontMultiplier7 = LegacyFontMultiplier.MULTIPLIER_0_75;
        int i10 = in.swiggy.android.dls.f.fontNeutralMedium;
        LegacyLineHeightMultiplier legacyLineHeightMultiplier7 = LegacyLineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_5;
        BODY3_NEUTRAL_MEDIUM = new LegacyTextStyleV2("BODY3_NEUTRAL_MEDIUM", 17, legacyFontMultiplier7, i10, legacyLineHeightMultiplier7.getMultiplier(), LegacyCharacterSpacingFactor.CHARACTER_SPACING_FACTOR_MINUS_2_344.getFactor());
        BODY3_NEUTRAL_REGULAR = new LegacyTextStyleV2("BODY3_NEUTRAL_REGULAR", 18, legacyFontMultiplier7, in.swiggy.android.dls.f.fontNeutralRegular, legacyLineHeightMultiplier7.getMultiplier(), legacyCharacterSpacingFactor2.getFactor());
        BODY3_NEUTRAL_BOLD = new LegacyTextStyleV2("BODY3_NEUTRAL_BOLD", 19, legacyFontMultiplier7, in.swiggy.android.dls.f.fontNeutralBold, legacyLineHeightMultiplier7.getMultiplier(), legacyCharacterSpacingFactor2.getFactor());
        int i11 = in.swiggy.android.dls.f.fontNeutralBlack;
        float factor = legacyCharacterSpacingFactor2.getFactor();
        int i12 = 4;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        OVERLINE_NEUTRAL_BLACK = new LegacyTextStyleV2("OVERLINE_NEUTRAL_BLACK", 20, legacyFontMultiplier7, i11, f3, factor, i12, defaultConstructorMarker2);
        OVERLINE_NEUTRAL_MEDIUM = new LegacyTextStyleV2("OVERLINE_NEUTRAL_MEDIUM", 21, legacyFontMultiplier7, in.swiggy.android.dls.f.fontNeutralMedium, f3, legacyCharacterSpacingFactor2.getFactor(), i12, defaultConstructorMarker2);
        OVERLINE_NEUTRAL_BOLD_SPACED = new LegacyTextStyleV2("OVERLINE_NEUTRAL_BOLD_SPACED", 22, legacyFontMultiplier7, in.swiggy.android.dls.f.fontNeutralBold, f3, LegacyCharacterSpacingFactor.CHARACTER_SPACING_FACTOR_0_5.getFactor(), i12, defaultConstructorMarker2);
        OVERLINE_NEUTRAL_BOLD = new LegacyTextStyleV2("OVERLINE_NEUTRAL_BOLD", 23, legacyFontMultiplier7, in.swiggy.android.dls.f.fontNeutralBold, f3, legacyCharacterSpacingFactor2.getFactor(), i12, defaultConstructorMarker2);
        OVERLINE_NEUTRAL_REGULAR = new LegacyTextStyleV2("OVERLINE_NEUTRAL_REGULAR", 24, legacyFontMultiplier7, in.swiggy.android.dls.f.fontNeutralRegular, f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12, defaultConstructorMarker2);
        LegacyFontMultiplier legacyFontMultiplier8 = LegacyFontMultiplier.MULTIPLIER_0_625;
        CAPTION_NEUTRAL_BLACK = new LegacyTextStyleV2("CAPTION_NEUTRAL_BLACK", 25, legacyFontMultiplier8, in.swiggy.android.dls.f.fontNeutralBlack, legacyLineHeightMultiplier7.getMultiplier(), legacyCharacterSpacingFactor2.getFactor());
        CAPTION_NEUTRAL_BOLD = new LegacyTextStyleV2("CAPTION_NEUTRAL_BOLD", 26, legacyFontMultiplier8, in.swiggy.android.dls.f.fontNeutralBold, legacyLineHeightMultiplier7.getMultiplier(), legacyCharacterSpacingFactor2.getFactor());
        CAPTION_NEUTRAL_MEDIUM = new LegacyTextStyleV2("CAPTION_NEUTRAL_MEDIUM", 27, legacyFontMultiplier8, in.swiggy.android.dls.f.fontNeutralMedium, legacyLineHeightMultiplier7.getMultiplier(), legacyCharacterSpacingFactor2.getFactor());
        int i13 = in.swiggy.android.dls.f.fontHeaderH2Bigger;
        LegacyLineHeightMultiplier legacyLineHeightMultiplier8 = LegacyLineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1;
        HEADER_H2_BIGGER = new LegacyTextStyleV2("HEADER_H2_BIGGER", 28, legacyFontMultiplier, i13, legacyLineHeightMultiplier8.getMultiplier(), LegacyCharacterSpacingFactor.CHARACTER_SPACING_FACTOR_4_16.getFactor());
        HEADER_H3_BIGGER = new LegacyTextStyleV2("HEADER_H3_BIGGER", 29, legacyFontMultiplier2, in.swiggy.android.dls.f.fontHeaderH3Bigger, legacyLineHeightMultiplier8.getMultiplier(), LegacyCharacterSpacingFactor.CHARACTER_SPACING_FACTOR_2_3475.getFactor());
        HEADER_H4_BIGGER = new LegacyTextStyleV2("HEADER_H4_BIGGER", 30, legacyFontMultiplier3, in.swiggy.android.dls.f.fontHeaderH4Bigger, legacyLineHeightMultiplier8.getMultiplier(), LegacyCharacterSpacingFactor.CHARACTER_SPACING_FACTOR_1_5625.getFactor());
        LegacyTextStyleV2[] legacyTextStyleV2Arr$values = $values();
        $VALUES = legacyTextStyleV2Arr$values;
        $ENTRIES = kotlin.enums.b.a(legacyTextStyleV2Arr$values);
        Companion = new l();
        VALUES = values();
    }

    public /* synthetic */ LegacyTextStyleV2(String str, int i2, LegacyFontMultiplier legacyFontMultiplier, int i3, float f2, float f3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, legacyFontMultiplier, i3, (i4 & 4) != 0 ? LegacyLineHeightMultiplier.LINE_HEIGHT_MULTIPLIER_1_3.getMultiplier() : f2, (i4 & 8) != 0 ? LegacyCharacterSpacingFactor.CHARACTER_SPACING_FACTOR_MINUS_40.getFactor() : f3);
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public static final LegacyTextStyleV2[] getVALUES() {
        Companion.getClass();
        return VALUES;
    }

    public static LegacyTextStyleV2 valueOf(String str) {
        return (LegacyTextStyleV2) Enum.valueOf(LegacyTextStyleV2.class, str);
    }

    public static LegacyTextStyleV2[] values() {
        return (LegacyTextStyleV2[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: getCharacterSpacing$lib_release, reason: from getter */
    public final float getCharacterSpacing() {
        return this.characterSpacing;
    }

    public final int getFontStyleAttr() {
        return this.fontStyleAttr;
    }

    /* JADX INFO: renamed from: getLineHeightMultiplier$lib_release, reason: from getter */
    public final float getLineHeightMultiplier() {
        return this.lineHeightMultiplier;
    }

    @NotNull
    /* JADX INFO: renamed from: getMultiplier$lib_release, reason: from getter */
    public final LegacyFontMultiplier getMultiplier() {
        return this.multiplier;
    }

    private LegacyTextStyleV2(String str, int i2, LegacyFontMultiplier legacyFontMultiplier, int i3, float f2, float f3) {
        super(str, i2);
        this.multiplier = legacyFontMultiplier;
        this.fontStyleAttr = i3;
        this.lineHeightMultiplier = f2;
        this.characterSpacing = f3;
    }
}
