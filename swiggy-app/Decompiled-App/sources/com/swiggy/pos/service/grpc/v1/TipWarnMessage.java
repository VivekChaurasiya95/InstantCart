package com.swiggy.pos.service.grpc.v1;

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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/TipWarnMessage;", "Lcom/squareup/wire/Message;", "", "", "min_tip_head_message", "max_tip_head_message", "min_tip_description", "max_tip_description", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getMin_tip_head_message", "()Ljava/lang/String;", "getMax_tip_head_message", "getMin_tip_description", "getMax_tip_description", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TipWarnMessage extends Message {

    @NotNull
    public static final ProtoAdapter<TipWarnMessage> ADAPTER = new n0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TipWarnMessage.class), "type.googleapis.com/swiggy.pos.service.grpc.v1.TipWarnMessage", Syntax.PROTO_3, null, "swiggy/pos/service/grpc/v1/tipping_info.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "maxTipDescription", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String max_tip_description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "maxTipHeadMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String max_tip_head_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "minTipDescription", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String min_tip_description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "minTipHeadMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String min_tip_head_message;

    public /* synthetic */ TipWarnMessage(String str, String str2, String str3, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static TipWarnMessage a(TipWarnMessage tipWarnMessage, ByteString byteString) {
        String str = tipWarnMessage.min_tip_head_message;
        String str2 = tipWarnMessage.max_tip_head_message;
        String str3 = tipWarnMessage.min_tip_description;
        String str4 = tipWarnMessage.max_tip_description;
        tipWarnMessage.getClass();
        return new TipWarnMessage(str, str2, str3, str4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TipWarnMessage)) {
            return false;
        }
        TipWarnMessage tipWarnMessage = (TipWarnMessage) obj;
        return Intrinsics.e(unknownFields(), tipWarnMessage.unknownFields()) && Intrinsics.e(this.min_tip_head_message, tipWarnMessage.min_tip_head_message) && Intrinsics.e(this.max_tip_head_message, tipWarnMessage.max_tip_head_message) && Intrinsics.e(this.min_tip_description, tipWarnMessage.min_tip_description) && Intrinsics.e(this.max_tip_description, tipWarnMessage.max_tip_description);
    }

    @NotNull
    public final String getMax_tip_description() {
        return this.max_tip_description;
    }

    @NotNull
    public final String getMax_tip_head_message() {
        return this.max_tip_head_message;
    }

    @NotNull
    public final String getMin_tip_description() {
        return this.min_tip_description;
    }

    @NotNull
    public final String getMin_tip_head_message() {
        return this.min_tip_head_message;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.max_tip_description.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.min_tip_head_message), 37, this.max_tip_head_message), 37, this.min_tip_description);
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
        com.google.android.gms.internal.ads.a.v("min_tip_head_message=", Internal.sanitize(this.min_tip_head_message), arrayList);
        com.google.android.gms.internal.ads.a.v("max_tip_head_message=", Internal.sanitize(this.max_tip_head_message), arrayList);
        com.google.android.gms.internal.ads.a.v("min_tip_description=", Internal.sanitize(this.min_tip_description), arrayList);
        com.google.android.gms.internal.ads.a.v("max_tip_description=", Internal.sanitize(this.max_tip_description), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "TipWarnMessage{", "}", null, 56);
    }

    public TipWarnMessage() {
        this(null, null, null, null, null, 31, null);
    }

    public TipWarnMessage(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.min_tip_head_message = str;
        this.max_tip_head_message = str2;
        this.min_tip_description = str3;
        this.max_tip_description = str4;
    }
}
