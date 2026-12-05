package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.deeplinks.processor.DynamicWidgetProcessor;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/TrackableOrder;", "Lcom/squareup/wire/Message;", "", "", "order_id", "", "trackable", DynamicWidgetProcessor.QUERY_PARAM_ORDER_TYPE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getOrder_id", "()Ljava/lang/String;", "I", "getTrackable", "()I", "getOrder_type", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TrackableOrder extends Message {

    @NotNull
    public static final ProtoAdapter<TrackableOrder> ADAPTER = new z0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TrackableOrder.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.TrackableOrder", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/settings_response.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String order_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "orderType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String order_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int trackable;

    public /* synthetic */ TrackableOrder(String str, int i2, String str2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static TrackableOrder a(TrackableOrder trackableOrder, ByteString byteString) {
        String str = trackableOrder.order_id;
        int i2 = trackableOrder.trackable;
        String str2 = trackableOrder.order_type;
        trackableOrder.getClass();
        return new TrackableOrder(str, i2, str2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TrackableOrder)) {
            return false;
        }
        TrackableOrder trackableOrder = (TrackableOrder) obj;
        return Intrinsics.e(unknownFields(), trackableOrder.unknownFields()) && Intrinsics.e(this.order_id, trackableOrder.order_id) && this.trackable == trackableOrder.trackable && Intrinsics.e(this.order_type, trackableOrder.order_type);
    }

    @NotNull
    public final String getOrder_id() {
        return this.order_id;
    }

    @NotNull
    public final String getOrder_type() {
        return this.order_type;
    }

    public final int getTrackable() {
        return this.trackable;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.order_type.hashCode() + androidx.camera.camera2.internal.l.b(this.trackable, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.order_id), 37);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("order_id=", Internal.sanitize(this.order_id), arrayList);
        com.appsflyer.internal.k.q(this.trackable, "trackable=", arrayList);
        com.google.android.gms.internal.ads.a.v("order_type=", Internal.sanitize(this.order_type), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "TrackableOrder{", "}", null, 56);
    }

    public TrackableOrder() {
        this(null, 0, null, null, 15, null);
    }

    public TrackableOrder(@NotNull String str, int i2, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.order_id = str;
        this.trackable = i2;
        this.order_type = str2;
    }
}
