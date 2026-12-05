package in.swiggy.android.repositories.cart.services;

import in.juspay.hyper.constants.LogCategory;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/repositories/cart/services/MroCartContextRecord;", "", LogCategory.CONTEXT, "Lin/swiggy/android/repositories/cart/services/MroCartContext;", "createdAt", "", "<init>", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;J)V", "getContext", "()Lin/swiggy/android/repositories/cart/services/MroCartContext;", "getCreatedAt", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MroCartContextRecord {

    @NotNull
    private final MroCartContext context;
    private final long createdAt;

    public MroCartContextRecord(@NotNull MroCartContext mroCartContext, long j2) {
        mroCartContext.getClass();
        this.context = mroCartContext;
        this.createdAt = j2;
    }

    public static /* synthetic */ MroCartContextRecord copy$default(MroCartContextRecord mroCartContextRecord, MroCartContext mroCartContext, long j2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            mroCartContext = mroCartContextRecord.context;
        }
        if ((i2 & 2) != 0) {
            j2 = mroCartContextRecord.createdAt;
        }
        return mroCartContextRecord.copy(mroCartContext, j2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MroCartContext getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    @NotNull
    public final MroCartContextRecord copy(@NotNull MroCartContext context, long createdAt) {
        context.getClass();
        return new MroCartContextRecord(context, createdAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MroCartContextRecord)) {
            return false;
        }
        MroCartContextRecord mroCartContextRecord = (MroCartContextRecord) other;
        return Intrinsics.e(this.context, mroCartContextRecord.context) && this.createdAt == mroCartContextRecord.createdAt;
    }

    @NotNull
    public final MroCartContext getContext() {
        return this.context;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public int hashCode() {
        return Long.hashCode(this.createdAt) + (this.context.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "MroCartContextRecord(context=" + this.context + ", createdAt=" + this.createdAt + ")";
    }

    public /* synthetic */ MroCartContextRecord(MroCartContext mroCartContext, long j2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(mroCartContext, (i2 & 2) != 0 ? 0L : j2);
    }
}
