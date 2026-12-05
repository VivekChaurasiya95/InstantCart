package in.swiggy.android.dls.addbutton;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u001d\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\tj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/dls/addbutton/ItemButtonSize;", "", "", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT, "<init>", "(Ljava/lang/String;III)V", "I", "getWidth", "()I", "getHeight", "Companion", "in/swiggy/android/dls/addbutton/o", "NORMAL", "SMALL", "XSMALL", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum ItemButtonSize {
    NORMAL(in.swiggy.android.dls.h.add_button_width, in.swiggy.android.dls.h.add_button_height),
    SMALL(in.swiggy.android.dls.h.add_button_small_width, in.swiggy.android.dls.h.add_button_small_height),
    XSMALL(in.swiggy.android.dls.h.add_button_xsmall_width, in.swiggy.android.dls.h.add_button_xsmall_height);

    private final int height;
    private final int width;
    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());

    @NotNull
    public static final o Companion = new o();

    @NotNull
    private static final ItemButtonSize[] VALUES = values();

    ItemButtonSize(int i2, int i3) {
        this.width = i2;
        this.height = i3;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public static final ItemButtonSize[] getVALUES() {
        Companion.getClass();
        return VALUES;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }
}
