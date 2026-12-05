package com.swiggy.presentation.food.v2;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.HeaderWidget;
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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0012\u0013B-\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/swiggy/presentation/food/v2/COCList;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/food/v2/COCList$Collection;", "collection_list", "Lcom/swiggy/presentation/food/v2/Style;", ComposeSessionReplayConstants.CSS.STYLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/presentation/food/v2/Style;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/Style;", "getStyle", "()Lcom/swiggy/presentation/food/v2/Style;", "Ljava/util/List;", "getCollection_list", "()Ljava/util/List;", "Collection", "ContentList", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class COCList extends Message {

    @NotNull
    public static final ProtoAdapter<COCList> ADAPTER = new p0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(COCList.class), "type.googleapis.com/swiggy.presentation.food.v2.COCList", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/coc.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.COCList$Collection#ADAPTER", jsonName = "collectionList", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<Collection> collection_list;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Style#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Style style;

    public COCList(List list, Style style, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : style, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof COCList)) {
            return false;
        }
        COCList cOCList = (COCList) obj;
        return Intrinsics.e(unknownFields(), cOCList.unknownFields()) && Intrinsics.e(this.collection_list, cOCList.collection_list) && Intrinsics.e(this.style, cOCList.style);
    }

    @NotNull
    public final List<Collection> getCollection_list() {
        return this.collection_list;
    }

    public final Style getStyle() {
        return this.style;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.collection_list);
        Style style = this.style;
        int iHashCode = iD + (style != null ? style.hashCode() : 0);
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
        if (!this.collection_list.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("collection_list=", arrayList, this.collection_list);
        }
        Style style = this.style;
        if (style != null) {
            arrayList.add("style=" + style);
        }
        return CollectionsKt.b0(arrayList, ", ", "COCList{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/presentation/food/v2/COCList$ContentList;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/DynamicContentList;", "dineout_list", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/DynamicContentList;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/DynamicContentList;", "getDineout_list", "()Lcom/swiggy/presentation/food/v2/DynamicContentList;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ContentList extends Message {

        @NotNull
        public static final ProtoAdapter<ContentList> ADAPTER = new q0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ContentList.class), "type.googleapis.com/swiggy.presentation.food.v2.COCList.ContentList", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/coc.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.presentation.food.v2.DynamicContentList#ADAPTER", jsonName = "dineoutList", oneofName = "content_list", schemaIndex = 0, tag = 1)
        private final DynamicContentList dineout_list;

        public /* synthetic */ ContentList(DynamicContentList dynamicContentList, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : dynamicContentList, (i2 & 2) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ContentList)) {
                return false;
            }
            ContentList contentList = (ContentList) obj;
            return Intrinsics.e(unknownFields(), contentList.unknownFields()) && Intrinsics.e(this.dineout_list, contentList.dineout_list);
        }

        public final DynamicContentList getDineout_list() {
            return this.dineout_list;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            DynamicContentList dynamicContentList = this.dineout_list;
            int iHashCode2 = iHashCode + (dynamicContentList != null ? dynamicContentList.hashCode() : 0);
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
            DynamicContentList dynamicContentList = this.dineout_list;
            if (dynamicContentList != null) {
                arrayList.add("dineout_list=" + dynamicContentList);
            }
            return CollectionsKt.b0(arrayList, ", ", "ContentList{", "}", null, 56);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ContentList() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        public ContentList(DynamicContentList dynamicContentList, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.dineout_list = dynamicContentList;
        }
    }

    public COCList(@NotNull List<Collection> list, Style style, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.style = style;
        this.collection_list = Internal.immutableCopyOf("collection_list", list);
    }

    public COCList() {
        this(null, null, null, 7, null);
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BA\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/presentation/food/v2/COCList$Collection;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/HeaderWidget;", "header_", "Lcom/swiggy/presentation/food/v2/COCList$ContentList;", FirebaseAnalytics.Param.CONTENT, "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/presentation/food/v2/Style;", ComposeSessionReplayConstants.CSS.STYLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/HeaderWidget;Lcom/swiggy/presentation/food/v2/COCList$ContentList;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/presentation/food/v2/Style;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/HeaderWidget;", "getHeader_", "()Lcom/swiggy/gandalf/widgets/v2/HeaderWidget;", "Lcom/swiggy/presentation/food/v2/COCList$ContentList;", "getContent", "()Lcom/swiggy/presentation/food/v2/COCList$ContentList;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/presentation/food/v2/Style;", "getStyle", "()Lcom/swiggy/presentation/food/v2/Style;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Collection extends Message {

        @NotNull
        public static final ProtoAdapter<Collection> ADAPTER = new o0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Collection.class), "type.googleapis.com/swiggy.presentation.food.v2.COCList.Collection", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/coc.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final Analytics analytics;

        @WireField(adapter = "com.swiggy.presentation.food.v2.COCList$ContentList#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final ContentList content;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.HeaderWidget#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final HeaderWidget header_;

        @WireField(adapter = "com.swiggy.presentation.food.v2.Style#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final Style style;

        public /* synthetic */ Collection(HeaderWidget headerWidget, ContentList contentList, Analytics analytics, Style style, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : headerWidget, (i2 & 2) != 0 ? null : contentList, (i2 & 4) != 0 ? null : analytics, (i2 & 8) != 0 ? null : style, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Collection)) {
                return false;
            }
            Collection collection = (Collection) obj;
            return Intrinsics.e(unknownFields(), collection.unknownFields()) && Intrinsics.e(this.header_, collection.header_) && Intrinsics.e(this.content, collection.content) && Intrinsics.e(this.analytics, collection.analytics) && Intrinsics.e(this.style, collection.style);
        }

        public final Analytics getAnalytics() {
            return this.analytics;
        }

        public final ContentList getContent() {
            return this.content;
        }

        public final HeaderWidget getHeader_() {
            return this.header_;
        }

        public final Style getStyle() {
            return this.style;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            HeaderWidget headerWidget = this.header_;
            int iHashCode2 = (iHashCode + (headerWidget != null ? headerWidget.hashCode() : 0)) * 37;
            ContentList contentList = this.content;
            int iHashCode3 = (iHashCode2 + (contentList != null ? contentList.hashCode() : 0)) * 37;
            Analytics analytics = this.analytics;
            int iHashCode4 = (iHashCode3 + (analytics != null ? analytics.hashCode() : 0)) * 37;
            Style style = this.style;
            int iHashCode5 = iHashCode4 + (style != null ? style.hashCode() : 0);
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
            HeaderWidget headerWidget = this.header_;
            if (headerWidget != null) {
                arrayList.add("header_=" + headerWidget);
            }
            ContentList contentList = this.content;
            if (contentList != null) {
                arrayList.add("content=" + contentList);
            }
            Analytics analytics = this.analytics;
            if (analytics != null) {
                com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
            }
            Style style = this.style;
            if (style != null) {
                arrayList.add("style=" + style);
            }
            return CollectionsKt.b0(arrayList, ", ", "Collection{", "}", null, 56);
        }

        public Collection() {
            this(null, null, null, null, null, 31, null);
        }

        public Collection(HeaderWidget headerWidget, ContentList contentList, Analytics analytics, Style style, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.header_ = headerWidget;
            this.content = contentList;
            this.analytics = analytics;
            this.style = style;
        }
    }
}
