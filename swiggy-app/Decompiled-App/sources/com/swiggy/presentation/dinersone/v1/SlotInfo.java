package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.RichText;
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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001By\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b#\u0010\"R\u001a\u0010\r\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b$\u0010\"R\u001a\u0010\u000e\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b%\u0010\u001fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001a\u001a\u0004\b&\u0010\u001cR\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/SlotInfo;", "Lcom/squareup/wire/Message;", "", "", "slot_id", "available_inventory_count", "Lcom/swiggy/gandalf/widgets/v2/RichText;", "gender_ratio_detail", "", EntityTileTextContainer.TITLE, "", "booking_price", "flash_booking_price", "discount_percentage", "display_fee", "subtitle", "", "show_inventory", "Lokio/ByteString;", "unknownFields", "<init>", "(IILcom/swiggy/gandalf/widgets/v2/RichText;Ljava/lang/String;FFFLjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/RichText;ZLokio/ByteString;)V", "I", "getSlot_id", "()I", "getAvailable_inventory_count", "Lcom/swiggy/gandalf/widgets/v2/RichText;", "getGender_ratio_detail", "()Lcom/swiggy/gandalf/widgets/v2/RichText;", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "F", "getBooking_price", "()F", "getFlash_booking_price", "getDiscount_percentage", "getDisplay_fee", "getSubtitle", "Z", "getShow_inventory", "()Z", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SlotInfo extends Message {

    @NotNull
    public static final ProtoAdapter<SlotInfo> ADAPTER = new k3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SlotInfo.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.SlotInfo", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "availableInventoryCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final int available_inventory_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "bookingPrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final float booking_price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "discountPercentage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final float discount_percentage;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "displayFee", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String display_fee;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "flashBookingPrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final float flash_booking_price;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RichText#ADAPTER", jsonName = "genderRatioDetail", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final RichText gender_ratio_detail;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showInventory", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final boolean show_inventory;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "slotId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final int slot_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RichText#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final RichText subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String title;

    public /* synthetic */ SlotInfo(int i2, int i3, RichText richText, String str, float f2, float f3, float f4, String str2, RichText richText2, boolean z, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3, (i4 & 4) != 0 ? null : richText, (i4 & 8) != 0 ? "" : str, (i4 & 16) != 0 ? 0.0f : f2, (i4 & 32) != 0 ? 0.0f : f3, (i4 & 64) == 0 ? f4 : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (i4 & 128) == 0 ? str2 : "", (i4 & 256) == 0 ? richText2 : null, (i4 & 512) == 0 ? z : false, (i4 & 1024) != 0 ? ByteString.f88811d : byteString);
    }

    public static SlotInfo a(SlotInfo slotInfo, RichText richText, RichText richText2, ByteString byteString) {
        int i2 = slotInfo.slot_id;
        int i3 = slotInfo.available_inventory_count;
        String str = slotInfo.title;
        float f2 = slotInfo.booking_price;
        float f3 = slotInfo.flash_booking_price;
        float f4 = slotInfo.discount_percentage;
        String str2 = slotInfo.display_fee;
        boolean z = slotInfo.show_inventory;
        slotInfo.getClass();
        return new SlotInfo(i2, i3, richText, str, f2, f3, f4, str2, richText2, z, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SlotInfo)) {
            return false;
        }
        SlotInfo slotInfo = (SlotInfo) obj;
        return Intrinsics.e(unknownFields(), slotInfo.unknownFields()) && this.slot_id == slotInfo.slot_id && this.available_inventory_count == slotInfo.available_inventory_count && Intrinsics.e(this.gender_ratio_detail, slotInfo.gender_ratio_detail) && Intrinsics.e(this.title, slotInfo.title) && this.booking_price == slotInfo.booking_price && this.flash_booking_price == slotInfo.flash_booking_price && this.discount_percentage == slotInfo.discount_percentage && Intrinsics.e(this.display_fee, slotInfo.display_fee) && Intrinsics.e(this.subtitle, slotInfo.subtitle) && this.show_inventory == slotInfo.show_inventory;
    }

    public final int getAvailable_inventory_count() {
        return this.available_inventory_count;
    }

    public final float getBooking_price() {
        return this.booking_price;
    }

    public final float getDiscount_percentage() {
        return this.discount_percentage;
    }

    @NotNull
    public final String getDisplay_fee() {
        return this.display_fee;
    }

    public final float getFlash_booking_price() {
        return this.flash_booking_price;
    }

    public final RichText getGender_ratio_detail() {
        return this.gender_ratio_detail;
    }

    public final boolean getShow_inventory() {
        return this.show_inventory;
    }

    public final int getSlot_id() {
        return this.slot_id;
    }

    public final RichText getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = androidx.camera.camera2.internal.l.b(this.available_inventory_count, androidx.camera.camera2.internal.l.b(this.slot_id, unknownFields().hashCode() * 37, 37), 37);
        RichText richText = this.gender_ratio_detail;
        int iB2 = defpackage.w.b(androidx.appcompat.widget.a1.c(this.discount_percentage, androidx.appcompat.widget.a1.c(this.flash_booking_price, androidx.appcompat.widget.a1.c(this.booking_price, defpackage.w.b((iB + (richText != null ? richText.hashCode() : 0)) * 37, 37, this.title), 37), 37), 37), 37, this.display_fee);
        RichText richText2 = this.subtitle;
        int iHashCode = Boolean.hashCode(this.show_inventory) + ((iB2 + (richText2 != null ? richText2.hashCode() : 0)) * 37);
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
        com.appsflyer.internal.k.q(this.slot_id, "slot_id=", arrayList);
        com.appsflyer.internal.k.q(this.available_inventory_count, "available_inventory_count=", arrayList);
        RichText richText = this.gender_ratio_detail;
        if (richText != null) {
            arrayList.add("gender_ratio_detail=" + richText);
        }
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.p("booking_price=", this.booking_price, arrayList);
        com.google.android.gms.internal.ads.a.p("flash_booking_price=", this.flash_booking_price, arrayList);
        com.google.android.gms.internal.ads.a.p("discount_percentage=", this.discount_percentage, arrayList);
        com.google.android.gms.internal.ads.a.v("display_fee=", Internal.sanitize(this.display_fee), arrayList);
        RichText richText2 = this.subtitle;
        if (richText2 != null) {
            arrayList.add("subtitle=" + richText2);
        }
        com.appsflyer.internal.k.y("show_inventory=", arrayList, this.show_inventory);
        return CollectionsKt.b0(arrayList, ", ", "SlotInfo{", "}", null, 56);
    }

    public SlotInfo() {
        this(0, 0, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, false, null, 2047, null);
    }

    public SlotInfo(int i2, int i3, RichText richText, @NotNull String str, float f2, float f3, float f4, @NotNull String str2, RichText richText2, boolean z, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.slot_id = i2;
        this.available_inventory_count = i3;
        this.gender_ratio_detail = richText;
        this.title = str;
        this.booking_price = f2;
        this.flash_booking_price = f3;
        this.discount_percentage = f4;
        this.display_fee = str2;
        this.subtitle = richText2;
        this.show_inventory = z;
    }
}
