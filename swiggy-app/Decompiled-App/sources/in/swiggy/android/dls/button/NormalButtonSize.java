package in.swiggy.android.dls.button;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/dls/button/NormalButtonSize;", "", "sizeDimen", "", "textStyle", "<init>", "(Ljava/lang/String;III)V", "getSizeDimen", "()I", "getTextStyle$lib_release", "Small", "Medium", "Large", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum NormalButtonSize {
    Small(in.swiggy.android.dls.h.normal_button_height_small, in.swiggy.android.dls.f.textAppearanceButton4Bold),
    Medium(in.swiggy.android.dls.h.normal_button_height_medium, in.swiggy.android.dls.f.textAppearanceButton3),
    Large(in.swiggy.android.dls.h.normal_button_height_large, in.swiggy.android.dls.f.textAppearanceButton3);

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());
    private final int sizeDimen;
    private final int textStyle;

    NormalButtonSize(int i2, int i3) {
        this.sizeDimen = i2;
        this.textStyle = i3;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public final int getSizeDimen() {
        return this.sizeDimen;
    }

    /* JADX INFO: renamed from: getTextStyle$lib_release, reason: from getter */
    public final int getTextStyle() {
        return this.textStyle;
    }
}
