package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B×\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\n\u0012\b\b\u0002\u0010\u0011\u001a\u00020\n\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b%\u0010!R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b&\u0010!R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b'\u0010!R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b+\u0010!R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b,\u0010!R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b-\u0010!R\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b.\u0010!R\u001a\u0010\u0010\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010(\u001a\u0004\b\u0010\u0010*R\u001a\u0010\u0011\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010(\u001a\u0004\b/\u0010*R\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001f\u001a\u0004\b0\u0010!R\u001a\u0010\u0016\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\"\u001a\u0004\b1\u0010$R\u001a\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001f\u001a\u0004\b2\u0010!R\u001a\u0010\u001a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b3\u0010!R \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00104\u001a\u0004\b5\u00106R&\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u00107\u001a\u0004\b8\u00109¨\u0006:"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MealItem;", "Lcom/squareup/wire/Message;", "", "", "meal_key", "", "meal_id", "name", "meal_description", "meal_type", "", "quantity", "subtotal", "subtotal_trade_discount", "packing_charge", "total", "is_veg", "in_stock", "reward_type", "", "Lcom/swiggy/gandalf/widgets/v2/MealGroup;", "groups", "added_by_user_id", "added_by_user_name", "", "group_user_meal_map", "external_meal_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/util/List;JLjava/lang/String;Ljava/util/Map;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getMeal_key", "()Ljava/lang/String;", "J", "getMeal_id", "()J", "getName", "getMeal_description", "getMeal_type", "I", "getQuantity", "()I", "getSubtotal", "getSubtotal_trade_discount", "getPacking_charge", "getTotal", "getIn_stock", "getReward_type", "getAdded_by_user_id", "getAdded_by_user_name", "getExternal_meal_id", "Ljava/util/List;", "getGroups", "()Ljava/util/List;", "Ljava/util/Map;", "getGroup_user_meal_map", "()Ljava/util/Map;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MealItem extends Message {

    @NotNull
    public static final ProtoAdapter<MealItem> ADAPTER = new le(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MealItem.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "addedByUserId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final long added_by_user_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "addedByUserName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    @NotNull
    private final String added_by_user_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "externalMealId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    @NotNull
    private final String external_meal_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "groupUserMealMap", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", schemaIndex = 16, tag = 17)
    @NotNull
    private final Map<Long, Integer> group_user_meal_map;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MealGroup#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 13, tag = 14)
    @NotNull
    private final List<MealGroup> groups;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "inStock", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final int in_stock;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "isVeg", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final int is_veg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "mealDescription", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String meal_description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "mealId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final long meal_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "mealKey", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String meal_key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "mealType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String meal_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "packingCharge", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String packing_charge;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final int quantity;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "rewardType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    @NotNull
    private final String reward_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String subtotal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subtotalTradeDiscount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String subtotal_trade_discount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String total;

    public MealItem(String str, long j2, String str2, String str3, String str4, int i2, String str5, String str6, String str7, String str8, int i3, int i4, String str9, List list, long j3, String str10, Map map, String str11, ByteString byteString, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? "" : str, (i5 & 2) != 0 ? 0L : j2, (i5 & 4) != 0 ? "" : str2, (i5 & 8) != 0 ? "" : str3, (i5 & 16) != 0 ? "" : str4, (i5 & 32) != 0 ? 0 : i2, (i5 & 64) != 0 ? "" : str5, (i5 & 128) != 0 ? "" : str6, (i5 & 256) != 0 ? "" : str7, (i5 & 512) != 0 ? "" : str8, (i5 & 1024) != 0 ? 0 : i3, (i5 & Barcode.FORMAT_PDF417) == 0 ? i4 : 0, (i5 & 4096) != 0 ? "" : str9, (i5 & 8192) != 0 ? EmptyList.f87280a : list, (i5 & 16384) != 0 ? 0L : j3, (32768 & i5) != 0 ? "" : str10, (i5 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? kotlin.collections.p0.c() : map, (i5 & 131072) == 0 ? str11 : "", (i5 & 262144) != 0 ? ByteString.f88811d : byteString);
    }

    public static MealItem a(MealItem mealItem, List list, ByteString byteString) {
        String str = mealItem.meal_key;
        long j2 = mealItem.meal_id;
        String str2 = mealItem.name;
        String str3 = mealItem.meal_description;
        String str4 = mealItem.meal_type;
        int i2 = mealItem.quantity;
        String str5 = mealItem.subtotal;
        String str6 = mealItem.subtotal_trade_discount;
        String str7 = mealItem.packing_charge;
        String str8 = mealItem.total;
        int i3 = mealItem.is_veg;
        int i4 = mealItem.in_stock;
        String str9 = mealItem.reward_type;
        long j3 = mealItem.added_by_user_id;
        String str10 = mealItem.added_by_user_name;
        Map<Long, Integer> map = mealItem.group_user_meal_map;
        String str11 = mealItem.external_meal_id;
        mealItem.getClass();
        return new MealItem(str, j2, str2, str3, str4, i2, str5, str6, str7, str8, i3, i4, str9, list, j3, str10, map, str11, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MealItem)) {
            return false;
        }
        MealItem mealItem = (MealItem) obj;
        return Intrinsics.e(unknownFields(), mealItem.unknownFields()) && Intrinsics.e(this.meal_key, mealItem.meal_key) && this.meal_id == mealItem.meal_id && Intrinsics.e(this.name, mealItem.name) && Intrinsics.e(this.meal_description, mealItem.meal_description) && Intrinsics.e(this.meal_type, mealItem.meal_type) && this.quantity == mealItem.quantity && Intrinsics.e(this.subtotal, mealItem.subtotal) && Intrinsics.e(this.subtotal_trade_discount, mealItem.subtotal_trade_discount) && Intrinsics.e(this.packing_charge, mealItem.packing_charge) && Intrinsics.e(this.total, mealItem.total) && this.is_veg == mealItem.is_veg && this.in_stock == mealItem.in_stock && Intrinsics.e(this.reward_type, mealItem.reward_type) && Intrinsics.e(this.groups, mealItem.groups) && this.added_by_user_id == mealItem.added_by_user_id && Intrinsics.e(this.added_by_user_name, mealItem.added_by_user_name) && Intrinsics.e(this.group_user_meal_map, mealItem.group_user_meal_map) && Intrinsics.e(this.external_meal_id, mealItem.external_meal_id);
    }

    public final long getAdded_by_user_id() {
        return this.added_by_user_id;
    }

    @NotNull
    public final String getAdded_by_user_name() {
        return this.added_by_user_name;
    }

    @NotNull
    public final String getExternal_meal_id() {
        return this.external_meal_id;
    }

    @NotNull
    public final Map<Long, Integer> getGroup_user_meal_map() {
        return this.group_user_meal_map;
    }

    @NotNull
    public final List<MealGroup> getGroups() {
        return this.groups;
    }

    public final int getIn_stock() {
        return this.in_stock;
    }

    @NotNull
    public final String getMeal_description() {
        return this.meal_description;
    }

    public final long getMeal_id() {
        return this.meal_id;
    }

    @NotNull
    public final String getMeal_key() {
        return this.meal_key;
    }

    @NotNull
    public final String getMeal_type() {
        return this.meal_type;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getPacking_charge() {
        return this.packing_charge;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    @NotNull
    public final String getReward_type() {
        return this.reward_type;
    }

    @NotNull
    public final String getSubtotal() {
        return this.subtotal;
    }

    @NotNull
    public final String getSubtotal_trade_discount() {
        return this.subtotal_trade_discount;
    }

    @NotNull
    public final String getTotal() {
        return this.total;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.external_meal_id.hashCode() + androidx.activity.a.d(this.group_user_meal_map, defpackage.w.b(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.d(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.in_stock, androidx.camera.camera2.internal.l.b(this.is_veg, defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.quantity, defpackage.w.b(defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.c(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.meal_key), 37, this.meal_id), 37, this.name), 37, this.meal_description), 37, this.meal_type), 37), 37, this.subtotal), 37, this.subtotal_trade_discount), 37, this.packing_charge), 37, this.total), 37), 37), 37, this.reward_type), 37, this.groups), 37, this.added_by_user_id), 37, this.added_by_user_name), 37);
        this.hashCode = iHashCode;
        return iHashCode;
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
        com.google.android.gms.internal.ads.a.v("meal_key=", Internal.sanitize(this.meal_key), arrayList);
        com.google.android.gms.internal.ads.a.o(this.meal_id, "meal_id=", arrayList);
        com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
        com.google.android.gms.internal.ads.a.v("meal_description=", Internal.sanitize(this.meal_description), arrayList);
        com.google.android.gms.internal.ads.a.v("meal_type=", Internal.sanitize(this.meal_type), arrayList);
        com.appsflyer.internal.k.q(this.quantity, "quantity=", arrayList);
        com.google.android.gms.internal.ads.a.v("subtotal=", Internal.sanitize(this.subtotal), arrayList);
        com.google.android.gms.internal.ads.a.v("subtotal_trade_discount=", Internal.sanitize(this.subtotal_trade_discount), arrayList);
        com.google.android.gms.internal.ads.a.v("packing_charge=", Internal.sanitize(this.packing_charge), arrayList);
        com.google.android.gms.internal.ads.a.v("total=", Internal.sanitize(this.total), arrayList);
        com.appsflyer.internal.k.q(this.is_veg, "is_veg=", arrayList);
        com.appsflyer.internal.k.q(this.in_stock, "in_stock=", arrayList);
        com.google.android.gms.internal.ads.a.v("reward_type=", Internal.sanitize(this.reward_type), arrayList);
        if (!this.groups.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("groups=", arrayList, this.groups);
        }
        com.google.android.gms.internal.ads.a.o(this.added_by_user_id, "added_by_user_id=", arrayList);
        com.google.android.gms.internal.ads.a.v("added_by_user_name=", Internal.sanitize(this.added_by_user_name), arrayList);
        if (!this.group_user_meal_map.isEmpty()) {
            com.swiggy.assure.v1.x0.A("group_user_meal_map=", this.group_user_meal_map, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("external_meal_id=", Internal.sanitize(this.external_meal_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "MealItem{", "}", null, 56);
    }

    public MealItem() {
        this(null, 0L, null, null, null, 0, null, null, null, null, 0, 0, null, null, 0L, null, null, null, null, 524287, null);
    }

    public MealItem(@NotNull String str, long j2, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i2, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, int i3, int i4, @NotNull String str9, @NotNull List<MealGroup> list, long j3, @NotNull String str10, @NotNull Map<Long, Integer> map, @NotNull String str11, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.meal_key = str;
        this.meal_id = j2;
        this.name = str2;
        this.meal_description = str3;
        this.meal_type = str4;
        this.quantity = i2;
        this.subtotal = str5;
        this.subtotal_trade_discount = str6;
        this.packing_charge = str7;
        this.total = str8;
        this.is_veg = i3;
        this.in_stock = i4;
        this.reward_type = str9;
        this.added_by_user_id = j3;
        this.added_by_user_name = str10;
        this.external_meal_id = str11;
        this.groups = Internal.immutableCopyOf("groups", list);
        this.group_user_meal_map = Internal.immutableCopyOf("group_user_meal_map", map);
    }
}
