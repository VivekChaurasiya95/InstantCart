package com.swiggy.tns.duplix.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import defpackage.w;
import j$.time.Instant;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BM\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\"\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/tns/duplix/v1/WhitelistClonedUserRequest;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/tns/duplix/v1/CloningSignals;", "cloning_signals", "", "tid", "device_id", "user_reason", "j$/time/Instant", "Lcom/squareup/wire/Instant;", "request_time", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/tns/duplix/v1/CloningSignals;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lj$/time/Instant;Lokio/ByteString;)V", "Lcom/swiggy/tns/duplix/v1/CloningSignals;", "getCloning_signals", "()Lcom/swiggy/tns/duplix/v1/CloningSignals;", "Ljava/lang/String;", "getTid", "()Ljava/lang/String;", "getDevice_id", "getUser_reason", "Lj$/time/Instant;", "getRequest_time", "()Lj$/time/Instant;", "duplix"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class WhitelistClonedUserRequest extends Message {

    @NotNull
    public static final ProtoAdapter<WhitelistClonedUserRequest> ADAPTER = new b(FieldEncoding.LENGTH_DELIMITED, q.a(WhitelistClonedUserRequest.class), "type.googleapis.com/swiggy.tns.duplix.v1.WhitelistClonedUserRequest", Syntax.PROTO_3, null, "swiggy/tns/duplix/v1/whitelist_cloned_user_api.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.tns.duplix.v1.CloningSignals#ADAPTER", jsonName = "cloningSignals", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final CloningSignals cloning_signals;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = CLConstants.SALT_FIELD_DEVICE_ID, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String device_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INSTANT", jsonName = "requestTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Instant request_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String tid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "userReason", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String user_reason;

    public /* synthetic */ WhitelistClonedUserRequest(CloningSignals cloningSignals, String str, String str2, String str3, Instant instant, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : cloningSignals, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? null : instant, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static WhitelistClonedUserRequest a(WhitelistClonedUserRequest whitelistClonedUserRequest, CloningSignals cloningSignals, Instant instant, ByteString byteString) {
        String str = whitelistClonedUserRequest.tid;
        String str2 = whitelistClonedUserRequest.device_id;
        String str3 = whitelistClonedUserRequest.user_reason;
        whitelistClonedUserRequest.getClass();
        return new WhitelistClonedUserRequest(cloningSignals, str, str2, str3, instant, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WhitelistClonedUserRequest)) {
            return false;
        }
        WhitelistClonedUserRequest whitelistClonedUserRequest = (WhitelistClonedUserRequest) obj;
        return Intrinsics.e(unknownFields(), whitelistClonedUserRequest.unknownFields()) && Intrinsics.e(this.cloning_signals, whitelistClonedUserRequest.cloning_signals) && Intrinsics.e(this.tid, whitelistClonedUserRequest.tid) && Intrinsics.e(this.device_id, whitelistClonedUserRequest.device_id) && Intrinsics.e(this.user_reason, whitelistClonedUserRequest.user_reason) && Intrinsics.e(this.request_time, whitelistClonedUserRequest.request_time);
    }

    public final CloningSignals getCloning_signals() {
        return this.cloning_signals;
    }

    @NotNull
    public final String getDevice_id() {
        return this.device_id;
    }

    public final Instant getRequest_time() {
        return this.request_time;
    }

    @NotNull
    public final String getTid() {
        return this.tid;
    }

    @NotNull
    public final String getUser_reason() {
        return this.user_reason;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        CloningSignals cloningSignals = this.cloning_signals;
        int iB = w.b(w.b(w.b((iHashCode + (cloningSignals != null ? cloningSignals.hashCode() : 0)) * 37, 37, this.tid), 37, this.device_id), 37, this.user_reason);
        Instant instant = this.request_time;
        int iHashCode2 = iB + (instant != null ? instant.hashCode() : 0);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        CloningSignals cloningSignals = this.cloning_signals;
        if (cloningSignals != null) {
            arrayList.add("cloning_signals=" + cloningSignals);
        }
        com.google.android.gms.internal.ads.a.v("tid=", Internal.sanitize(this.tid), arrayList);
        com.google.android.gms.internal.ads.a.v("device_id=", Internal.sanitize(this.device_id), arrayList);
        com.google.android.gms.internal.ads.a.v("user_reason=", Internal.sanitize(this.user_reason), arrayList);
        Instant instant = this.request_time;
        if (instant != null) {
            arrayList.add("request_time=" + instant);
        }
        return CollectionsKt.b0(arrayList, ", ", "WhitelistClonedUserRequest{", "}", null, 56);
    }

    public WhitelistClonedUserRequest() {
        this(null, null, null, null, null, null, 63, null);
    }

    public WhitelistClonedUserRequest(CloningSignals cloningSignals, @NotNull String str, @NotNull String str2, @NotNull String str3, Instant instant, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.cloning_signals = cloningSignals;
        this.tid = str;
        this.device_id = str2;
        this.user_reason = str3;
        this.request_time = instant;
    }
}
