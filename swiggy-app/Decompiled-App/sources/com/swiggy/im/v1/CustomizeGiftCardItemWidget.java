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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/swiggy/im/v1/CustomizeGiftCardItemWidget;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/im/v1/ThemeSelector;", "theme_selector", "", "Lcom/swiggy/im/v1/RecipientOption;", "recipient_options", "Lcom/swiggy/im/v1/GiftCardMessage;", "message", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/im/v1/ThemeSelector;Ljava/util/List;Lcom/swiggy/im/v1/GiftCardMessage;Lokio/ByteString;)V", "Lcom/swiggy/im/v1/ThemeSelector;", "getTheme_selector", "()Lcom/swiggy/im/v1/ThemeSelector;", "Lcom/swiggy/im/v1/GiftCardMessage;", "getMessage", "()Lcom/swiggy/im/v1/GiftCardMessage;", "Ljava/util/List;", "getRecipient_options", "()Ljava/util/List;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CustomizeGiftCardItemWidget extends Message {

    @NotNull
    public static final ProtoAdapter<CustomizeGiftCardItemWidget> ADAPTER = new z(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CustomizeGiftCardItemWidget.class), "type.googleapis.com/swiggy.im.v1.CustomizeGiftCardItemWidget", Syntax.PROTO_3, null, "swiggy/im/v1/customize_item_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.im.v1.GiftCardMessage#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final GiftCardMessage message;

    @WireField(adapter = "com.swiggy.im.v1.RecipientOption#ADAPTER", jsonName = "recipientOptions", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<RecipientOption> recipient_options;

    @WireField(adapter = "com.swiggy.im.v1.ThemeSelector#ADAPTER", jsonName = "themeSelector", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final ThemeSelector theme_selector;

    public CustomizeGiftCardItemWidget(ThemeSelector themeSelector, List list, GiftCardMessage giftCardMessage, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : themeSelector, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? null : giftCardMessage, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CustomizeGiftCardItemWidget)) {
            return false;
        }
        CustomizeGiftCardItemWidget customizeGiftCardItemWidget = (CustomizeGiftCardItemWidget) obj;
        return Intrinsics.e(unknownFields(), customizeGiftCardItemWidget.unknownFields()) && Intrinsics.e(this.theme_selector, customizeGiftCardItemWidget.theme_selector) && Intrinsics.e(this.recipient_options, customizeGiftCardItemWidget.recipient_options) && Intrinsics.e(this.message, customizeGiftCardItemWidget.message);
    }

    public final GiftCardMessage getMessage() {
        return this.message;
    }

    @NotNull
    public final List<RecipientOption> getRecipient_options() {
        return this.recipient_options;
    }

    public final ThemeSelector getTheme_selector() {
        return this.theme_selector;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        ThemeSelector themeSelector = this.theme_selector;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode + (themeSelector != null ? themeSelector.hashCode() : 0)) * 37, 37, this.recipient_options);
        GiftCardMessage giftCardMessage = this.message;
        int iHashCode2 = iD + (giftCardMessage != null ? giftCardMessage.hashCode() : 0);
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
        ThemeSelector themeSelector = this.theme_selector;
        if (themeSelector != null) {
            arrayList.add("theme_selector=" + themeSelector);
        }
        if (!this.recipient_options.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("recipient_options=", arrayList, this.recipient_options);
        }
        GiftCardMessage giftCardMessage = this.message;
        if (giftCardMessage != null) {
            arrayList.add("message=" + giftCardMessage);
        }
        return CollectionsKt.b0(arrayList, ", ", "CustomizeGiftCardItemWidget{", "}", null, 56);
    }

    public CustomizeGiftCardItemWidget(ThemeSelector themeSelector, @NotNull List<RecipientOption> list, GiftCardMessage giftCardMessage, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.theme_selector = themeSelector;
        this.message = giftCardMessage;
        this.recipient_options = Internal.immutableCopyOf("recipient_options", list);
    }

    public CustomizeGiftCardItemWidget() {
        this(null, null, null, null, 15, null);
    }
}
