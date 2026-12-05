package in.swiggy.android.swiggylynx.plugin.frequencyCapping;

import com.appsflyer.internal.k;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.g;
import kotlinx.serialization.h;
import kotlinx.serialization.internal.a2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \f2\u00020\u0001:\u0002\r\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001a\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000e"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/frequencyCapping/FrequencyCapping;", "", "", "a", "Z", "()Z", "cappingEnabled", "", "b", "Ljava/lang/String;", "()Ljava/lang/String;", "cappingMode", "Companion", "$serializer", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@g
public final /* data */ class FrequencyCapping {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy[] f65329d = {null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.a(19))};

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("cappingEnabled")
    private final boolean cappingEnabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("cappingMode")
    @NotNull
    private final String cappingMode;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CappingMode f65331c;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/swiggylynx/plugin/frequencyCapping/FrequencyCapping$Companion;", "", "Lkotlinx/serialization/KSerializer;", "Lin/swiggy/android/swiggylynx/plugin/frequencyCapping/FrequencyCapping;", "serializer", "()Lkotlinx/serialization/KSerializer;", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        @NotNull
        public final KSerializer serializer() {
            return FrequencyCapping$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ FrequencyCapping(int i2, boolean z, String str, CappingMode cappingMode) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, FrequencyCapping$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.cappingEnabled = z;
        this.cappingMode = str;
        if ((i2 & 4) == 0) {
            this.f65331c = StringsKt.K(str, "view", true) ? CappingMode.VIEW : CappingMode.CLICK;
        } else {
            this.f65331c = cappingMode;
        }
    }

    public static final /* synthetic */ void c(FrequencyCapping frequencyCapping, kotlinx.serialization.encoding.b bVar, SerialDescriptor serialDescriptor) {
        boolean z = frequencyCapping.cappingEnabled;
        CappingMode cappingMode = frequencyCapping.f65331c;
        bVar.y(serialDescriptor, 0, z);
        bVar.z(serialDescriptor, 1, frequencyCapping.cappingMode);
        if (!bVar.o(serialDescriptor)) {
            if (cappingMode == (StringsKt.K(frequencyCapping.cappingMode, "view", true) ? CappingMode.VIEW : CappingMode.CLICK)) {
                return;
            }
        }
        bVar.C(serialDescriptor, 2, (h) f65329d[2].getF87262a(), cappingMode);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getCappingEnabled() {
        return this.cappingEnabled;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCappingMode() {
        return this.cappingMode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FrequencyCapping)) {
            return false;
        }
        FrequencyCapping frequencyCapping = (FrequencyCapping) obj;
        return this.cappingEnabled == frequencyCapping.cappingEnabled && Intrinsics.e(this.cappingMode, frequencyCapping.cappingMode);
    }

    public final int hashCode() {
        return this.cappingMode.hashCode() + (Boolean.hashCode(this.cappingEnabled) * 31);
    }

    public final String toString() {
        return k.h("FrequencyCapping(cappingEnabled=", ", cappingMode=", this.cappingMode, this.cappingEnabled, ")");
    }
}
