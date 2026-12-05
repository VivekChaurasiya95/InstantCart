package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OfferTagInfo;", "Lcom/squareup/wire/Message;", "", "", "offer_tag", "text_color", "background_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getOffer_tag", "()Ljava/lang/String;", "getText_color", "getBackground_color", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferTagInfo extends Message {

    @NotNull
    public static final ProtoAdapter<OfferTagInfo> ADAPTER = new ig(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OfferTagInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.OfferTagInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/coupons.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerTag", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String offer_tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String text_color;

    public /* synthetic */ OfferTagInfo(String str, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static OfferTagInfo a(OfferTagInfo offerTagInfo, ByteString byteString) {
        String str = offerTagInfo.offer_tag;
        String str2 = offerTagInfo.text_color;
        String str3 = offerTagInfo.background_color;
        offerTagInfo.getClass();
        return new OfferTagInfo(str, str2, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OfferTagInfo)) {
            return false;
        }
        OfferTagInfo offerTagInfo = (OfferTagInfo) obj;
        return Intrinsics.e(unknownFields(), offerTagInfo.unknownFields()) && Intrinsics.e(this.offer_tag, offerTagInfo.offer_tag) && Intrinsics.e(this.text_color, offerTagInfo.text_color) && Intrinsics.e(this.background_color, offerTagInfo.background_color);
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    @NotNull
    public final String getOffer_tag() {
        return this.offer_tag;
    }

    @NotNull
    public final String getText_color() {
        return this.text_color;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.background_color.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.offer_tag), 37, this.text_color);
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
        com.google.android.gms.internal.ads.a.v("offer_tag=", Internal.sanitize(this.offer_tag), arrayList);
        com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "OfferTagInfo{", "}", null, 56);
    }

    public OfferTagInfo() {
        this(null, null, null, null, 15, null);
    }

    public OfferTagInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.offer_tag = str;
        this.text_color = str2;
        this.background_color = str3;
    }
}
