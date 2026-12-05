package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B]\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0011\u001a\u0004\b\u001a\u0010\u0013R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/swiggy/im/v1/OfferHalfCard;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "subtitle", "coupon_code", "offer_image_id", "", "show_copy_button", "tnc_title", "", "tnc", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getCoupon_code", "getOffer_image_id", "Z", "getShow_copy_button", "()Z", "getTnc_title", "Ljava/util/List;", "getTnc", "()Ljava/util/List;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferHalfCard extends Message {

    @NotNull
    public static final ProtoAdapter<OfferHalfCard> ADAPTER = new i3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OfferHalfCard.class), "type.googleapis.com/swiggy.im.v1.OfferHalfCard", Syntax.PROTO_3, null, "swiggy/im/v1/offer_half_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "couponCode", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String coupon_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String offer_image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showCopyButton", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final boolean show_copy_button;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 6, tag = 7)
    @NotNull
    private final List<String> tnc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "tncTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String tnc_title;

    public OfferHalfCard(String str, String str2, String str3, String str4, boolean z, String str5, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? EmptyList.f87280a : list, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static OfferHalfCard a(OfferHalfCard offerHalfCard, ByteString byteString) {
        String str = offerHalfCard.title;
        String str2 = offerHalfCard.subtitle;
        String str3 = offerHalfCard.coupon_code;
        String str4 = offerHalfCard.offer_image_id;
        boolean z = offerHalfCard.show_copy_button;
        String str5 = offerHalfCard.tnc_title;
        List<String> list = offerHalfCard.tnc;
        offerHalfCard.getClass();
        return new OfferHalfCard(str, str2, str3, str4, z, str5, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OfferHalfCard)) {
            return false;
        }
        OfferHalfCard offerHalfCard = (OfferHalfCard) obj;
        return Intrinsics.e(unknownFields(), offerHalfCard.unknownFields()) && Intrinsics.e(this.title, offerHalfCard.title) && Intrinsics.e(this.subtitle, offerHalfCard.subtitle) && Intrinsics.e(this.coupon_code, offerHalfCard.coupon_code) && Intrinsics.e(this.offer_image_id, offerHalfCard.offer_image_id) && this.show_copy_button == offerHalfCard.show_copy_button && Intrinsics.e(this.tnc_title, offerHalfCard.tnc_title) && Intrinsics.e(this.tnc, offerHalfCard.tnc);
    }

    @NotNull
    public final String getCoupon_code() {
        return this.coupon_code;
    }

    @NotNull
    public final String getOffer_image_id() {
        return this.offer_image_id;
    }

    public final boolean getShow_copy_button() {
        return this.show_copy_button;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final List<String> getTnc() {
        return this.tnc;
    }

    @NotNull
    public final String getTnc_title() {
        return this.tnc_title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.tnc.hashCode() + defpackage.w.b(defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.subtitle), 37, this.coupon_code), 37, this.offer_image_id), 37, this.show_copy_button), 37, this.tnc_title);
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
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        com.google.android.gms.internal.ads.a.v("coupon_code=", Internal.sanitize(this.coupon_code), arrayList);
        com.google.android.gms.internal.ads.a.v("offer_image_id=", Internal.sanitize(this.offer_image_id), arrayList);
        com.appsflyer.internal.k.y("show_copy_button=", arrayList, this.show_copy_button);
        com.google.android.gms.internal.ads.a.v("tnc_title=", Internal.sanitize(this.tnc_title), arrayList);
        if (!this.tnc.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("tnc=", Internal.sanitize(this.tnc), arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "OfferHalfCard{", "}", null, 56);
    }

    public OfferHalfCard() {
        this(null, null, null, null, false, null, null, null, 255, null);
    }

    public OfferHalfCard(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, @NotNull String str5, @NotNull List<String> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.subtitle = str2;
        this.coupon_code = str3;
        this.offer_image_id = str4;
        this.show_copy_button = z;
        this.tnc_title = str5;
        this.tnc = Internal.immutableCopyOf("tnc", list);
    }
}
