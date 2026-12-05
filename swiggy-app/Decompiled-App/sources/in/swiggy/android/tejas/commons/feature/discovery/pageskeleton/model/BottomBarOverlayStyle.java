package in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/BottomBarOverlayStyle;", "Ljava/io/Serializable;", ComposeSessionReplayConstants.CSS.WIDTH, "Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", ComposeSessionReplayConstants.CSS.HEIGHT, "<init>", "(Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;)V", "getWidth", "()Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", "getHeight", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class BottomBarOverlayStyle implements Serializable {

    @SerializedName(ComposeSessionReplayConstants.CSS.HEIGHT)
    private final Dimension height;

    @SerializedName(ComposeSessionReplayConstants.CSS.WIDTH)
    private final Dimension width;

    public /* synthetic */ BottomBarOverlayStyle(Dimension dimension, Dimension dimension2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : dimension, (i2 & 2) != 0 ? null : dimension2);
    }

    public static /* synthetic */ BottomBarOverlayStyle copy$default(BottomBarOverlayStyle bottomBarOverlayStyle, Dimension dimension, Dimension dimension2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            dimension = bottomBarOverlayStyle.width;
        }
        if ((i2 & 2) != 0) {
            dimension2 = bottomBarOverlayStyle.height;
        }
        return bottomBarOverlayStyle.copy(dimension, dimension2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Dimension getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Dimension getHeight() {
        return this.height;
    }

    @NotNull
    public final BottomBarOverlayStyle copy(Dimension width, Dimension height) {
        return new BottomBarOverlayStyle(width, height);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BottomBarOverlayStyle)) {
            return false;
        }
        BottomBarOverlayStyle bottomBarOverlayStyle = (BottomBarOverlayStyle) other;
        return Intrinsics.e(this.width, bottomBarOverlayStyle.width) && Intrinsics.e(this.height, bottomBarOverlayStyle.height);
    }

    public final Dimension getHeight() {
        return this.height;
    }

    public final Dimension getWidth() {
        return this.width;
    }

    public int hashCode() {
        Dimension dimension = this.width;
        int iHashCode = (dimension == null ? 0 : dimension.hashCode()) * 31;
        Dimension dimension2 = this.height;
        return iHashCode + (dimension2 != null ? dimension2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BottomBarOverlayStyle(width=" + this.width + ", height=" + this.height + ")";
    }

    public BottomBarOverlayStyle(Dimension dimension, Dimension dimension2) {
        this.width = dimension;
        this.height = dimension2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BottomBarOverlayStyle() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
