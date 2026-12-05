package in.swiggy.android.tejas.commons.listing.grid.model;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/IScrollAnchor;", "", "scrollAnchorId", "", "getScrollAnchorId", "()Ljava/lang/String;", "setScrollAnchorId", "(Ljava/lang/String;)V", "anchorName", "getAnchorName", "scrollToAnchorPosition", "", "getScrollToAnchorPosition", "()Z", "anchorItemCount", "", "getAnchorItemCount", "()Ljava/lang/Integer;", "behaviourType", "Lin/swiggy/android/tejas/commons/listing/grid/model/ScrollAnchorBehaviourType;", "getBehaviourType", "()Lin/swiggy/android/tejas/commons/listing/grid/model/ScrollAnchorBehaviourType;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IScrollAnchor {

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class DefaultImpls {
        @Deprecated
        public static Integer getAnchorItemCount(@NotNull IScrollAnchor iScrollAnchor) {
            return IScrollAnchor.super.getAnchorItemCount();
        }

        @Deprecated
        public static String getAnchorName(@NotNull IScrollAnchor iScrollAnchor) {
            return IScrollAnchor.super.getAnchorName();
        }

        @Deprecated
        public static ScrollAnchorBehaviourType getBehaviourType(@NotNull IScrollAnchor iScrollAnchor) {
            return IScrollAnchor.super.getBehaviourType();
        }

        @Deprecated
        public static boolean getScrollToAnchorPosition(@NotNull IScrollAnchor iScrollAnchor) {
            return IScrollAnchor.super.getScrollToAnchorPosition();
        }
    }

    default Integer getAnchorItemCount() {
        return null;
    }

    default String getAnchorName() {
        return null;
    }

    default ScrollAnchorBehaviourType getBehaviourType() {
        return null;
    }

    String getScrollAnchorId();

    default boolean getScrollToAnchorPosition() {
        return false;
    }

    void setScrollAnchorId(String str);
}
