package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BackgroundDetails;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.DynamicInfoV2;
import com.swiggy.gandalf.widgets.v2.MediaConfig;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Ba\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\"R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b#\u0010\"¨\u0006$"}, d2 = {"Lcom/swiggy/im/v1/ItemCollectionWithBannerCard;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/im/v1/ItemWidget;", "item_widgets", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/MediaConfig;", "media_config", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", "background_details", "Lcom/swiggy/gandalf/widgets/v2/DynamicInfoV2;", "dynamic_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/MediaConfig;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;Ljava/util/List;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/MediaConfig;", "getMedia_config", "()Lcom/swiggy/gandalf/widgets/v2/MediaConfig;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", "getBackground_details", "()Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", "Ljava/util/List;", "getItem_widgets", "()Ljava/util/List;", "getDynamic_info", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ItemCollectionWithBannerCard extends Message {

    @NotNull
    public static final ProtoAdapter<ItemCollectionWithBannerCard> ADAPTER = new x1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ItemCollectionWithBannerCard.class), "type.googleapis.com/swiggy.im.v1.ItemCollectionWithBannerCard", Syntax.PROTO_3, null, "swiggy/im/v1/item_collection_with_banner_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BackgroundDetails#ADAPTER", jsonName = "backgroundDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final BackgroundDetails background_details;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DynamicInfoV2#ADAPTER", jsonName = "dynamicInfo", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<DynamicInfoV2> dynamic_info;

    @WireField(adapter = "com.swiggy.im.v1.ItemWidget#ADAPTER", jsonName = "itemWidgets", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<ItemWidget> item_widgets;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaConfig#ADAPTER", jsonName = "mediaConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final MediaConfig media_config;

    public ItemCollectionWithBannerCard(List list, Analytics analytics, MediaConfig mediaConfig, Cta cta, BackgroundDetails backgroundDetails, List list2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : analytics, (i2 & 4) != 0 ? null : mediaConfig, (i2 & 8) != 0 ? null : cta, (i2 & 16) != 0 ? null : backgroundDetails, (i2 & 32) != 0 ? EmptyList.f87280a : list2, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItemCollectionWithBannerCard)) {
            return false;
        }
        ItemCollectionWithBannerCard itemCollectionWithBannerCard = (ItemCollectionWithBannerCard) obj;
        return Intrinsics.e(unknownFields(), itemCollectionWithBannerCard.unknownFields()) && Intrinsics.e(this.item_widgets, itemCollectionWithBannerCard.item_widgets) && Intrinsics.e(this.analytics, itemCollectionWithBannerCard.analytics) && Intrinsics.e(this.media_config, itemCollectionWithBannerCard.media_config) && Intrinsics.e(this.cta, itemCollectionWithBannerCard.cta) && Intrinsics.e(this.background_details, itemCollectionWithBannerCard.background_details) && Intrinsics.e(this.dynamic_info, itemCollectionWithBannerCard.dynamic_info);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final BackgroundDetails getBackground_details() {
        return this.background_details;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final List<DynamicInfoV2> getDynamic_info() {
        return this.dynamic_info;
    }

    @NotNull
    public final List<ItemWidget> getItem_widgets() {
        return this.item_widgets;
    }

    public final MediaConfig getMedia_config() {
        return this.media_config;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.item_widgets);
        Analytics analytics = this.analytics;
        int iHashCode = (iD + (analytics != null ? analytics.hashCode() : 0)) * 37;
        MediaConfig mediaConfig = this.media_config;
        int iHashCode2 = (iHashCode + (mediaConfig != null ? mediaConfig.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode3 = (iHashCode2 + (cta != null ? cta.hashCode() : 0)) * 37;
        BackgroundDetails backgroundDetails = this.background_details;
        int iHashCode4 = this.dynamic_info.hashCode() + ((iHashCode3 + (backgroundDetails != null ? backgroundDetails.hashCode() : 0)) * 37);
        this.hashCode = iHashCode4;
        return iHashCode4;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        if (!this.item_widgets.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("item_widgets=", arrayList, this.item_widgets);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        MediaConfig mediaConfig = this.media_config;
        if (mediaConfig != null) {
            arrayList.add("media_config=" + mediaConfig);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        BackgroundDetails backgroundDetails = this.background_details;
        if (backgroundDetails != null) {
            arrayList.add("background_details=" + backgroundDetails);
        }
        if (!this.dynamic_info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("dynamic_info=", arrayList, this.dynamic_info);
        }
        return CollectionsKt.b0(arrayList, ", ", "ItemCollectionWithBannerCard{", "}", null, 56);
    }

    public ItemCollectionWithBannerCard() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public ItemCollectionWithBannerCard(@NotNull List<ItemWidget> list, Analytics analytics, MediaConfig mediaConfig, Cta cta, BackgroundDetails backgroundDetails, @NotNull List<DynamicInfoV2> list2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.analytics = analytics;
        this.media_config = mediaConfig;
        this.cta = cta;
        this.background_details = backgroundDetails;
        this.item_widgets = Internal.immutableCopyOf("item_widgets", list);
        this.dynamic_info = Internal.immutableCopyOf("dynamic_info", list2);
    }
}
