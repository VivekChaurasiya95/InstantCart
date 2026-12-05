package in.swiggy.android.tejas.commons.feature.events.grid.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/events/grid/model/ColumnConfigV2;", "", "default", "", "min", "max", "<init>", "(III)V", "getDefault", "()I", "getMin", "getMax", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ColumnConfigV2 {
    private final int default;
    private final int max;
    private final int min;

    public ColumnConfigV2(int i2, int i3, int i4) {
        this.default = i2;
        this.min = i3;
        this.max = i4;
    }

    public static /* synthetic */ ColumnConfigV2 copy$default(ColumnConfigV2 columnConfigV2, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = columnConfigV2.default;
        }
        if ((i5 & 2) != 0) {
            i3 = columnConfigV2.min;
        }
        if ((i5 & 4) != 0) {
            i4 = columnConfigV2.max;
        }
        return columnConfigV2.copy(i2, i3, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDefault() {
        return this.default;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMin() {
        return this.min;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMax() {
        return this.max;
    }

    @NotNull
    public final ColumnConfigV2 copy(int i2, int min, int max) {
        return new ColumnConfigV2(i2, min, max);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ColumnConfigV2)) {
            return false;
        }
        ColumnConfigV2 columnConfigV2 = (ColumnConfigV2) other;
        return this.default == columnConfigV2.default && this.min == columnConfigV2.min && this.max == columnConfigV2.max;
    }

    public final int getDefault() {
        return this.default;
    }

    public final int getMax() {
        return this.max;
    }

    public final int getMin() {
        return this.min;
    }

    public int hashCode() {
        return Integer.hashCode(this.max) + l.b(this.min, Integer.hashCode(this.default) * 31, 31);
    }

    @NotNull
    public String toString() {
        int i2 = this.default;
        int i3 = this.min;
        return l.r(w.u("ColumnConfigV2(default=", ", min=", i2, i3, ", max="), this.max, ")");
    }
}
