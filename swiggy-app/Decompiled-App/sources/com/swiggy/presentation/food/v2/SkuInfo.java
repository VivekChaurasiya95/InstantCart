package com.swiggy.presentation.food.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Media;
import com.swiggy.gandalf.widgets.v2.Rating;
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
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B¯\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b$\u0010#R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010(\u001a\u0004\b)\u0010*R\u001a\u0010\u0012\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010.\u001a\u0004\b/\u00100R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010!\u001a\u0004\b1\u0010#R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010!\u001a\u0004\b2\u0010#R\u001a\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b3\u0010 R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u00104\u001a\u0004\b5\u00106R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00107\u001a\u0004\b8\u00109R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00107\u001a\u0004\b:\u00109¨\u0006;"}, d2 = {"Lcom/swiggy/presentation/food/v2/SkuInfo;", "Lcom/squareup/wire/Message;", "", "", "id", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "name", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "", "Lcom/swiggy/gandalf/widgets/v2/Media;", "media_files", "Lcom/swiggy/presentation/food/v2/Deal;", "deals", "Lcom/swiggy/presentation/food/v2/VendorInfo;", "vendor_info", "Lcom/swiggy/presentation/food/v2/Category;", "category", "", "show_separator", "Lcom/swiggy/gandalf/widgets/v2/Rating;", "rating", EntityTileTextContainer.TITLE, "subtitle", "icon", "Lcom/swiggy/gandalf/widgets/v2/Style;", ComposeSessionReplayConstants.CSS.STYLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/util/List;Ljava/util/List;Lcom/swiggy/presentation/food/v2/VendorInfo;Lcom/swiggy/presentation/food/v2/Category;ZLcom/swiggy/gandalf/widgets/v2/Rating;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Style;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getName", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getDescription", "Lcom/swiggy/presentation/food/v2/VendorInfo;", "getVendor_info", "()Lcom/swiggy/presentation/food/v2/VendorInfo;", "Lcom/swiggy/presentation/food/v2/Category;", "getCategory", "()Lcom/swiggy/presentation/food/v2/Category;", "Z", "getShow_separator", "()Z", "Lcom/swiggy/gandalf/widgets/v2/Rating;", "getRating", "()Lcom/swiggy/gandalf/widgets/v2/Rating;", "getTitle", "getSubtitle", "getIcon", "Lcom/swiggy/gandalf/widgets/v2/Style;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/Style;", "Ljava/util/List;", "getMedia_files", "()Ljava/util/List;", "getDeals", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SkuInfo extends Message {

    @NotNull
    public static final ProtoAdapter<SkuInfo> ADAPTER = new jb(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SkuInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.SkuInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/voucher.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Category#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 9)
    private final Category category;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Deal#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 7)
    @NotNull
    private final List<Deal> deals;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final TextInfo description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 14)
    @NotNull
    private final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Media#ADAPTER", jsonName = "mediaFiles", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 5)
    @NotNull
    private final List<Media> media_files;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final TextInfo name;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Rating#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 11)
    private final Rating rating;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showSeparator", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 10)
    private final boolean show_separator;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Style#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 15)
    private final com.swiggy.gandalf.widgets.v2.Style style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 13)
    private final TextInfo subtitle;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 12)
    private final TextInfo title;

    @WireField(adapter = "com.swiggy.presentation.food.v2.VendorInfo#ADAPTER", jsonName = "vendorInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 8)
    private final VendorInfo vendor_info;

    public SkuInfo(String str, TextInfo textInfo, TextInfo textInfo2, List list, List list2, VendorInfo vendorInfo, Category category, boolean z, Rating rating, TextInfo textInfo3, TextInfo textInfo4, String str2, com.swiggy.gandalf.widgets.v2.Style style, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : textInfo, (i2 & 4) != 0 ? null : textInfo2, (i2 & 8) != 0 ? EmptyList.f87280a : list, (i2 & 16) != 0 ? EmptyList.f87280a : list2, (i2 & 32) != 0 ? null : vendorInfo, (i2 & 64) != 0 ? null : category, (i2 & 128) != 0 ? false : z, (i2 & 256) != 0 ? null : rating, (i2 & 512) != 0 ? null : textInfo3, (i2 & 1024) != 0 ? null : textInfo4, (i2 & Barcode.FORMAT_PDF417) == 0 ? str2 : "", (i2 & 4096) == 0 ? style : null, (i2 & 8192) != 0 ? ByteString.f88811d : byteString);
    }

    public static SkuInfo a(SkuInfo skuInfo, TextInfo textInfo, TextInfo textInfo2, List list, List list2, VendorInfo vendorInfo, Category category, Rating rating, TextInfo textInfo3, TextInfo textInfo4, com.swiggy.gandalf.widgets.v2.Style style, ByteString byteString) {
        String str = skuInfo.id;
        boolean z = skuInfo.show_separator;
        String str2 = skuInfo.icon;
        skuInfo.getClass();
        return new SkuInfo(str, textInfo, textInfo2, list, list2, vendorInfo, category, z, rating, textInfo3, textInfo4, str2, style, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SkuInfo)) {
            return false;
        }
        SkuInfo skuInfo = (SkuInfo) obj;
        return Intrinsics.e(unknownFields(), skuInfo.unknownFields()) && Intrinsics.e(this.id, skuInfo.id) && Intrinsics.e(this.name, skuInfo.name) && Intrinsics.e(this.description, skuInfo.description) && Intrinsics.e(this.media_files, skuInfo.media_files) && Intrinsics.e(this.deals, skuInfo.deals) && Intrinsics.e(this.vendor_info, skuInfo.vendor_info) && Intrinsics.e(this.category, skuInfo.category) && this.show_separator == skuInfo.show_separator && Intrinsics.e(this.rating, skuInfo.rating) && Intrinsics.e(this.title, skuInfo.title) && Intrinsics.e(this.subtitle, skuInfo.subtitle) && Intrinsics.e(this.icon, skuInfo.icon) && Intrinsics.e(this.style, skuInfo.style);
    }

    public final Category getCategory() {
        return this.category;
    }

    @NotNull
    public final List<Deal> getDeals() {
        return this.deals;
    }

    public final TextInfo getDescription() {
        return this.description;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<Media> getMedia_files() {
        return this.media_files;
    }

    public final TextInfo getName() {
        return this.name;
    }

    public final Rating getRating() {
        return this.rating;
    }

    public final boolean getShow_separator() {
        return this.show_separator;
    }

    public final com.swiggy.gandalf.widgets.v2.Style getStyle() {
        return this.style;
    }

    public final TextInfo getSubtitle() {
        return this.subtitle;
    }

    public final TextInfo getTitle() {
        return this.title;
    }

    public final VendorInfo getVendor_info() {
        return this.vendor_info;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id);
        TextInfo textInfo = this.name;
        int iHashCode = (iB + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        TextInfo textInfo2 = this.description;
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d((iHashCode + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37, 37, this.media_files), 37, this.deals);
        VendorInfo vendorInfo = this.vendor_info;
        int iHashCode2 = (iD + (vendorInfo != null ? vendorInfo.hashCode() : 0)) * 37;
        Category category = this.category;
        int iC = defpackage.w.c((iHashCode2 + (category != null ? category.hashCode() : 0)) * 37, 37, this.show_separator);
        Rating rating = this.rating;
        int iHashCode3 = (iC + (rating != null ? rating.hashCode() : 0)) * 37;
        TextInfo textInfo3 = this.title;
        int iHashCode4 = (iHashCode3 + (textInfo3 != null ? textInfo3.hashCode() : 0)) * 37;
        TextInfo textInfo4 = this.subtitle;
        int iB2 = defpackage.w.b((iHashCode4 + (textInfo4 != null ? textInfo4.hashCode() : 0)) * 37, 37, this.icon);
        com.swiggy.gandalf.widgets.v2.Style style = this.style;
        int iHashCode5 = iB2 + (style != null ? style.hashCode() : 0);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        TextInfo textInfo = this.name;
        if (textInfo != null) {
            com.swiggy.gandalf.widgets.v2.h.z("name=", textInfo, arrayList);
        }
        TextInfo textInfo2 = this.description;
        if (textInfo2 != null) {
            com.swiggy.gandalf.widgets.v2.h.z("description=", textInfo2, arrayList);
        }
        if (!this.media_files.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("media_files=", arrayList, this.media_files);
        }
        if (!this.deals.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("deals=", arrayList, this.deals);
        }
        VendorInfo vendorInfo = this.vendor_info;
        if (vendorInfo != null) {
            arrayList.add("vendor_info=" + vendorInfo);
        }
        Category category = this.category;
        if (category != null) {
            arrayList.add("category=" + category);
        }
        com.appsflyer.internal.k.y("show_separator=", arrayList, this.show_separator);
        Rating rating = this.rating;
        if (rating != null) {
            arrayList.add("rating=" + rating);
        }
        TextInfo textInfo3 = this.title;
        if (textInfo3 != null) {
            com.swiggy.gandalf.widgets.v2.h.z("title=", textInfo3, arrayList);
        }
        TextInfo textInfo4 = this.subtitle;
        if (textInfo4 != null) {
            com.swiggy.gandalf.widgets.v2.h.z("subtitle=", textInfo4, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("icon=", Internal.sanitize(this.icon), arrayList);
        com.swiggy.gandalf.widgets.v2.Style style = this.style;
        if (style != null) {
            arrayList.add("style=" + style);
        }
        return CollectionsKt.b0(arrayList, ", ", "SkuInfo{", "}", null, 56);
    }

    public SkuInfo() {
        this(null, null, null, null, null, null, null, false, null, null, null, null, null, null, 16383, null);
    }

    public SkuInfo(@NotNull String str, TextInfo textInfo, TextInfo textInfo2, @NotNull List<Media> list, @NotNull List<Deal> list2, VendorInfo vendorInfo, Category category, boolean z, Rating rating, TextInfo textInfo3, TextInfo textInfo4, @NotNull String str2, com.swiggy.gandalf.widgets.v2.Style style, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.name = textInfo;
        this.description = textInfo2;
        this.vendor_info = vendorInfo;
        this.category = category;
        this.show_separator = z;
        this.rating = rating;
        this.title = textInfo3;
        this.subtitle = textInfo4;
        this.icon = str2;
        this.style = style;
        this.media_files = Internal.immutableCopyOf("media_files", list);
        this.deals = Internal.immutableCopyOf("deals", list2);
    }
}
