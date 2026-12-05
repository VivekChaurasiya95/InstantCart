package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import io.michaelrocks.paranoid.DeobfuscatorHelper;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0095\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0019\u001a\u0004\b!\u0010\u001bR\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b\"\u0010\u001bR\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b#\u0010\u001bR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b*\u0010\u001bR\u001a\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b+\u0010\u001bR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b-\u0010.¨\u0006/"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Collection;", "Lcom/squareup/wire/Message;", "", "", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, EntityTileTextContainer.TITLE, "sub_title", "", "Lcom/swiggy/gandalf/widgets/v2/Card;", "cards", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "tracking_id", "header_image_id", "id", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/GroupingInfo;", "group_by", "highlight_pre_string", "highlight_post_string", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/GroupingInfo;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getImage", "()Ljava/lang/String;", "getTitle", "getSub_title", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getTracking_id", "getHeader_image_id", "getId", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/GroupingInfo;", "getGroup_by", "()Lcom/swiggy/gandalf/widgets/v2/GroupingInfo;", "getHighlight_pre_string", "getHighlight_post_string", "Ljava/util/List;", "getCards", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Collection extends Message {

    @NotNull
    public static final ProtoAdapter<Collection> ADAPTER = new r3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Collection.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Collection", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/collection.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Card#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
    @NotNull
    private final List<Card> cards;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GroupingInfo#ADAPTER", jsonName = "groupBy", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final GroupingInfo group_by;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "headerImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String header_image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "highlightPostString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String highlight_post_string;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "highlightPreString", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final String highlight_pre_string;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String sub_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "trackingId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String tracking_id;

    public Collection(String str, String str2, String str3, List list, Cta cta, String str4, String str5, String str6, Analytics analytics, GroupingInfo groupingInfo, String str7, String str8, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? EmptyList.f87280a : list, (i2 & 16) != 0 ? null : cta, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? "" : str5, (i2 & 128) != 0 ? "" : str6, (i2 & 256) != 0 ? null : analytics, (i2 & 512) == 0 ? groupingInfo : null, (i2 & 1024) != 0 ? "" : str7, (i2 & Barcode.FORMAT_PDF417) == 0 ? str8 : "", (i2 & 4096) != 0 ? ByteString.f88811d : byteString);
    }

    public static Collection a(Collection collection, List list, Cta cta, Analytics analytics, GroupingInfo groupingInfo, ByteString byteString) {
        String str = collection.image;
        String str2 = collection.title;
        String str3 = collection.sub_title;
        String str4 = collection.tracking_id;
        String str5 = collection.header_image_id;
        String str6 = collection.id;
        String str7 = collection.highlight_pre_string;
        String str8 = collection.highlight_post_string;
        collection.getClass();
        return new Collection(str, str2, str3, list, cta, str4, str5, str6, analytics, groupingInfo, str7, str8, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Collection)) {
            return false;
        }
        Collection collection = (Collection) obj;
        return Intrinsics.e(unknownFields(), collection.unknownFields()) && Intrinsics.e(this.image, collection.image) && Intrinsics.e(this.title, collection.title) && Intrinsics.e(this.sub_title, collection.sub_title) && Intrinsics.e(this.cards, collection.cards) && Intrinsics.e(this.cta, collection.cta) && Intrinsics.e(this.tracking_id, collection.tracking_id) && Intrinsics.e(this.header_image_id, collection.header_image_id) && Intrinsics.e(this.id, collection.id) && Intrinsics.e(this.analytics, collection.analytics) && Intrinsics.e(this.group_by, collection.group_by) && Intrinsics.e(this.highlight_pre_string, collection.highlight_pre_string) && Intrinsics.e(this.highlight_post_string, collection.highlight_post_string);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final List<Card> getCards() {
        return this.cards;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final GroupingInfo getGroup_by() {
        return this.group_by;
    }

    @NotNull
    public final String getHeader_image_id() {
        return this.header_image_id;
    }

    @NotNull
    public final String getHighlight_post_string() {
        return this.highlight_post_string;
    }

    @NotNull
    public final String getHighlight_pre_string() {
        return this.highlight_pre_string;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    @NotNull
    public final String getSub_title() {
        return this.sub_title;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTracking_id() {
        return this.tracking_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.image), 37, this.title), 37, this.sub_title), 37, this.cards);
        Cta cta = this.cta;
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b((iD + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.tracking_id), 37, this.header_image_id), 37, this.id);
        Analytics analytics = this.analytics;
        int iHashCode = (iB + (analytics != null ? analytics.hashCode() : 0)) * 37;
        GroupingInfo groupingInfo = this.group_by;
        int iHashCode2 = this.highlight_post_string.hashCode() + defpackage.w.b((iHashCode + (groupingInfo != null ? groupingInfo.hashCode() : 0)) * 37, 37, this.highlight_pre_string);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("image=", Internal.sanitize(this.image), arrayList);
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("sub_title=", Internal.sanitize(this.sub_title), arrayList);
        if (!this.cards.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("cards=", arrayList, this.cards);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("tracking_id=", Internal.sanitize(this.tracking_id), arrayList);
        com.google.android.gms.internal.ads.a.v("header_image_id=", Internal.sanitize(this.header_image_id), arrayList);
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        GroupingInfo groupingInfo = this.group_by;
        if (groupingInfo != null) {
            arrayList.add("group_by=" + groupingInfo);
        }
        com.google.android.gms.internal.ads.a.v("highlight_pre_string=", Internal.sanitize(this.highlight_pre_string), arrayList);
        com.google.android.gms.internal.ads.a.v("highlight_post_string=", Internal.sanitize(this.highlight_post_string), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Collection{", "}", null, 56);
    }

    public Collection() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH, null);
    }

    public Collection(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull List<Card> list, Cta cta, @NotNull String str4, @NotNull String str5, @NotNull String str6, Analytics analytics, GroupingInfo groupingInfo, @NotNull String str7, @NotNull String str8, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.image = str;
        this.title = str2;
        this.sub_title = str3;
        this.cta = cta;
        this.tracking_id = str4;
        this.header_image_id = str5;
        this.id = str6;
        this.analytics = analytics;
        this.group_by = groupingInfo;
        this.highlight_pre_string = str7;
        this.highlight_post_string = str8;
        this.cards = Internal.immutableCopyOf("cards", list);
    }
}
