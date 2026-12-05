package com.swiggy.presentation.dinersone.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.MenuImages;
import com.swiggy.gandalf.widgets.v2.PopUpEntity;
import com.swiggy.gandalf.widgets.v2.RichText;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b(\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001FBÓ\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0017\u001a\u00020\n\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u000f\u0012\b\b\u0002\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b,\u0010+R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010-\u001a\u0004\b\u000b\u0010.R\u001a\u0010\f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010-\u001a\u0004\b\f\u0010.R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010/\u001a\u0004\b0\u00101R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00102\u001a\u0004\b3\u00104R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00105\u001a\u0004\b6\u00107R\u001a\u0010\u0013\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010)\u001a\u0004\b8\u0010+R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00109\u001a\u0004\b:\u0010;R\u001a\u0010\u0016\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00102\u001a\u0004\b<\u00104R\u001a\u0010\u0017\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010-\u001a\u0004\b\u0017\u0010.R\u001a\u0010\u0018\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u00102\u001a\u0004\b=\u00104R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u00109\u001a\u0004\b>\u0010;R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010\u001d\u001a\u00020\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010\u001e\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u00102\u001a\u0004\bE\u00104¨\u0006G"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/TicketDetail;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/dinersone/v1/DineoutOffer;", "offer", "Lcom/swiggy/gandalf/widgets/v2/RichText;", "inventory_details", "", "display_fee", "strikethrough_fee", "", "is_sold_out", "is_super", "Lcom/swiggy/presentation/dinersone/v1/Extremum;", "min_max_cover", "", "deal_price", "Lcom/swiggy/gandalf/widgets/v2/MenuImages;", "menu_images", "deal_category", "Lcom/swiggy/presentation/dinersone/v1/DealNote;", "deal_note", "discount_percentage", "is_user_one", "ticket_id", "reminder_note", "Lcom/swiggy/gandalf/widgets/v2/PopUpEntity;", "pop_up", "Lcom/swiggy/presentation/dinersone/v1/TicketDetail$DisplayType;", "display_type", "default_selection", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/dinersone/v1/DineoutOffer;Lcom/swiggy/gandalf/widgets/v2/RichText;Ljava/lang/String;Ljava/lang/String;ZZLcom/swiggy/presentation/dinersone/v1/Extremum;ILcom/swiggy/gandalf/widgets/v2/MenuImages;Ljava/lang/String;Lcom/swiggy/presentation/dinersone/v1/DealNote;IZILcom/swiggy/presentation/dinersone/v1/DealNote;Lcom/swiggy/gandalf/widgets/v2/PopUpEntity;Lcom/swiggy/presentation/dinersone/v1/TicketDetail$DisplayType;ILokio/ByteString;)V", "Lcom/swiggy/presentation/dinersone/v1/DineoutOffer;", "getOffer", "()Lcom/swiggy/presentation/dinersone/v1/DineoutOffer;", "Lcom/swiggy/gandalf/widgets/v2/RichText;", "getInventory_details", "()Lcom/swiggy/gandalf/widgets/v2/RichText;", "Ljava/lang/String;", "getDisplay_fee", "()Ljava/lang/String;", "getStrikethrough_fee", "Z", "()Z", "Lcom/swiggy/presentation/dinersone/v1/Extremum;", "getMin_max_cover", "()Lcom/swiggy/presentation/dinersone/v1/Extremum;", "I", "getDeal_price", "()I", "Lcom/swiggy/gandalf/widgets/v2/MenuImages;", "getMenu_images", "()Lcom/swiggy/gandalf/widgets/v2/MenuImages;", "getDeal_category", "Lcom/swiggy/presentation/dinersone/v1/DealNote;", "getDeal_note", "()Lcom/swiggy/presentation/dinersone/v1/DealNote;", "getDiscount_percentage", "getTicket_id", "getReminder_note", "Lcom/swiggy/gandalf/widgets/v2/PopUpEntity;", "getPop_up", "()Lcom/swiggy/gandalf/widgets/v2/PopUpEntity;", "Lcom/swiggy/presentation/dinersone/v1/TicketDetail$DisplayType;", "getDisplay_type", "()Lcom/swiggy/presentation/dinersone/v1/TicketDetail$DisplayType;", "getDefault_selection", "DisplayType", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TicketDetail extends Message {

    @NotNull
    public static final ProtoAdapter<TicketDetail> ADAPTER = new s3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TicketDetail.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.TicketDetail", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "dealCategory", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String deal_category;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.DealNote#ADAPTER", jsonName = "dealNote", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final DealNote deal_note;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "dealPrice", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final int deal_price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "defaultSelection", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    private final int default_selection;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "discountPercentage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final int discount_percentage;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "displayFee", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String display_fee;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.TicketDetail$DisplayType#ADAPTER", jsonName = "displayType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    @NotNull
    private final DisplayType display_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RichText#ADAPTER", jsonName = "inventoryDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final RichText inventory_details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isSoldOut", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final boolean is_sold_out;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isSuper", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final boolean is_super;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isUserOne", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final boolean is_user_one;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MenuImages#ADAPTER", jsonName = "menuImages", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final MenuImages menu_images;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.Extremum#ADAPTER", jsonName = "minMaxCover", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Extremum min_max_cover;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.DineoutOffer#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final DineoutOffer offer;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PopUpEntity#ADAPTER", jsonName = "popUp", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    private final PopUpEntity pop_up;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.DealNote#ADAPTER", jsonName = "reminderNote", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final DealNote reminder_note;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "strikethroughFee", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String strikethrough_fee;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "ticketId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final int ticket_id;

    public /* synthetic */ TicketDetail(DineoutOffer dineoutOffer, RichText richText, String str, String str2, boolean z, boolean z2, Extremum extremum, int i2, MenuImages menuImages, String str3, DealNote dealNote, int i3, boolean z3, int i4, DealNote dealNote2, PopUpEntity popUpEntity, DisplayType displayType, int i5, ByteString byteString, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? null : dineoutOffer, (i6 & 2) != 0 ? null : richText, (i6 & 4) != 0 ? "" : str, (i6 & 8) != 0 ? "" : str2, (i6 & 16) != 0 ? false : z, (i6 & 32) != 0 ? false : z2, (i6 & 64) != 0 ? null : extremum, (i6 & 128) != 0 ? 0 : i2, (i6 & 256) != 0 ? null : menuImages, (i6 & 512) == 0 ? str3 : "", (i6 & 1024) != 0 ? null : dealNote, (i6 & Barcode.FORMAT_PDF417) != 0 ? 0 : i3, (i6 & 4096) != 0 ? false : z3, (i6 & 8192) != 0 ? 0 : i4, (i6 & 16384) != 0 ? null : dealNote2, (i6 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : popUpEntity, (i6 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? DisplayType.DISPLAY_TYPE_INVALID.INSTANCE : displayType, (i6 & 131072) != 0 ? 0 : i5, (i6 & 262144) != 0 ? ByteString.f88811d : byteString);
    }

    public static TicketDetail a(TicketDetail ticketDetail, DineoutOffer dineoutOffer, RichText richText, Extremum extremum, MenuImages menuImages, DealNote dealNote, DealNote dealNote2, PopUpEntity popUpEntity, ByteString byteString) {
        String str = ticketDetail.display_fee;
        String str2 = ticketDetail.strikethrough_fee;
        boolean z = ticketDetail.is_sold_out;
        boolean z2 = ticketDetail.is_super;
        int i2 = ticketDetail.deal_price;
        String str3 = ticketDetail.deal_category;
        int i3 = ticketDetail.discount_percentage;
        boolean z3 = ticketDetail.is_user_one;
        int i4 = ticketDetail.ticket_id;
        DisplayType displayType = ticketDetail.display_type;
        int i5 = ticketDetail.default_selection;
        ticketDetail.getClass();
        return new TicketDetail(dineoutOffer, richText, str, str2, z, z2, extremum, i2, menuImages, str3, dealNote, i3, z3, i4, dealNote2, popUpEntity, displayType, i5, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TicketDetail)) {
            return false;
        }
        TicketDetail ticketDetail = (TicketDetail) obj;
        return Intrinsics.e(unknownFields(), ticketDetail.unknownFields()) && Intrinsics.e(this.offer, ticketDetail.offer) && Intrinsics.e(this.inventory_details, ticketDetail.inventory_details) && Intrinsics.e(this.display_fee, ticketDetail.display_fee) && Intrinsics.e(this.strikethrough_fee, ticketDetail.strikethrough_fee) && this.is_sold_out == ticketDetail.is_sold_out && this.is_super == ticketDetail.is_super && Intrinsics.e(this.min_max_cover, ticketDetail.min_max_cover) && this.deal_price == ticketDetail.deal_price && Intrinsics.e(this.menu_images, ticketDetail.menu_images) && Intrinsics.e(this.deal_category, ticketDetail.deal_category) && Intrinsics.e(this.deal_note, ticketDetail.deal_note) && this.discount_percentage == ticketDetail.discount_percentage && this.is_user_one == ticketDetail.is_user_one && this.ticket_id == ticketDetail.ticket_id && Intrinsics.e(this.reminder_note, ticketDetail.reminder_note) && Intrinsics.e(this.pop_up, ticketDetail.pop_up) && Intrinsics.e(this.display_type, ticketDetail.display_type) && this.default_selection == ticketDetail.default_selection;
    }

    @NotNull
    public final String getDeal_category() {
        return this.deal_category;
    }

    public final DealNote getDeal_note() {
        return this.deal_note;
    }

    public final int getDeal_price() {
        return this.deal_price;
    }

    public final int getDefault_selection() {
        return this.default_selection;
    }

    public final int getDiscount_percentage() {
        return this.discount_percentage;
    }

    @NotNull
    public final String getDisplay_fee() {
        return this.display_fee;
    }

    @NotNull
    public final DisplayType getDisplay_type() {
        return this.display_type;
    }

    public final RichText getInventory_details() {
        return this.inventory_details;
    }

    public final MenuImages getMenu_images() {
        return this.menu_images;
    }

    public final Extremum getMin_max_cover() {
        return this.min_max_cover;
    }

    public final DineoutOffer getOffer() {
        return this.offer;
    }

    public final PopUpEntity getPop_up() {
        return this.pop_up;
    }

    public final DealNote getReminder_note() {
        return this.reminder_note;
    }

    @NotNull
    public final String getStrikethrough_fee() {
        return this.strikethrough_fee;
    }

    public final int getTicket_id() {
        return this.ticket_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        DineoutOffer dineoutOffer = this.offer;
        int iHashCode2 = (iHashCode + (dineoutOffer != null ? dineoutOffer.hashCode() : 0)) * 37;
        RichText richText = this.inventory_details;
        int iC = defpackage.w.c(defpackage.w.c(defpackage.w.b(defpackage.w.b((iHashCode2 + (richText != null ? richText.hashCode() : 0)) * 37, 37, this.display_fee), 37, this.strikethrough_fee), 37, this.is_sold_out), 37, this.is_super);
        Extremum extremum = this.min_max_cover;
        int iB = androidx.camera.camera2.internal.l.b(this.deal_price, (iC + (extremum != null ? extremum.hashCode() : 0)) * 37, 37);
        MenuImages menuImages = this.menu_images;
        int iB2 = defpackage.w.b((iB + (menuImages != null ? menuImages.hashCode() : 0)) * 37, 37, this.deal_category);
        DealNote dealNote = this.deal_note;
        int iB3 = androidx.camera.camera2.internal.l.b(this.ticket_id, defpackage.w.c(androidx.camera.camera2.internal.l.b(this.discount_percentage, (iB2 + (dealNote != null ? dealNote.hashCode() : 0)) * 37, 37), 37, this.is_user_one), 37);
        DealNote dealNote2 = this.reminder_note;
        int iHashCode3 = (iB3 + (dealNote2 != null ? dealNote2.hashCode() : 0)) * 37;
        PopUpEntity popUpEntity = this.pop_up;
        int iHashCode4 = Integer.hashCode(this.default_selection) + ((this.display_type.hashCode() + ((iHashCode3 + (popUpEntity != null ? popUpEntity.hashCode() : 0)) * 37)) * 37);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    /* JADX INFO: renamed from: is_sold_out, reason: from getter */
    public final boolean getIs_sold_out() {
        return this.is_sold_out;
    }

    /* JADX INFO: renamed from: is_super, reason: from getter */
    public final boolean getIs_super() {
        return this.is_super;
    }

    /* JADX INFO: renamed from: is_user_one, reason: from getter */
    public final boolean getIs_user_one() {
        return this.is_user_one;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        DineoutOffer dineoutOffer = this.offer;
        if (dineoutOffer != null) {
            arrayList.add("offer=" + dineoutOffer);
        }
        RichText richText = this.inventory_details;
        if (richText != null) {
            arrayList.add("inventory_details=" + richText);
        }
        com.google.android.gms.internal.ads.a.v("display_fee=", Internal.sanitize(this.display_fee), arrayList);
        com.google.android.gms.internal.ads.a.v("strikethrough_fee=", Internal.sanitize(this.strikethrough_fee), arrayList);
        com.appsflyer.internal.k.y("is_sold_out=", arrayList, this.is_sold_out);
        com.appsflyer.internal.k.y("is_super=", arrayList, this.is_super);
        Extremum extremum = this.min_max_cover;
        if (extremum != null) {
            arrayList.add("min_max_cover=" + extremum);
        }
        com.appsflyer.internal.k.q(this.deal_price, "deal_price=", arrayList);
        MenuImages menuImages = this.menu_images;
        if (menuImages != null) {
            arrayList.add("menu_images=" + menuImages);
        }
        com.google.android.gms.internal.ads.a.v("deal_category=", Internal.sanitize(this.deal_category), arrayList);
        DealNote dealNote = this.deal_note;
        if (dealNote != null) {
            arrayList.add("deal_note=" + dealNote);
        }
        com.appsflyer.internal.k.q(this.discount_percentage, "discount_percentage=", arrayList);
        com.appsflyer.internal.k.y("is_user_one=", arrayList, this.is_user_one);
        com.appsflyer.internal.k.q(this.ticket_id, "ticket_id=", arrayList);
        DealNote dealNote2 = this.reminder_note;
        if (dealNote2 != null) {
            arrayList.add("reminder_note=" + dealNote2);
        }
        PopUpEntity popUpEntity = this.pop_up;
        if (popUpEntity != null) {
            arrayList.add("pop_up=" + popUpEntity);
        }
        arrayList.add("display_type=" + this.display_type);
        com.appsflyer.internal.k.q(this.default_selection, "default_selection=", arrayList);
        return CollectionsKt.b0(arrayList, ", ", "TicketDetail{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/TicketDetail$DisplayType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "DISPLAY_TYPE_INVALID", "DISPLAY_TYPE_DROPDOWN", "DISPLAY_TYPE_SCROLL", "Unrecognized", "Lcom/swiggy/presentation/dinersone/v1/TicketDetail$DisplayType$DISPLAY_TYPE_DROPDOWN;", "Lcom/swiggy/presentation/dinersone/v1/TicketDetail$DisplayType$DISPLAY_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/TicketDetail$DisplayType$DISPLAY_TYPE_SCROLL;", "Lcom/swiggy/presentation/dinersone/v1/TicketDetail$DisplayType$Unrecognized;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class DisplayType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<DisplayType> ADAPTER = new t3(kotlin.jvm.internal.q.a(DisplayType.class), Syntax.PROTO_3, DISPLAY_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27059a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/TicketDetail$DisplayType$DISPLAY_TYPE_DROPDOWN;", "Lcom/swiggy/presentation/dinersone/v1/TicketDetail$DisplayType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DISPLAY_TYPE_DROPDOWN extends DisplayType {

            @NotNull
            public static final DISPLAY_TYPE_DROPDOWN INSTANCE = new DISPLAY_TYPE_DROPDOWN();

            private DISPLAY_TYPE_DROPDOWN() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DISPLAY_TYPE_DROPDOWN);
            }

            public final int hashCode() {
                return -1764528451;
            }

            public final String toString() {
                return "DISPLAY_TYPE_DROPDOWN";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/TicketDetail$DisplayType$DISPLAY_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/TicketDetail$DisplayType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DISPLAY_TYPE_INVALID extends DisplayType {

            @NotNull
            public static final DISPLAY_TYPE_INVALID INSTANCE = new DISPLAY_TYPE_INVALID();

            private DISPLAY_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DISPLAY_TYPE_INVALID);
            }

            public final int hashCode() {
                return 115686827;
            }

            public final String toString() {
                return "DISPLAY_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/TicketDetail$DisplayType$DISPLAY_TYPE_SCROLL;", "Lcom/swiggy/presentation/dinersone/v1/TicketDetail$DisplayType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DISPLAY_TYPE_SCROLL extends DisplayType {

            @NotNull
            public static final DISPLAY_TYPE_SCROLL INSTANCE = new DISPLAY_TYPE_SCROLL();

            private DISPLAY_TYPE_SCROLL() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DISPLAY_TYPE_SCROLL);
            }

            public final int hashCode() {
                return -1798451079;
            }

            public final String toString() {
                return "DISPLAY_TYPE_SCROLL";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/TicketDetail$DisplayType$Unrecognized;", "Lcom/swiggy/presentation/dinersone/v1/TicketDetail$DisplayType;", "", "value", "<init>", "(I)V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends DisplayType {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.presentation.dinersone.v1.TicketDetail.DisplayType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26734a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private DisplayType(int i2) {
            this.f27059a = i2;
        }

        @NotNull
        public static final DisplayType fromValue(int i2) {
            if (i2 == 0) {
                return DISPLAY_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : DISPLAY_TYPE_SCROLL.INSTANCE;
            }
            return DISPLAY_TYPE_DROPDOWN.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26734a() {
            return this.f27059a;
        }

        public /* synthetic */ DisplayType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public TicketDetail() {
        this(null, null, null, null, false, false, null, 0, null, null, null, 0, false, 0, null, null, null, 0, null, 524287, null);
    }

    public TicketDetail(DineoutOffer dineoutOffer, RichText richText, @NotNull String str, @NotNull String str2, boolean z, boolean z2, Extremum extremum, int i2, MenuImages menuImages, @NotNull String str3, DealNote dealNote, int i3, boolean z3, int i4, DealNote dealNote2, PopUpEntity popUpEntity, @NotNull DisplayType displayType, int i5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.offer = dineoutOffer;
        this.inventory_details = richText;
        this.display_fee = str;
        this.strikethrough_fee = str2;
        this.is_sold_out = z;
        this.is_super = z2;
        this.min_max_cover = extremum;
        this.deal_price = i2;
        this.menu_images = menuImages;
        this.deal_category = str3;
        this.deal_note = dealNote;
        this.discount_percentage = i3;
        this.is_user_one = z3;
        this.ticket_id = i4;
        this.reminder_note = dealNote2;
        this.pop_up = popUpEntity;
        this.display_type = displayType;
        this.default_selection = i5;
    }
}
