package com.swiggy.gandalf.widgets.v2;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bc\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010\u0013\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR \u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u0013\u0012\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001b\u0010\u0015R \u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\b\u0010\u0013\u0012\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001d\u0010\u0015R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\r\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\"\u001a\u0004\b%\u0010$R\u001a\u0010\u000e\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b&\u0010$¨\u0006'"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Price;", "Lcom/squareup/wire/Message;", "", "", "mrp", "", FirebaseAnalytics.Param.CURRENCY, "store_price", "offer_price", "Lcom/swiggy/gandalf/widgets/v2/OfferApplied;", PaymentConstants.OFFER_APPLIED, "", "mrp_double", "store_price_double", "offer_price_double", "Lokio/ByteString;", "unknownFields", "<init>", "(ILjava/lang/String;IILcom/swiggy/gandalf/widgets/v2/OfferApplied;DDDLokio/ByteString;)V", "I", "getMrp", "()I", "getMrp$annotations", "()V", "Ljava/lang/String;", "getCurrency", "()Ljava/lang/String;", "getStore_price", "getStore_price$annotations", "getOffer_price", "getOffer_price$annotations", "Lcom/swiggy/gandalf/widgets/v2/OfferApplied;", "getOffer_applied", "()Lcom/swiggy/gandalf/widgets/v2/OfferApplied;", "D", "getMrp_double", "()D", "getStore_price_double", "getOffer_price_double", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Price extends Message {

    @NotNull
    public static final ProtoAdapter<Price> ADAPTER = new oi(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Price.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Price", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/mart_menu_item.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String currency;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int mrp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", jsonName = "mrpDouble", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final double mrp_double;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.OfferApplied#ADAPTER", jsonName = "offerApplied", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final OfferApplied offer_applied;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "offerPrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int offer_price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", jsonName = "offerPriceDouble", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final double offer_price_double;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "storePrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int store_price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", jsonName = "storePriceDouble", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final double store_price_double;

    public /* synthetic */ Price(int i2, String str, int i3, int i4, OfferApplied offerApplied, double d2, double d3, double d4, ByteString byteString, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i2, (i5 & 2) != 0 ? "" : str, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) == 0 ? i4 : 0, (i5 & 16) != 0 ? null : offerApplied, (i5 & 32) != 0 ? 0.0d : d2, (i5 & 64) != 0 ? 0.0d : d3, (i5 & 128) == 0 ? d4 : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, (i5 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static Price a(Price price, OfferApplied offerApplied, ByteString byteString) {
        int i2 = price.mrp;
        String str = price.currency;
        int i3 = price.store_price;
        int i4 = price.offer_price;
        double d2 = price.mrp_double;
        double d3 = price.store_price_double;
        double d4 = price.offer_price_double;
        price.getClass();
        return new Price(i2, str, i3, i4, offerApplied, d2, d3, d4, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getMrp$annotations() {
    }

    @kotlin.d
    public static /* synthetic */ void getOffer_price$annotations() {
    }

    @kotlin.d
    public static /* synthetic */ void getStore_price$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Price)) {
            return false;
        }
        Price price = (Price) obj;
        return Intrinsics.e(unknownFields(), price.unknownFields()) && this.mrp == price.mrp && Intrinsics.e(this.currency, price.currency) && this.store_price == price.store_price && this.offer_price == price.offer_price && Intrinsics.e(this.offer_applied, price.offer_applied) && this.mrp_double == price.mrp_double && this.store_price_double == price.store_price_double && this.offer_price_double == price.offer_price_double;
    }

    @NotNull
    public final String getCurrency() {
        return this.currency;
    }

    public final int getMrp() {
        return this.mrp;
    }

    public final double getMrp_double() {
        return this.mrp_double;
    }

    public final OfferApplied getOffer_applied() {
        return this.offer_applied;
    }

    public final int getOffer_price() {
        return this.offer_price;
    }

    public final double getOffer_price_double() {
        return this.offer_price_double;
    }

    public final int getStore_price() {
        return this.store_price;
    }

    public final double getStore_price_double() {
        return this.store_price_double;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = androidx.camera.camera2.internal.l.b(this.offer_price, androidx.camera.camera2.internal.l.b(this.store_price, defpackage.w.b(androidx.camera.camera2.internal.l.b(this.mrp, unknownFields().hashCode() * 37, 37), 37, this.currency), 37), 37);
        OfferApplied offerApplied = this.offer_applied;
        int iHashCode = Double.hashCode(this.offer_price_double) + androidx.appcompat.widget.a1.b(this.store_price_double, androidx.appcompat.widget.a1.b(this.mrp_double, (iB + (offerApplied != null ? offerApplied.hashCode() : 0)) * 37, 37), 37);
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
        com.appsflyer.internal.k.q(this.mrp, "mrp=", arrayList);
        com.google.android.gms.internal.ads.a.v("currency=", Internal.sanitize(this.currency), arrayList);
        com.appsflyer.internal.k.q(this.store_price, "store_price=", arrayList);
        com.appsflyer.internal.k.q(this.offer_price, "offer_price=", arrayList);
        OfferApplied offerApplied = this.offer_applied;
        if (offerApplied != null) {
            arrayList.add("offer_applied=" + offerApplied);
        }
        com.appsflyer.internal.k.t("mrp_double=", this.mrp_double, arrayList);
        com.appsflyer.internal.k.t("store_price_double=", this.store_price_double, arrayList);
        com.appsflyer.internal.k.t("offer_price_double=", this.offer_price_double, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Price{", "}", null, 56);
    }

    public Price() {
        this(0, null, 0, 0, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, 511, null);
    }

    public Price(int i2, @NotNull String str, int i3, int i4, OfferApplied offerApplied, double d2, double d3, double d4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.mrp = i2;
        this.currency = str;
        this.store_price = i3;
        this.offer_price = i4;
        this.offer_applied = offerApplied;
        this.mrp_double = d2;
        this.store_price_double = d3;
        this.offer_price_double = d4;
    }
}
