package in.swiggy.android.tejas.commons.listing.grid.model;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003JC\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/SeparatorConfig;", "", "separatorsVisible", "", ComposeSessionReplayConstants.CSS.TOP, "Lin/swiggy/android/tejas/commons/listing/grid/model/SeparatorStyle;", "bottom", "left", ComposeSessionReplayConstants.CSS.RIGHT, "<init>", "(ZLin/swiggy/android/tejas/commons/listing/grid/model/SeparatorStyle;Lin/swiggy/android/tejas/commons/listing/grid/model/SeparatorStyle;Lin/swiggy/android/tejas/commons/listing/grid/model/SeparatorStyle;Lin/swiggy/android/tejas/commons/listing/grid/model/SeparatorStyle;)V", "getSeparatorsVisible", "()Z", "getTop", "()Lin/swiggy/android/tejas/commons/listing/grid/model/SeparatorStyle;", "getBottom", "getLeft", "getRight", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SeparatorConfig {
    private final SeparatorStyle bottom;
    private final SeparatorStyle left;
    private final SeparatorStyle right;
    private final boolean separatorsVisible;
    private final SeparatorStyle top;

    public SeparatorConfig(boolean z, SeparatorStyle separatorStyle, SeparatorStyle separatorStyle2, SeparatorStyle separatorStyle3, SeparatorStyle separatorStyle4) {
        this.separatorsVisible = z;
        this.top = separatorStyle;
        this.bottom = separatorStyle2;
        this.left = separatorStyle3;
        this.right = separatorStyle4;
    }

    public static /* synthetic */ SeparatorConfig copy$default(SeparatorConfig separatorConfig, boolean z, SeparatorStyle separatorStyle, SeparatorStyle separatorStyle2, SeparatorStyle separatorStyle3, SeparatorStyle separatorStyle4, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = separatorConfig.separatorsVisible;
        }
        if ((i2 & 2) != 0) {
            separatorStyle = separatorConfig.top;
        }
        if ((i2 & 4) != 0) {
            separatorStyle2 = separatorConfig.bottom;
        }
        if ((i2 & 8) != 0) {
            separatorStyle3 = separatorConfig.left;
        }
        if ((i2 & 16) != 0) {
            separatorStyle4 = separatorConfig.right;
        }
        SeparatorStyle separatorStyle5 = separatorStyle4;
        SeparatorStyle separatorStyle6 = separatorStyle2;
        return separatorConfig.copy(z, separatorStyle, separatorStyle6, separatorStyle3, separatorStyle5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSeparatorsVisible() {
        return this.separatorsVisible;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SeparatorStyle getTop() {
        return this.top;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SeparatorStyle getBottom() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final SeparatorStyle getLeft() {
        return this.left;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SeparatorStyle getRight() {
        return this.right;
    }

    @NotNull
    public final SeparatorConfig copy(boolean separatorsVisible, SeparatorStyle top, SeparatorStyle bottom, SeparatorStyle left, SeparatorStyle right) {
        return new SeparatorConfig(separatorsVisible, top, bottom, left, right);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeparatorConfig)) {
            return false;
        }
        SeparatorConfig separatorConfig = (SeparatorConfig) other;
        return this.separatorsVisible == separatorConfig.separatorsVisible && Intrinsics.e(this.top, separatorConfig.top) && Intrinsics.e(this.bottom, separatorConfig.bottom) && Intrinsics.e(this.left, separatorConfig.left) && Intrinsics.e(this.right, separatorConfig.right);
    }

    public final SeparatorStyle getBottom() {
        return this.bottom;
    }

    public final SeparatorStyle getLeft() {
        return this.left;
    }

    public final SeparatorStyle getRight() {
        return this.right;
    }

    public final boolean getSeparatorsVisible() {
        return this.separatorsVisible;
    }

    public final SeparatorStyle getTop() {
        return this.top;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.separatorsVisible) * 31;
        SeparatorStyle separatorStyle = this.top;
        int iHashCode2 = (iHashCode + (separatorStyle == null ? 0 : separatorStyle.hashCode())) * 31;
        SeparatorStyle separatorStyle2 = this.bottom;
        int iHashCode3 = (iHashCode2 + (separatorStyle2 == null ? 0 : separatorStyle2.hashCode())) * 31;
        SeparatorStyle separatorStyle3 = this.left;
        int iHashCode4 = (iHashCode3 + (separatorStyle3 == null ? 0 : separatorStyle3.hashCode())) * 31;
        SeparatorStyle separatorStyle4 = this.right;
        return iHashCode4 + (separatorStyle4 != null ? separatorStyle4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SeparatorConfig(separatorsVisible=" + this.separatorsVisible + ", top=" + this.top + ", bottom=" + this.bottom + ", left=" + this.left + ", right=" + this.right + ")";
    }

    public /* synthetic */ SeparatorConfig(boolean z, SeparatorStyle separatorStyle, SeparatorStyle separatorStyle2, SeparatorStyle separatorStyle3, SeparatorStyle separatorStyle4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? true : z, separatorStyle, separatorStyle2, separatorStyle3, separatorStyle4);
    }
}
