package com.swiggy.presentation.food.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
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
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B·\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b(\u0010!R\u001a\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b)\u0010'R\u001a\u0010\u000b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b\u000b\u0010'R\u001a\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010%\u001a\u0004\b\f\u0010'R\u001a\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010%\u001a\u0004\b\r\u0010'R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010*\u001a\u0004\b+\u0010,R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010-\u001a\u0004\b.\u0010/R\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001f\u001a\u0004\b0\u0010!R\u001a\u0010\u0013\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010%\u001a\u0004\b\u0013\u0010'R\u001a\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u001f\u001a\u0004\b1\u0010!R\u001a\u0010\u0016\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00102\u001a\u0004\b3\u00104R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u00105\u001a\u0004\b6\u00107R\u001a\u0010\u001a\u001a\u00020\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u00108\u001a\u0004\b9\u0010:¨\u0006;"}, d2 = {"Lcom/swiggy/presentation/food/v2/VariantVariation;", "Lcom/squareup/wire/Message;", "", "", "name", "", "price", "", "default", "id", "in_stock", "is_veg", "is_enabled", "is_selected", "Lcom/swiggy/presentation/food/v2/DishAttribute;", "item_attribute", "Lcom/swiggy/presentation/food/v2/VariantIdentifier;", "dependant_variation", "social_marker_text", "is_pre_selected", "edgecache_id", "", "has_static_info", "Lcom/swiggy/presentation/food/v2/VariantVariationStaticInfo;", "info", "Lcom/swiggy/presentation/food/v2/SocialMarkerType;", "social_marker_type", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;FILjava/lang/String;IIIILcom/swiggy/presentation/food/v2/DishAttribute;Lcom/swiggy/presentation/food/v2/VariantIdentifier;Ljava/lang/String;ILjava/lang/String;ZLcom/swiggy/presentation/food/v2/VariantVariationStaticInfo;Lcom/swiggy/presentation/food/v2/SocialMarkerType;Lokio/ByteString;)V", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "F", "getPrice", "()F", "I", "getDefault", "()I", "getId", "getIn_stock", "Lcom/swiggy/presentation/food/v2/DishAttribute;", "getItem_attribute", "()Lcom/swiggy/presentation/food/v2/DishAttribute;", "Lcom/swiggy/presentation/food/v2/VariantIdentifier;", "getDependant_variation", "()Lcom/swiggy/presentation/food/v2/VariantIdentifier;", "getSocial_marker_text", "getEdgecache_id", "Z", "getHas_static_info", "()Z", "Lcom/swiggy/presentation/food/v2/VariantVariationStaticInfo;", "getInfo", "()Lcom/swiggy/presentation/food/v2/VariantVariationStaticInfo;", "Lcom/swiggy/presentation/food/v2/SocialMarkerType;", "getSocial_marker_type", "()Lcom/swiggy/presentation/food/v2/SocialMarkerType;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class VariantVariation extends Message {

    @NotNull
    public static final ProtoAdapter<VariantVariation> ADAPTER = new td(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(VariantVariation.class), "type.googleapis.com/swiggy.presentation.food.v2.VariantVariation", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int default;

    @WireField(adapter = "com.swiggy.presentation.food.v2.VariantIdentifier#ADAPTER", jsonName = "dependantVariation", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final VariantIdentifier dependant_variation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "edgecacheId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final String edgecache_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hasStaticInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final boolean has_static_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "inStock", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final int in_stock;

    @WireField(adapter = "com.swiggy.presentation.food.v2.VariantVariationStaticInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final VariantVariationStaticInfo info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "isEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final int is_enabled;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "isPreSelected", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final int is_pre_selected;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "isSelected", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final int is_selected;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "isVeg", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final int is_veg;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DishAttribute#ADAPTER", jsonName = "itemAttribute", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final DishAttribute item_attribute;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final float price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "socialMarkerText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String social_marker_text;

    @WireField(adapter = "com.swiggy.presentation.food.v2.SocialMarkerType#ADAPTER", jsonName = "socialMarkerType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    @NotNull
    private final SocialMarkerType social_marker_type;

    public /* synthetic */ VariantVariation(String str, float f2, int i2, String str2, int i3, int i4, int i5, int i6, DishAttribute dishAttribute, VariantIdentifier variantIdentifier, String str3, int i7, String str4, boolean z, VariantVariationStaticInfo variantVariationStaticInfo, SocialMarkerType socialMarkerType, ByteString byteString, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? "" : str, (i8 & 2) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i8 & 4) != 0 ? 0 : i2, (i8 & 8) != 0 ? "" : str2, (i8 & 16) != 0 ? 0 : i3, (i8 & 32) != 0 ? 0 : i4, (i8 & 64) != 0 ? 0 : i5, (i8 & 128) != 0 ? 0 : i6, (i8 & 256) != 0 ? null : dishAttribute, (i8 & 512) != 0 ? null : variantIdentifier, (i8 & 1024) != 0 ? "" : str3, (i8 & Barcode.FORMAT_PDF417) != 0 ? 0 : i7, (i8 & 4096) == 0 ? str4 : "", (i8 & 8192) != 0 ? false : z, (i8 & 16384) != 0 ? null : variantVariationStaticInfo, (i8 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? SocialMarkerType.SOCIAL_MARKER_TYPE_INVALID.INSTANCE : socialMarkerType, (i8 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? ByteString.f88811d : byteString);
    }

    public static VariantVariation a(VariantVariation variantVariation, DishAttribute dishAttribute, VariantIdentifier variantIdentifier, VariantVariationStaticInfo variantVariationStaticInfo, ByteString byteString) {
        String str = variantVariation.name;
        float f2 = variantVariation.price;
        int i2 = variantVariation.default;
        String str2 = variantVariation.id;
        int i3 = variantVariation.in_stock;
        int i4 = variantVariation.is_veg;
        int i5 = variantVariation.is_enabled;
        int i6 = variantVariation.is_selected;
        String str3 = variantVariation.social_marker_text;
        int i7 = variantVariation.is_pre_selected;
        String str4 = variantVariation.edgecache_id;
        boolean z = variantVariation.has_static_info;
        SocialMarkerType socialMarkerType = variantVariation.social_marker_type;
        variantVariation.getClass();
        return new VariantVariation(str, f2, i2, str2, i3, i4, i5, i6, dishAttribute, variantIdentifier, str3, i7, str4, z, variantVariationStaticInfo, socialMarkerType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VariantVariation)) {
            return false;
        }
        VariantVariation variantVariation = (VariantVariation) obj;
        return Intrinsics.e(unknownFields(), variantVariation.unknownFields()) && Intrinsics.e(this.name, variantVariation.name) && this.price == variantVariation.price && this.default == variantVariation.default && Intrinsics.e(this.id, variantVariation.id) && this.in_stock == variantVariation.in_stock && this.is_veg == variantVariation.is_veg && this.is_enabled == variantVariation.is_enabled && this.is_selected == variantVariation.is_selected && Intrinsics.e(this.item_attribute, variantVariation.item_attribute) && Intrinsics.e(this.dependant_variation, variantVariation.dependant_variation) && Intrinsics.e(this.social_marker_text, variantVariation.social_marker_text) && this.is_pre_selected == variantVariation.is_pre_selected && Intrinsics.e(this.edgecache_id, variantVariation.edgecache_id) && this.has_static_info == variantVariation.has_static_info && Intrinsics.e(this.info, variantVariation.info) && Intrinsics.e(this.social_marker_type, variantVariation.social_marker_type);
    }

    public final int getDefault() {
        return this.default;
    }

    public final VariantIdentifier getDependant_variation() {
        return this.dependant_variation;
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

    public final VariantVariationStaticInfo getInfo() {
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
        int iB = androidx.camera.camera2.internal.l.b(this.is_selected, androidx.camera.camera2.internal.l.b(this.is_enabled, androidx.camera.camera2.internal.l.b(this.is_veg, androidx.camera.camera2.internal.l.b(this.in_stock, defpackage.w.b(androidx.camera.camera2.internal.l.b(this.default, androidx.appcompat.widget.a1.c(this.price, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.name), 37), 37), 37, this.id), 37), 37), 37), 37);
        DishAttribute dishAttribute = this.item_attribute;
        int iHashCode = (iB + (dishAttribute != null ? dishAttribute.hashCode() : 0)) * 37;
        VariantIdentifier variantIdentifier = this.dependant_variation;
        int iC = defpackage.w.c(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.is_pre_selected, defpackage.w.b((iHashCode + (variantIdentifier != null ? variantIdentifier.hashCode() : 0)) * 37, 37, this.social_marker_text), 37), 37, this.edgecache_id), 37, this.has_static_info);
        VariantVariationStaticInfo variantVariationStaticInfo = this.info;
        int iHashCode2 = this.social_marker_type.hashCode() + ((iC + (variantVariationStaticInfo != null ? variantVariationStaticInfo.hashCode() : 0)) * 37);
        this.hashCode = iHashCode2;
        return iHashCode2;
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
        com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
        com.google.android.gms.internal.ads.a.p("price=", this.price, arrayList);
        com.appsflyer.internal.k.q(this.default, "default=", arrayList);
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        com.appsflyer.internal.k.q(this.in_stock, "in_stock=", arrayList);
        com.appsflyer.internal.k.q(this.is_veg, "is_veg=", arrayList);
        com.appsflyer.internal.k.q(this.is_enabled, "is_enabled=", arrayList);
        com.appsflyer.internal.k.q(this.is_selected, "is_selected=", arrayList);
        DishAttribute dishAttribute = this.item_attribute;
        if (dishAttribute != null) {
            arrayList.add("item_attribute=" + dishAttribute);
        }
        VariantIdentifier variantIdentifier = this.dependant_variation;
        if (variantIdentifier != null) {
            arrayList.add("dependant_variation=" + variantIdentifier);
        }
        com.google.android.gms.internal.ads.a.v("social_marker_text=", Internal.sanitize(this.social_marker_text), arrayList);
        com.appsflyer.internal.k.q(this.is_pre_selected, "is_pre_selected=", arrayList);
        com.google.android.gms.internal.ads.a.v("edgecache_id=", Internal.sanitize(this.edgecache_id), arrayList);
        com.appsflyer.internal.k.y("has_static_info=", arrayList, this.has_static_info);
        VariantVariationStaticInfo variantVariationStaticInfo = this.info;
        if (variantVariationStaticInfo != null) {
            arrayList.add("info=" + variantVariationStaticInfo);
        }
        arrayList.add("social_marker_type=" + this.social_marker_type);
        return CollectionsKt.b0(arrayList, ", ", "VariantVariation{", "}", null, 56);
    }

    public VariantVariation() {
        this(null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, null, 0, 0, 0, 0, null, null, null, 0, null, false, null, null, null, 131071, null);
    }

    public VariantVariation(@NotNull String str, float f2, int i2, @NotNull String str2, int i3, int i4, int i5, int i6, DishAttribute dishAttribute, VariantIdentifier variantIdentifier, @NotNull String str3, int i7, @NotNull String str4, boolean z, VariantVariationStaticInfo variantVariationStaticInfo, @NotNull SocialMarkerType socialMarkerType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.name = str;
        this.price = f2;
        this.default = i2;
        this.id = str2;
        this.in_stock = i3;
        this.is_veg = i4;
        this.is_enabled = i5;
        this.is_selected = i6;
        this.item_attribute = dishAttribute;
        this.dependant_variation = variantIdentifier;
        this.social_marker_text = str3;
        this.is_pre_selected = i7;
        this.edgecache_id = str4;
        this.has_static_info = z;
        this.info = variantVariationStaticInfo;
        this.social_marker_type = socialMarkerType;
    }
}
