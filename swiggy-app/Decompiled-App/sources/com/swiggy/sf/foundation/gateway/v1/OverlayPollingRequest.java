package com.swiggy.sf.foundation.gateway.v1;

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

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B!\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/OverlayPollingRequest;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/sf/foundation/gateway/v1/TrackCroutonRequest;", "track_crouton_requests", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lokio/ByteString;)V", "Ljava/util/List;", "getTrack_crouton_requests", "()Ljava/util/List;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OverlayPollingRequest extends Message {

    @NotNull
    public static final ProtoAdapter<OverlayPollingRequest> ADAPTER = new c0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OverlayPollingRequest.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.TrackCroutonRequest#ADAPTER", jsonName = "trackCroutonRequests", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<TrackCroutonRequest> track_crouton_requests;

    public OverlayPollingRequest(List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OverlayPollingRequest)) {
            return false;
        }
        OverlayPollingRequest overlayPollingRequest = (OverlayPollingRequest) obj;
        return Intrinsics.e(unknownFields(), overlayPollingRequest.unknownFields()) && Intrinsics.e(this.track_crouton_requests, overlayPollingRequest.track_crouton_requests);
    }

    @NotNull
    public final List<TrackCroutonRequest> getTrack_crouton_requests() {
        return this.track_crouton_requests;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.track_crouton_requests.hashCode() + (unknownFields().hashCode() * 37);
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
        if (!this.track_crouton_requests.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("track_crouton_requests=", arrayList, this.track_crouton_requests);
        }
        return CollectionsKt.b0(arrayList, ", ", "OverlayPollingRequest{", "}", null, 56);
    }

    public OverlayPollingRequest(@NotNull List<TrackCroutonRequest> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.track_crouton_requests = Internal.immutableCopyOf("track_crouton_requests", list);
    }

    public OverlayPollingRequest() {
        this(null, null, 3, null);
    }
}
