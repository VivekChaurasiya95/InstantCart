package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/CollapseConfig;", "", "enabled", "", "isCollapsed", "collapseIcon", "", "<init>", "(ZZLjava/lang/String;)V", "getEnabled", "()Z", "getCollapseIcon", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CollapseConfig {

    @NotNull
    private final String collapseIcon;
    private final boolean enabled;
    private final boolean isCollapsed;

    public CollapseConfig(boolean z, boolean z2, @NotNull String str) {
        str.getClass();
        this.enabled = z;
        this.isCollapsed = z2;
        this.collapseIcon = str;
    }

    public static /* synthetic */ CollapseConfig copy$default(CollapseConfig collapseConfig, boolean z, boolean z2, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = collapseConfig.enabled;
        }
        if ((i2 & 2) != 0) {
            z2 = collapseConfig.isCollapsed;
        }
        if ((i2 & 4) != 0) {
            str = collapseConfig.collapseIcon;
        }
        return collapseConfig.copy(z, z2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsCollapsed() {
        return this.isCollapsed;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCollapseIcon() {
        return this.collapseIcon;
    }

    @NotNull
    public final CollapseConfig copy(boolean enabled, boolean isCollapsed, @NotNull String collapseIcon) {
        collapseIcon.getClass();
        return new CollapseConfig(enabled, isCollapsed, collapseIcon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollapseConfig)) {
            return false;
        }
        CollapseConfig collapseConfig = (CollapseConfig) other;
        return this.enabled == collapseConfig.enabled && this.isCollapsed == collapseConfig.isCollapsed && Intrinsics.e(this.collapseIcon, collapseConfig.collapseIcon);
    }

    @NotNull
    public final String getCollapseIcon() {
        return this.collapseIcon;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public int hashCode() {
        return this.collapseIcon.hashCode() + w.c(Boolean.hashCode(this.enabled) * 31, 31, this.isCollapsed);
    }

    public final boolean isCollapsed() {
        return this.isCollapsed;
    }

    @NotNull
    public String toString() {
        boolean z = this.enabled;
        boolean z2 = this.isCollapsed;
        return l.v(x0.q("CollapseConfig(enabled=", ", isCollapsed=", ", collapseIcon=", z, z2), this.collapseIcon, ")");
    }

    public /* synthetic */ CollapseConfig(boolean z, boolean z2, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, z2, str);
    }
}
