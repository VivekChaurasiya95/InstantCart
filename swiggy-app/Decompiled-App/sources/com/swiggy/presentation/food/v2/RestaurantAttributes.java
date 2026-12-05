package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0010\u0010\u000fR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/swiggy/presentation/food/v2/RestaurantAttributes;", "Lcom/squareup/wire/Message;", "", "", "type", "icon_img", "", "Lcom/swiggy/presentation/food/v2/RestaurantAttributeDescription;", "attribute_description", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lokio/ByteString;)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "getIcon_img", "Ljava/util/List;", "getAttribute_description", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestaurantAttributes extends Message {

    @NotNull
    public static final ProtoAdapter<RestaurantAttributes> ADAPTER = new v9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RestaurantAttributes.class), "type.googleapis.com/swiggy.presentation.food.v2.RestaurantAttributes", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/menu_veg_filter_and_badge.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.RestaurantAttributeDescription#ADAPTER", jsonName = "attributeDescription", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<RestaurantAttributeDescription> attribute_description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconImg", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String icon_img;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String type;

    public RestaurantAttributes(String str, String str2, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static RestaurantAttributes a(RestaurantAttributes restaurantAttributes, List list, ByteString byteString) {
        String str = restaurantAttributes.type;
        String str2 = restaurantAttributes.icon_img;
        restaurantAttributes.getClass();
        return new RestaurantAttributes(str, str2, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RestaurantAttributes)) {
            return false;
        }
        RestaurantAttributes restaurantAttributes = (RestaurantAttributes) obj;
        return Intrinsics.e(unknownFields(), restaurantAttributes.unknownFields()) && Intrinsics.e(this.type, restaurantAttributes.type) && Intrinsics.e(this.icon_img, restaurantAttributes.icon_img) && Intrinsics.e(this.attribute_description, restaurantAttributes.attribute_description);
    }

    @NotNull
    public final List<RestaurantAttributeDescription> getAttribute_description() {
        return this.attribute_description;
    }

    @NotNull
    public final String getIcon_img() {
        return this.icon_img;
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
        int iHashCode = this.attribute_description.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.type), 37, this.icon_img);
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
        com.google.android.gms.internal.ads.a.v("type=", Internal.sanitize(this.type), arrayList);
        com.google.android.gms.internal.ads.a.v("icon_img=", Internal.sanitize(this.icon_img), arrayList);
        if (!this.attribute_description.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("attribute_description=", arrayList, this.attribute_description);
        }
        return CollectionsKt.b0(arrayList, ", ", "RestaurantAttributes{", "}", null, 56);
    }

    public RestaurantAttributes() {
        this(null, null, null, null, 15, null);
    }

    public RestaurantAttributes(@NotNull String str, @NotNull String str2, @NotNull List<RestaurantAttributeDescription> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = str;
        this.icon_img = str2;
        this.attribute_description = Internal.immutableCopyOf("attribute_description", list);
    }
}
