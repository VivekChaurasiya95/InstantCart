package com.swiggy.presentation.food.v2;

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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/PopUpMessage;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/TextMessage;", "primary_message", "secondary_message", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/TextMessage;Lcom/swiggy/presentation/food/v2/TextMessage;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/TextMessage;", "getPrimary_message", "()Lcom/swiggy/presentation/food/v2/TextMessage;", "getSecondary_message", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PopUpMessage extends Message {

    @NotNull
    public static final ProtoAdapter<PopUpMessage> ADAPTER = new q8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PopUpMessage.class), "type.googleapis.com/swiggy.presentation.food.v2.PopUpMessage", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/popup_message.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.TextMessage#ADAPTER", jsonName = "primaryMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TextMessage primary_message;

    @WireField(adapter = "com.swiggy.presentation.food.v2.TextMessage#ADAPTER", jsonName = "secondaryMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final TextMessage secondary_message;

    public /* synthetic */ PopUpMessage(TextMessage textMessage, TextMessage textMessage2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textMessage, (i2 & 2) != 0 ? null : textMessage2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PopUpMessage)) {
            return false;
        }
        PopUpMessage popUpMessage = (PopUpMessage) obj;
        return Intrinsics.e(unknownFields(), popUpMessage.unknownFields()) && Intrinsics.e(this.primary_message, popUpMessage.primary_message) && Intrinsics.e(this.secondary_message, popUpMessage.secondary_message);
    }

    public final TextMessage getPrimary_message() {
        return this.primary_message;
    }

    public final TextMessage getSecondary_message() {
        return this.secondary_message;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        TextMessage textMessage = this.primary_message;
        int iHashCode2 = (iHashCode + (textMessage != null ? textMessage.hashCode() : 0)) * 37;
        TextMessage textMessage2 = this.secondary_message;
        int iHashCode3 = iHashCode2 + (textMessage2 != null ? textMessage2.hashCode() : 0);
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
        TextMessage textMessage = this.primary_message;
        if (textMessage != null) {
            arrayList.add("primary_message=" + textMessage);
        }
        TextMessage textMessage2 = this.secondary_message;
        if (textMessage2 != null) {
            arrayList.add("secondary_message=" + textMessage2);
        }
        return CollectionsKt.b0(arrayList, ", ", "PopUpMessage{", "}", null, 56);
    }

    public PopUpMessage() {
        this(null, null, null, 7, null);
    }

    public PopUpMessage(TextMessage textMessage, TextMessage textMessage2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.primary_message = textMessage;
        this.secondary_message = textMessage2;
    }
}
