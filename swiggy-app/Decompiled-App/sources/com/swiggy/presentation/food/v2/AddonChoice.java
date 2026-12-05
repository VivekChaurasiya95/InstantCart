package com.swiggy.presentation.food.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B¡\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b\n\u0010%R\u001a\u0010\u000b\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b\u000b\u0010%R\u001a\u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b\f\u0010%R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001c\u001a\u0004\b)\u0010\u001eR\u001a\u0010\u0010\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010#\u001a\u0004\b\u0010\u0010%R\u001a\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u001c\u001a\u0004\b*\u0010\u001eR\u001a\u0010\u0013\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010.\u001a\u0004\b/\u00100R\u001a\u0010\u0017\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00101\u001a\u0004\b2\u00103¨\u00064"}, d2 = {"Lcom/swiggy/presentation/food/v2/AddonChoice;", "Lcom/squareup/wire/Message;", "", "", "id", "name", "", "price", "", "in_stock", "is_veg", "is_enabled", "is_selected", "Lcom/swiggy/presentation/food/v2/DishAttribute;", "item_attribute", "social_marker_text", "is_pre_selected", "edgecache_id", "", "has_static_info", "Lcom/swiggy/presentation/food/v2/AddonChoiceStaticInfo;", "info", "Lcom/swiggy/presentation/food/v2/SocialMarkerType;", "social_marker_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;FIIIILcom/swiggy/presentation/food/v2/DishAttribute;Ljava/lang/String;ILjava/lang/String;ZLcom/swiggy/presentation/food/v2/AddonChoiceStaticInfo;Lcom/swiggy/presentation/food/v2/SocialMarkerType;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getName", "F", "getPrice", "()F", "I", "getIn_stock", "()I", "Lcom/swiggy/presentation/food/v2/DishAttribute;", "getItem_attribute", "()Lcom/swiggy/presentation/food/v2/DishAttribute;", "getSocial_marker_text", "getEdgecache_id", "Z", "getHas_static_info", "()Z", "Lcom/swiggy/presentation/food/v2/AddonChoiceStaticInfo;", "getInfo", "()Lcom/swiggy/presentation/food/v2/AddonChoiceStaticInfo;", "Lcom/swiggy/presentation/food/v2/SocialMarkerType;", "getSocial_marker_type", "()Lcom/swiggy/presentation/food/v2/SocialMarkerType;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AddonChoice extends Message {

    @NotNull
    public static final ProtoAdapter<AddonChoice> ADAPTER = new d(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AddonChoice.class), "type.googleapis.com/swiggy.presentation.food.v2.AddonChoice", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "edgecacheId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String edgecache_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hasStaticInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final boolean has_static_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "inStock", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int in_stock;

    @WireField(adapter = "com.swiggy.presentation.food.v2.AddonChoiceStaticInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final AddonChoiceStaticInfo info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "isEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final int is_enabled;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "isPreSelected", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final int is_pre_selected;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "isSelected", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final int is_selected;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "isVeg", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final int is_veg;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DishAttribute#ADAPTER", jsonName = "itemAttribute", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final DishAttribute item_attribute;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final float price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "socialMarkerText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String social_marker_text;

    @WireField(adapter = "com.swiggy.presentation.food.v2.SocialMarkerType#ADAPTER", jsonName = "socialMarkerType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final SocialMarkerType social_marker_type;

    public /* synthetic */ AddonChoice(String str, String str2, float f2, int i2, int i3, int i4, int i5, DishAttribute dishAttribute, String str3, int i6, String str4, boolean z, AddonChoiceStaticInfo addonChoiceStaticInfo, SocialMarkerType socialMarkerType, ByteString byteString, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? "" : str2, (i7 & 4) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i7 & 8) != 0 ? 0 : i2, (i7 & 16) != 0 ? 0 : i3, (i7 & 32) != 0 ? 0 : i4, (i7 & 64) != 0 ? 0 : i5, (i7 & 128) != 0 ? null : dishAttribute, (i7 & 256) != 0 ? "" : str3, (i7 & 512) != 0 ? 0 : i6, (i7 & 1024) == 0 ? str4 : "", (i7 & Barcode.FORMAT_PDF417) == 0 ? z : false, (i7 & 4096) == 0 ? addonChoiceStaticInfo : null, (i7 & 8192) != 0 ? SocialMarkerType.SOCIAL_MARKER_TYPE_INVALID.INSTANCE : socialMarkerType, (i7 & 16384) != 0 ? ByteString.f88811d : byteString);
    }

    public static AddonChoice a(AddonChoice addonChoice, DishAttribute dishAttribute, AddonChoiceStaticInfo addonChoiceStaticInfo, ByteString byteString) {
        String str = addonChoice.id;
        String str2 = addonChoice.name;
        float f2 = addonChoice.price;
        int i2 = addonChoice.in_stock;
        int i3 = addonChoice.is_veg;
        int i4 = addonChoice.is_enabled;
        int i5 = addonChoice.is_selected;
        String str3 = addonChoice.social_marker_text;
        int i6 = addonChoice.is_pre_selected;
        String str4 = addonChoice.edgecache_id;
        boolean z = addonChoice.has_static_info;
        SocialMarkerType socialMarkerType = addonChoice.social_marker_type;
        addonChoice.getClass();
        return new AddonChoice(str, str2, f2, i2, i3, i4, i5, dishAttribute, str3, i6, str4, z, addonChoiceStaticInfo, socialMarkerType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AddonChoice)) {
            return false;
        }
        AddonChoice addonChoice = (AddonChoice) obj;
        return Intrinsics.e(unknownFields(), addonChoice.unknownFields()) && Intrinsics.e(this.id, addonChoice.id) && Intrinsics.e(this.name, addonChoice.name) && this.price == addonChoice.price && this.in_stock == addonChoice.in_stock && this.is_veg == addonChoice.is_veg && this.is_enabled == addonChoice.is_enabled && this.is_selected == addonChoice.is_selected && Intrinsics.e(this.item_attribute, addonChoice.item_attribute) && Intrinsics.e(this.social_marker_text, addonChoice.social_marker_text) && this.is_pre_selected == addonChoice.is_pre_selected && Intrinsics.e(this.edgecache_id, addonChoice.edgecache_id) && this.has_static_info == addonChoice.has_static_info && Intrinsics.e(this.info, addonChoice.info) && Intrinsics.e(this.social_marker_type, addonChoice.social_marker_type);
    }

    @NotNull
    public final String getEdgecache_id() {
        return this.edgecache_id;
    }

    public final boolean getHas_static_info() {
        return this.has_static_info;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final int getIn_stock() {
        return this.in_stock;
    }

    public final AddonChoiceStaticInfo getInfo() {
        return this.info;
    }

    public final DishAttribute getItem_attribute() {
        return this.item_attribute;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final float getPrice() {
        return this.price;
    }

    @NotNull
    public final String getSocial_marker_text() {
        return this.social_marker_text;
    }

    @NotNull
    public final SocialMarkerType getSocial_marker_type() {
        return this.social_marker_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = androidx.camera.camera2.internal.l.b(this.is_selected, androidx.camera.camera2.internal.l.b(this.is_enabled, androidx.camera.camera2.internal.l.b(this.is_veg, androidx.camera.camera2.internal.l.b(this.in_stock, androidx.appcompat.widget.a1.c(this.price, defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.name), 37), 37), 37), 37), 37);
        DishAttribute dishAttribute = this.item_attribute;
        int iC = defpackage.w.c(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.is_pre_selected, defpackage.w.b((iB + (dishAttribute != null ? dishAttribute.hashCode() : 0)) * 37, 37, this.social_marker_text), 37), 37, this.edgecache_id), 37, this.has_static_info);
        AddonChoiceStaticInfo addonChoiceStaticInfo = this.info;
        int iHashCode = this.social_marker_type.hashCode() + ((iC + (addonChoiceStaticInfo != null ? addonChoiceStaticInfo.hashCode() : 0)) * 37);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_enabled, reason: from getter */
    public final int getIs_enabled() {
        return this.is_enabled;
    }

    /* JADX INFO: renamed from: is_pre_selected, reason: from getter */
    public final int getIs_pre_selected() {
        return this.is_pre_selected;
    }

    /* JADX INFO: renamed from: is_selected, reason: from getter */
    public final int getIs_selected() {
        return this.is_selected;
    }

    /* JADX INFO: renamed from: is_veg, reason: from getter */
    public final int getIs_veg() {
        return this.is_veg;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
        com.google.android.gms.internal.ads.a.p("price=", this.price, arrayList);
        com.appsflyer.internal.k.q(this.in_stock, "in_stock=", arrayList);
        com.appsflyer.internal.k.q(this.is_veg, "is_veg=", arrayList);
        com.appsflyer.internal.k.q(this.is_enabled, "is_enabled=", arrayList);
        com.appsflyer.internal.k.q(this.is_selected, "is_selected=", arrayList);
        DishAttribute dishAttribute = this.item_attribute;
        if (dishAttribute != null) {
            arrayList.add("item_attribute=" + dishAttribute);
        }
        com.google.android.gms.internal.ads.a.v("social_marker_text=", Internal.sanitize(this.social_marker_text), arrayList);
        com.appsflyer.internal.k.q(this.is_pre_selected, "is_pre_selected=", arrayList);
        com.google.android.gms.internal.ads.a.v("edgecache_id=", Internal.sanitize(this.edgecache_id), arrayList);
        com.appsflyer.internal.k.y("has_static_info=", arrayList, this.has_static_info);
        AddonChoiceStaticInfo addonChoiceStaticInfo = this.info;
        if (addonChoiceStaticInfo != null) {
            arrayList.add("info=" + addonChoiceStaticInfo);
        }
        arrayList.add("social_marker_type=" + this.social_marker_type);
        return CollectionsKt.b0(arrayList, ", ", "AddonChoice{", "}", null, 56);
    }

    public AddonChoice() {
        this(null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, 0, 0, null, null, 0, null, false, null, null, null, 32767, null);
    }

    public AddonChoice(@NotNull String str, @NotNull String str2, float f2, int i2, int i3, int i4, int i5, DishAttribute dishAttribute, @NotNull String str3, int i6, @NotNull String str4, boolean z, AddonChoiceStaticInfo addonChoiceStaticInfo, @NotNull SocialMarkerType socialMarkerType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.name = str2;
        this.price = f2;
        this.in_stock = i2;
        this.is_veg = i3;
        this.is_enabled = i4;
        this.is_selected = i5;
        this.item_attribute = dishAttribute;
        this.social_marker_text = str3;
        this.is_pre_selected = i6;
        this.edgecache_id = str4;
        this.has_static_info = z;
        this.info = addonChoiceStaticInfo;
        this.social_marker_type = socialMarkerType;
    }
}
