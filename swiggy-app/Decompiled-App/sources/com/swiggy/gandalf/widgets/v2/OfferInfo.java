package com.swiggy.gandalf.widgets.v2;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b*\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BÛ\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\u0014\b\u0002\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b'\u0010&R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b(\u0010&R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b-\u0010.R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010/\u001a\u0004\b0\u00101R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00102\u001a\u0004\b3\u00104R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00105\u001a\u0004\b6\u00107R\u001a\u0010\u0012\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00108\u001a\u0004\b\u0012\u00109R\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010$\u001a\u0004\b:\u0010&R\u001a\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010$\u001a\u0004\b;\u0010&R\u001a\u0010\u0018\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010$\u001a\u0004\b<\u0010&R\u001a\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010$\u001a\u0004\b=\u0010&R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010>\u001a\u0004\b?\u0010@R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010A\u001a\u0004\bB\u0010CR \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010D\u001a\u0004\bE\u0010FR&\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010G\u001a\u0004\bH\u0010I¨\u0006J"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OfferInfo;", "Lcom/squareup/wire/Message;", "", "", "type", EntityTileTextContainer.TITLE, "subtitle", "Lcom/swiggy/gandalf/widgets/v2/OfferTermsAndConditions;", "tnc", "Lcom/swiggy/gandalf/widgets/v2/OfferDetails;", "offer_details", "Lcom/swiggy/gandalf/widgets/v2/InventoryDetails;", "inventory_details", "Lcom/swiggy/gandalf/widgets/v2/OfferCoupon;", FirebaseAnalytics.Param.COUPON, "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "", "is_super", "offer_id", "", "Lcom/swiggy/gandalf/widgets/v2/Tags;", "tags", "expiry_text", "expiry_text_color", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lcom/swiggy/gandalf/widgets/v2/IncludedItems;", "inclusions", "", "availability", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/OfferTermsAndConditions;Lcom/swiggy/gandalf/widgets/v2/OfferDetails;Lcom/swiggy/gandalf/widgets/v2/InventoryDetails;Lcom/swiggy/gandalf/widgets/v2/OfferCoupon;Lcom/swiggy/gandalf/widgets/v2/Cta;ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/IncludedItems;Ljava/util/Map;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "getTitle", "getSubtitle", "Lcom/swiggy/gandalf/widgets/v2/OfferTermsAndConditions;", "getTnc", "()Lcom/swiggy/gandalf/widgets/v2/OfferTermsAndConditions;", "Lcom/swiggy/gandalf/widgets/v2/OfferDetails;", "getOffer_details", "()Lcom/swiggy/gandalf/widgets/v2/OfferDetails;", "Lcom/swiggy/gandalf/widgets/v2/InventoryDetails;", "getInventory_details", "()Lcom/swiggy/gandalf/widgets/v2/InventoryDetails;", "Lcom/swiggy/gandalf/widgets/v2/OfferCoupon;", "getCoupon", "()Lcom/swiggy/gandalf/widgets/v2/OfferCoupon;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Z", "()Z", "getOffer_id", "getExpiry_text", "getExpiry_text_color", "getDescription", "Lcom/swiggy/gandalf/widgets/v2/IncludedItems;", "getInclusions", "()Lcom/swiggy/gandalf/widgets/v2/IncludedItems;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/util/List;", "getTags", "()Ljava/util/List;", "Ljava/util/Map;", "getAvailability", "()Ljava/util/Map;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferInfo extends Message {

    @NotNull
    public static final ProtoAdapter<OfferInfo> ADAPTER = new hg(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OfferInfo.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 15, tag = 16)
    @NotNull
    private final Map<String, String> availability;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.OfferCoupon#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final OfferCoupon coupon;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Cta cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "expiryText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String expiry_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "expiryTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final String expiry_text_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.IncludedItems#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final IncludedItems inclusions;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.InventoryDetails#ADAPTER", jsonName = "inventoryDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final InventoryDetails inventory_details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isSuper", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final boolean is_super;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.OfferDetails#ADAPTER", jsonName = "offerDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final OfferDetails offer_details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "offerId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String offer_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Tags#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 10, tag = 11)
    @NotNull
    private final List<Tags> tags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.OfferTermsAndConditions#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final OfferTermsAndConditions tnc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String type;

    public OfferInfo(String str, String str2, String str3, OfferTermsAndConditions offerTermsAndConditions, OfferDetails offerDetails, InventoryDetails inventoryDetails, OfferCoupon offerCoupon, Cta cta, boolean z, String str4, List list, String str5, String str6, String str7, IncludedItems includedItems, Map map, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : offerTermsAndConditions, (i2 & 16) != 0 ? null : offerDetails, (i2 & 32) != 0 ? null : inventoryDetails, (i2 & 64) != 0 ? null : offerCoupon, (i2 & 128) != 0 ? null : cta, (i2 & 256) != 0 ? false : z, (i2 & 512) != 0 ? "" : str4, (i2 & 1024) != 0 ? EmptyList.f87280a : list, (i2 & Barcode.FORMAT_PDF417) != 0 ? "" : str5, (i2 & 4096) != 0 ? "" : str6, (i2 & 8192) == 0 ? str7 : "", (i2 & 16384) != 0 ? null : includedItems, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? kotlin.collections.p0.c() : map, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : analytics, (i2 & 131072) != 0 ? ByteString.f88811d : byteString);
    }

    public static OfferInfo a(OfferInfo offerInfo, OfferTermsAndConditions offerTermsAndConditions, OfferDetails offerDetails, InventoryDetails inventoryDetails, OfferCoupon offerCoupon, Cta cta, List list, IncludedItems includedItems, Analytics analytics, ByteString byteString) {
        String str = offerInfo.type;
        String str2 = offerInfo.title;
        String str3 = offerInfo.subtitle;
        boolean z = offerInfo.is_super;
        String str4 = offerInfo.offer_id;
        String str5 = offerInfo.expiry_text;
        String str6 = offerInfo.expiry_text_color;
        String str7 = offerInfo.description;
        Map<String, String> map = offerInfo.availability;
        offerInfo.getClass();
        return new OfferInfo(str, str2, str3, offerTermsAndConditions, offerDetails, inventoryDetails, offerCoupon, cta, z, str4, list, str5, str6, str7, includedItems, map, analytics, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OfferInfo)) {
            return false;
        }
        OfferInfo offerInfo = (OfferInfo) obj;
        return Intrinsics.e(unknownFields(), offerInfo.unknownFields()) && Intrinsics.e(this.type, offerInfo.type) && Intrinsics.e(this.title, offerInfo.title) && Intrinsics.e(this.subtitle, offerInfo.subtitle) && Intrinsics.e(this.tnc, offerInfo.tnc) && Intrinsics.e(this.offer_details, offerInfo.offer_details) && Intrinsics.e(this.inventory_details, offerInfo.inventory_details) && Intrinsics.e(this.coupon, offerInfo.coupon) && Intrinsics.e(this.cta, offerInfo.cta) && this.is_super == offerInfo.is_super && Intrinsics.e(this.offer_id, offerInfo.offer_id) && Intrinsics.e(this.tags, offerInfo.tags) && Intrinsics.e(this.expiry_text, offerInfo.expiry_text) && Intrinsics.e(this.expiry_text_color, offerInfo.expiry_text_color) && Intrinsics.e(this.description, offerInfo.description) && Intrinsics.e(this.inclusions, offerInfo.inclusions) && Intrinsics.e(this.availability, offerInfo.availability) && Intrinsics.e(this.analytics, offerInfo.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final Map<String, String> getAvailability() {
        return this.availability;
    }

    public final OfferCoupon getCoupon() {
        return this.coupon;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getExpiry_text() {
        return this.expiry_text;
    }

    @NotNull
    public final String getExpiry_text_color() {
        return this.expiry_text_color;
    }

    public final IncludedItems getInclusions() {
        return this.inclusions;
    }

    public final InventoryDetails getInventory_details() {
        return this.inventory_details;
    }

    public final OfferDetails getOffer_details() {
        return this.offer_details;
    }

    @NotNull
    public final String getOffer_id() {
        return this.offer_id;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final List<Tags> getTags() {
        return this.tags;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final OfferTermsAndConditions getTnc() {
        return this.tnc;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.type), 37, this.title), 37, this.subtitle);
        OfferTermsAndConditions offerTermsAndConditions = this.tnc;
        int iHashCode = (iB + (offerTermsAndConditions != null ? offerTermsAndConditions.hashCode() : 0)) * 37;
        OfferDetails offerDetails = this.offer_details;
        int iHashCode2 = (iHashCode + (offerDetails != null ? offerDetails.hashCode() : 0)) * 37;
        InventoryDetails inventoryDetails = this.inventory_details;
        int iHashCode3 = (iHashCode2 + (inventoryDetails != null ? inventoryDetails.hashCode() : 0)) * 37;
        OfferCoupon offerCoupon = this.coupon;
        int iHashCode4 = (iHashCode3 + (offerCoupon != null ? offerCoupon.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iB2 = defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.c((iHashCode4 + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.is_super), 37, this.offer_id), 37, this.tags), 37, this.expiry_text), 37, this.expiry_text_color), 37, this.description);
        IncludedItems includedItems = this.inclusions;
        int iD = androidx.activity.a.d(this.availability, (iB2 + (includedItems != null ? includedItems.hashCode() : 0)) * 37, 37);
        Analytics analytics = this.analytics;
        int iHashCode5 = iD + (analytics != null ? analytics.hashCode() : 0);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    /* JADX INFO: renamed from: is_super, reason: from getter */
    public final boolean getIs_super() {
        return this.is_super;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("type=", Internal.sanitize(this.type), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        OfferTermsAndConditions offerTermsAndConditions = this.tnc;
        if (offerTermsAndConditions != null) {
            arrayList.add("tnc=" + offerTermsAndConditions);
        }
        OfferDetails offerDetails = this.offer_details;
        if (offerDetails != null) {
            arrayList.add("offer_details=" + offerDetails);
        }
        InventoryDetails inventoryDetails = this.inventory_details;
        if (inventoryDetails != null) {
            arrayList.add("inventory_details=" + inventoryDetails);
        }
        OfferCoupon offerCoupon = this.coupon;
        if (offerCoupon != null) {
            arrayList.add("coupon=" + offerCoupon);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.appsflyer.internal.k.y("is_super=", arrayList, this.is_super);
        com.google.android.gms.internal.ads.a.v("offer_id=", Internal.sanitize(this.offer_id), arrayList);
        if (!this.tags.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("tags=", arrayList, this.tags);
        }
        com.google.android.gms.internal.ads.a.v("expiry_text=", Internal.sanitize(this.expiry_text), arrayList);
        com.google.android.gms.internal.ads.a.v("expiry_text_color=", Internal.sanitize(this.expiry_text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        IncludedItems includedItems = this.inclusions;
        if (includedItems != null) {
            arrayList.add("inclusions=" + includedItems);
        }
        if (!this.availability.isEmpty()) {
            com.swiggy.assure.v1.x0.A("availability=", this.availability, arrayList);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "OfferInfo{", "}", null, 56);
    }

    public OfferInfo() {
        this(null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, null, null, 262143, null);
    }

    public OfferInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, OfferTermsAndConditions offerTermsAndConditions, OfferDetails offerDetails, InventoryDetails inventoryDetails, OfferCoupon offerCoupon, Cta cta, boolean z, @NotNull String str4, @NotNull List<Tags> list, @NotNull String str5, @NotNull String str6, @NotNull String str7, IncludedItems includedItems, @NotNull Map<String, String> map, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = str;
        this.title = str2;
        this.subtitle = str3;
        this.tnc = offerTermsAndConditions;
        this.offer_details = offerDetails;
        this.inventory_details = inventoryDetails;
        this.coupon = offerCoupon;
        this.cta = cta;
        this.is_super = z;
        this.offer_id = str4;
        this.expiry_text = str5;
        this.expiry_text_color = str6;
        this.description = str7;
        this.inclusions = includedItems;
        this.analytics = analytics;
        this.tags = Internal.immutableCopyOf("tags", list);
        this.availability = Internal.immutableCopyOf("availability", map);
    }
}
