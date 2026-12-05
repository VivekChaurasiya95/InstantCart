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
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OfferApplied;", "Lcom/squareup/wire/Message;", "", "", "offer_id", "listing_description", "product_description", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getOffer_id", "()Ljava/lang/String;", "getListing_description", "getProduct_description", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferApplied extends Message {

    @NotNull
    public static final ProtoAdapter<OfferApplied> ADAPTER = new eg(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OfferApplied.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.OfferApplied", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/mart_menu_item.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "listingDescription", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String listing_description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String offer_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "productDescription", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String product_description;

    public /* synthetic */ OfferApplied(String str, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static OfferApplied a(OfferApplied offerApplied, ByteString byteString) {
        String str = offerApplied.offer_id;
        String str2 = offerApplied.listing_description;
        String str3 = offerApplied.product_description;
        offerApplied.getClass();
        return new OfferApplied(str, str2, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OfferApplied)) {
            return false;
        }
        OfferApplied offerApplied = (OfferApplied) obj;
        return Intrinsics.e(unknownFields(), offerApplied.unknownFields()) && Intrinsics.e(this.offer_id, offerApplied.offer_id) && Intrinsics.e(this.listing_description, offerApplied.listing_description) && Intrinsics.e(this.product_description, offerApplied.product_description);
    }

    @NotNull
    public final String getListing_description() {
        return this.listing_description;
    }

    @NotNull
    public final String getOffer_id() {
        return this.offer_id;
    }

    @NotNull
    public final String getProduct_description() {
        return this.product_description;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.product_description.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.offer_id), 37, this.listing_description);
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
        com.google.android.gms.internal.ads.a.v("offer_id=", Internal.sanitize(this.offer_id), arrayList);
        com.google.android.gms.internal.ads.a.v("listing_description=", Internal.sanitize(this.listing_description), arrayList);
        com.google.android.gms.internal.ads.a.v("product_description=", Internal.sanitize(this.product_description), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "OfferApplied{", "}", null, 56);
    }

    public OfferApplied() {
        this(null, null, null, null, 15, null);
    }

    public OfferApplied(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.offer_id = str;
        this.listing_description = str2;
        this.product_description = str3;
    }
}
