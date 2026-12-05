package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Be\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\t\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\u001c\u0010\u0015R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\r\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b \u0010\u001fR\u001a\u0010\u000e\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b!\u0010\u0018¨\u0006\""}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/InventoryDetails;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", EntityTileTextContainer.TITLE, "", "display_fee", "strike_through_fee", "", "is_sold_out", "sold_out_text", "", "min", "max", "discount_text", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/lang/String;Ljava/lang/String;ZLcom/swiggy/gandalf/widgets/v2/TextInfo;IILjava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Ljava/lang/String;", "getDisplay_fee", "()Ljava/lang/String;", "getStrike_through_fee", "Z", "()Z", "getSold_out_text", "I", "getMin", "()I", "getMax", "getDiscount_text", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InventoryDetails extends Message {

    @NotNull
    public static final ProtoAdapter<InventoryDetails> ADAPTER = new wb(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(InventoryDetails.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.InventoryDetails", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/ticket_listing.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "discountText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String discount_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "displayFee", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String display_fee;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isSoldOut", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final boolean is_sold_out;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final int max;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final int min;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", jsonName = "soldOutText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final TextInfo sold_out_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "strikeThroughFee", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String strike_through_fee;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TextInfo title;

    public /* synthetic */ InventoryDetails(TextInfo textInfo, String str, String str2, boolean z, TextInfo textInfo2, int i2, int i3, String str3, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? null : textInfo, (i4 & 2) != 0 ? "" : str, (i4 & 4) != 0 ? "" : str2, (i4 & 8) != 0 ? false : z, (i4 & 16) != 0 ? null : textInfo2, (i4 & 32) != 0 ? 0 : i2, (i4 & 64) != 0 ? 0 : i3, (i4 & 128) != 0 ? "" : str3, (i4 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static InventoryDetails a(InventoryDetails inventoryDetails, TextInfo textInfo, TextInfo textInfo2, ByteString byteString) {
        String str = inventoryDetails.display_fee;
        String str2 = inventoryDetails.strike_through_fee;
        boolean z = inventoryDetails.is_sold_out;
        int i2 = inventoryDetails.min;
        int i3 = inventoryDetails.max;
        String str3 = inventoryDetails.discount_text;
        inventoryDetails.getClass();
        return new InventoryDetails(textInfo, str, str2, z, textInfo2, i2, i3, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InventoryDetails)) {
            return false;
        }
        InventoryDetails inventoryDetails = (InventoryDetails) obj;
        return Intrinsics.e(unknownFields(), inventoryDetails.unknownFields()) && Intrinsics.e(this.title, inventoryDetails.title) && Intrinsics.e(this.display_fee, inventoryDetails.display_fee) && Intrinsics.e(this.strike_through_fee, inventoryDetails.strike_through_fee) && this.is_sold_out == inventoryDetails.is_sold_out && Intrinsics.e(this.sold_out_text, inventoryDetails.sold_out_text) && this.min == inventoryDetails.min && this.max == inventoryDetails.max && Intrinsics.e(this.discount_text, inventoryDetails.discount_text);
    }

    @NotNull
    public final String getDiscount_text() {
        return this.discount_text;
    }

    @NotNull
    public final String getDisplay_fee() {
        return this.display_fee;
    }

    public final int getMax() {
        return this.max;
    }

    public final int getMin() {
        return this.min;
    }

    public final TextInfo getSold_out_text() {
        return this.sold_out_text;
    }

    @NotNull
    public final String getStrike_through_fee() {
        return this.strike_through_fee;
    }

    public final TextInfo getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        TextInfo textInfo = this.title;
        int iC = defpackage.w.c(defpackage.w.b(defpackage.w.b((iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37, 37, this.display_fee), 37, this.strike_through_fee), 37, this.is_sold_out);
        TextInfo textInfo2 = this.sold_out_text;
        int iHashCode2 = this.discount_text.hashCode() + androidx.camera.camera2.internal.l.b(this.max, androidx.camera.camera2.internal.l.b(this.min, (iC + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37, 37), 37);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    /* JADX INFO: renamed from: is_sold_out, reason: from getter */
    public final boolean getIs_sold_out() {
        return this.is_sold_out;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        TextInfo textInfo = this.title;
        if (textInfo != null) {
            h.z("title=", textInfo, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("display_fee=", Internal.sanitize(this.display_fee), arrayList);
        com.google.android.gms.internal.ads.a.v("strike_through_fee=", Internal.sanitize(this.strike_through_fee), arrayList);
        com.appsflyer.internal.k.y("is_sold_out=", arrayList, this.is_sold_out);
        TextInfo textInfo2 = this.sold_out_text;
        if (textInfo2 != null) {
            h.z("sold_out_text=", textInfo2, arrayList);
        }
        com.appsflyer.internal.k.q(this.min, "min=", arrayList);
        com.appsflyer.internal.k.q(this.max, "max=", arrayList);
        com.google.android.gms.internal.ads.a.v("discount_text=", Internal.sanitize(this.discount_text), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "InventoryDetails{", "}", null, 56);
    }

    public InventoryDetails() {
        this(null, null, null, false, null, 0, 0, null, null, 511, null);
    }

    public InventoryDetails(TextInfo textInfo, @NotNull String str, @NotNull String str2, boolean z, TextInfo textInfo2, int i2, int i3, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = textInfo;
        this.display_fee = str;
        this.strike_through_fee = str2;
        this.is_sold_out = z;
        this.sold_out_text = textInfo2;
        this.min = i2;
        this.max = i3;
        this.discount_text = str3;
    }
}
