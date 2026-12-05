package in.swiggy.android.tejas.im.feature.model.cartdata;

import com.google.gson.annotations.SerializedName;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002%$B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B+\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0005\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J$\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0015J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\u0015¨\u0006&"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/BulkCartConstraints;", "", "", "minWeightInGrams", "minItemCount", "<init>", "(II)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(IIILkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/BulkCartConstraints;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()I", "component2", "copy", "(II)Lin/swiggy/android/tejas/im/feature/model/cartdata/BulkCartConstraints;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getMinWeightInGrams", "getMinItemCount", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class BulkCartConstraints {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("minItemCount")
    private final int minItemCount;

    @SerializedName("minWeightInGrams")
    private final int minWeightInGrams;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/im/feature/model/cartdata/BulkCartConstraints$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/im/feature/model/cartdata/BulkCartConstraints;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return BulkCartConstraints$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ BulkCartConstraints(int i2, int i3, int i4, u1 u1Var) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, BulkCartConstraints$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.minWeightInGrams = i3;
        this.minItemCount = i4;
    }

    public static /* synthetic */ BulkCartConstraints copy$default(BulkCartConstraints bulkCartConstraints, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = bulkCartConstraints.minWeightInGrams;
        }
        if ((i4 & 2) != 0) {
            i3 = bulkCartConstraints.minItemCount;
        }
        return bulkCartConstraints.copy(i2, i3);
    }

    public static final /* synthetic */ void write$Self$tejas(BulkCartConstraints self, b output, SerialDescriptor serialDesc) {
        output.u(0, self.minWeightInGrams, serialDesc);
        output.u(1, self.minItemCount, serialDesc);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMinWeightInGrams() {
        return this.minWeightInGrams;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMinItemCount() {
        return this.minItemCount;
    }

    @NotNull
    public final BulkCartConstraints copy(int minWeightInGrams, int minItemCount) {
        return new BulkCartConstraints(minWeightInGrams, minItemCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BulkCartConstraints)) {
            return false;
        }
        BulkCartConstraints bulkCartConstraints = (BulkCartConstraints) other;
        return this.minWeightInGrams == bulkCartConstraints.minWeightInGrams && this.minItemCount == bulkCartConstraints.minItemCount;
    }

    public final int getMinItemCount() {
        return this.minItemCount;
    }

    public final int getMinWeightInGrams() {
        return this.minWeightInGrams;
    }

    public int hashCode() {
        return Integer.hashCode(this.minItemCount) + (Integer.hashCode(this.minWeightInGrams) * 31);
    }

    @NotNull
    public String toString() {
        return w.l("BulkCartConstraints(minWeightInGrams=", ", minItemCount=", this.minWeightInGrams, this.minItemCount, ")");
    }

    public BulkCartConstraints(int i2, int i3) {
        this.minWeightInGrams = i2;
        this.minItemCount = i3;
    }
}
