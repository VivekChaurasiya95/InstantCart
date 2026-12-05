package com.swiggy.presentation.stores.v1;

import androidx.camera.camera2.internal.l;
import com.appsflyer.internal.k;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.logging.MessageValidator;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import defpackage.w;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.digests.Blake2xsDigest;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u00ad\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\"\u0010\u001eR\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b#\u0010\u001eR\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b$\u0010\u001eR\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b%\u0010\u001eR\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b&\u0010\u001eR\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b'\u0010\u001eR\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001c\u001a\u0004\b(\u0010\u001eR\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010)\u001a\u0004\b\u000f\u0010*R\u001a\u0010\u0010\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010)\u001a\u0004\b+\u0010*R\u001a\u0010\u0011\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010)\u001a\u0004\b\u0011\u0010*R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010,\u001a\u0004\b-\u0010.R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010/\u001a\u0004\b0\u00101R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00102\u001a\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/swiggy/presentation/stores/v1/StoreInfo;", "Lcom/squareup/wire/Message;", "", "", "id", "", "store_id", "name", "address", "phone_numbers", in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY, "lat_long", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "image_id", "", "is_partner", "active", "is_verified", "Lcom/swiggy/presentation/stores/v1/StoreDocument;", "store_document", "Lcom/swiggy/presentation/stores/v1/StoreOrderability;", "orderability", "Lcom/swiggy/presentation/stores/v1/DiscountInfo;", "discount_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLcom/swiggy/presentation/stores/v1/StoreDocument;Lcom/swiggy/presentation/stores/v1/StoreOrderability;Lcom/swiggy/presentation/stores/v1/DiscountInfo;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "J", "getStore_id", "()J", "getName", "getAddress", "getPhone_numbers", "getLocality", "getLat_long", "getDescription", "getImage_id", "Z", "()Z", "getActive", "Lcom/swiggy/presentation/stores/v1/StoreDocument;", "getStore_document", "()Lcom/swiggy/presentation/stores/v1/StoreDocument;", "Lcom/swiggy/presentation/stores/v1/StoreOrderability;", "getOrderability", "()Lcom/swiggy/presentation/stores/v1/StoreOrderability;", "Lcom/swiggy/presentation/stores/v1/DiscountInfo;", "getDiscount_info", "()Lcom/swiggy/presentation/stores/v1/DiscountInfo;", "stores"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StoreInfo extends Message {

    @NotNull
    public static final ProtoAdapter<StoreInfo> ADAPTER = new e(FieldEncoding.LENGTH_DELIMITED, q.a(StoreInfo.class), "type.googleapis.com/swiggy.presentation.stores.v1.StoreInfo", Syntax.PROTO_3, null, "swiggy/presentation/stores/v1/store.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final boolean active;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String address;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String description;

    @WireField(adapter = "com.swiggy.presentation.stores.v1.DiscountInfo#ADAPTER", jsonName = "discountInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final DiscountInfo discount_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isPartner", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final boolean is_partner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isVerified", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final boolean is_verified;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "latLong", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String lat_long;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String locality;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String name;

    @WireField(adapter = "com.swiggy.presentation.stores.v1.StoreOrderability#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final StoreOrderability orderability;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "phoneNumbers", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String phone_numbers;

    @WireField(adapter = "com.swiggy.presentation.stores.v1.StoreDocument#ADAPTER", jsonName = "storeDocument", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final StoreDocument store_document;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "storeId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final long store_id;

    public /* synthetic */ StoreInfo(String str, long j2, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, boolean z2, boolean z3, StoreDocument storeDocument, StoreOrderability storeOrderability, DiscountInfo discountInfo, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0L : j2, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? "" : str5, (i2 & 64) != 0 ? "" : str6, (i2 & 128) != 0 ? "" : str7, (i2 & 256) == 0 ? str8 : "", (i2 & 512) != 0 ? false : z, (i2 & 1024) != 0 ? false : z2, (i2 & Barcode.FORMAT_PDF417) == 0 ? z3 : false, (i2 & 4096) != 0 ? null : storeDocument, (i2 & 8192) != 0 ? null : storeOrderability, (i2 & 16384) != 0 ? null : discountInfo, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? ByteString.f88811d : byteString);
    }

    public static StoreInfo a(StoreInfo storeInfo, StoreDocument storeDocument, StoreOrderability storeOrderability, DiscountInfo discountInfo, ByteString byteString) {
        String str = storeInfo.id;
        long j2 = storeInfo.store_id;
        String str2 = storeInfo.name;
        String str3 = storeInfo.address;
        String str4 = storeInfo.phone_numbers;
        String str5 = storeInfo.locality;
        String str6 = storeInfo.lat_long;
        String str7 = storeInfo.description;
        String str8 = storeInfo.image_id;
        boolean z = storeInfo.is_partner;
        boolean z2 = storeInfo.active;
        boolean z3 = storeInfo.is_verified;
        storeInfo.getClass();
        return new StoreInfo(str, j2, str2, str3, str4, str5, str6, str7, str8, z, z2, z3, storeDocument, storeOrderability, discountInfo, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StoreInfo)) {
            return false;
        }
        StoreInfo storeInfo = (StoreInfo) obj;
        return Intrinsics.e(unknownFields(), storeInfo.unknownFields()) && Intrinsics.e(this.id, storeInfo.id) && this.store_id == storeInfo.store_id && Intrinsics.e(this.name, storeInfo.name) && Intrinsics.e(this.address, storeInfo.address) && Intrinsics.e(this.phone_numbers, storeInfo.phone_numbers) && Intrinsics.e(this.locality, storeInfo.locality) && Intrinsics.e(this.lat_long, storeInfo.lat_long) && Intrinsics.e(this.description, storeInfo.description) && Intrinsics.e(this.image_id, storeInfo.image_id) && this.is_partner == storeInfo.is_partner && this.active == storeInfo.active && this.is_verified == storeInfo.is_verified && Intrinsics.e(this.store_document, storeInfo.store_document) && Intrinsics.e(this.orderability, storeInfo.orderability) && Intrinsics.e(this.discount_info, storeInfo.discount_info);
    }

    public final boolean getActive() {
        return this.active;
    }

    @NotNull
    public final String getAddress() {
        return this.address;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final DiscountInfo getDiscount_info() {
        return this.discount_info;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    @NotNull
    public final String getLat_long() {
        return this.lat_long;
    }

    @NotNull
    public final String getLocality() {
        return this.locality;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final StoreOrderability getOrderability() {
        return this.orderability;
    }

    @NotNull
    public final String getPhone_numbers() {
        return this.phone_numbers;
    }

    public final StoreDocument getStore_document() {
        return this.store_document;
    }

    public final long getStore_id() {
        return this.store_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iC = w.c(w.c(w.c(w.b(w.b(w.b(w.b(w.b(w.b(w.b(l.c(w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.store_id), 37, this.name), 37, this.address), 37, this.phone_numbers), 37, this.locality), 37, this.lat_long), 37, this.description), 37, this.image_id), 37, this.is_partner), 37, this.active), 37, this.is_verified);
        StoreDocument storeDocument = this.store_document;
        int iHashCode = (iC + (storeDocument != null ? storeDocument.hashCode() : 0)) * 37;
        StoreOrderability storeOrderability = this.orderability;
        int iHashCode2 = (iHashCode + (storeOrderability != null ? storeOrderability.hashCode() : 0)) * 37;
        DiscountInfo discountInfo = this.discount_info;
        int iHashCode3 = iHashCode2 + (discountInfo != null ? discountInfo.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    /* JADX INFO: renamed from: is_partner, reason: from getter */
    public final boolean getIs_partner() {
        return this.is_partner;
    }

    /* JADX INFO: renamed from: is_verified, reason: from getter */
    public final boolean getIs_verified() {
        return this.is_verified;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.google.android.gms.internal.ads.a.o(this.store_id, "store_id=", arrayList);
        com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
        com.google.android.gms.internal.ads.a.v("address=", Internal.sanitize(this.address), arrayList);
        com.google.android.gms.internal.ads.a.v("phone_numbers=", Internal.sanitize(this.phone_numbers), arrayList);
        com.google.android.gms.internal.ads.a.v("locality=", Internal.sanitize(this.locality), arrayList);
        com.google.android.gms.internal.ads.a.v("lat_long=", Internal.sanitize(this.lat_long), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        k.y("is_partner=", arrayList, this.is_partner);
        k.y("active=", arrayList, this.active);
        k.y("is_verified=", arrayList, this.is_verified);
        StoreDocument storeDocument = this.store_document;
        if (storeDocument != null) {
            arrayList.add("store_document=" + storeDocument);
        }
        StoreOrderability storeOrderability = this.orderability;
        if (storeOrderability != null) {
            arrayList.add("orderability=" + storeOrderability);
        }
        DiscountInfo discountInfo = this.discount_info;
        if (discountInfo != null) {
            arrayList.add("discount_info=" + discountInfo);
        }
        return CollectionsKt.b0(arrayList, ", ", "StoreInfo{", "}", null, 56);
    }

    public StoreInfo() {
        this(null, 0L, null, null, null, null, null, null, null, false, false, false, null, null, null, null, Blake2xsDigest.UNKNOWN_DIGEST_LENGTH, null);
    }

    public StoreInfo(@NotNull String str, long j2, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, boolean z, boolean z2, boolean z3, StoreDocument storeDocument, StoreOrderability storeOrderability, DiscountInfo discountInfo, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.store_id = j2;
        this.name = str2;
        this.address = str3;
        this.phone_numbers = str4;
        this.locality = str5;
        this.lat_long = str6;
        this.description = str7;
        this.image_id = str8;
        this.is_partner = z;
        this.active = z2;
        this.is_verified = z3;
        this.store_document = storeDocument;
        this.orderability = storeOrderability;
        this.discount_info = discountInfo;
    }
}
