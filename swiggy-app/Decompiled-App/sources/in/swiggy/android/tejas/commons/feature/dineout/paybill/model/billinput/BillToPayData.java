package in.swiggy.android.tejas.commons.feature.dineout.paybill.model.billinput;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/billinput/BillToPayData;", "", "amount", "", "disableEdit", "", "<init>", "(IZ)V", "getAmount", "()I", "getDisableEdit", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class BillToPayData {
    private final int amount;
    private final boolean disableEdit;

    public BillToPayData(int i2, boolean z) {
        this.amount = i2;
        this.disableEdit = z;
    }

    public static /* synthetic */ BillToPayData copy$default(BillToPayData billToPayData, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = billToPayData.amount;
        }
        if ((i3 & 2) != 0) {
            z = billToPayData.disableEdit;
        }
        return billToPayData.copy(i2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAmount() {
        return this.amount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getDisableEdit() {
        return this.disableEdit;
    }

    @NotNull
    public final BillToPayData copy(int amount, boolean disableEdit) {
        return new BillToPayData(amount, disableEdit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BillToPayData)) {
            return false;
        }
        BillToPayData billToPayData = (BillToPayData) other;
        return this.amount == billToPayData.amount && this.disableEdit == billToPayData.disableEdit;
    }

    public final int getAmount() {
        return this.amount;
    }

    public final boolean getDisableEdit() {
        return this.disableEdit;
    }

    public int hashCode() {
        return Boolean.hashCode(this.disableEdit) + (Integer.hashCode(this.amount) * 31);
    }

    @NotNull
    public String toString() {
        return "BillToPayData(amount=" + this.amount + ", disableEdit=" + this.disableEdit + ")";
    }
}
