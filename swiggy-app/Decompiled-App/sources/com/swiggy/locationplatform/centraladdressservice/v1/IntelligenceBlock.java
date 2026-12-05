package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/IntelligenceBlock;", "Lcom/squareup/wire/Message;", "", "Lokio/ByteString;", "unknownFields", "<init>", "(Lokio/ByteString;)V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class IntelligenceBlock extends Message {

    @NotNull
    public static final ProtoAdapter<IntelligenceBlock> ADAPTER = new o0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(IntelligenceBlock.class), "type.googleapis.com/swiggy.locationplatform.centraladdressservice.v1.IntelligenceBlock", Syntax.PROTO_3, null, "swiggy/locationplatform/centraladdressservice/v1/central_address_messages.proto");
    private static final long serialVersionUID = 0;

    public /* synthetic */ IntelligenceBlock(ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof IntelligenceBlock) && Intrinsics.e(unknownFields(), ((IntelligenceBlock) obj).unknownFields());
    }

    public final int hashCode() {
        return unknownFields().hashCode();
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        return "IntelligenceBlock{}";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IntelligenceBlock() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public IntelligenceBlock(@NotNull ByteString byteString) {
        super(ADAPTER, byteString);
    }
}
