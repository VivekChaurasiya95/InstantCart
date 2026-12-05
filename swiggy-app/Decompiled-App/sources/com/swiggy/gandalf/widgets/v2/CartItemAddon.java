package com.swiggy.gandalf.widgets.v2;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.internal.Personalization;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bq\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\n\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b \u0010\u001cR\u001a\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b!\u0010\u001cR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CartItemAddon;", "Lcom/squareup/wire/Message;", "", "", "choice_id", FirebaseAnalytics.Param.GROUP_ID, "", "name", "", "price", "external_choice_id", "external_group_id", "Lcom/swiggy/gandalf/widgets/v2/EntityCharges;", "addon_tax_charges", "Lcom/swiggy/gandalf/widgets/v2/EntityTaxDefinition;", "addon_tax_expressions", "Lcom/swiggy/gandalf/widgets/v2/EntityGSTDetails;", "gst_details", "Lokio/ByteString;", "unknownFields", "<init>", "(IILjava/lang/String;FLjava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/EntityCharges;Lcom/swiggy/gandalf/widgets/v2/EntityTaxDefinition;Lcom/swiggy/gandalf/widgets/v2/EntityGSTDetails;Lokio/ByteString;)V", "I", "getChoice_id", "()I", "getGroup_id", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "F", "getPrice", "()F", "getExternal_choice_id", "getExternal_group_id", "Lcom/swiggy/gandalf/widgets/v2/EntityCharges;", "getAddon_tax_charges", "()Lcom/swiggy/gandalf/widgets/v2/EntityCharges;", "Lcom/swiggy/gandalf/widgets/v2/EntityTaxDefinition;", "getAddon_tax_expressions", "()Lcom/swiggy/gandalf/widgets/v2/EntityTaxDefinition;", "Lcom/swiggy/gandalf/widgets/v2/EntityGSTDetails;", "getGst_details", "()Lcom/swiggy/gandalf/widgets/v2/EntityGSTDetails;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CartItemAddon extends Message {

    @NotNull
    public static final ProtoAdapter<CartItemAddon> ADAPTER = new h3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CartItemAddon.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.CartItemAddon", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/cart_item.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.EntityCharges#ADAPTER", jsonName = "addonTaxCharges", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final EntityCharges addon_tax_charges;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.EntityTaxDefinition#ADAPTER", jsonName = "addonTaxExpressions", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final EntityTaxDefinition addon_tax_expressions;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = Personalization.CHOICE_ID, label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int choice_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "externalChoiceId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String external_choice_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "externalGroupId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String external_group_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "groupId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int group_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.EntityGSTDetails#ADAPTER", jsonName = "gstDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final EntityGSTDetails gst_details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final float price;

    public /* synthetic */ CartItemAddon(int i2, int i3, String str, float f2, String str2, String str3, EntityCharges entityCharges, EntityTaxDefinition entityTaxDefinition, EntityGSTDetails entityGSTDetails, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3, (i4 & 4) != 0 ? "" : str, (i4 & 8) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i4 & 16) != 0 ? "" : str2, (i4 & 32) != 0 ? "" : str3, (i4 & 64) != 0 ? null : entityCharges, (i4 & 128) != 0 ? null : entityTaxDefinition, (i4 & 256) != 0 ? null : entityGSTDetails, (i4 & 512) != 0 ? ByteString.f88811d : byteString);
    }

    public static CartItemAddon a(CartItemAddon cartItemAddon, EntityCharges entityCharges, EntityTaxDefinition entityTaxDefinition, EntityGSTDetails entityGSTDetails, ByteString byteString) {
        int i2 = cartItemAddon.choice_id;
        int i3 = cartItemAddon.group_id;
        String str = cartItemAddon.name;
        float f2 = cartItemAddon.price;
        String str2 = cartItemAddon.external_choice_id;
        String str3 = cartItemAddon.external_group_id;
        cartItemAddon.getClass();
        return new CartItemAddon(i2, i3, str, f2, str2, str3, entityCharges, entityTaxDefinition, entityGSTDetails, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CartItemAddon)) {
            return false;
        }
        CartItemAddon cartItemAddon = (CartItemAddon) obj;
        return Intrinsics.e(unknownFields(), cartItemAddon.unknownFields()) && this.choice_id == cartItemAddon.choice_id && this.group_id == cartItemAddon.group_id && Intrinsics.e(this.name, cartItemAddon.name) && this.price == cartItemAddon.price && Intrinsics.e(this.external_choice_id, cartItemAddon.external_choice_id) && Intrinsics.e(this.external_group_id, cartItemAddon.external_group_id) && Intrinsics.e(this.addon_tax_charges, cartItemAddon.addon_tax_charges) && Intrinsics.e(this.addon_tax_expressions, cartItemAddon.addon_tax_expressions) && Intrinsics.e(this.gst_details, cartItemAddon.gst_details);
    }

    public final EntityCharges getAddon_tax_charges() {
        return this.addon_tax_charges;
    }

    public final EntityTaxDefinition getAddon_tax_expressions() {
        return this.addon_tax_expressions;
    }

    public final int getChoice_id() {
        return this.choice_id;
    }

    @NotNull
    public final String getExternal_choice_id() {
        return this.external_choice_id;
    }

    @NotNull
    public final String getExternal_group_id() {
        return this.external_group_id;
    }

    public final int getGroup_id() {
        return this.group_id;
    }

    public final EntityGSTDetails getGst_details() {
        return this.gst_details;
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
        int iB = defpackage.w.b(defpackage.w.b(androidx.appcompat.widget.a1.c(this.price, defpackage.w.b(androidx.camera.camera2.internal.l.b(this.group_id, androidx.camera.camera2.internal.l.b(this.choice_id, unknownFields().hashCode() * 37, 37), 37), 37, this.name), 37), 37, this.external_choice_id), 37, this.external_group_id);
        EntityCharges entityCharges = this.addon_tax_charges;
        int iHashCode = (iB + (entityCharges != null ? entityCharges.hashCode() : 0)) * 37;
        EntityTaxDefinition entityTaxDefinition = this.addon_tax_expressions;
        int iHashCode2 = (iHashCode + (entityTaxDefinition != null ? entityTaxDefinition.hashCode() : 0)) * 37;
        EntityGSTDetails entityGSTDetails = this.gst_details;
        int iHashCode3 = iHashCode2 + (entityGSTDetails != null ? entityGSTDetails.hashCode() : 0);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.appsflyer.internal.k.q(this.choice_id, "choice_id=", arrayList);
        com.appsflyer.internal.k.q(this.group_id, "group_id=", arrayList);
        com.google.android.gms.internal.ads.a.v("name=", Internal.sanitize(this.name), arrayList);
        com.google.android.gms.internal.ads.a.p("price=", this.price, arrayList);
        com.google.android.gms.internal.ads.a.v("external_choice_id=", Internal.sanitize(this.external_choice_id), arrayList);
        com.google.android.gms.internal.ads.a.v("external_group_id=", Internal.sanitize(this.external_group_id), arrayList);
        EntityCharges entityCharges = this.addon_tax_charges;
        if (entityCharges != null) {
            arrayList.add("addon_tax_charges=" + entityCharges);
        }
        EntityTaxDefinition entityTaxDefinition = this.addon_tax_expressions;
        if (entityTaxDefinition != null) {
            arrayList.add("addon_tax_expressions=" + entityTaxDefinition);
        }
        EntityGSTDetails entityGSTDetails = this.gst_details;
        if (entityGSTDetails != null) {
            arrayList.add("gst_details=" + entityGSTDetails);
        }
        return CollectionsKt.b0(arrayList, ", ", "CartItemAddon{", "}", null, 56);
    }

    public CartItemAddon() {
        this(0, 0, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, null, null, null, null, 1023, null);
    }

    public CartItemAddon(int i2, int i3, @NotNull String str, float f2, @NotNull String str2, @NotNull String str3, EntityCharges entityCharges, EntityTaxDefinition entityTaxDefinition, EntityGSTDetails entityGSTDetails, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.choice_id = i2;
        this.group_id = i3;
        this.name = str;
        this.price = f2;
        this.external_choice_id = str2;
        this.external_group_id = str3;
        this.addon_tax_charges = entityCharges;
        this.addon_tax_expressions = entityTaxDefinition;
        this.gst_details = entityGSTDetails;
    }
}
