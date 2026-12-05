package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B1\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/sf/foundation/gateway/v1/ABExperimentResult;", "Lcom/squareup/wire/Message;", "", "", "id", "Lcom/swiggy/sf/foundation/gateway/v1/Params;", "params", "", "error", "Lokio/ByteString;", "unknownFields", "<init>", "(JLcom/swiggy/sf/foundation/gateway/v1/Params;Ljava/lang/String;Lokio/ByteString;)V", "J", "getId", "()J", "Lcom/swiggy/sf/foundation/gateway/v1/Params;", "getParams", "()Lcom/swiggy/sf/foundation/gateway/v1/Params;", "Ljava/lang/String;", "getError", "()Ljava/lang/String;", "foundation-gateway"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ABExperimentResult extends Message {

    @NotNull
    public static final ProtoAdapter<ABExperimentResult> ADAPTER = new b(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ABExperimentResult.class), "type.googleapis.com/swiggy.sf.foundation.gateway.v1.ABExperimentResult", Syntax.PROTO_3, null, "swiggy/sf/foundation/gateway/v1/launch_response.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String error;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final long id;

    @WireField(adapter = "com.swiggy.sf.foundation.gateway.v1.Params#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Params params;

    public /* synthetic */ ABExperimentResult(long j2, Params params, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0L : j2, (i2 & 2) != 0 ? null : params, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static ABExperimentResult a(ABExperimentResult aBExperimentResult, Params params, ByteString byteString) {
        long j2 = aBExperimentResult.id;
        String str = aBExperimentResult.error;
        aBExperimentResult.getClass();
        return new ABExperimentResult(j2, params, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ABExperimentResult)) {
            return false;
        }
        ABExperimentResult aBExperimentResult = (ABExperimentResult) obj;
        return Intrinsics.e(unknownFields(), aBExperimentResult.unknownFields()) && this.id == aBExperimentResult.id && Intrinsics.e(this.params, aBExperimentResult.params) && Intrinsics.e(this.error, aBExperimentResult.error);
    }

    @NotNull
    public final String getError() {
        return this.error;
    }

    public final long getId() {
        return this.id;
    }

    public final Params getParams() {
        return this.params;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = androidx.camera.camera2.internal.l.c(unknownFields().hashCode() * 37, 37, this.id);
        Params params = this.params;
        int iHashCode = this.error.hashCode() + ((iC + (params != null ? params.hashCode() : 0)) * 37);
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
        com.google.android.gms.internal.ads.a.o(this.id, "id=", arrayList);
        Params params = this.params;
        if (params != null) {
            arrayList.add("params=" + params);
        }
        com.google.android.gms.internal.ads.a.v("error=", Internal.sanitize(this.error), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "ABExperimentResult{", "}", null, 56);
    }

    public ABExperimentResult() {
        this(0L, null, null, null, 15, null);
    }

    public ABExperimentResult(long j2, Params params, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = j2;
        this.params = params;
        this.error = str;
    }
}
