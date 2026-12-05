package in.swiggy.android.swiggylynx.plugin.frequencyCapping;

import com.google.gson.annotations.SerializedName;
import com.swiggy.lynx.model.request.f;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \u00072\u00020\u0001:\u0002\b\u0007R\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\t"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/frequencyCapping/FrequencyCappingPayload;", "Lcom/swiggy/lynx/model/request/f;", "Lin/swiggy/android/swiggylynx/plugin/frequencyCapping/FrequencyCappingData;", "a", "Lin/swiggy/android/swiggylynx/plugin/frequencyCapping/FrequencyCappingData;", "()Lin/swiggy/android/swiggylynx/plugin/frequencyCapping/FrequencyCappingData;", "frequencyCappingInfo", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class FrequencyCappingPayload extends f {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("frequencyCappingInfo")
    @NotNull
    private final FrequencyCappingData frequencyCappingInfo;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/frequencyCapping/FrequencyCappingPayload$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/frequencyCapping/FrequencyCappingPayload;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return FrequencyCappingPayload$$serializer.INSTANCE;
        }
    }

    public FrequencyCappingPayload(int i2, FrequencyCappingData frequencyCappingData) {
        if (1 == (i2 & 1)) {
            this.frequencyCappingInfo = frequencyCappingData;
        } else {
            a2.b(i2, 1, FrequencyCappingPayload$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public static final /* synthetic */ void b(FrequencyCappingPayload frequencyCappingPayload, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        f.write$Self(frequencyCappingPayload, bVar, serialDescriptor);
        bVar.C(serialDescriptor, 0, FrequencyCappingData$$serializer.INSTANCE, frequencyCappingPayload.frequencyCappingInfo);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final FrequencyCappingData getFrequencyCappingInfo() {
        return this.frequencyCappingInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FrequencyCappingPayload) && Intrinsics.e(this.frequencyCappingInfo, ((FrequencyCappingPayload) obj).frequencyCappingInfo);
    }

    public final int hashCode() {
        return this.frequencyCappingInfo.hashCode();
    }

    public final String toString() {
        return "FrequencyCappingPayload(frequencyCappingInfo=" + this.frequencyCappingInfo + ")";
    }
}
