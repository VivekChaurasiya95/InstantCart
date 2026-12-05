package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Ba\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/swiggy/presentation/food/v2/OrderabilityCommunication;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/TextMessage;", EntityTileTextContainer.TITLE, "sub_title", "message", "Lcom/swiggy/presentation/food/v2/CustomIcon;", "custom_icon", "", "show_raining_nudge", "disable_interaction", "Lcom/swiggy/presentation/food/v2/CommsStyling;", "comms_styling", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/TextMessage;Lcom/swiggy/presentation/food/v2/TextMessage;Lcom/swiggy/presentation/food/v2/TextMessage;Lcom/swiggy/presentation/food/v2/CustomIcon;ZZLcom/swiggy/presentation/food/v2/CommsStyling;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/TextMessage;", "getTitle", "()Lcom/swiggy/presentation/food/v2/TextMessage;", "getSub_title", "getMessage", "Lcom/swiggy/presentation/food/v2/CustomIcon;", "getCustom_icon", "()Lcom/swiggy/presentation/food/v2/CustomIcon;", "Z", "getShow_raining_nudge", "()Z", "getDisable_interaction", "Lcom/swiggy/presentation/food/v2/CommsStyling;", "getComms_styling", "()Lcom/swiggy/presentation/food/v2/CommsStyling;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OrderabilityCommunication extends Message {

    @NotNull
    public static final ProtoAdapter<OrderabilityCommunication> ADAPTER = new h8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OrderabilityCommunication.class), "type.googleapis.com/swiggy.presentation.food.v2.OrderabilityCommunication", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/communications.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.CommsStyling#ADAPTER", jsonName = "commsStyling", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final CommsStyling comms_styling;

    @WireField(adapter = "com.swiggy.presentation.food.v2.CustomIcon#ADAPTER", jsonName = "customIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final CustomIcon custom_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "disableInteraction", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final boolean disable_interaction;

    @WireField(adapter = "com.swiggy.presentation.food.v2.TextMessage#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final TextMessage message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showRainingNudge", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final boolean show_raining_nudge;

    @WireField(adapter = "com.swiggy.presentation.food.v2.TextMessage#ADAPTER", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final TextMessage sub_title;

    @WireField(adapter = "com.swiggy.presentation.food.v2.TextMessage#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TextMessage title;

    public /* synthetic */ OrderabilityCommunication(TextMessage textMessage, TextMessage textMessage2, TextMessage textMessage3, CustomIcon customIcon, boolean z, boolean z2, CommsStyling commsStyling, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textMessage, (i2 & 2) != 0 ? null : textMessage2, (i2 & 4) != 0 ? null : textMessage3, (i2 & 8) != 0 ? null : customIcon, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? false : z2, (i2 & 64) != 0 ? null : commsStyling, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static OrderabilityCommunication a(OrderabilityCommunication orderabilityCommunication, TextMessage textMessage, TextMessage textMessage2, TextMessage textMessage3, CustomIcon customIcon, CommsStyling commsStyling, ByteString byteString) {
        boolean z = orderabilityCommunication.show_raining_nudge;
        boolean z2 = orderabilityCommunication.disable_interaction;
        orderabilityCommunication.getClass();
        return new OrderabilityCommunication(textMessage, textMessage2, textMessage3, customIcon, z, z2, commsStyling, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OrderabilityCommunication)) {
            return false;
        }
        OrderabilityCommunication orderabilityCommunication = (OrderabilityCommunication) obj;
        return Intrinsics.e(unknownFields(), orderabilityCommunication.unknownFields()) && Intrinsics.e(this.title, orderabilityCommunication.title) && Intrinsics.e(this.sub_title, orderabilityCommunication.sub_title) && Intrinsics.e(this.message, orderabilityCommunication.message) && Intrinsics.e(this.custom_icon, orderabilityCommunication.custom_icon) && this.show_raining_nudge == orderabilityCommunication.show_raining_nudge && this.disable_interaction == orderabilityCommunication.disable_interaction && Intrinsics.e(this.comms_styling, orderabilityCommunication.comms_styling);
    }

    public final CommsStyling getComms_styling() {
        return this.comms_styling;
    }

    public final CustomIcon getCustom_icon() {
        return this.custom_icon;
    }

    public final boolean getDisable_interaction() {
        return this.disable_interaction;
    }

    public final TextMessage getMessage() {
        return this.message;
    }

    public final boolean getShow_raining_nudge() {
        return this.show_raining_nudge;
    }

    public final TextMessage getSub_title() {
        return this.sub_title;
    }

    public final TextMessage getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        TextMessage textMessage = this.title;
        int iHashCode2 = (iHashCode + (textMessage != null ? textMessage.hashCode() : 0)) * 37;
        TextMessage textMessage2 = this.sub_title;
        int iHashCode3 = (iHashCode2 + (textMessage2 != null ? textMessage2.hashCode() : 0)) * 37;
        TextMessage textMessage3 = this.message;
        int iHashCode4 = (iHashCode3 + (textMessage3 != null ? textMessage3.hashCode() : 0)) * 37;
        CustomIcon customIcon = this.custom_icon;
        int iC = defpackage.w.c(defpackage.w.c((iHashCode4 + (customIcon != null ? customIcon.hashCode() : 0)) * 37, 37, this.show_raining_nudge), 37, this.disable_interaction);
        CommsStyling commsStyling = this.comms_styling;
        int iHashCode5 = iC + (commsStyling != null ? commsStyling.hashCode() : 0);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        TextMessage textMessage = this.title;
        if (textMessage != null) {
            arrayList.add("title=" + textMessage);
        }
        TextMessage textMessage2 = this.sub_title;
        if (textMessage2 != null) {
            arrayList.add("sub_title=" + textMessage2);
        }
        TextMessage textMessage3 = this.message;
        if (textMessage3 != null) {
            arrayList.add("message=" + textMessage3);
        }
        CustomIcon customIcon = this.custom_icon;
        if (customIcon != null) {
            arrayList.add("custom_icon=" + customIcon);
        }
        com.appsflyer.internal.k.y("show_raining_nudge=", arrayList, this.show_raining_nudge);
        com.appsflyer.internal.k.y("disable_interaction=", arrayList, this.disable_interaction);
        CommsStyling commsStyling = this.comms_styling;
        if (commsStyling != null) {
            arrayList.add("comms_styling=" + commsStyling);
        }
        return CollectionsKt.b0(arrayList, ", ", "OrderabilityCommunication{", "}", null, 56);
    }

    public OrderabilityCommunication() {
        this(null, null, null, null, false, false, null, null, 255, null);
    }

    public OrderabilityCommunication(TextMessage textMessage, TextMessage textMessage2, TextMessage textMessage3, CustomIcon customIcon, boolean z, boolean z2, CommsStyling commsStyling, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = textMessage;
        this.sub_title = textMessage2;
        this.message = textMessage3;
        this.custom_icon = customIcon;
        this.show_raining_nudge = z;
        this.disable_interaction = z2;
        this.comms_styling = commsStyling;
    }
}
