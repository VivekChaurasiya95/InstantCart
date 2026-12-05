package in.swiggy.dls.componentkit.basecrouton.models;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lin/swiggy/dls/componentkit/basecrouton/models/LeadingImageCornerSize;", "", "dimen", "", "<init>", "(Ljava/lang/String;II)V", "getDimen", "()I", "X_SMALL", "MEDIUM", "LARGE", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum LeadingImageCornerSize {
    X_SMALL(in.swiggy.android.dls.h.corner_radius_x_small),
    MEDIUM(in.swiggy.android.dls.h.corner_radius_medium),
    LARGE(in.swiggy.android.dls.h.corner_radius_large);

    private static final /* synthetic */ kotlin.enums.a $ENTRIES = kotlin.enums.b.a(values());
    private final int dimen;

    LeadingImageCornerSize(int i2) {
        this.dimen = i2;
    }

    @NotNull
    public static kotlin.enums.a getEntries() {
        return $ENTRIES;
    }

    public final int getDimen() {
        return this.dimen;
    }
}
