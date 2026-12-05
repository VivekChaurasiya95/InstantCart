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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0007\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/swiggy/im/v1/GiftCardMessage;", "Lcom/squareup/wire/Message;", "", "", "max_length", "", "show_shuffle", "is_optional", "Lokio/ByteString;", "unknownFields", "<init>", "(IZZLokio/ByteString;)V", "I", "getMax_length", "()I", "Z", "getShow_shuffle", "()Z", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GiftCardMessage extends Message {

    @NotNull
    public static final ProtoAdapter<GiftCardMessage> ADAPTER = new s0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GiftCardMessage.class), "type.googleapis.com/swiggy.im.v1.GiftCardMessage", Syntax.PROTO_3, null, "swiggy/im/v1/customize_item_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isOptional", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean is_optional;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxLength", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int max_length;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showShuffle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final boolean show_shuffle;

    public /* synthetic */ GiftCardMessage(int i2, boolean z, boolean z2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? false : z, (i3 & 4) != 0 ? false : z2, (i3 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static GiftCardMessage a(GiftCardMessage giftCardMessage, ByteString byteString) {
        int i2 = giftCardMessage.max_length;
        boolean z = giftCardMessage.show_shuffle;
        boolean z2 = giftCardMessage.is_optional;
        giftCardMessage.getClass();
        return new GiftCardMessage(i2, z, z2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GiftCardMessage)) {
            return false;
        }
        GiftCardMessage giftCardMessage = (GiftCardMessage) obj;
        return Intrinsics.e(unknownFields(), giftCardMessage.unknownFields()) && this.max_length == giftCardMessage.max_length && this.show_shuffle == giftCardMessage.show_shuffle && this.is_optional == giftCardMessage.is_optional;
    }

    public final int getMax_length() {
        return this.max_length;
    }

    public final boolean getShow_shuffle() {
        return this.show_shuffle;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Boolean.hashCode(this.is_optional) + defpackage.w.c(androidx.camera.camera2.internal.l.b(this.max_length, unknownFields().hashCode() * 37, 37), 37, this.show_shuffle);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_optional, reason: from getter */
    public final boolean getIs_optional() {
        return this.is_optional;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.appsflyer.internal.k.q(this.max_length, "max_length=", arrayList);
        com.appsflyer.internal.k.y("show_shuffle=", arrayList, this.show_shuffle);
        com.appsflyer.internal.k.y("is_optional=", arrayList, this.is_optional);
        return CollectionsKt.b0(arrayList, ", ", "GiftCardMessage{", "}", null, 56);
    }

    public GiftCardMessage() {
        this(0, false, false, null, 15, null);
    }

    public GiftCardMessage(int i2, boolean z, boolean z2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.max_length = i2;
        this.show_shuffle = z;
        this.is_optional = z2;
    }
}
