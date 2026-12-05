package com.swiggy.im.v1;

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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/swiggy/im/v1/RecipientOption;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/im/v1/RecipientType;", "recipient_type", "Lcom/swiggy/im/v1/RadioInput;", "radio_button_input", "", "Lcom/swiggy/im/v1/TextInput;", "text_inputs", "Lcom/swiggy/im/v1/MobileNumberInput;", "mobile_number", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/im/v1/RecipientType;Lcom/swiggy/im/v1/RadioInput;Ljava/util/List;Lcom/swiggy/im/v1/MobileNumberInput;Lokio/ByteString;)V", "Lcom/swiggy/im/v1/RecipientType;", "getRecipient_type", "()Lcom/swiggy/im/v1/RecipientType;", "Lcom/swiggy/im/v1/RadioInput;", "getRadio_button_input", "()Lcom/swiggy/im/v1/RadioInput;", "Lcom/swiggy/im/v1/MobileNumberInput;", "getMobile_number", "()Lcom/swiggy/im/v1/MobileNumberInput;", "Ljava/util/List;", "getText_inputs", "()Ljava/util/List;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RecipientOption extends Message {

    @NotNull
    public static final ProtoAdapter<RecipientOption> ADAPTER = new d4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RecipientOption.class), "type.googleapis.com/swiggy.im.v1.RecipientOption", Syntax.PROTO_3, null, "swiggy/im/v1/customize_item_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.im.v1.MobileNumberInput#ADAPTER", jsonName = "mobileNumber", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final MobileNumberInput mobile_number;

    @WireField(adapter = "com.swiggy.im.v1.RadioInput#ADAPTER", jsonName = "radioButtonInput", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final RadioInput radio_button_input;

    @WireField(adapter = "com.swiggy.im.v1.RecipientType#ADAPTER", jsonName = "recipientType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final RecipientType recipient_type;

    @WireField(adapter = "com.swiggy.im.v1.TextInput#ADAPTER", jsonName = "textInputs", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<TextInput> text_inputs;

    public RecipientOption(RecipientType recipientType, RadioInput radioInput, List list, MobileNumberInput mobileNumberInput, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? RecipientType.RECIPIENT_TYPE_INVALID.INSTANCE : recipientType, (i2 & 2) != 0 ? null : radioInput, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? null : mobileNumberInput, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static RecipientOption a(RecipientOption recipientOption, RadioInput radioInput, List list, MobileNumberInput mobileNumberInput, ByteString byteString) {
        RecipientType recipientType = recipientOption.recipient_type;
        recipientOption.getClass();
        return new RecipientOption(recipientType, radioInput, list, mobileNumberInput, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RecipientOption)) {
            return false;
        }
        RecipientOption recipientOption = (RecipientOption) obj;
        return Intrinsics.e(unknownFields(), recipientOption.unknownFields()) && Intrinsics.e(this.recipient_type, recipientOption.recipient_type) && Intrinsics.e(this.radio_button_input, recipientOption.radio_button_input) && Intrinsics.e(this.text_inputs, recipientOption.text_inputs) && Intrinsics.e(this.mobile_number, recipientOption.mobile_number);
    }

    public final MobileNumberInput getMobile_number() {
        return this.mobile_number;
    }

    public final RadioInput getRadio_button_input() {
        return this.radio_button_input;
    }

    @NotNull
    public final RecipientType getRecipient_type() {
        return this.recipient_type;
    }

    @NotNull
    public final List<TextInput> getText_inputs() {
        return this.text_inputs;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.recipient_type.hashCode() + (unknownFields().hashCode() * 37)) * 37;
        RadioInput radioInput = this.radio_button_input;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode + (radioInput != null ? radioInput.hashCode() : 0)) * 37, 37, this.text_inputs);
        MobileNumberInput mobileNumberInput = this.mobile_number;
        int iHashCode2 = iD + (mobileNumberInput != null ? mobileNumberInput.hashCode() : 0);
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
        arrayList.add("recipient_type=" + this.recipient_type);
        RadioInput radioInput = this.radio_button_input;
        if (radioInput != null) {
            arrayList.add("radio_button_input=" + radioInput);
        }
        if (!this.text_inputs.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("text_inputs=", arrayList, this.text_inputs);
        }
        MobileNumberInput mobileNumberInput = this.mobile_number;
        if (mobileNumberInput != null) {
            arrayList.add("mobile_number=" + mobileNumberInput);
        }
        return CollectionsKt.b0(arrayList, ", ", "RecipientOption{", "}", null, 56);
    }

    public RecipientOption() {
        this(null, null, null, null, null, 31, null);
    }

    public RecipientOption(@NotNull RecipientType recipientType, RadioInput radioInput, @NotNull List<TextInput> list, MobileNumberInput mobileNumberInput, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.recipient_type = recipientType;
        this.radio_button_input = radioInput;
        this.mobile_number = mobileNumberInput;
        this.text_inputs = Internal.immutableCopyOf("text_inputs", list);
    }
}
