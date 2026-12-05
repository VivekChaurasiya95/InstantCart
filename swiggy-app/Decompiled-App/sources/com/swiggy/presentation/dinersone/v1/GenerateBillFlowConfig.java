package com.swiggy.presentation.dinersone.v1;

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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/GenerateBillFlowConfig;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/dinersone/v1/PollingConfig;", "bill_polling_config", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillPendingStateConfig;", "pending_state_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/dinersone/v1/PollingConfig;Lcom/swiggy/presentation/dinersone/v1/GenerateBillPendingStateConfig;Lokio/ByteString;)V", "Lcom/swiggy/presentation/dinersone/v1/PollingConfig;", "getBill_polling_config", "()Lcom/swiggy/presentation/dinersone/v1/PollingConfig;", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillPendingStateConfig;", "getPending_state_config", "()Lcom/swiggy/presentation/dinersone/v1/GenerateBillPendingStateConfig;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GenerateBillFlowConfig extends Message {

    @NotNull
    public static final ProtoAdapter<GenerateBillFlowConfig> ADAPTER = new i1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GenerateBillFlowConfig.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.GenerateBillFlowConfig", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/pay_bill_page.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.PollingConfig#ADAPTER", jsonName = "billPollingConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final PollingConfig bill_polling_config;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.GenerateBillPendingStateConfig#ADAPTER", jsonName = "pendingStateConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final GenerateBillPendingStateConfig pending_state_config;

    public /* synthetic */ GenerateBillFlowConfig(PollingConfig pollingConfig, GenerateBillPendingStateConfig generateBillPendingStateConfig, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : pollingConfig, (i2 & 2) != 0 ? null : generateBillPendingStateConfig, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GenerateBillFlowConfig)) {
            return false;
        }
        GenerateBillFlowConfig generateBillFlowConfig = (GenerateBillFlowConfig) obj;
        return Intrinsics.e(unknownFields(), generateBillFlowConfig.unknownFields()) && Intrinsics.e(this.bill_polling_config, generateBillFlowConfig.bill_polling_config) && Intrinsics.e(this.pending_state_config, generateBillFlowConfig.pending_state_config);
    }

    public final PollingConfig getBill_polling_config() {
        return this.bill_polling_config;
    }

    public final GenerateBillPendingStateConfig getPending_state_config() {
        return this.pending_state_config;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        PollingConfig pollingConfig = this.bill_polling_config;
        int iHashCode2 = (iHashCode + (pollingConfig != null ? pollingConfig.hashCode() : 0)) * 37;
        GenerateBillPendingStateConfig generateBillPendingStateConfig = this.pending_state_config;
        int iHashCode3 = iHashCode2 + (generateBillPendingStateConfig != null ? generateBillPendingStateConfig.hashCode() : 0);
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
        PollingConfig pollingConfig = this.bill_polling_config;
        if (pollingConfig != null) {
            arrayList.add("bill_polling_config=" + pollingConfig);
        }
        GenerateBillPendingStateConfig generateBillPendingStateConfig = this.pending_state_config;
        if (generateBillPendingStateConfig != null) {
            arrayList.add("pending_state_config=" + generateBillPendingStateConfig);
        }
        return CollectionsKt.b0(arrayList, ", ", "GenerateBillFlowConfig{", "}", null, 56);
    }

    public GenerateBillFlowConfig() {
        this(null, null, null, 7, null);
    }

    public GenerateBillFlowConfig(PollingConfig pollingConfig, GenerateBillPendingStateConfig generateBillPendingStateConfig, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.bill_polling_config = pollingConfig;
        this.pending_state_config = generateBillPendingStateConfig;
    }
}
