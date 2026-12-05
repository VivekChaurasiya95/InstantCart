package in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet;

import androidx.compose.ui.unit.a;
import defpackage.w;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping$$serializer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.b;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.u1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002/.B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nBA\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\t\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ:\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b!\u0010\u001bJ\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0019J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b+\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010\u001e¨\u00060"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/FrequencyCappingInfo;", "", "", "count", "", "entityId", "entityType", "Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "frequencyCapping", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;)V", "seen0", "Lkotlinx/serialization/internal/u1;", "serializationConstructorMarker", "(IILjava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;Lkotlinx/serialization/internal/u1;)V", "self", "Lkotlinx/serialization/encoding/b;", "output", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialDesc", "", "write$Self$tejas", "(Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/FrequencyCappingInfo;Lkotlinx/serialization/encoding/b;Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "write$Self", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "copy", "(ILjava/lang/String;Ljava/lang/String;Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;)Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/FrequencyCappingInfo;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getCount", "Ljava/lang/String;", "getEntityId", "getEntityType", "Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "getFrequencyCapping", "Companion", "$serializer", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class FrequencyCappingInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final int count;

    @NotNull
    private final String entityId;

    @NotNull
    private final String entityType;
    private final FrequencyCapping frequencyCapping;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/FrequencyCappingInfo$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/tejas/commons/feature/home/model/pageconfig/bottommediasheet/FrequencyCappingInfo;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final KSerializer serializer() {
            return FrequencyCappingInfo$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ FrequencyCappingInfo(int i2, int i3, String str, String str2, FrequencyCapping frequencyCapping, u1 u1Var) {
        if (15 != (i2 & 15)) {
            a2.b(i2, 15, FrequencyCappingInfo$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.count = i3;
        this.entityId = str;
        this.entityType = str2;
        this.frequencyCapping = frequencyCapping;
    }

    public static /* synthetic */ FrequencyCappingInfo copy$default(FrequencyCappingInfo frequencyCappingInfo, int i2, String str, String str2, FrequencyCapping frequencyCapping, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = frequencyCappingInfo.count;
        }
        if ((i3 & 2) != 0) {
            str = frequencyCappingInfo.entityId;
        }
        if ((i3 & 4) != 0) {
            str2 = frequencyCappingInfo.entityType;
        }
        if ((i3 & 8) != 0) {
            frequencyCapping = frequencyCappingInfo.frequencyCapping;
        }
        return frequencyCappingInfo.copy(i2, str, str2, frequencyCapping);
    }

    public static final /* synthetic */ void write$Self$tejas(FrequencyCappingInfo self, b output, SerialDescriptor serialDesc) {
        output.u(0, self.count, serialDesc);
        output.z(serialDesc, 1, self.entityId);
        output.z(serialDesc, 2, self.entityType);
        output.i(serialDesc, 3, FrequencyCapping$$serializer.INSTANCE, self.frequencyCapping);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCount() {
        return this.count;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEntityId() {
        return this.entityId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEntityType() {
        return this.entityType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final FrequencyCapping getFrequencyCapping() {
        return this.frequencyCapping;
    }

    @NotNull
    public final FrequencyCappingInfo copy(int count, @NotNull String entityId, @NotNull String entityType, FrequencyCapping frequencyCapping) {
        entityId.getClass();
        entityType.getClass();
        return new FrequencyCappingInfo(count, entityId, entityType, frequencyCapping);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FrequencyCappingInfo)) {
            return false;
        }
        FrequencyCappingInfo frequencyCappingInfo = (FrequencyCappingInfo) other;
        return this.count == frequencyCappingInfo.count && Intrinsics.e(this.entityId, frequencyCappingInfo.entityId) && Intrinsics.e(this.entityType, frequencyCappingInfo.entityType) && Intrinsics.e(this.frequencyCapping, frequencyCappingInfo.frequencyCapping);
    }

    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final String getEntityId() {
        return this.entityId;
    }

    @NotNull
    public final String getEntityType() {
        return this.entityType;
    }

    public final FrequencyCapping getFrequencyCapping() {
        return this.frequencyCapping;
    }

    public int hashCode() {
        int iB = w.b(w.b(Integer.hashCode(this.count) * 31, 31, this.entityId), 31, this.entityType);
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        return iB + (frequencyCapping == null ? 0 : frequencyCapping.hashCode());
    }

    @NotNull
    public String toString() {
        int i2 = this.count;
        String str = this.entityId;
        String str2 = this.entityType;
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        StringBuilder sbN = a.n(i2, "FrequencyCappingInfo(count=", ", entityId=", str, ", entityType=");
        sbN.append(str2);
        sbN.append(", frequencyCapping=");
        sbN.append(frequencyCapping);
        sbN.append(")");
        return sbN.toString();
    }

    public FrequencyCappingInfo(int i2, @NotNull String str, @NotNull String str2, FrequencyCapping frequencyCapping) {
        str.getClass();
        str2.getClass();
        this.count = i2;
        this.entityId = str;
        this.entityType = str2;
        this.frequencyCapping = frequencyCapping;
    }
}
