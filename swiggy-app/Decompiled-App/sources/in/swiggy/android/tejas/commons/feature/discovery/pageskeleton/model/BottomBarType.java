package in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarType;", "Ljava/io/Serializable;", "", "<init>", "(Ljava/lang/String;I)V", "TYPE_INVALID", "TYPE_INLINE", "TYPE_EXPANDABLE", "TYPE_EXPANDABLE_HORIZONTAL", "TYPE_EXPANDABLE_VERTICAL", "TYPE_FULL_IMAGE", "TYPE_FLICKER", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum BottomBarType implements Serializable {
    TYPE_INVALID,
    TYPE_INLINE,
    TYPE_EXPANDABLE,
    TYPE_EXPANDABLE_HORIZONTAL,
    TYPE_EXPANDABLE_VERTICAL,
    TYPE_FULL_IMAGE,
    TYPE_FLICKER;

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }
}
