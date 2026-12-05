package in.swiggy.android.searchsuggestion.commons.enums;

import in.swiggy.android.dls.textview.TextColor;
import kotlin.Metadata;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DEFAULT' uses external variables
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
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/searchsuggestion/commons/enums/ASViewSimilarRxVariants;", "", "", "variantName", "Lin/swiggy/android/dls/textview/TextColor;", "textColor", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lin/swiggy/android/dls/textview/TextColor;)V", "Ljava/lang/String;", "getVariantName", "()Ljava/lang/String;", "Lin/swiggy/android/dls/textview/TextColor;", "getTextColor", "()Lin/swiggy/android/dls/textview/TextColor;", "Companion", "in/swiggy/android/searchsuggestion/commons/enums/a", "DEFAULT", "GREY", "ORANGE", "GREEN", "searchsuggestion-commons"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ASViewSimilarRxVariants {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ ASViewSimilarRxVariants[] $VALUES;

    @NotNull
    public static final a Companion;
    public static final ASViewSimilarRxVariants DEFAULT;
    public static final ASViewSimilarRxVariants GREEN;
    public static final ASViewSimilarRxVariants GREY;
    public static final ASViewSimilarRxVariants ORANGE;

    @NotNull
    private final TextColor textColor;

    @NotNull
    private final String variantName;

    private static final /* synthetic */ ASViewSimilarRxVariants[] $values() {
        return new ASViewSimilarRxVariants[]{DEFAULT, GREY, ORANGE, GREEN};
    }

    static {
        TextColor textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
        DEFAULT = new ASViewSimilarRxVariants("DEFAULT", 0, "default", textColor);
        GREY = new ASViewSimilarRxVariants("GREY", 1, "grey_text", textColor);
        ORANGE = new ASViewSimilarRxVariants("ORANGE", 2, "orange_text", TextColor.COLOR_PRIMARY);
        GREEN = new ASViewSimilarRxVariants("GREEN", 3, "green_text", TextColor.COLOR_POSITIVE);
        ASViewSimilarRxVariants[] aSViewSimilarRxVariantsArr$values = $values();
        $VALUES = aSViewSimilarRxVariantsArr$values;
        $ENTRIES = b.a(aSViewSimilarRxVariantsArr$values);
        Companion = new a();
    }

    private ASViewSimilarRxVariants(String str, int i2, String str2, TextColor textColor) {
        super(str, i2);
        this.variantName = str2;
        this.textColor = textColor;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static ASViewSimilarRxVariants valueOf(String str) {
        return (ASViewSimilarRxVariants) Enum.valueOf(ASViewSimilarRxVariants.class, str);
    }

    public static ASViewSimilarRxVariants[] values() {
        return (ASViewSimilarRxVariants[]) $VALUES.clone();
    }

    @NotNull
    public final TextColor getTextColor() {
        return this.textColor;
    }

    @NotNull
    public final String getVariantName() {
        return this.variantName;
    }
}
