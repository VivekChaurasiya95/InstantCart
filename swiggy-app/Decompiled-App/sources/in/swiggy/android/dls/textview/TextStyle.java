package in.swiggy.android.dls.textview;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b9\b\u0086\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:¨\u0006;"}, d2 = {"Lin/swiggy/android/dls/textview/TextStyle;", "", "", "styleAttr", "<init>", "(Ljava/lang/String;II)V", "I", "getStyleAttr", "()I", "Companion", "in/swiggy/android/dls/textview/v", "HEADER1", "HEADER2", "HEADER3", "HEADER4", "HEADER5", "HEADER3_REGULAR", "HEADER3_MEDIUM", "SUBHEADER1_REGULAR", "BODY1_REGULAR", "BODY2_REGULAR", "BODY3_REGULAR", "BODY1_MEDIUM", "BODY2_MEDIUM", "BODY3_MEDIUM", "BODY1_BOLD", "BODY2_BOLD", "BUTTON1", "BUTTON2", "BUTTON3", "BUTTON4", "BUTTON5", "DISCOUNT_MAIN", "DISCOUNT_SUBTEXT", "DISCOUNT_ONE_TITLE_LARGE", "DISCOUNT_ONE_TITLE_SMALL", "DISCOUNT_ONE_SUBTEXT_LARGE", "DISCOUNT_ONE_SUBTEXT_SMALL", "TAG_TEXT", "ALL_CAPS1", "CAPTION_TEXT", "SUBHEADER1_BOLD", "DISCOUNT_INACTIVE", "DISCOUNT_HEADER1", "DISCOUNT_HEADER2", "DISCOUNT_HEADER3", "DISCOUNT_HEADER4", "DISCOUNT_SUBHEADER1", "DISCOUNT_SUBHEADER2", "DISCOUNT_BODY1", "BUTTON4_BOLD", "HEADER4_MEDIUM", "HEADER5_BLACK", "DISCOUNT_HEADER3_5", "BUTTON3_BLACK", "BODY3_BOLD", "HEADER5_MEDIUM", "BODY3_REGULAR_LIGHT", "CAPTION_TEXT_LIGHT", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum TextStyle {
    HEADER1(in.swiggy.android.dls.f.textAppearanceHeader1),
    HEADER2(in.swiggy.android.dls.f.textAppearanceHeader2),
    HEADER3(in.swiggy.android.dls.f.textAppearanceHeader3),
    HEADER4(in.swiggy.android.dls.f.textAppearanceHeader4),
    HEADER5(in.swiggy.android.dls.f.textAppearanceHeader5),
    HEADER3_REGULAR(in.swiggy.android.dls.f.textAppearanceHeader3Regular),
    HEADER3_MEDIUM(in.swiggy.android.dls.f.textAppearanceHeader3Medium),
    SUBHEADER1_REGULAR(in.swiggy.android.dls.f.textAppearanceSubheader1Regular),
    BODY1_REGULAR(in.swiggy.android.dls.f.textAppearanceBody1Regular),
    BODY2_REGULAR(in.swiggy.android.dls.f.textAppearanceBody2Regular),
    BODY3_REGULAR(in.swiggy.android.dls.f.textAppearanceBody3Regular),
    BODY1_MEDIUM(in.swiggy.android.dls.f.textAppearanceBody1Medium),
    BODY2_MEDIUM(in.swiggy.android.dls.f.textAppearanceBody2Medium),
    BODY3_MEDIUM(in.swiggy.android.dls.f.textAppearanceBody3Medium),
    BODY1_BOLD(in.swiggy.android.dls.f.textAppearanceBody1Bold),
    BODY2_BOLD(in.swiggy.android.dls.f.textAppearanceBody2Bold),
    BUTTON1(in.swiggy.android.dls.f.textAppearanceButton1),
    BUTTON2(in.swiggy.android.dls.f.textAppearanceButton2),
    BUTTON3(in.swiggy.android.dls.f.textAppearanceButton3),
    BUTTON4(in.swiggy.android.dls.f.textAppearanceButton4),
    BUTTON5(in.swiggy.android.dls.f.textAppearanceButton5),
    DISCOUNT_MAIN(in.swiggy.android.dls.f.textAppearanceDiscountMain),
    DISCOUNT_SUBTEXT(in.swiggy.android.dls.f.textAppearanceDiscountSubtext),
    DISCOUNT_ONE_TITLE_LARGE(in.swiggy.android.dls.f.textAppearanceDiscountOneTitleLarge),
    DISCOUNT_ONE_TITLE_SMALL(in.swiggy.android.dls.f.textAppearanceDiscountOneTitleSmall),
    DISCOUNT_ONE_SUBTEXT_LARGE(in.swiggy.android.dls.f.textAppearanceDiscountOneSubtextLarge),
    DISCOUNT_ONE_SUBTEXT_SMALL(in.swiggy.android.dls.f.textAppearanceDiscountOneSubtextSmall),
    TAG_TEXT(in.swiggy.android.dls.f.textAppearanceTagText),
    ALL_CAPS1(in.swiggy.android.dls.f.textAppearanceAllCaps1),
    CAPTION_TEXT(in.swiggy.android.dls.f.textAppearanceCaptionText),
    SUBHEADER1_BOLD(in.swiggy.android.dls.f.textAppearanceSubheader1Bold),
    DISCOUNT_INACTIVE(in.swiggy.android.dls.f.textAppearanceSubheader1Bold),
    DISCOUNT_HEADER1(in.swiggy.android.dls.f.textAppearanceDiscountHeader1),
    DISCOUNT_HEADER2(in.swiggy.android.dls.f.textAppearanceDiscountHeader2),
    DISCOUNT_HEADER3(in.swiggy.android.dls.f.textAppearanceDiscountHeader3),
    DISCOUNT_HEADER4(in.swiggy.android.dls.f.textAppearanceDiscountHeader4),
    DISCOUNT_SUBHEADER1(in.swiggy.android.dls.f.textAppearanceDiscountSubheader1),
    DISCOUNT_SUBHEADER2(in.swiggy.android.dls.f.textAppearanceDiscountSubheader2),
    DISCOUNT_BODY1(in.swiggy.android.dls.f.textAppearanceDiscountBody1),
    BUTTON4_BOLD(in.swiggy.android.dls.f.textAppearanceButton4Bold),
    HEADER4_MEDIUM(in.swiggy.android.dls.f.textAppearanceHeader4Medium),
    HEADER5_BLACK(in.swiggy.android.dls.f.textAppearanceHeader5Black),
    DISCOUNT_HEADER3_5(in.swiggy.android.dls.f.textAppearanceDiscountHeader3_5),
    BUTTON3_BLACK(in.swiggy.android.dls.f.textAppearanceButton3Black),
    BODY3_BOLD(in.swiggy.android.dls.f.textAppearanceBody3Bold),
    HEADER5_MEDIUM(in.swiggy.android.dls.f.textAppearanceHeader5Medium),
    BODY3_REGULAR_LIGHT(in.swiggy.android.dls.f.textAppearanceBody3RegularLight),
    CAPTION_TEXT_LIGHT(in.swiggy.android.dls.f.textAppearanceCaptionTextLight);

    private final int styleAttr;
    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static final v Companion = new v();

    @NotNull
    private static final TextStyle[] VALUES = values();

    TextStyle(int i2) {
        this.styleAttr = i2;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public static final TextStyle[] getVALUES() {
        Companion.getClass();
        return VALUES;
    }

    public final int getStyleAttr() {
        return this.styleAttr;
    }
}
