package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.PageOffset;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B[\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b!\u0010\"R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/swiggy/im/v1/ClusterCardContainer;", "Lcom/squareup/wire/Message;", "", "", "id", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "layout", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$ItemStyle;", "item_style", "Lcom/swiggy/gandalf/widgets/v2/PageOffset;", "next_offset", "", "Lcom/swiggy/gandalf/widgets/v2/Card;", "cards", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Layout;Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$ItemStyle;Lcom/swiggy/gandalf/widgets/v2/PageOffset;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "getLayout", "()Lcom/swiggy/gandalf/widgets/v2/Layout;", "Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$ItemStyle;", "getItem_style", "()Lcom/swiggy/gandalf/widgets/v2/MediaInfoLayoutCard$ItemStyle;", "Lcom/swiggy/gandalf/widgets/v2/PageOffset;", "getNext_offset", "()Lcom/swiggy/gandalf/widgets/v2/PageOffset;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/util/List;", "getCards", "()Ljava/util/List;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ClusterCardContainer extends Message {

    @NotNull
    public static final ProtoAdapter<ClusterCardContainer> ADAPTER = new s(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ClusterCardContainer.class), "type.googleapis.com/swiggy.im.v1.ClusterCardContainer", Syntax.PROTO_3, null, "swiggy/im/v1/cluster_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Card#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
    @NotNull
    private final List<Card> cards;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaInfoLayoutCard$ItemStyle#ADAPTER", jsonName = "itemStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final MediaInfoLayoutCard.ItemStyle item_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Layout layout;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PageOffset#ADAPTER", jsonName = "nextOffset", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final PageOffset next_offset;

    public ClusterCardContainer(String str, Layout layout, MediaInfoLayoutCard.ItemStyle itemStyle, PageOffset pageOffset, List list, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : layout, (i2 & 4) != 0 ? null : itemStyle, (i2 & 8) != 0 ? null : pageOffset, (i2 & 16) != 0 ? EmptyList.f87280a : list, (i2 & 32) != 0 ? null : analytics, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static ClusterCardContainer a(ClusterCardContainer clusterCardContainer, Layout layout, MediaInfoLayoutCard.ItemStyle itemStyle, PageOffset pageOffset, List list, Analytics analytics, ByteString byteString) {
        String str = clusterCardContainer.id;
        clusterCardContainer.getClass();
        return new ClusterCardContainer(str, layout, itemStyle, pageOffset, list, analytics, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClusterCardContainer)) {
            return false;
        }
        ClusterCardContainer clusterCardContainer = (ClusterCardContainer) obj;
        return Intrinsics.e(unknownFields(), clusterCardContainer.unknownFields()) && Intrinsics.e(this.id, clusterCardContainer.id) && Intrinsics.e(this.layout, clusterCardContainer.layout) && Intrinsics.e(this.item_style, clusterCardContainer.item_style) && Intrinsics.e(this.next_offset, clusterCardContainer.next_offset) && Intrinsics.e(this.cards, clusterCardContainer.cards) && Intrinsics.e(this.analytics, clusterCardContainer.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final List<Card> getCards() {
        return this.cards;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final MediaInfoLayoutCard.ItemStyle getItem_style() {
        return this.item_style;
    }

    public final Layout getLayout() {
        return this.layout;
    }

    public final PageOffset getNext_offset() {
        return this.next_offset;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.id);
        Layout layout = this.layout;
        int iHashCode = (iB + (layout != null ? layout.hashCode() : 0)) * 37;
        MediaInfoLayoutCard.ItemStyle itemStyle = this.item_style;
        int iHashCode2 = (iHashCode + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37;
        PageOffset pageOffset = this.next_offset;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode2 + (pageOffset != null ? pageOffset.hashCode() : 0)) * 37, 37, this.cards);
        Analytics analytics = this.analytics;
        int iHashCode3 = iD + (analytics != null ? analytics.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        Layout layout = this.layout;
        if (layout != null) {
            arrayList.add("layout=" + layout);
        }
        MediaInfoLayoutCard.ItemStyle itemStyle = this.item_style;
        if (itemStyle != null) {
            arrayList.add("item_style=" + itemStyle);
        }
        PageOffset pageOffset = this.next_offset;
        if (pageOffset != null) {
            arrayList.add("next_offset=" + pageOffset);
        }
        if (!this.cards.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("cards=", arrayList, this.cards);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "ClusterCardContainer{", "}", null, 56);
    }

    public ClusterCardContainer() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public ClusterCardContainer(@NotNull String str, Layout layout, MediaInfoLayoutCard.ItemStyle itemStyle, PageOffset pageOffset, @NotNull List<Card> list, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.layout = layout;
        this.item_style = itemStyle;
        this.next_offset = pageOffset;
        this.analytics = analytics;
        this.cards = Internal.immutableCopyOf("cards", list);
    }
}
