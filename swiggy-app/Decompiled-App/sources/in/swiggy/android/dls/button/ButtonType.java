package in.swiggy.android.dls.button;

import in.swiggy.android.dls.textview.TextColor;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Primary' uses external variables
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
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/dls/button/ButtonType;", "", "bgColorAttr", "", "textColor", "Lin/swiggy/android/dls/textview/TextColor;", "<init>", "(Ljava/lang/String;IILin/swiggy/android/dls/textview/TextColor;)V", "getBgColorAttr", "()I", "getTextColor", "()Lin/swiggy/android/dls/textview/TextColor;", "Primary", "Secondary", "Tertiary", "Positive", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ButtonType {
    private static final /* synthetic */ kotlin.enums.a $ENTRIES;
    private static final /* synthetic */ ButtonType[] $VALUES;
    public static final ButtonType Positive;
    public static final ButtonType Primary;
    public static final ButtonType Secondary;
    public static final ButtonType Tertiary;
    private final int bgColorAttr;

    @NotNull
    private final TextColor textColor;

    private static final /* synthetic */ ButtonType[] $values() {
        return new ButtonType[]{Primary, Secondary, Tertiary, Positive};
    }

    static {
        int i2 = in.swiggy.android.dls.f.colorBackgroundButtonPrimary;
        TextColor textColor = TextColor.TEXT_COLOR_BUTTON_PRIMARY;
        Primary = new ButtonType("Primary", 0, i2, textColor);
        Secondary = new ButtonType("Secondary", 1, in.swiggy.android.dls.f.colorBackgroundButtonSecondary, TextColor.TEXT_COLOR_BUTTON_SECONDARY);
        Tertiary = new ButtonType("Tertiary", 2, in.swiggy.android.dls.f.colorBackgroundButtonTertiary, TextColor.TEXT_COLOR_BUTTON_TERTIARY);
        Positive = new ButtonType("Positive", 3, in.swiggy.android.dls.f.colorPositive, textColor);
        ButtonType[] buttonTypeArr$values = $values();
        $VALUES = buttonTypeArr$values;
        $ENTRIES = kotlin.enums.b.a(buttonTypeArr$values);
    }

    private ButtonType(String str, int i2, int i3, TextColor textColor) {
        super(str, i2);
        this.bgColorAttr = i3;
        this.textColor = textColor;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public static ButtonType valueOf(String str) {
        return (ButtonType) Enum.valueOf(ButtonType.class, str);
    }

    public static ButtonType[] values() {
        return (ButtonType[]) $VALUES.clone();
    }

    public final int getBgColorAttr() {
        return this.bgColorAttr;
    }

    @NotNull
    public final TextColor getTextColor() {
        return this.textColor;
    }
}
