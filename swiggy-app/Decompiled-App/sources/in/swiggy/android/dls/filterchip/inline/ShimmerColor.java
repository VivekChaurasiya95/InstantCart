package in.swiggy.android.dls.filterchip.inline;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lin/swiggy/android/dls/filterchip/inline/ShimmerColor;", "", "colorAttribute", "", "<init>", "(Ljava/lang/String;II)V", "getColorAttribute", "()I", "HIGH_EMPHASIS", "LOW_EMPHASIS", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum ShimmerColor {
    HIGH_EMPHASIS(in.swiggy.android.dls.f.colorBorderSelected),
    LOW_EMPHASIS(in.swiggy.android.dls.f.colorBorderTertiary);

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());
    private final int colorAttribute;

    ShimmerColor(int i2) {
        this.colorAttribute = i2;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public final int getColorAttribute() {
        return this.colorAttribute;
    }
}
