package com.swiggy.im.v1;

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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/swiggy/im/v1/StepperConfig;", "Lcom/squareup/wire/Message;", "", "", "current_value", "min_value", "max_value", "Lokio/ByteString;", "unknownFields", "<init>", "(IIILokio/ByteString;)V", "I", "getCurrent_value", "()I", "getMin_value", "getMax_value", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StepperConfig extends Message {

    @NotNull
    public static final ProtoAdapter<StepperConfig> ADAPTER = new e5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StepperConfig.class), "type.googleapis.com/swiggy.im.v1.StepperConfig", Syntax.PROTO_3, null, "swiggy/im/v1/print_preview_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "currentValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int current_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int max_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "minValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int min_value;

    public /* synthetic */ StepperConfig(int i2, int i3, int i4, ByteString byteString, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i2, (i5 & 2) != 0 ? 0 : i3, (i5 & 4) != 0 ? 0 : i4, (i5 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static StepperConfig a(StepperConfig stepperConfig, ByteString byteString) {
        int i2 = stepperConfig.current_value;
        int i3 = stepperConfig.min_value;
        int i4 = stepperConfig.max_value;
        stepperConfig.getClass();
        return new StepperConfig(i2, i3, i4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StepperConfig)) {
            return false;
        }
        StepperConfig stepperConfig = (StepperConfig) obj;
        return Intrinsics.e(unknownFields(), stepperConfig.unknownFields()) && this.current_value == stepperConfig.current_value && this.min_value == stepperConfig.min_value && this.max_value == stepperConfig.max_value;
    }

    public final int getCurrent_value() {
        return this.current_value;
    }

    public final int getMax_value() {
        return this.max_value;
    }

    public final int getMin_value() {
        return this.min_value;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Integer.hashCode(this.max_value) + androidx.camera.camera2.internal.l.b(this.min_value, androidx.camera.camera2.internal.l.b(this.current_value, unknownFields().hashCode() * 37, 37), 37);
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
        com.appsflyer.internal.k.q(this.current_value, "current_value=", arrayList);
        com.appsflyer.internal.k.q(this.min_value, "min_value=", arrayList);
        com.appsflyer.internal.k.q(this.max_value, "max_value=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "StepperConfig{", "}", null, 56);
    }

    public StepperConfig() {
        this(0, 0, 0, null, 15, null);
    }

    public StepperConfig(int i2, int i3, int i4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.current_value = i2;
        this.min_value = i3;
        this.max_value = i4;
    }
}
