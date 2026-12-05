package in.swiggy.android.dls.textview;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/dls/textview/TextGradient;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "in/swiggy/android/dls/textview/t", "SWIGGY_AI", "FOOD_GEN_AI", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum TextGradient {
    SWIGGY_AI,
    FOOD_GEN_AI;

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static final t Companion = new t();

    @NotNull
    private static final kotlin.enums.a VALUES = getEntries();

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public static final kotlin.enums.a getVALUES() {
        Companion.getClass();
        return VALUES;
    }
}
