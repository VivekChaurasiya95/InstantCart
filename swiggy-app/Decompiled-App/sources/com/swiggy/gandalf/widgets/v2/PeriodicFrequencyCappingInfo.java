package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PeriodicFrequencyCappingInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/PeriodicFrequencyCapping;", "periodic_frequency_capping", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "frequency_capping_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/PeriodicFrequencyCapping;Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/PeriodicFrequencyCapping;", "getPeriodic_frequency_capping", "()Lcom/swiggy/gandalf/widgets/v2/PeriodicFrequencyCapping;", "Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "getFrequency_capping_info", "()Lcom/swiggy/gandalf/widgets/v2/FrequencyCappingInfo;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PeriodicFrequencyCappingInfo extends Message {

    @NotNull
    public static final ProtoAdapter<PeriodicFrequencyCappingInfo> ADAPTER = new sh(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PeriodicFrequencyCappingInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.PeriodicFrequencyCappingInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/floaty_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FrequencyCappingInfo#ADAPTER", jsonName = "frequencyCappingInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final FrequencyCappingInfo frequency_capping_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PeriodicFrequencyCapping#ADAPTER", jsonName = "periodicFrequencyCapping", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final PeriodicFrequencyCapping periodic_frequency_capping;

    public /* synthetic */ PeriodicFrequencyCappingInfo(PeriodicFrequencyCapping periodicFrequencyCapping, FrequencyCappingInfo frequencyCappingInfo, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : periodicFrequencyCapping, (i2 & 2) != 0 ? null : frequencyCappingInfo, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PeriodicFrequencyCappingInfo)) {
            return false;
        }
        PeriodicFrequencyCappingInfo periodicFrequencyCappingInfo = (PeriodicFrequencyCappingInfo) obj;
        return Intrinsics.e(unknownFields(), periodicFrequencyCappingInfo.unknownFields()) && Intrinsics.e(this.periodic_frequency_capping, periodicFrequencyCappingInfo.periodic_frequency_capping) && Intrinsics.e(this.frequency_capping_info, periodicFrequencyCappingInfo.frequency_capping_info);
    }

    public final FrequencyCappingInfo getFrequency_capping_info() {
        return this.frequency_capping_info;
    }

    public final PeriodicFrequencyCapping getPeriodic_frequency_capping() {
        return this.periodic_frequency_capping;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        PeriodicFrequencyCapping periodicFrequencyCapping = this.periodic_frequency_capping;
        int iHashCode2 = (iHashCode + (periodicFrequencyCapping != null ? periodicFrequencyCapping.hashCode() : 0)) * 37;
        FrequencyCappingInfo frequencyCappingInfo = this.frequency_capping_info;
        int iHashCode3 = iHashCode2 + (frequencyCappingInfo != null ? frequencyCappingInfo.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        PeriodicFrequencyCapping periodicFrequencyCapping = this.periodic_frequency_capping;
        if (periodicFrequencyCapping != null) {
            arrayList.add("periodic_frequency_capping=" + periodicFrequencyCapping);
        }
        FrequencyCappingInfo frequencyCappingInfo = this.frequency_capping_info;
        if (frequencyCappingInfo != null) {
            arrayList.add("frequency_capping_info=" + frequencyCappingInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "PeriodicFrequencyCappingInfo{", "}", null, 56);
    }

    public PeriodicFrequencyCappingInfo() {
        this(null, null, null, 7, null);
    }

    public PeriodicFrequencyCappingInfo(PeriodicFrequencyCapping periodicFrequencyCapping, FrequencyCappingInfo frequencyCappingInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.periodic_frequency_capping = periodicFrequencyCapping;
        this.frequency_capping_info = frequencyCappingInfo;
    }
}
