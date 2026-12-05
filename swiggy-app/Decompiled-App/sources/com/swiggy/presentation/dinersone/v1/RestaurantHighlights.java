package com.swiggy.presentation.dinersone.v1;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.ScrollAnchor;
import com.swiggy.gandalf.widgets.v2.Style;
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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002*+Bq\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u000b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010#\u001a\u0004\b$\u0010%R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b'\u0010(R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b)\u0010(¨\u0006,"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlights;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "", "element", "Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlights$TextIcon;", FirebaseAnalytics.Param.CONTENT, "", "row_count", "col_count", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "scroll_anchor", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "layout", "Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlights$RestaurantHighlightsType;", "type", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;IILcom/swiggy/gandalf/widgets/v2/ScrollAnchor;Lcom/swiggy/gandalf/widgets/v2/Layout;Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlights$RestaurantHighlightsType;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "I", "getRow_count", "()I", "getCol_count", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "getScroll_anchor", "()Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "getLayout", "()Lcom/swiggy/gandalf/widgets/v2/Layout;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlights$RestaurantHighlightsType;", "getType", "()Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlights$RestaurantHighlightsType;", "Ljava/util/List;", "getElement", "()Ljava/util/List;", "getContent", "TextIcon", "RestaurantHighlightsType", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestaurantHighlights extends Message {

    @NotNull
    public static final ProtoAdapter<RestaurantHighlights> ADAPTER = new t2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RestaurantHighlights.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.RestaurantHighlights", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "colCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final int col_count;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.RestaurantHighlights$TextIcon#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<TextIcon> content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<String> element;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Layout layout;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "rowCount", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final int row_count;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ScrollAnchor#ADAPTER", jsonName = "scrollAnchor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final ScrollAnchor scroll_anchor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.RestaurantHighlights$RestaurantHighlightsType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final RestaurantHighlightsType type;

    public RestaurantHighlights(String str, List list, List list2, int i2, int i3, ScrollAnchor scrollAnchor, Layout layout, RestaurantHighlightsType restaurantHighlightsType, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? EmptyList.f87280a : list, (i4 & 4) != 0 ? EmptyList.f87280a : list2, (i4 & 8) != 0 ? 0 : i2, (i4 & 16) != 0 ? 0 : i3, (i4 & 32) != 0 ? null : scrollAnchor, (i4 & 64) != 0 ? null : layout, (i4 & 128) != 0 ? RestaurantHighlightsType.RESTAURANT_HIGHLIGHTS_TYPE_INVALID.INSTANCE : restaurantHighlightsType, (i4 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static RestaurantHighlights a(RestaurantHighlights restaurantHighlights, List list, ScrollAnchor scrollAnchor, Layout layout, ByteString byteString) {
        String str = restaurantHighlights.title;
        List<String> list2 = restaurantHighlights.element;
        int i2 = restaurantHighlights.row_count;
        int i3 = restaurantHighlights.col_count;
        RestaurantHighlightsType restaurantHighlightsType = restaurantHighlights.type;
        restaurantHighlights.getClass();
        return new RestaurantHighlights(str, list2, list, i2, i3, scrollAnchor, layout, restaurantHighlightsType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RestaurantHighlights)) {
            return false;
        }
        RestaurantHighlights restaurantHighlights = (RestaurantHighlights) obj;
        return Intrinsics.e(unknownFields(), restaurantHighlights.unknownFields()) && Intrinsics.e(this.title, restaurantHighlights.title) && Intrinsics.e(this.element, restaurantHighlights.element) && Intrinsics.e(this.content, restaurantHighlights.content) && this.row_count == restaurantHighlights.row_count && this.col_count == restaurantHighlights.col_count && Intrinsics.e(this.scroll_anchor, restaurantHighlights.scroll_anchor) && Intrinsics.e(this.layout, restaurantHighlights.layout) && Intrinsics.e(this.type, restaurantHighlights.type);
    }

    public final int getCol_count() {
        return this.col_count;
    }

    @NotNull
    public final List<TextIcon> getContent() {
        return this.content;
    }

    @NotNull
    public final List<String> getElement() {
        return this.element;
    }

    public final Layout getLayout() {
        return this.layout;
    }

    public final int getRow_count() {
        return this.row_count;
    }

    public final ScrollAnchor getScroll_anchor() {
        return this.scroll_anchor;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final RestaurantHighlightsType getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = androidx.camera.camera2.internal.l.b(this.col_count, androidx.camera.camera2.internal.l.b(this.row_count, androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.element), 37, this.content), 37), 37);
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        int iHashCode = (iB + (scrollAnchor != null ? scrollAnchor.hashCode() : 0)) * 37;
        Layout layout = this.layout;
        int iHashCode2 = this.type.hashCode() + ((iHashCode + (layout != null ? layout.hashCode() : 0)) * 37);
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
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        if (!this.element.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("element=", Internal.sanitize(this.element), arrayList);
        }
        if (!this.content.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("content=", arrayList, this.content);
        }
        com.appsflyer.internal.k.q(this.row_count, "row_count=", arrayList);
        com.appsflyer.internal.k.q(this.col_count, "col_count=", arrayList);
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        if (scrollAnchor != null) {
            arrayList.add("scroll_anchor=" + scrollAnchor);
        }
        Layout layout = this.layout;
        if (layout != null) {
            arrayList.add("layout=" + layout);
        }
        arrayList.add("type=" + this.type);
        return CollectionsKt.b0(arrayList, ", ", "RestaurantHighlights{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlights$RestaurantHighlightsType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "RESTAURANT_HIGHLIGHTS_TYPE_INVALID", "RESTAURANT_HIGHLIGHTS_TYPE_RESTAURANT", "RESTAURANT_HIGHLIGHTS_TYPE_EVENT", "Unrecognized", "Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlights$RestaurantHighlightsType$RESTAURANT_HIGHLIGHTS_TYPE_EVENT;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlights$RestaurantHighlightsType$RESTAURANT_HIGHLIGHTS_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlights$RestaurantHighlightsType$RESTAURANT_HIGHLIGHTS_TYPE_RESTAURANT;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlights$RestaurantHighlightsType$Unrecognized;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class RestaurantHighlightsType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<RestaurantHighlightsType> ADAPTER = new u2(kotlin.jvm.internal.q.a(RestaurantHighlightsType.class), Syntax.PROTO_3, RESTAURANT_HIGHLIGHTS_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27057a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlights$RestaurantHighlightsType$RESTAURANT_HIGHLIGHTS_TYPE_EVENT;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlights$RestaurantHighlightsType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RESTAURANT_HIGHLIGHTS_TYPE_EVENT extends RestaurantHighlightsType {

            @NotNull
            public static final RESTAURANT_HIGHLIGHTS_TYPE_EVENT INSTANCE = new RESTAURANT_HIGHLIGHTS_TYPE_EVENT();

            private RESTAURANT_HIGHLIGHTS_TYPE_EVENT() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RESTAURANT_HIGHLIGHTS_TYPE_EVENT);
            }

            public final int hashCode() {
                return -1969835392;
            }

            public final String toString() {
                return "RESTAURANT_HIGHLIGHTS_TYPE_EVENT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlights$RestaurantHighlightsType$RESTAURANT_HIGHLIGHTS_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlights$RestaurantHighlightsType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RESTAURANT_HIGHLIGHTS_TYPE_INVALID extends RestaurantHighlightsType {

            @NotNull
            public static final RESTAURANT_HIGHLIGHTS_TYPE_INVALID INSTANCE = new RESTAURANT_HIGHLIGHTS_TYPE_INVALID();

            private RESTAURANT_HIGHLIGHTS_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RESTAURANT_HIGHLIGHTS_TYPE_INVALID);
            }

            public final int hashCode() {
                return 110087261;
            }

            public final String toString() {
                return "RESTAURANT_HIGHLIGHTS_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlights$RestaurantHighlightsType$RESTAURANT_HIGHLIGHTS_TYPE_RESTAURANT;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlights$RestaurantHighlightsType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class RESTAURANT_HIGHLIGHTS_TYPE_RESTAURANT extends RestaurantHighlightsType {

            @NotNull
            public static final RESTAURANT_HIGHLIGHTS_TYPE_RESTAURANT INSTANCE = new RESTAURANT_HIGHLIGHTS_TYPE_RESTAURANT();

            private RESTAURANT_HIGHLIGHTS_TYPE_RESTAURANT() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof RESTAURANT_HIGHLIGHTS_TYPE_RESTAURANT);
            }

            public final int hashCode() {
                return -1685974281;
            }

            public final String toString() {
                return "RESTAURANT_HIGHLIGHTS_TYPE_RESTAURANT";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlights$RestaurantHighlightsType$Unrecognized;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlights$RestaurantHighlightsType;", "", "value", "<init>", "(I)V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends RestaurantHighlightsType {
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

            @Override // com.swiggy.presentation.dinersone.v1.RestaurantHighlights.RestaurantHighlightsType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26772a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private RestaurantHighlightsType(int i2) {
            this.f27057a = i2;
        }

        @NotNull
        public static final RestaurantHighlightsType fromValue(int i2) {
            if (i2 == 0) {
                return RESTAURANT_HIGHLIGHTS_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : RESTAURANT_HIGHLIGHTS_TYPE_EVENT.INSTANCE;
            }
            return RESTAURANT_HIGHLIGHTS_TYPE_RESTAURANT.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26772a() {
            return this.f27057a;
        }

        public /* synthetic */ RestaurantHighlightsType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BI\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlights$TextIcon;", "Lcom/squareup/wire/Message;", "", "", "info", "icon", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", EntityTileTextContainer.TITLE, "subtitle", "Lcom/swiggy/gandalf/widgets/v2/Style;", "icon_dimension", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/Style;Lokio/ByteString;)V", "Ljava/lang/String;", "getInfo", "()Ljava/lang/String;", "getIcon", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getSubtitle", "Lcom/swiggy/gandalf/widgets/v2/Style;", "getIcon_dimension", "()Lcom/swiggy/gandalf/widgets/v2/Style;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class TextIcon extends Message {

        @NotNull
        public static final ProtoAdapter<TextIcon> ADAPTER = new v2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TextIcon.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.RestaurantHighlights.TextIcon", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String icon;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Style#ADAPTER", jsonName = "iconDimension", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final Style icon_dimension;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String info;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final TextInfo subtitle;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final TextInfo title;

        public /* synthetic */ TextIcon(String str, String str2, TextInfo textInfo, TextInfo textInfo2, Style style, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : textInfo, (i2 & 8) != 0 ? null : textInfo2, (i2 & 16) != 0 ? null : style, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
        }

        public static TextIcon a(TextIcon textIcon, TextInfo textInfo, TextInfo textInfo2, Style style, ByteString byteString) {
            String str = textIcon.info;
            String str2 = textIcon.icon;
            textIcon.getClass();
            return new TextIcon(str, str2, textInfo, textInfo2, style, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof TextIcon)) {
                return false;
            }
            TextIcon textIcon = (TextIcon) obj;
            return Intrinsics.e(unknownFields(), textIcon.unknownFields()) && Intrinsics.e(this.info, textIcon.info) && Intrinsics.e(this.icon, textIcon.icon) && Intrinsics.e(this.title, textIcon.title) && Intrinsics.e(this.subtitle, textIcon.subtitle) && Intrinsics.e(this.icon_dimension, textIcon.icon_dimension);
        }

        @NotNull
        public final String getIcon() {
            return this.icon;
        }

        public final Style getIcon_dimension() {
            return this.icon_dimension;
        }

        @NotNull
        public final String getInfo() {
            return this.info;
        }

        public final TextInfo getSubtitle() {
            return this.subtitle;
        }

        public final TextInfo getTitle() {
            return this.title;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.info), 37, this.icon);
            TextInfo textInfo = this.title;
            int iHashCode = (iB + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
            TextInfo textInfo2 = this.subtitle;
            int iHashCode2 = (iHashCode + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37;
            Style style = this.icon_dimension;
            int iHashCode3 = iHashCode2 + (style != null ? style.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("info=", Internal.sanitize(this.info), arrayList);
            com.google.android.gms.internal.ads.a.v("icon=", Internal.sanitize(this.icon), arrayList);
            TextInfo textInfo = this.title;
            if (textInfo != null) {
                com.swiggy.gandalf.widgets.v2.h.z("title=", textInfo, arrayList);
            }
            TextInfo textInfo2 = this.subtitle;
            if (textInfo2 != null) {
                com.swiggy.gandalf.widgets.v2.h.z("subtitle=", textInfo2, arrayList);
            }
            Style style = this.icon_dimension;
            if (style != null) {
                arrayList.add("icon_dimension=" + style);
            }
            return CollectionsKt.b0(arrayList, ", ", "TextIcon{", "}", null, 56);
        }

        public TextIcon() {
            this(null, null, null, null, null, null, 63, null);
        }

        public TextIcon(@NotNull String str, @NotNull String str2, TextInfo textInfo, TextInfo textInfo2, Style style, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.info = str;
            this.icon = str2;
            this.title = textInfo;
            this.subtitle = textInfo2;
            this.icon_dimension = style;
        }
    }

    public RestaurantHighlights() {
        this(null, null, null, 0, 0, null, null, null, null, 511, null);
    }

    public RestaurantHighlights(@NotNull String str, @NotNull List<String> list, @NotNull List<TextIcon> list2, int i2, int i3, ScrollAnchor scrollAnchor, Layout layout, @NotNull RestaurantHighlightsType restaurantHighlightsType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.row_count = i2;
        this.col_count = i3;
        this.scroll_anchor = scrollAnchor;
        this.layout = layout;
        this.type = restaurantHighlightsType;
        this.element = Internal.immutableCopyOf("element", list);
        this.content = Internal.immutableCopyOf(FirebaseAnalytics.Param.CONTENT, list2);
    }
}
