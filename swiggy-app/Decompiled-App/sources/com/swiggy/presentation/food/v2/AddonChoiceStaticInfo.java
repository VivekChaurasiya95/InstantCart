package com.swiggy.presentation.food.v2;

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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bc\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\n\u0010\u001cR\u001a\u0010\u000b\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u000b\u0010\u001cR\u001a\u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\f\u0010\u001cR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/swiggy/presentation/food/v2/AddonChoiceStaticInfo;", "Lcom/squareup/wire/Message;", "", "", "id", "name", "", "price", "", "in_stock", "is_veg", "is_enabled", "is_selected", "Lcom/swiggy/presentation/food/v2/DishAttribute;", "item_attribute", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;FIIIILcom/swiggy/presentation/food/v2/DishAttribute;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getName", "F", "getPrice", "()F", "I", "getIn_stock", "()I", "Lcom/swiggy/presentation/food/v2/DishAttribute;", "getItem_attribute", "()Lcom/swiggy/presentation/food/v2/DishAttribute;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AddonChoiceStaticInfo extends Message {

    @NotNull
    public static final ProtoAdapter<AddonChoiceStaticInfo> ADAPTER = new e(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AddonChoiceStaticInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.AddonChoiceStaticInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "inStock", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int in_stock;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "isEnabled", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final int is_enabled;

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

    public /* synthetic */ AddonChoiceStaticInfo(String str, String str2, float f2, int i2, int i3, int i4, int i5, DishAttribute dishAttribute, ByteString byteString, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? "" : str, (i6 & 2) != 0 ? "" : str2, (i6 & 4) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i6 & 8) != 0 ? 0 : i2, (i6 & 16) != 0 ? 0 : i3, (i6 & 32) != 0 ? 0 : i4, (i6 & 64) != 0 ? 0 : i5, (i6 & 128) != 0 ? null : dishAttribute, (i6 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static AddonChoiceStaticInfo a(AddonChoiceStaticInfo addonChoiceStaticInfo, DishAttribute dishAttribute, ByteString byteString) {
        String str = addonChoiceStaticInfo.id;
        String str2 = addonChoiceStaticInfo.name;
        float f2 = addonChoiceStaticInfo.price;
        int i2 = addonChoiceStaticInfo.in_stock;
        int i3 = addonChoiceStaticInfo.is_veg;
        int i4 = addonChoiceStaticInfo.is_enabled;
        int i5 = addonChoiceStaticInfo.is_selected;
        addonChoiceStaticInfo.getClass();
        return new AddonChoiceStaticInfo(str, str2, f2, i2, i3, i4, i5, dishAttribute, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AddonChoiceStaticInfo)) {
            return false;
        }
        AddonChoiceStaticInfo addonChoiceStaticInfo = (AddonChoiceStaticInfo) obj;
        return Intrinsics.e(unknownFields(), addonChoiceStaticInfo.unknownFields()) && Intrinsics.e(this.id, addonChoiceStaticInfo.id) && Intrinsics.e(this.name, addonChoiceStaticInfo.name) && this.price == addonChoiceStaticInfo.price && this.in_stock == addonChoiceStaticInfo.in_stock && this.is_veg == addonChoiceStaticInfo.is_veg && this.is_enabled == addonChoiceStaticInfo.is_enabled && this.is_selected == addonChoiceStaticInfo.is_selected && Intrinsics.e(this.item_attribute, addonChoiceStaticInfo.item_attribute);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final int getIn_stock() {
        return this.in_stock;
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

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = androidx.camera.camera2.internal.l.b(this.is_selected, androidx.camera.camera2.internal.l.b(this.is_enabled, androidx.camera.camera2.internal.l.b(this.is_veg, androidx.camera.camera2.internal.l.b(this.in_stock, androidx.appcompat.widget.a1.c(this.price, defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.name), 37), 37), 37), 37), 37);
        DishAttribute dishAttribute = this.item_attribute;
        int iHashCode = iB + (dishAttribute != null ? dishAttribute.hashCode() : 0);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_enabled, reason: from getter */
    public final int getIs_enabled() {
        return this.is_enabled;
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
        return CollectionsKt.b0(arrayList, ", ", "AddonChoiceStaticInfo{", "}", null, 56);
    }

    public AddonChoiceStaticInfo() {
        this(null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, 0, 0, null, null, 511, null);
    }

    public AddonChoiceStaticInfo(@NotNull String str, @NotNull String str2, float f2, int i2, int i3, int i4, int i5, DishAttribute dishAttribute, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.name = str2;
        this.price = f2;
        this.in_stock = i2;
        this.is_veg = i3;
        this.is_enabled = i4;
        this.is_selected = i5;
        this.item_attribute = dishAttribute;
    }
}
