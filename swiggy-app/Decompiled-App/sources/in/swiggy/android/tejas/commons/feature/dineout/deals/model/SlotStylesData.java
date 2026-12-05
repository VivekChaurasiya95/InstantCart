package in.swiggy.android.tejas.commons.feature.dineout.deals.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/SlotStylesData;", "", "selected", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/SlotStyles;", "default", "disabled", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/SlotStyles;Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/SlotStyles;Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/SlotStyles;)V", "getSelected", "()Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/SlotStyles;", "getDefault", "getDisabled", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SlotStylesData {

    @NotNull
    private final SlotStyles default;

    @NotNull
    private final SlotStyles disabled;

    @NotNull
    private final SlotStyles selected;

    public SlotStylesData(@NotNull SlotStyles slotStyles, @NotNull SlotStyles slotStyles2, @NotNull SlotStyles slotStyles3) {
        slotStyles.getClass();
        slotStyles2.getClass();
        slotStyles3.getClass();
        this.selected = slotStyles;
        this.default = slotStyles2;
        this.disabled = slotStyles3;
    }

    public static /* synthetic */ SlotStylesData copy$default(SlotStylesData slotStylesData, SlotStyles slotStyles, SlotStyles slotStyles2, SlotStyles slotStyles3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            slotStyles = slotStylesData.selected;
        }
        if ((i2 & 2) != 0) {
            slotStyles2 = slotStylesData.default;
        }
        if ((i2 & 4) != 0) {
            slotStyles3 = slotStylesData.disabled;
        }
        return slotStylesData.copy(slotStyles, slotStyles2, slotStyles3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SlotStyles getSelected() {
        return this.selected;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SlotStyles getDefault() {
        return this.default;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final SlotStyles getDisabled() {
        return this.disabled;
    }

    @NotNull
    public final SlotStylesData copy(@NotNull SlotStyles selected, @NotNull SlotStyles slotStyles, @NotNull SlotStyles disabled) {
        selected.getClass();
        slotStyles.getClass();
        disabled.getClass();
        return new SlotStylesData(selected, slotStyles, disabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SlotStylesData)) {
            return false;
        }
        SlotStylesData slotStylesData = (SlotStylesData) other;
        return Intrinsics.e(this.selected, slotStylesData.selected) && Intrinsics.e(this.default, slotStylesData.default) && Intrinsics.e(this.disabled, slotStylesData.disabled);
    }

    @NotNull
    public final SlotStyles getDefault() {
        return this.default;
    }

    @NotNull
    public final SlotStyles getDisabled() {
        return this.disabled;
    }

    @NotNull
    public final SlotStyles getSelected() {
        return this.selected;
    }

    public int hashCode() {
        return this.disabled.hashCode() + ((this.default.hashCode() + (this.selected.hashCode() * 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "SlotStylesData(selected=" + this.selected + ", default=" + this.default + ", disabled=" + this.disabled + ")";
    }
}
