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
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/GenerateBillPendingStateConfig;", "Lcom/squareup/wire/Message;", "", "", "taking_longer_state_after_seconds", "Lokio/ByteString;", "unknownFields", "<init>", "(ILokio/ByteString;)V", "I", "getTaking_longer_state_after_seconds", "()I", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GenerateBillPendingStateConfig extends Message {

    @NotNull
    public static final ProtoAdapter<GenerateBillPendingStateConfig> ADAPTER = new j1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GenerateBillPendingStateConfig.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.GenerateBillPendingStateConfig", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/pay_bill_page.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "takingLongerStateAfterSeconds", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int taking_longer_state_after_seconds;

    public /* synthetic */ GenerateBillPendingStateConfig(int i2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? ByteString.f88811d : byteString);
    }

    public static GenerateBillPendingStateConfig a(GenerateBillPendingStateConfig generateBillPendingStateConfig, ByteString byteString) {
        int i2 = generateBillPendingStateConfig.taking_longer_state_after_seconds;
        generateBillPendingStateConfig.getClass();
        return new GenerateBillPendingStateConfig(i2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GenerateBillPendingStateConfig)) {
            return false;
        }
        GenerateBillPendingStateConfig generateBillPendingStateConfig = (GenerateBillPendingStateConfig) obj;
        return Intrinsics.e(unknownFields(), generateBillPendingStateConfig.unknownFields()) && this.taking_longer_state_after_seconds == generateBillPendingStateConfig.taking_longer_state_after_seconds;
    }

    public final int getTaking_longer_state_after_seconds() {
        return this.taking_longer_state_after_seconds;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Integer.hashCode(this.taking_longer_state_after_seconds) + (unknownFields().hashCode() * 37);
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
        com.appsflyer.internal.k.q(this.taking_longer_state_after_seconds, "taking_longer_state_after_seconds=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "GenerateBillPendingStateConfig{", "}", null, 56);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GenerateBillPendingStateConfig() {
        this(0, null, 3, 0 == true ? 1 : 0);
    }

    public GenerateBillPendingStateConfig(int i2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.taking_longer_state_after_seconds = i2;
    }
}
