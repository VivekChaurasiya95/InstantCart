package com.swiggy.presentation.dinersone.v1;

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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/GetBillPayload;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillState;", "state", "", "parent_order_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/dinersone/v1/GenerateBillState;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillState;", "getState", "()Lcom/swiggy/presentation/dinersone/v1/GenerateBillState;", "Ljava/lang/String;", "getParent_order_id", "()Ljava/lang/String;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GetBillPayload extends Message {

    @NotNull
    public static final ProtoAdapter<GetBillPayload> ADAPTER = new o1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GetBillPayload.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.GetBillPayload", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/get_bill_response.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "parentOrderId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String parent_order_id;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.GenerateBillState#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final GenerateBillState state;

    public /* synthetic */ GetBillPayload(GenerateBillState generateBillState, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? GenerateBillState.GENERATE_BILL_STATE_INVALID.INSTANCE : generateBillState, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static GetBillPayload a(GetBillPayload getBillPayload, ByteString byteString) {
        GenerateBillState generateBillState = getBillPayload.state;
        String str = getBillPayload.parent_order_id;
        getBillPayload.getClass();
        return new GetBillPayload(generateBillState, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetBillPayload)) {
            return false;
        }
        GetBillPayload getBillPayload = (GetBillPayload) obj;
        return Intrinsics.e(unknownFields(), getBillPayload.unknownFields()) && Intrinsics.e(this.state, getBillPayload.state) && Intrinsics.e(this.parent_order_id, getBillPayload.parent_order_id);
    }

    @NotNull
    public final String getParent_order_id() {
        return this.parent_order_id;
    }

    @NotNull
    public final GenerateBillState getState() {
        return this.state;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.parent_order_id.hashCode() + ((this.state.hashCode() + (unknownFields().hashCode() * 37)) * 37);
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
        arrayList.add("state=" + this.state);
        com.google.android.gms.internal.ads.a.v("parent_order_id=", Internal.sanitize(this.parent_order_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "GetBillPayload{", "}", null, 56);
    }

    public GetBillPayload() {
        this(null, null, null, 7, null);
    }

    public GetBillPayload(@NotNull GenerateBillState generateBillState, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.state = generateBillState;
        this.parent_order_id = str;
    }
}
