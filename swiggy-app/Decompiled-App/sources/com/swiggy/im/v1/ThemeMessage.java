package com.swiggy.im.v1;

import com.google.firebase.messaging.Constants;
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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/im/v1/ThemeMessage;", "Lcom/squareup/wire/Message;", "", "", Constants.MessagePayloadKeys.MSGID_SERVER, "body_text", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getMessage_id", "()Ljava/lang/String;", "getBody_text", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ThemeMessage extends Message {

    @NotNull
    public static final ProtoAdapter<ThemeMessage> ADAPTER = new o5(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ThemeMessage.class), "type.googleapis.com/swiggy.im.v1.ThemeMessage", Syntax.PROTO_3, null, "swiggy/im/v1/customize_item_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "bodyText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String body_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "messageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String message_id;

    public /* synthetic */ ThemeMessage(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static ThemeMessage a(ThemeMessage themeMessage, ByteString byteString) {
        String str = themeMessage.message_id;
        String str2 = themeMessage.body_text;
        themeMessage.getClass();
        return new ThemeMessage(str, str2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ThemeMessage)) {
            return false;
        }
        ThemeMessage themeMessage = (ThemeMessage) obj;
        return Intrinsics.e(unknownFields(), themeMessage.unknownFields()) && Intrinsics.e(this.message_id, themeMessage.message_id) && Intrinsics.e(this.body_text, themeMessage.body_text);
    }

    @NotNull
    public final String getBody_text() {
        return this.body_text;
    }

    @NotNull
    public final String getMessage_id() {
        return this.message_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.body_text.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.message_id);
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
        com.google.android.gms.internal.ads.a.v("message_id=", Internal.sanitize(this.message_id), arrayList);
        com.google.android.gms.internal.ads.a.v("body_text=", Internal.sanitize(this.body_text), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "ThemeMessage{", "}", null, 56);
    }

    public ThemeMessage() {
        this(null, null, null, 7, null);
    }

    public ThemeMessage(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.message_id = str;
        this.body_text = str2;
    }
}
