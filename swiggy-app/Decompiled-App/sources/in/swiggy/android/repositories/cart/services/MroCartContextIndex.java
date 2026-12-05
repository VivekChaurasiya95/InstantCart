package in.swiggy.android.repositories.cart.services;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\f¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/repositories/cart/services/MroCartContextIndex;", "", "contexts", "", "Lin/swiggy/android/repositories/cart/services/MroCartContext;", "records", "Lin/swiggy/android/repositories/cart/services/MroCartContextRecord;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getContexts", "()Ljava/util/List;", "setContexts", "(Ljava/util/List;)V", "getRecords", "setRecords", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MroCartContextIndex {

    @NotNull
    private List<MroCartContext> contexts;
    private List<MroCartContextRecord> records;

    public /* synthetic */ MroCartContextIndex(List list, List list2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? new ArrayList() : list, (i2 & 2) != 0 ? null : list2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MroCartContextIndex copy$default(MroCartContextIndex mroCartContextIndex, List list, List list2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = mroCartContextIndex.contexts;
        }
        if ((i2 & 2) != 0) {
            list2 = mroCartContextIndex.records;
        }
        return mroCartContextIndex.copy(list, list2);
    }

    @NotNull
    public final List<MroCartContext> component1() {
        return this.contexts;
    }

    public final List<MroCartContextRecord> component2() {
        return this.records;
    }

    @NotNull
    public final MroCartContextIndex copy(@NotNull List<MroCartContext> contexts, List<MroCartContextRecord> records) {
        contexts.getClass();
        return new MroCartContextIndex(contexts, records);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MroCartContextIndex)) {
            return false;
        }
        MroCartContextIndex mroCartContextIndex = (MroCartContextIndex) other;
        return Intrinsics.e(this.contexts, mroCartContextIndex.contexts) && Intrinsics.e(this.records, mroCartContextIndex.records);
    }

    @NotNull
    public final List<MroCartContext> getContexts() {
        return this.contexts;
    }

    public final List<MroCartContextRecord> getRecords() {
        return this.records;
    }

    public int hashCode() {
        int iHashCode = this.contexts.hashCode() * 31;
        List<MroCartContextRecord> list = this.records;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final void setContexts(@NotNull List<MroCartContext> list) {
        list.getClass();
        this.contexts = list;
    }

    public final void setRecords(List<MroCartContextRecord> list) {
        this.records = list;
    }

    @NotNull
    public String toString() {
        return "MroCartContextIndex(contexts=" + this.contexts + ", records=" + this.records + ")";
    }

    public MroCartContextIndex(@NotNull List<MroCartContext> list, List<MroCartContextRecord> list2) {
        list.getClass();
        this.contexts = list;
        this.records = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MroCartContextIndex() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
