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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/ThankYouCard;", "Lcom/squareup/wire/Message;", "", "", "lottie_id", "head_message", "long_message", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getLottie_id", "()Ljava/lang/String;", "getHead_message", "getLong_message", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ThankYouCard extends Message {

    @NotNull
    public static final ProtoAdapter<ThankYouCard> ADAPTER = new i0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ThankYouCard.class), "type.googleapis.com/swiggy.pos.service.grpc.v1.ThankYouCard", Syntax.PROTO_3, null, "swiggy/pos/service/grpc/v1/tipping_info.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "headMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String head_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "longMessage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String long_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lottieId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String lottie_id;

    public /* synthetic */ ThankYouCard(String str, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static ThankYouCard a(ThankYouCard thankYouCard, ByteString byteString) {
        String str = thankYouCard.lottie_id;
        String str2 = thankYouCard.head_message;
        String str3 = thankYouCard.long_message;
        thankYouCard.getClass();
        return new ThankYouCard(str, str2, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ThankYouCard)) {
            return false;
        }
        ThankYouCard thankYouCard = (ThankYouCard) obj;
        return Intrinsics.e(unknownFields(), thankYouCard.unknownFields()) && Intrinsics.e(this.lottie_id, thankYouCard.lottie_id) && Intrinsics.e(this.head_message, thankYouCard.head_message) && Intrinsics.e(this.long_message, thankYouCard.long_message);
    }

    @NotNull
    public final String getHead_message() {
        return this.head_message;
    }

    @NotNull
    public final String getLong_message() {
        return this.long_message;
    }

    @NotNull
    public final String getLottie_id() {
        return this.lottie_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.long_message.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.lottie_id), 37, this.head_message);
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
        com.google.android.gms.internal.ads.a.v("lottie_id=", Internal.sanitize(this.lottie_id), arrayList);
        com.google.android.gms.internal.ads.a.v("head_message=", Internal.sanitize(this.head_message), arrayList);
        com.google.android.gms.internal.ads.a.v("long_message=", Internal.sanitize(this.long_message), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "ThankYouCard{", "}", null, 56);
    }

    public ThankYouCard() {
        this(null, null, null, null, 15, null);
    }

    public ThankYouCard(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.lottie_id = str;
        this.head_message = str2;
        this.long_message = str3;
    }
}
