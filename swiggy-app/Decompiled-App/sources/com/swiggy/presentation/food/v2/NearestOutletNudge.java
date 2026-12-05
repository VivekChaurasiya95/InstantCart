package com.swiggy.presentation.food.v2;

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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/presentation/food/v2/NearestOutletNudge;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/SiblingOutletInfo;", "nearest_outlet_info", "Lcom/swiggy/presentation/food/v2/GeneralCommunication;", "nearest_outlet_comms", "Lcom/swiggy/presentation/food/v2/FastestOutletViewType;", "fastest_outlet_view_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/SiblingOutletInfo;Lcom/swiggy/presentation/food/v2/GeneralCommunication;Lcom/swiggy/presentation/food/v2/FastestOutletViewType;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/SiblingOutletInfo;", "getNearest_outlet_info", "()Lcom/swiggy/presentation/food/v2/SiblingOutletInfo;", "Lcom/swiggy/presentation/food/v2/GeneralCommunication;", "getNearest_outlet_comms", "()Lcom/swiggy/presentation/food/v2/GeneralCommunication;", "Lcom/swiggy/presentation/food/v2/FastestOutletViewType;", "getFastest_outlet_view_type", "()Lcom/swiggy/presentation/food/v2/FastestOutletViewType;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NearestOutletNudge extends Message {

    @NotNull
    public static final ProtoAdapter<NearestOutletNudge> ADAPTER = new m7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(NearestOutletNudge.class), "type.googleapis.com/swiggy.presentation.food.v2.NearestOutletNudge", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/restaurant.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.FastestOutletViewType#ADAPTER", jsonName = "fastestOutletViewType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final FastestOutletViewType fastest_outlet_view_type;

    @WireField(adapter = "com.swiggy.presentation.food.v2.GeneralCommunication#ADAPTER", jsonName = "nearestOutletComms", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final GeneralCommunication nearest_outlet_comms;

    @WireField(adapter = "com.swiggy.presentation.food.v2.SiblingOutletInfo#ADAPTER", jsonName = "nearestOutletInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final SiblingOutletInfo nearest_outlet_info;

    public /* synthetic */ NearestOutletNudge(SiblingOutletInfo siblingOutletInfo, GeneralCommunication generalCommunication, FastestOutletViewType fastestOutletViewType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : siblingOutletInfo, (i2 & 2) != 0 ? null : generalCommunication, (i2 & 4) != 0 ? FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_INVALID.INSTANCE : fastestOutletViewType, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static NearestOutletNudge a(NearestOutletNudge nearestOutletNudge, SiblingOutletInfo siblingOutletInfo, GeneralCommunication generalCommunication, ByteString byteString) {
        FastestOutletViewType fastestOutletViewType = nearestOutletNudge.fastest_outlet_view_type;
        nearestOutletNudge.getClass();
        return new NearestOutletNudge(siblingOutletInfo, generalCommunication, fastestOutletViewType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NearestOutletNudge)) {
            return false;
        }
        NearestOutletNudge nearestOutletNudge = (NearestOutletNudge) obj;
        return Intrinsics.e(unknownFields(), nearestOutletNudge.unknownFields()) && Intrinsics.e(this.nearest_outlet_info, nearestOutletNudge.nearest_outlet_info) && Intrinsics.e(this.nearest_outlet_comms, nearestOutletNudge.nearest_outlet_comms) && Intrinsics.e(this.fastest_outlet_view_type, nearestOutletNudge.fastest_outlet_view_type);
    }

    @NotNull
    public final FastestOutletViewType getFastest_outlet_view_type() {
        return this.fastest_outlet_view_type;
    }

    public final GeneralCommunication getNearest_outlet_comms() {
        return this.nearest_outlet_comms;
    }

    public final SiblingOutletInfo getNearest_outlet_info() {
        return this.nearest_outlet_info;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        SiblingOutletInfo siblingOutletInfo = this.nearest_outlet_info;
        int iHashCode2 = (iHashCode + (siblingOutletInfo != null ? siblingOutletInfo.hashCode() : 0)) * 37;
        GeneralCommunication generalCommunication = this.nearest_outlet_comms;
        int iHashCode3 = this.fastest_outlet_view_type.hashCode() + ((iHashCode2 + (generalCommunication != null ? generalCommunication.hashCode() : 0)) * 37);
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
        SiblingOutletInfo siblingOutletInfo = this.nearest_outlet_info;
        if (siblingOutletInfo != null) {
            arrayList.add("nearest_outlet_info=" + siblingOutletInfo);
        }
        GeneralCommunication generalCommunication = this.nearest_outlet_comms;
        if (generalCommunication != null) {
            arrayList.add("nearest_outlet_comms=" + generalCommunication);
        }
        arrayList.add("fastest_outlet_view_type=" + this.fastest_outlet_view_type);
        return CollectionsKt.b0(arrayList, ", ", "NearestOutletNudge{", "}", null, 56);
    }

    public NearestOutletNudge() {
        this(null, null, null, null, 15, null);
    }

    public NearestOutletNudge(SiblingOutletInfo siblingOutletInfo, GeneralCommunication generalCommunication, @NotNull FastestOutletViewType fastestOutletViewType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.nearest_outlet_info = siblingOutletInfo;
        this.nearest_outlet_comms = generalCommunication;
        this.fastest_outlet_view_type = fastestOutletViewType;
    }
}
