package com.swiggy.presentation.food.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Button;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.Media;
import com.swiggy.gandalf.widgets.v2.Tag;
import com.swiggy.gandalf.widgets.v2.TextContentWidget$ContentBlock;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b+\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0003HIJBÙ\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\t\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\t\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u0003\u0012\b\b\u0002\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b'\u0010&R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b(\u0010&R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b-\u0010.R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010/\u001a\u0004\b0\u00101R\u001a\u0010\u0010\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00102\u001a\u0004\b\u0010\u00103R\u001a\u0010\u0011\u001a\u00020\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00102\u001a\u0004\b4\u00103R\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010$\u001a\u0004\b5\u0010&R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00106\u001a\u0004\b7\u00108R\u001a\u0010\u001a\u001a\u00020\u00198\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u00109\u001a\u0004\b:\u0010;R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010<\u001a\u0004\b=\u0010>R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010?\u001a\u0004\b@\u0010AR\u001a\u0010\u001f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010$\u001a\u0004\bB\u0010&R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010C\u001a\u0004\bD\u0010ER \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010C\u001a\u0004\bF\u0010ER \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010C\u001a\u0004\bG\u0010E¨\u0006K"}, d2 = {"Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo;", "Lcom/squareup/wire/Message;", "", "", "id", "name", "rating", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", EntityTileTextContainer.TITLE, "", "secondary_info", "Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$Offers;", "offers", "Lcom/swiggy/gandalf/widgets/v2/Icon;", "brand_logo", "", "is_favourite", "promoted", "ad_tracking_id", "Lcom/swiggy/gandalf/widgets/v2/Tag;", "tags", "Lcom/swiggy/gandalf/widgets/v2/Button;", "primary_button", "Lcom/swiggy/gandalf/widgets/v2/Media;", "media_files", "Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$ContentAlignment;", "content_alignment", "Lcom/swiggy/presentation/food/v2/BookingSlots;", "slots", "Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$Content;", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "brand_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/util/List;Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$Offers;Lcom/swiggy/gandalf/widgets/v2/Icon;ZZLjava/lang/String;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Button;Ljava/util/List;Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$ContentAlignment;Lcom/swiggy/presentation/food/v2/BookingSlots;Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$Content;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getName", "getRating", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$Offers;", "getOffers", "()Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$Offers;", "Lcom/swiggy/gandalf/widgets/v2/Icon;", "getBrand_logo", "()Lcom/swiggy/gandalf/widgets/v2/Icon;", "Z", "()Z", "getPromoted", "getAd_tracking_id", "Lcom/swiggy/gandalf/widgets/v2/Button;", "getPrimary_button", "()Lcom/swiggy/gandalf/widgets/v2/Button;", "Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$ContentAlignment;", "getContent_alignment", "()Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$ContentAlignment;", "Lcom/swiggy/presentation/food/v2/BookingSlots;", "getSlots", "()Lcom/swiggy/presentation/food/v2/BookingSlots;", "Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$Content;", "getDescription", "()Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$Content;", "getBrand_id", "Ljava/util/List;", "getSecondary_info", "()Ljava/util/List;", "getTags", "getMedia_files", "ContentAlignment", "Content", "Offers", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutRestaurantInfo extends Message {

    @NotNull
    public static final ProtoAdapter<DineoutRestaurantInfo> ADAPTER = new l2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DineoutRestaurantInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.DineoutRestaurantInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dineout.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "adTrackingId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String ad_tracking_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "brandId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    @NotNull
    private final String brand_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Icon#ADAPTER", jsonName = "brandLogo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final com.swiggy.gandalf.widgets.v2.Icon brand_logo;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DineoutRestaurantInfo$ContentAlignment#ADAPTER", jsonName = "contentAlignment", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final ContentAlignment content_alignment;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DineoutRestaurantInfo$Content#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    private final Content description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isFavourite", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final boolean is_favourite;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Media#ADAPTER", jsonName = "mediaFiles", label = WireField.Label.REPEATED, schemaIndex = 12, tag = 13)
    @NotNull
    private final List<Media> media_files;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String name;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DineoutRestaurantInfo$Offers#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Offers offers;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Button#ADAPTER", jsonName = "primaryButton", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final Button primary_button;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final boolean promoted;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String rating;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", jsonName = "secondaryInfo", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
    @NotNull
    private final List<TextInfo> secondary_info;

    @WireField(adapter = "com.swiggy.presentation.food.v2.BookingSlots#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final BookingSlots slots;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Tag#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 10, tag = 11)
    @NotNull
    private final List<Tag> tags;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final TextInfo title;

    public DineoutRestaurantInfo(String str, String str2, String str3, TextInfo textInfo, List list, Offers offers, com.swiggy.gandalf.widgets.v2.Icon icon, boolean z, boolean z2, String str4, List list2, Button button, List list3, ContentAlignment contentAlignment, BookingSlots bookingSlots, Content content, String str5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : textInfo, (i2 & 16) != 0 ? EmptyList.f87280a : list, (i2 & 32) != 0 ? null : offers, (i2 & 64) != 0 ? null : icon, (i2 & 128) != 0 ? false : z, (i2 & 256) == 0 ? z2 : false, (i2 & 512) != 0 ? "" : str4, (i2 & 1024) != 0 ? EmptyList.f87280a : list2, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : button, (i2 & 4096) != 0 ? EmptyList.f87280a : list3, (i2 & 8192) != 0 ? ContentAlignment.CONTENT_ALIGNMENT_INVALID.INSTANCE : contentAlignment, (i2 & 16384) != 0 ? null : bookingSlots, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? null : content, (i2 & Streams.DEFAULT_BUFFER_SIZE) == 0 ? str5 : "", (i2 & 131072) != 0 ? ByteString.f88811d : byteString);
    }

    public static DineoutRestaurantInfo a(DineoutRestaurantInfo dineoutRestaurantInfo, TextInfo textInfo, List list, Offers offers, com.swiggy.gandalf.widgets.v2.Icon icon, List list2, Button button, List list3, BookingSlots bookingSlots, Content content, ByteString byteString) {
        String str = dineoutRestaurantInfo.id;
        String str2 = dineoutRestaurantInfo.name;
        String str3 = dineoutRestaurantInfo.rating;
        boolean z = dineoutRestaurantInfo.is_favourite;
        boolean z2 = dineoutRestaurantInfo.promoted;
        String str4 = dineoutRestaurantInfo.ad_tracking_id;
        ContentAlignment contentAlignment = dineoutRestaurantInfo.content_alignment;
        String str5 = dineoutRestaurantInfo.brand_id;
        dineoutRestaurantInfo.getClass();
        return new DineoutRestaurantInfo(str, str2, str3, textInfo, list, offers, icon, z, z2, str4, list2, button, list3, contentAlignment, bookingSlots, content, str5, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DineoutRestaurantInfo)) {
            return false;
        }
        DineoutRestaurantInfo dineoutRestaurantInfo = (DineoutRestaurantInfo) obj;
        return Intrinsics.e(unknownFields(), dineoutRestaurantInfo.unknownFields()) && Intrinsics.e(this.id, dineoutRestaurantInfo.id) && Intrinsics.e(this.name, dineoutRestaurantInfo.name) && Intrinsics.e(this.rating, dineoutRestaurantInfo.rating) && Intrinsics.e(this.title, dineoutRestaurantInfo.title) && Intrinsics.e(this.secondary_info, dineoutRestaurantInfo.secondary_info) && Intrinsics.e(this.offers, dineoutRestaurantInfo.offers) && Intrinsics.e(this.brand_logo, dineoutRestaurantInfo.brand_logo) && this.is_favourite == dineoutRestaurantInfo.is_favourite && this.promoted == dineoutRestaurantInfo.promoted && Intrinsics.e(this.ad_tracking_id, dineoutRestaurantInfo.ad_tracking_id) && Intrinsics.e(this.tags, dineoutRestaurantInfo.tags) && Intrinsics.e(this.primary_button, dineoutRestaurantInfo.primary_button) && Intrinsics.e(this.media_files, dineoutRestaurantInfo.media_files) && Intrinsics.e(this.content_alignment, dineoutRestaurantInfo.content_alignment) && Intrinsics.e(this.slots, dineoutRestaurantInfo.slots) && Intrinsics.e(this.description, dineoutRestaurantInfo.description) && Intrinsics.e(this.brand_id, dineoutRestaurantInfo.brand_id);
    }

    @NotNull
    public final String getAd_tracking_id() {
        return this.ad_tracking_id;
    }

    @NotNull
    public final String getBrand_id() {
        return this.brand_id;
    }

    public final com.swiggy.gandalf.widgets.v2.Icon getBrand_logo() {
        return this.brand_logo;
    }

    @NotNull
    public final ContentAlignment getContent_alignment() {
        return this.content_alignment;
    }

    public final Content getDescription() {
        return this.description;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<Media> getMedia_files() {
        return this.media_files;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final Offers getOffers() {
        return this.offers;
    }

    public final Button getPrimary_button() {
        return this.primary_button;
    }

    public final boolean getPromoted() {
        return this.promoted;
    }

    @NotNull
    public final String getRating() {
        return this.rating;
    }

    @NotNull
    public final List<TextInfo> getSecondary_info() {
        return this.secondary_info;
    }

    public final BookingSlots getSlots() {
        return this.slots;
    }

    @NotNull
    public final List<Tag> getTags() {
        return this.tags;
    }

    public final TextInfo getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id), 37, this.name), 37, this.rating);
        TextInfo textInfo = this.title;
        int iD = androidx.camera.camera2.internal.l.d((iB + (textInfo != null ? textInfo.hashCode() : 0)) * 37, 37, this.secondary_info);
        Offers offers = this.offers;
        int iHashCode = (iD + (offers != null ? offers.hashCode() : 0)) * 37;
        com.swiggy.gandalf.widgets.v2.Icon icon = this.brand_logo;
        int iD2 = androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.c(defpackage.w.c((iHashCode + (icon != null ? icon.hashCode() : 0)) * 37, 37, this.is_favourite), 37, this.promoted), 37, this.ad_tracking_id), 37, this.tags);
        Button button = this.primary_button;
        int iHashCode2 = (this.content_alignment.hashCode() + androidx.camera.camera2.internal.l.d((iD2 + (button != null ? button.hashCode() : 0)) * 37, 37, this.media_files)) * 37;
        BookingSlots bookingSlots = this.slots;
        int iHashCode3 = (iHashCode2 + (bookingSlots != null ? bookingSlots.hashCode() : 0)) * 37;
        Content content = this.description;
        int iHashCode4 = this.brand_id.hashCode() + ((iHashCode3 + (content != null ? content.hashCode() : 0)) * 37);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    /* JADX INFO: renamed from: is_favourite, reason: from getter */
    public final boolean getIs_favourite() {
        return this.is_favourite;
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
        com.google.android.gms.internal.ads.a.v("rating=", Internal.sanitize(this.rating), arrayList);
        TextInfo textInfo = this.title;
        if (textInfo != null) {
            com.swiggy.gandalf.widgets.v2.h.z("title=", textInfo, arrayList);
        }
        if (!this.secondary_info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("secondary_info=", arrayList, this.secondary_info);
        }
        Offers offers = this.offers;
        if (offers != null) {
            arrayList.add("offers=" + offers);
        }
        com.swiggy.gandalf.widgets.v2.Icon icon = this.brand_logo;
        if (icon != null) {
            arrayList.add("brand_logo=" + icon);
        }
        com.appsflyer.internal.k.y("is_favourite=", arrayList, this.is_favourite);
        com.appsflyer.internal.k.y("promoted=", arrayList, this.promoted);
        com.google.android.gms.internal.ads.a.v("ad_tracking_id=", Internal.sanitize(this.ad_tracking_id), arrayList);
        if (!this.tags.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("tags=", arrayList, this.tags);
        }
        Button button = this.primary_button;
        if (button != null) {
            arrayList.add("primary_button=" + button);
        }
        if (!this.media_files.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("media_files=", arrayList, this.media_files);
        }
        arrayList.add("content_alignment=" + this.content_alignment);
        BookingSlots bookingSlots = this.slots;
        if (bookingSlots != null) {
            arrayList.add("slots=" + bookingSlots);
        }
        Content content = this.description;
        if (content != null) {
            arrayList.add("description=" + content);
        }
        com.google.android.gms.internal.ads.a.v("brand_id=", Internal.sanitize(this.brand_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "DineoutRestaurantInfo{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$ContentAlignment;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "CONTENT_ALIGNMENT_INVALID", "CONTENT_ALIGNMENT_HORIZONTAL", "Unrecognized", "Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$ContentAlignment$CONTENT_ALIGNMENT_HORIZONTAL;", "Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$ContentAlignment$CONTENT_ALIGNMENT_INVALID;", "Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$ContentAlignment$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class ContentAlignment implements WireEnum {

        @NotNull
        public static final ProtoAdapter<ContentAlignment> ADAPTER = new n2(kotlin.jvm.internal.q.a(ContentAlignment.class), Syntax.PROTO_3, CONTENT_ALIGNMENT_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27089a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$ContentAlignment$CONTENT_ALIGNMENT_HORIZONTAL;", "Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$ContentAlignment;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CONTENT_ALIGNMENT_HORIZONTAL extends ContentAlignment {

            @NotNull
            public static final CONTENT_ALIGNMENT_HORIZONTAL INSTANCE = new CONTENT_ALIGNMENT_HORIZONTAL();

            private CONTENT_ALIGNMENT_HORIZONTAL() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CONTENT_ALIGNMENT_HORIZONTAL);
            }

            public final int hashCode() {
                return 840489584;
            }

            public final String toString() {
                return "CONTENT_ALIGNMENT_HORIZONTAL";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$ContentAlignment$CONTENT_ALIGNMENT_INVALID;", "Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$ContentAlignment;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CONTENT_ALIGNMENT_INVALID extends ContentAlignment {

            @NotNull
            public static final CONTENT_ALIGNMENT_INVALID INSTANCE = new CONTENT_ALIGNMENT_INVALID();

            private CONTENT_ALIGNMENT_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CONTENT_ALIGNMENT_INVALID);
            }

            public final int hashCode() {
                return 61480715;
            }

            public final String toString() {
                return "CONTENT_ALIGNMENT_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$ContentAlignment$Unrecognized;", "Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$ContentAlignment;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends ContentAlignment {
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

            @Override // com.swiggy.presentation.food.v2.DineoutRestaurantInfo.ContentAlignment, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27046a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private ContentAlignment(int i2) {
            this.f27089a = i2;
        }

        @NotNull
        public static final ContentAlignment fromValue(int i2) {
            if (i2 != 0) {
                return i2 != 1 ? new Unrecognized(i2) : CONTENT_ALIGNMENT_HORIZONTAL.INSTANCE;
            }
            return CONTENT_ALIGNMENT_INVALID.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27046a() {
            return this.f27089a;
        }

        public /* synthetic */ ContentAlignment(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\rB!\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$Offers;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$Offers$OfferInfo;", "offer_list", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lokio/ByteString;)V", "Ljava/util/List;", "getOffer_list", "()Ljava/util/List;", "OfferInfo", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Offers extends Message {

        @NotNull
        public static final ProtoAdapter<Offers> ADAPTER = new o2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Offers.class), "type.googleapis.com/swiggy.presentation.food.v2.DineoutRestaurantInfo.Offers", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dineout.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.presentation.food.v2.DineoutRestaurantInfo$Offers$OfferInfo#ADAPTER", jsonName = "offerList", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
        @NotNull
        private final List<OfferInfo> offer_list;

        public Offers(List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Offers)) {
                return false;
            }
            Offers offers = (Offers) obj;
            return Intrinsics.e(unknownFields(), offers.unknownFields()) && Intrinsics.e(this.offer_list, offers.offer_list);
        }

        @NotNull
        public final List<OfferInfo> getOffer_list() {
            return this.offer_list;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.offer_list.hashCode() + (unknownFields().hashCode() * 37);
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
            if (!this.offer_list.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("offer_list=", arrayList, this.offer_list);
            }
            return CollectionsKt.b0(arrayList, ", ", "Offers{", "}", null, 56);
        }

        public Offers() {
            this(null, null, 3, null);
        }

        public Offers(@NotNull List<OfferInfo> list, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.offer_list = Internal.immutableCopyOf("offer_list", list);
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B[\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u001b\u0010\u0014R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0012\u001a\u0004\b\u001c\u0010\u0014R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b \u0010\u0014¨\u0006!"}, d2 = {"Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$Offers$OfferInfo;", "Lcom/squareup/wire/Message;", "", "", "logo", "", "show_separator", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "icon", "background_color", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "corner_radius", "stroke_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;ZLcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getLogo", "()Ljava/lang/String;", "Z", "getShow_separator", "()Z", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getText", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getIcon", "getBackground_color", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "getCorner_radius", "()Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "getStroke_color", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class OfferInfo extends Message {

            @NotNull
            public static final ProtoAdapter<OfferInfo> ADAPTER = new p2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OfferInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.DineoutRestaurantInfo.Offers.OfferInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dineout.proto");
            private static final long serialVersionUID = 0;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
            @NotNull
            private final String background_color;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$CornerRadius#ADAPTER", jsonName = "cornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
            private final Layout.CornerRadius corner_radius;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
            @NotNull
            private final String icon;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
            @NotNull
            private final String logo;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showSeparator", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
            private final boolean show_separator;

            @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "strokeColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
            @NotNull
            private final String stroke_color;

            @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
            private final TextInfo text;

            public /* synthetic */ OfferInfo(String str, boolean z, TextInfo textInfo, String str2, String str3, Layout.CornerRadius cornerRadius, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? null : textInfo, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? null : cornerRadius, (i2 & 64) != 0 ? "" : str4, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
            }

            public static OfferInfo a(OfferInfo offerInfo, TextInfo textInfo, Layout.CornerRadius cornerRadius, ByteString byteString) {
                String str = offerInfo.logo;
                boolean z = offerInfo.show_separator;
                String str2 = offerInfo.icon;
                String str3 = offerInfo.background_color;
                String str4 = offerInfo.stroke_color;
                offerInfo.getClass();
                return new OfferInfo(str, z, textInfo, str2, str3, cornerRadius, str4, byteString);
            }

            public final boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof OfferInfo)) {
                    return false;
                }
                OfferInfo offerInfo = (OfferInfo) obj;
                return Intrinsics.e(unknownFields(), offerInfo.unknownFields()) && Intrinsics.e(this.logo, offerInfo.logo) && this.show_separator == offerInfo.show_separator && Intrinsics.e(this.text, offerInfo.text) && Intrinsics.e(this.icon, offerInfo.icon) && Intrinsics.e(this.background_color, offerInfo.background_color) && Intrinsics.e(this.corner_radius, offerInfo.corner_radius) && Intrinsics.e(this.stroke_color, offerInfo.stroke_color);
            }

            @NotNull
            public final String getBackground_color() {
                return this.background_color;
            }

            public final Layout.CornerRadius getCorner_radius() {
                return this.corner_radius;
            }

            @NotNull
            public final String getIcon() {
                return this.icon;
            }

            @NotNull
            public final String getLogo() {
                return this.logo;
            }

            public final boolean getShow_separator() {
                return this.show_separator;
            }

            @NotNull
            public final String getStroke_color() {
                return this.stroke_color;
            }

            public final TextInfo getText() {
                return this.text;
            }

            public final int hashCode() {
                int i2 = this.hashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iC = defpackage.w.c(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.logo), 37, this.show_separator);
                TextInfo textInfo = this.text;
                int iB = defpackage.w.b(defpackage.w.b((iC + (textInfo != null ? textInfo.hashCode() : 0)) * 37, 37, this.icon), 37, this.background_color);
                Layout.CornerRadius cornerRadius = this.corner_radius;
                int iHashCode = this.stroke_color.hashCode() + ((iB + (cornerRadius != null ? cornerRadius.hashCode() : 0)) * 37);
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
                com.google.android.gms.internal.ads.a.v("logo=", Internal.sanitize(this.logo), arrayList);
                com.appsflyer.internal.k.y("show_separator=", arrayList, this.show_separator);
                TextInfo textInfo = this.text;
                if (textInfo != null) {
                    com.swiggy.gandalf.widgets.v2.h.z("text=", textInfo, arrayList);
                }
                com.google.android.gms.internal.ads.a.v("icon=", Internal.sanitize(this.icon), arrayList);
                com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
                Layout.CornerRadius cornerRadius = this.corner_radius;
                if (cornerRadius != null) {
                    arrayList.add("corner_radius=" + cornerRadius);
                }
                com.google.android.gms.internal.ads.a.v("stroke_color=", Internal.sanitize(this.stroke_color), arrayList);
                return CollectionsKt.b0(arrayList, ", ", "OfferInfo{", "}", null, 56);
            }

            public OfferInfo() {
                this(null, false, null, null, null, null, null, null, 255, null);
            }

            public OfferInfo(@NotNull String str, boolean z, TextInfo textInfo, @NotNull String str2, @NotNull String str3, Layout.CornerRadius cornerRadius, @NotNull String str4, @NotNull ByteString byteString) {
                super(ADAPTER, byteString);
                this.logo = str;
                this.show_separator = z;
                this.text = textInfo;
                this.icon = str2;
                this.background_color = str3;
                this.corner_radius = cornerRadius;
                this.stroke_color = str4;
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo$Content;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/TextContentWidget$ContentBlock;", "info_list", "", "show_separator", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;ZLokio/ByteString;)V", "Z", "getShow_separator", "()Z", "Ljava/util/List;", "getInfo_list", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Content extends Message {

        @NotNull
        public static final ProtoAdapter<Content> ADAPTER = new m2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Content.class), "type.googleapis.com/swiggy.presentation.food.v2.DineoutRestaurantInfo.Content", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dineout.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextContentWidget$ContentBlock#ADAPTER", jsonName = "infoList", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
        @NotNull
        private final List<TextContentWidget$ContentBlock> info_list;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showSeparator", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final boolean show_separator;

        public Content(List list, boolean z, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static Content a(Content content, List list, ByteString byteString) {
            boolean z = content.show_separator;
            content.getClass();
            return new Content(list, z, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Content)) {
                return false;
            }
            Content content = (Content) obj;
            return Intrinsics.e(unknownFields(), content.unknownFields()) && Intrinsics.e(this.info_list, content.info_list) && this.show_separator == content.show_separator;
        }

        @NotNull
        public final List<TextContentWidget$ContentBlock> getInfo_list() {
            return this.info_list;
        }

        public final boolean getShow_separator() {
            return this.show_separator;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = Boolean.hashCode(this.show_separator) + androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.info_list);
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
            if (!this.info_list.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("info_list=", arrayList, this.info_list);
            }
            com.appsflyer.internal.k.y("show_separator=", arrayList, this.show_separator);
            return CollectionsKt.b0(arrayList, ", ", "Content{", "}", null, 56);
        }

        public Content() {
            this(null, false, null, 7, null);
        }

        public Content(@NotNull List<TextContentWidget$ContentBlock> list, boolean z, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.show_separator = z;
            this.info_list = Internal.immutableCopyOf("info_list", list);
        }
    }

    public DineoutRestaurantInfo() {
        this(null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, 262143, null);
    }

    public DineoutRestaurantInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, TextInfo textInfo, @NotNull List<TextInfo> list, Offers offers, com.swiggy.gandalf.widgets.v2.Icon icon, boolean z, boolean z2, @NotNull String str4, @NotNull List<Tag> list2, Button button, @NotNull List<Media> list3, @NotNull ContentAlignment contentAlignment, BookingSlots bookingSlots, Content content, @NotNull String str5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.name = str2;
        this.rating = str3;
        this.title = textInfo;
        this.offers = offers;
        this.brand_logo = icon;
        this.is_favourite = z;
        this.promoted = z2;
        this.ad_tracking_id = str4;
        this.primary_button = button;
        this.content_alignment = contentAlignment;
        this.slots = bookingSlots;
        this.description = content;
        this.brand_id = str5;
        this.secondary_info = Internal.immutableCopyOf("secondary_info", list);
        this.tags = Internal.immutableCopyOf("tags", list2);
        this.media_files = Internal.immutableCopyOf("media_files", list3);
    }
}
