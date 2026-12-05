package com.swiggy.sf.foundation.gateway.v1;

import com.newrelic.agent.android.agentdata.HexAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/Track;", "Lcom/squareup/wire/Message;", "", "", HexAttribute.HEX_ATTR_THREAD_PRI, "", "Lcom/swiggy/sf/foundation/gateway/v1/TrackableOrder;", "orders", "", "reason_for_empty_response", "Lokio/ByteString;", "unknownFields", "<init>", "(ILjava/util/List;Ljava/lang/String;Lokio/ByteString;)V", "I", "getPriority", "()I", "Ljava/lang/String;", "getReason_for_empty_response", "()Ljava/lang/String;", "Ljava/util/List;", "getOrders", "()Ljava/util/List;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Track extends Message {

    @NotNull
    public static final ProtoAdapter<Track> ADAPTER = new x0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Track.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.Track", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/settings_response.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.TrackableOrder#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<TrackableOrder> orders;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int priority;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "reasonForEmptyResponse", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String reason_for_empty_response;

    public Track(int i2, List list, String str, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? EmptyList.f87280a : list, (i3 & 4) != 0 ? "" : str, (i3 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static Track a(Track track, List list, ByteString byteString) {
        int i2 = track.priority;
        String str = track.reason_for_empty_response;
        track.getClass();
        return new Track(i2, list, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Track)) {
            return false;
        }
        Track track = (Track) obj;
        return Intrinsics.e(unknownFields(), track.unknownFields()) && this.priority == track.priority && Intrinsics.e(this.orders, track.orders) && Intrinsics.e(this.reason_for_empty_response, track.reason_for_empty_response);
    }

    @NotNull
    public final List<TrackableOrder> getOrders() {
        return this.orders;
    }

    public final int getPriority() {
        return this.priority;
    }

    @NotNull
    public final String getReason_for_empty_response() {
        return this.reason_for_empty_response;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.reason_for_empty_response.hashCode() + androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.b(this.priority, unknownFields().hashCode() * 37, 37), 37, this.orders);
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
        com.appsflyer.internal.k.q(this.priority, "priority=", arrayList);
        if (!this.orders.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("orders=", arrayList, this.orders);
        }
        com.google.android.gms.internal.ads.a.v("reason_for_empty_response=", Internal.sanitize(this.reason_for_empty_response), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Track{", "}", null, 56);
    }

    public Track(int i2, @NotNull List<TrackableOrder> list, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.priority = i2;
        this.reason_for_empty_response = str;
        this.orders = Internal.immutableCopyOf("orders", list);
    }

    public Track() {
        this(0, null, null, null, 15, null);
    }
}
