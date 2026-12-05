package in.swiggy.android.swiggylynx.plugin.frequencyCapping;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \u00132\u00020\u0001:\u0002\u0014\u0013R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0003\u0010\u000bR\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001a\u0010\u0012\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/frequencyCapping/FrequencyCappingData;", "", "Lin/swiggy/android/swiggylynx/plugin/frequencyCapping/FrequencyCapping;", "a", "Lin/swiggy/android/swiggylynx/plugin/frequencyCapping/FrequencyCapping;", "c", "()Lin/swiggy/android/swiggylynx/plugin/frequencyCapping/FrequencyCapping;", "frequencyCapping", "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "entityId", "entityType", "", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "Z", "()Z", "isRealTime", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class FrequencyCappingData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("frequencyCapping")
    @NotNull
    private final FrequencyCapping frequencyCapping;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("entityId")
    @NotNull
    private final String entityId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("entityType")
    @NotNull
    private final String entityType;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("isRealTime")
    private final boolean isRealTime;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/frequencyCapping/FrequencyCappingData$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/frequencyCapping/FrequencyCappingData;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return FrequencyCappingData$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ FrequencyCappingData(int i2, FrequencyCapping frequencyCapping, String str, String str2, boolean z) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, FrequencyCappingData$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.frequencyCapping = frequencyCapping;
        this.entityId = str;
        this.entityType = str2;
        if ((i2 & 8) == 0) {
            this.isRealTime = false;
        } else {
            this.isRealTime = z;
        }
    }

    public static final /* synthetic */ void e(FrequencyCappingData frequencyCappingData, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        bVar.C(serialDescriptor, 0, FrequencyCapping$$serializer.INSTANCE, frequencyCappingData.frequencyCapping);
        bVar.z(serialDescriptor, 1, frequencyCappingData.entityId);
        bVar.z(serialDescriptor, 2, frequencyCappingData.entityType);
        if (bVar.o(serialDescriptor) || frequencyCappingData.isRealTime) {
            bVar.y(serialDescriptor, 3, frequencyCappingData.isRealTime);
        }
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEntityId() {
        return this.entityId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getEntityType() {
        return this.entityType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final FrequencyCapping getFrequencyCapping() {
        return this.frequencyCapping;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsRealTime() {
        return this.isRealTime;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FrequencyCappingData)) {
            return false;
        }
        FrequencyCappingData frequencyCappingData = (FrequencyCappingData) obj;
        return Intrinsics.e(this.frequencyCapping, frequencyCappingData.frequencyCapping) && Intrinsics.e(this.entityId, frequencyCappingData.entityId) && Intrinsics.e(this.entityType, frequencyCappingData.entityType) && this.isRealTime == frequencyCappingData.isRealTime;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isRealTime) + w.b(w.b(this.frequencyCapping.hashCode() * 31, 31, this.entityId), 31, this.entityType);
    }

    public final String toString() {
        FrequencyCapping frequencyCapping = this.frequencyCapping;
        String str = this.entityId;
        String str2 = this.entityType;
        boolean z = this.isRealTime;
        StringBuilder sb = new StringBuilder("FrequencyCappingData(frequencyCapping=");
        sb.append(frequencyCapping);
        sb.append(", entityId=");
        sb.append(str);
        sb.append(", entityType=");
        return x0.n(sb, str2, ", isRealTime=", z, ")");
    }
}
