package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/Info;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/dinersone/v1/TablePin;", "table_pin", "Lcom/swiggy/presentation/dinersone/v1/Response;", "quick_action_response", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/dinersone/v1/TablePin;Lcom/swiggy/presentation/dinersone/v1/Response;Lokio/ByteString;)V", "Lcom/swiggy/presentation/dinersone/v1/TablePin;", "getTable_pin", "()Lcom/swiggy/presentation/dinersone/v1/TablePin;", "Lcom/swiggy/presentation/dinersone/v1/Response;", "getQuick_action_response", "()Lcom/swiggy/presentation/dinersone/v1/Response;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Info extends Message {

    @NotNull
    public static final ProtoAdapter<Info> ADAPTER = new q1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Info.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.Info", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/response_info.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.Response#ADAPTER", jsonName = "quickActionResponse", oneofName = PaymentConstants.PAYLOAD, schemaIndex = 1, tag = 2)
    private final Response quick_action_response;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.TablePin#ADAPTER", jsonName = "tablePin", oneofName = PaymentConstants.PAYLOAD, schemaIndex = 0, tag = 1)
    private final TablePin table_pin;

    public Info(TablePin tablePin, Response response, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.table_pin = tablePin;
        this.quick_action_response = response;
        if (Internal.countNonNull(tablePin, response) <= 1) {
            return;
        }
        com.google.gson.internal.c.t("At most one of table_pin, quick_action_response may be non-null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Info)) {
            return false;
        }
        Info info = (Info) obj;
        return Intrinsics.e(unknownFields(), info.unknownFields()) && Intrinsics.e(this.table_pin, info.table_pin) && Intrinsics.e(this.quick_action_response, info.quick_action_response);
    }

    public final Response getQuick_action_response() {
        return this.quick_action_response;
    }

    public final TablePin getTable_pin() {
        return this.table_pin;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        TablePin tablePin = this.table_pin;
        int iHashCode2 = (iHashCode + (tablePin != null ? tablePin.hashCode() : 0)) * 37;
        Response response = this.quick_action_response;
        int iHashCode3 = iHashCode2 + (response != null ? response.hashCode() : 0);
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
        TablePin tablePin = this.table_pin;
        if (tablePin != null) {
            arrayList.add("table_pin=" + tablePin);
        }
        Response response = this.quick_action_response;
        if (response != null) {
            arrayList.add("quick_action_response=" + response);
        }
        return CollectionsKt.b0(arrayList, ", ", "Info{", "}", null, 56);
    }

    public /* synthetic */ Info(TablePin tablePin, Response response, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : tablePin, (i2 & 2) != 0 ? null : response, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public Info() {
        this(null, null, null, 7, null);
    }
}
