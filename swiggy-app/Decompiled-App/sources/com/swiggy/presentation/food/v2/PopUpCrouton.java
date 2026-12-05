package com.swiggy.presentation.food.v2;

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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\r\u0012\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/swiggy/presentation/food/v2/PopUpCrouton;", "Lcom/squareup/wire/Message;", "", "", "message", "Lcom/swiggy/presentation/food/v2/OrderabilityCommunication;", "orderability_communication", "Lcom/swiggy/presentation/food/v2/PopUpMessage;", "pop_up_message", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/presentation/food/v2/OrderabilityCommunication;Lcom/swiggy/presentation/food/v2/PopUpMessage;Lokio/ByteString;)V", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "getMessage$annotations", "()V", "Lcom/swiggy/presentation/food/v2/OrderabilityCommunication;", "getOrderability_communication", "()Lcom/swiggy/presentation/food/v2/OrderabilityCommunication;", "Lcom/swiggy/presentation/food/v2/PopUpMessage;", "getPop_up_message", "()Lcom/swiggy/presentation/food/v2/PopUpMessage;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PopUpCrouton extends Message {

    @NotNull
    public static final ProtoAdapter<PopUpCrouton> ADAPTER = new p8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PopUpCrouton.class), "type.googleapis.com/swiggy.presentation.food.v2.PopUpCrouton", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/popup_crouton.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String message;

    @WireField(adapter = "com.swiggy.presentation.food.v2.OrderabilityCommunication#ADAPTER", jsonName = "orderabilityCommunication", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final OrderabilityCommunication orderability_communication;

    @WireField(adapter = "com.swiggy.presentation.food.v2.PopUpMessage#ADAPTER", jsonName = "popUpMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final PopUpMessage pop_up_message;

    public /* synthetic */ PopUpCrouton(String str, OrderabilityCommunication orderabilityCommunication, PopUpMessage popUpMessage, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : orderabilityCommunication, (i2 & 4) != 0 ? null : popUpMessage, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static PopUpCrouton a(PopUpCrouton popUpCrouton, OrderabilityCommunication orderabilityCommunication, PopUpMessage popUpMessage, ByteString byteString) {
        String str = popUpCrouton.message;
        popUpCrouton.getClass();
        return new PopUpCrouton(str, orderabilityCommunication, popUpMessage, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getMessage$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PopUpCrouton)) {
            return false;
        }
        PopUpCrouton popUpCrouton = (PopUpCrouton) obj;
        return Intrinsics.e(unknownFields(), popUpCrouton.unknownFields()) && Intrinsics.e(this.message, popUpCrouton.message) && Intrinsics.e(this.orderability_communication, popUpCrouton.orderability_communication) && Intrinsics.e(this.pop_up_message, popUpCrouton.pop_up_message);
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final OrderabilityCommunication getOrderability_communication() {
        return this.orderability_communication;
    }

    public final PopUpMessage getPop_up_message() {
        return this.pop_up_message;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.message);
        OrderabilityCommunication orderabilityCommunication = this.orderability_communication;
        int iHashCode = (iB + (orderabilityCommunication != null ? orderabilityCommunication.hashCode() : 0)) * 37;
        PopUpMessage popUpMessage = this.pop_up_message;
        int iHashCode2 = iHashCode + (popUpMessage != null ? popUpMessage.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("message=", Internal.sanitize(this.message), arrayList);
        OrderabilityCommunication orderabilityCommunication = this.orderability_communication;
        if (orderabilityCommunication != null) {
            arrayList.add("orderability_communication=" + orderabilityCommunication);
        }
        PopUpMessage popUpMessage = this.pop_up_message;
        if (popUpMessage != null) {
            arrayList.add("pop_up_message=" + popUpMessage);
        }
        return CollectionsKt.b0(arrayList, ", ", "PopUpCrouton{", "}", null, 56);
    }

    public PopUpCrouton() {
        this(null, null, null, null, 15, null);
    }

    public PopUpCrouton(@NotNull String str, OrderabilityCommunication orderabilityCommunication, PopUpMessage popUpMessage, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.message = str;
        this.orderability_communication = orderabilityCommunication;
        this.pop_up_message = popUpMessage;
    }
}
