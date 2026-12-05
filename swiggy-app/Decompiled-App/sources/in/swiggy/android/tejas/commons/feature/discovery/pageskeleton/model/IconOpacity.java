package in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\n\u0010\b¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/IconOpacity;", "Ljava/io/Serializable;", "overlay", "", "shadow", "<init>", "(Ljava/lang/Float;Ljava/lang/Float;)V", "getOverlay", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getShadow", "component1", "component2", "copy", "(Ljava/lang/Float;Ljava/lang/Float;)Lin/swiggy/android/tejas/commons/feature/discovery/pageskeleton/model/IconOpacity;", "equals", "", "other", "", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class IconOpacity implements Serializable {

    @SerializedName("overlay")
    private final Float overlay;

    @SerializedName("shadow")
    private final Float shadow;

    public /* synthetic */ IconOpacity(Float f2, Float f3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : f2, (i2 & 2) != 0 ? null : f3);
    }

    public static /* synthetic */ IconOpacity copy$default(IconOpacity iconOpacity, Float f2, Float f3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = iconOpacity.overlay;
        }
        if ((i2 & 2) != 0) {
            f3 = iconOpacity.shadow;
        }
        return iconOpacity.copy(f2, f3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Float getOverlay() {
        return this.overlay;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Float getShadow() {
        return this.shadow;
    }

    @NotNull
    public final IconOpacity copy(Float overlay, Float shadow) {
        return new IconOpacity(overlay, shadow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IconOpacity)) {
            return false;
        }
        IconOpacity iconOpacity = (IconOpacity) other;
        return Intrinsics.e(this.overlay, iconOpacity.overlay) && Intrinsics.e(this.shadow, iconOpacity.shadow);
    }

    public final Float getOverlay() {
        return this.overlay;
    }

    public final Float getShadow() {
        return this.shadow;
    }

    public int hashCode() {
        Float f2 = this.overlay;
        int iHashCode = (f2 == null ? 0 : f2.hashCode()) * 31;
        Float f3 = this.shadow;
        return iHashCode + (f3 != null ? f3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IconOpacity(overlay=" + this.overlay + ", shadow=" + this.shadow + ")";
    }

    public IconOpacity(Float f2, Float f3) {
        this.overlay = f2;
        this.shadow = f3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IconOpacity() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
