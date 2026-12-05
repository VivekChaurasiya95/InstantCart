package com.swiggy.gandalf.widgets.v2;

import com.google.firebase.analytics.FirebaseAnalytics;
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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0018\u0010\u0011R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0019\u0010\u0011¨\u0006\u001a"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BillingOrderItem;", "Lcom/squareup/wire/Message;", "", "", FirebaseAnalytics.Param.ITEM_NAME, "", "item_quantity", "Lcom/swiggy/gandalf/widgets/v2/VegClassifier;", "veg_classifier", "item_price", "customisation_text", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;ILcom/swiggy/gandalf/widgets/v2/VegClassifier;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getItem_name", "()Ljava/lang/String;", "I", "getItem_quantity", "()I", "Lcom/swiggy/gandalf/widgets/v2/VegClassifier;", "getVeg_classifier", "()Lcom/swiggy/gandalf/widgets/v2/VegClassifier;", "getItem_price", "getCustomisation_text", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BillingOrderItem extends Message {

    @NotNull
    public static final ProtoAdapter<BillingOrderItem> ADAPTER = new z0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BillingOrderItem.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.BillingOrderItem", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/order_details_billing_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "customisationText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String customisation_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "itemName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String item_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "itemPrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String item_price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "itemQuantity", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int item_quantity;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.VegClassifier#ADAPTER", jsonName = "vegClassifier", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final VegClassifier veg_classifier;

    public /* synthetic */ BillingOrderItem(String str, int i2, VegClassifier vegClassifier, String str2, String str3, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? VegClassifier.VEG_CLASSIFIER_INVALID.INSTANCE : vegClassifier, (i3 & 8) != 0 ? "" : str2, (i3 & 16) != 0 ? "" : str3, (i3 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static BillingOrderItem a(BillingOrderItem billingOrderItem, ByteString byteString) {
        String str = billingOrderItem.item_name;
        int i2 = billingOrderItem.item_quantity;
        VegClassifier vegClassifier = billingOrderItem.veg_classifier;
        String str2 = billingOrderItem.item_price;
        String str3 = billingOrderItem.customisation_text;
        billingOrderItem.getClass();
        return new BillingOrderItem(str, i2, vegClassifier, str2, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BillingOrderItem)) {
            return false;
        }
        BillingOrderItem billingOrderItem = (BillingOrderItem) obj;
        return Intrinsics.e(unknownFields(), billingOrderItem.unknownFields()) && Intrinsics.e(this.item_name, billingOrderItem.item_name) && this.item_quantity == billingOrderItem.item_quantity && Intrinsics.e(this.veg_classifier, billingOrderItem.veg_classifier) && Intrinsics.e(this.item_price, billingOrderItem.item_price) && Intrinsics.e(this.customisation_text, billingOrderItem.customisation_text);
    }

    @NotNull
    public final String getCustomisation_text() {
        return this.customisation_text;
    }

    @NotNull
    public final String getItem_name() {
        return this.item_name;
    }

    @NotNull
    public final String getItem_price() {
        return this.item_price;
    }

    public final int getItem_quantity() {
        return this.item_quantity;
    }

    @NotNull
    public final VegClassifier getVeg_classifier() {
        return this.veg_classifier;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.customisation_text.hashCode() + defpackage.w.b((this.veg_classifier.hashCode() + androidx.camera.camera2.internal.l.b(this.item_quantity, defpackage.w.b(unknownFields().hashCode() * 37, 37, this.item_name), 37)) * 37, 37, this.item_price);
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
        com.google.android.gms.internal.ads.a.v("item_name=", Internal.sanitize(this.item_name), arrayList);
        com.appsflyer.internal.k.q(this.item_quantity, "item_quantity=", arrayList);
        arrayList.add("veg_classifier=" + this.veg_classifier);
        com.google.android.gms.internal.ads.a.v("item_price=", Internal.sanitize(this.item_price), arrayList);
        com.google.android.gms.internal.ads.a.v("customisation_text=", Internal.sanitize(this.customisation_text), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "BillingOrderItem{", "}", null, 56);
    }

    public BillingOrderItem() {
        this(null, 0, null, null, null, null, 63, null);
    }

    public BillingOrderItem(@NotNull String str, int i2, @NotNull VegClassifier vegClassifier, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.item_name = str;
        this.item_quantity = i2;
        this.veg_classifier = vegClassifier;
        this.item_price = str2;
        this.customisation_text = str3;
    }
}
