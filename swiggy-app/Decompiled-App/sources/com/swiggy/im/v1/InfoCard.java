package com.swiggy.im.v1;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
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
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002'(Ba\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00000\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010!\u001a\u0004\b\"\u0010#R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00000\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010$\u001a\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lcom/swiggy/im/v1/InfoCard;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "", "expand", "Lcom/swiggy/im/v1/InfoCard$ViewType;", "view_type", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "", "additional_info", "Lcom/swiggy/im/v1/InfoCard$Styling;", "styling", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLcom/swiggy/im/v1/InfoCard$ViewType;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/util/List;Lcom/swiggy/im/v1/InfoCard$Styling;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getDescription", "Z", "getExpand", "()Z", "Lcom/swiggy/im/v1/InfoCard$ViewType;", "getView_type", "()Lcom/swiggy/im/v1/InfoCard$ViewType;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/im/v1/InfoCard$Styling;", "getStyling", "()Lcom/swiggy/im/v1/InfoCard$Styling;", "Ljava/util/List;", "getAdditional_info", "()Ljava/util/List;", "ViewType", "Styling", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InfoCard extends Message {

    @NotNull
    public static final ProtoAdapter<InfoCard> ADAPTER = new v0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(InfoCard.class), "type.googleapis.com/swiggy.im.v1.InfoCard", Syntax.PROTO_3, null, "swiggy/im/v1/info_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.im.v1.InfoCard#ADAPTER", jsonName = "additionalInfo", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<InfoCard> additional_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final boolean expand;

    @WireField(adapter = "com.swiggy.im.v1.InfoCard$Styling#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Styling styling;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    @WireField(adapter = "com.swiggy.im.v1.InfoCard$ViewType#ADAPTER", jsonName = "viewType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final ViewType view_type;

    public InfoCard(String str, String str2, boolean z, ViewType viewType, Analytics analytics, List list, Styling styling, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? ViewType.VIEW_TYPE_INVALID.INSTANCE : viewType, (i2 & 16) != 0 ? null : analytics, (i2 & 32) != 0 ? EmptyList.f87280a : list, (i2 & 64) != 0 ? null : styling, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static InfoCard a(InfoCard infoCard, Analytics analytics, List list, Styling styling, ByteString byteString) {
        String str = infoCard.title;
        String str2 = infoCard.description;
        boolean z = infoCard.expand;
        ViewType viewType = infoCard.view_type;
        infoCard.getClass();
        return new InfoCard(str, str2, z, viewType, analytics, list, styling, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof InfoCard)) {
            return false;
        }
        InfoCard infoCard = (InfoCard) obj;
        return Intrinsics.e(unknownFields(), infoCard.unknownFields()) && Intrinsics.e(this.title, infoCard.title) && Intrinsics.e(this.description, infoCard.description) && this.expand == infoCard.expand && Intrinsics.e(this.view_type, infoCard.view_type) && Intrinsics.e(this.analytics, infoCard.analytics) && Intrinsics.e(this.additional_info, infoCard.additional_info) && Intrinsics.e(this.styling, infoCard.styling);
    }

    @NotNull
    public final List<InfoCard> getAdditional_info() {
        return this.additional_info;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    public final boolean getExpand() {
        return this.expand;
    }

    public final Styling getStyling() {
        return this.styling;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final ViewType getView_type() {
        return this.view_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.view_type.hashCode() + defpackage.w.c(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.description), 37, this.expand)) * 37;
        Analytics analytics = this.analytics;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.additional_info);
        Styling styling = this.styling;
        int iHashCode2 = iD + (styling != null ? styling.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        com.appsflyer.internal.k.y("expand=", arrayList, this.expand);
        arrayList.add("view_type=" + this.view_type);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        if (!this.additional_info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("additional_info=", arrayList, this.additional_info);
        }
        Styling styling = this.styling;
        if (styling != null) {
            arrayList.add("styling=" + styling);
        }
        return CollectionsKt.b0(arrayList, ", ", "InfoCard{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/im/v1/InfoCard$ViewType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "VIEW_TYPE_INVALID", "VIEW_TYPE_INNER", "VIEW_TYPE_OUTER", "VIEW_TYPE_ITEM_PASS", "Unrecognized", "Companion", "Lcom/swiggy/im/v1/InfoCard$ViewType$Unrecognized;", "Lcom/swiggy/im/v1/InfoCard$ViewType$VIEW_TYPE_INNER;", "Lcom/swiggy/im/v1/InfoCard$ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/im/v1/InfoCard$ViewType$VIEW_TYPE_ITEM_PASS;", "Lcom/swiggy/im/v1/InfoCard$ViewType$VIEW_TYPE_OUTER;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class ViewType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<ViewType> ADAPTER = new x0(kotlin.jvm.internal.q.a(ViewType.class), Syntax.PROTO_3, VIEW_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26850a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/InfoCard$ViewType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/im/v1/InfoCard$ViewType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static ViewType a(int i2) {
                if (i2 == 0) {
                    return VIEW_TYPE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return VIEW_TYPE_INNER.INSTANCE;
                }
                if (i2 != 2) {
                    return i2 != 3 ? new Unrecognized(i2) : VIEW_TYPE_ITEM_PASS.INSTANCE;
                }
                return VIEW_TYPE_OUTER.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/InfoCard$ViewType$Unrecognized;", "Lcom/swiggy/im/v1/InfoCard$ViewType;", "", "value", "<init>", "(I)V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends ViewType {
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

            @Override // com.swiggy.im.v1.InfoCard.ViewType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26849a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/InfoCard$ViewType$VIEW_TYPE_INNER;", "Lcom/swiggy/im/v1/InfoCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_INNER extends ViewType {

            @NotNull
            public static final VIEW_TYPE_INNER INSTANCE = new VIEW_TYPE_INNER();

            private VIEW_TYPE_INNER() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_INNER);
            }

            public final int hashCode() {
                return -1690324906;
            }

            public final String toString() {
                return "VIEW_TYPE_INNER";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/InfoCard$ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/im/v1/InfoCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_INVALID extends ViewType {

            @NotNull
            public static final VIEW_TYPE_INVALID INSTANCE = new VIEW_TYPE_INVALID();

            private VIEW_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_INVALID);
            }

            public final int hashCode() {
                return -897331209;
            }

            public final String toString() {
                return "VIEW_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/InfoCard$ViewType$VIEW_TYPE_ITEM_PASS;", "Lcom/swiggy/im/v1/InfoCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_ITEM_PASS extends ViewType {

            @NotNull
            public static final VIEW_TYPE_ITEM_PASS INSTANCE = new VIEW_TYPE_ITEM_PASS();

            private VIEW_TYPE_ITEM_PASS() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_ITEM_PASS);
            }

            public final int hashCode() {
                return 978706397;
            }

            public final String toString() {
                return "VIEW_TYPE_ITEM_PASS";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/InfoCard$ViewType$VIEW_TYPE_OUTER;", "Lcom/swiggy/im/v1/InfoCard$ViewType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_OUTER extends ViewType {

            @NotNull
            public static final VIEW_TYPE_OUTER INSTANCE = new VIEW_TYPE_OUTER();

            private VIEW_TYPE_OUTER() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_OUTER);
            }

            public final int hashCode() {
                return -1684569477;
            }

            public final String toString() {
                return "VIEW_TYPE_OUTER";
            }
        }

        private ViewType(int i2) {
            this.f26850a = i2;
        }

        @NotNull
        public static final ViewType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26849a() {
            return this.f26850a;
        }

        public /* synthetic */ ViewType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/im/v1/InfoCard$Styling;", "Lcom/squareup/wire/Message;", "", "", "title_font_name", "description_font_name", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle_font_name", "()Ljava/lang/String;", "getDescription_font_name", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Styling extends Message {

        @NotNull
        public static final ProtoAdapter<Styling> ADAPTER = new w0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Styling.class), "type.googleapis.com/swiggy.im.v1.InfoCard.Styling", Syntax.PROTO_3, null, "swiggy/im/v1/info_card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "descriptionFontName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String description_font_name;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titleFontName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String title_font_name;

        public /* synthetic */ Styling(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static Styling a(Styling styling, ByteString byteString) {
            String str = styling.title_font_name;
            String str2 = styling.description_font_name;
            styling.getClass();
            return new Styling(str, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Styling)) {
                return false;
            }
            Styling styling = (Styling) obj;
            return Intrinsics.e(unknownFields(), styling.unknownFields()) && Intrinsics.e(this.title_font_name, styling.title_font_name) && Intrinsics.e(this.description_font_name, styling.description_font_name);
        }

        @NotNull
        public final String getDescription_font_name() {
            return this.description_font_name;
        }

        @NotNull
        public final String getTitle_font_name() {
            return this.title_font_name;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.description_font_name.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title_font_name);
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
            com.google.android.gms.internal.ads.a.v("title_font_name=", Internal.sanitize(this.title_font_name), arrayList);
            com.google.android.gms.internal.ads.a.v("description_font_name=", Internal.sanitize(this.description_font_name), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Styling{", "}", null, 56);
        }

        public Styling() {
            this(null, null, null, 7, null);
        }

        public Styling(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.title_font_name = str;
            this.description_font_name = str2;
        }
    }

    public InfoCard() {
        this(null, null, false, null, null, null, null, null, 255, null);
    }

    public InfoCard(@NotNull String str, @NotNull String str2, boolean z, @NotNull ViewType viewType, Analytics analytics, @NotNull List<InfoCard> list, Styling styling, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.description = str2;
        this.expand = z;
        this.view_type = viewType;
        this.analytics = analytics;
        this.styling = styling;
        this.additional_info = Internal.immutableCopyOf("additional_info", list);
    }
}
