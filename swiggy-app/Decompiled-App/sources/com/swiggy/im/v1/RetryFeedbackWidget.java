package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.LeftToRightLinearGradient;
import com.swiggy.gandalf.widgets.v2.SearchItem;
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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001*Bk\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\f\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b#\u0010\"R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010$\u001a\u0004\b%\u0010&R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/swiggy/im/v1/RetryFeedbackWidget;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "sub_title", "Lcom/swiggy/im/v1/RetryFeedbackWidget$TextStyleType;", "text_style_type", "Lcom/swiggy/gandalf/widgets/v2/LeftToRightLinearGradient;", "text_gradient", "", "min_items_in_row", "max_items_in_row", "", "Lcom/swiggy/gandalf/widgets/v2/SearchItem;", "search_items", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/im/v1/RetryFeedbackWidget$TextStyleType;Lcom/swiggy/gandalf/widgets/v2/LeftToRightLinearGradient;IILjava/util/List;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSub_title", "Lcom/swiggy/im/v1/RetryFeedbackWidget$TextStyleType;", "getText_style_type", "()Lcom/swiggy/im/v1/RetryFeedbackWidget$TextStyleType;", "Lcom/swiggy/gandalf/widgets/v2/LeftToRightLinearGradient;", "getText_gradient", "()Lcom/swiggy/gandalf/widgets/v2/LeftToRightLinearGradient;", "I", "getMin_items_in_row", "()I", "getMax_items_in_row", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/util/List;", "getSearch_items", "()Ljava/util/List;", "TextStyleType", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RetryFeedbackWidget extends Message {

    @NotNull
    public static final ProtoAdapter<RetryFeedbackWidget> ADAPTER = new o4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RetryFeedbackWidget.class), "type.googleapis.com/swiggy.im.v1.RetryFeedbackWidget", Syntax.PROTO_3, null, "swiggy/im/v1/retry_feedback_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxItemsInRow", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final int max_items_in_row;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "minItemsInRow", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final int min_items_in_row;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.SearchItem#ADAPTER", jsonName = "searchItems", label = WireField.Label.REPEATED, schemaIndex = 6, tag = 7)
    @NotNull
    private final List<SearchItem> search_items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String sub_title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LeftToRightLinearGradient#ADAPTER", jsonName = "textGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final LeftToRightLinearGradient text_gradient;

    @WireField(adapter = "com.swiggy.im.v1.RetryFeedbackWidget$TextStyleType#ADAPTER", jsonName = "textStyleType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final TextStyleType text_style_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    public RetryFeedbackWidget(String str, String str2, TextStyleType textStyleType, LeftToRightLinearGradient leftToRightLinearGradient, int i2, int i3, List list, Analytics analytics, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? TextStyleType.TEXT_STYLE_TYPE_INVALID.INSTANCE : textStyleType, (i4 & 8) != 0 ? null : leftToRightLinearGradient, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? 0 : i3, (i4 & 64) != 0 ? EmptyList.f87280a : list, (i4 & 128) != 0 ? null : analytics, (i4 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static RetryFeedbackWidget a(RetryFeedbackWidget retryFeedbackWidget, LeftToRightLinearGradient leftToRightLinearGradient, List list, Analytics analytics, ByteString byteString) {
        String str = retryFeedbackWidget.title;
        String str2 = retryFeedbackWidget.sub_title;
        TextStyleType textStyleType = retryFeedbackWidget.text_style_type;
        int i2 = retryFeedbackWidget.min_items_in_row;
        int i3 = retryFeedbackWidget.max_items_in_row;
        retryFeedbackWidget.getClass();
        return new RetryFeedbackWidget(str, str2, textStyleType, leftToRightLinearGradient, i2, i3, list, analytics, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RetryFeedbackWidget)) {
            return false;
        }
        RetryFeedbackWidget retryFeedbackWidget = (RetryFeedbackWidget) obj;
        return Intrinsics.e(unknownFields(), retryFeedbackWidget.unknownFields()) && Intrinsics.e(this.title, retryFeedbackWidget.title) && Intrinsics.e(this.sub_title, retryFeedbackWidget.sub_title) && Intrinsics.e(this.text_style_type, retryFeedbackWidget.text_style_type) && Intrinsics.e(this.text_gradient, retryFeedbackWidget.text_gradient) && this.min_items_in_row == retryFeedbackWidget.min_items_in_row && this.max_items_in_row == retryFeedbackWidget.max_items_in_row && Intrinsics.e(this.search_items, retryFeedbackWidget.search_items) && Intrinsics.e(this.analytics, retryFeedbackWidget.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final int getMax_items_in_row() {
        return this.max_items_in_row;
    }

    public final int getMin_items_in_row() {
        return this.min_items_in_row;
    }

    @NotNull
    public final List<SearchItem> getSearch_items() {
        return this.search_items;
    }

    @NotNull
    public final String getSub_title() {
        return this.sub_title;
    }

    public final LeftToRightLinearGradient getText_gradient() {
        return this.text_gradient;
    }

    @NotNull
    public final TextStyleType getText_style_type() {
        return this.text_style_type;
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
        int iHashCode = (this.text_style_type.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.sub_title)) * 37;
        LeftToRightLinearGradient leftToRightLinearGradient = this.text_gradient;
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.b(this.max_items_in_row, androidx.camera.camera2.internal.l.b(this.min_items_in_row, (iHashCode + (leftToRightLinearGradient != null ? leftToRightLinearGradient.hashCode() : 0)) * 37, 37), 37), 37, this.search_items);
        Analytics analytics = this.analytics;
        int iHashCode2 = iD + (analytics != null ? analytics.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("sub_title=", Internal.sanitize(this.sub_title), arrayList);
        arrayList.add("text_style_type=" + this.text_style_type);
        LeftToRightLinearGradient leftToRightLinearGradient = this.text_gradient;
        if (leftToRightLinearGradient != null) {
            arrayList.add("text_gradient=" + leftToRightLinearGradient);
        }
        com.appsflyer.internal.k.q(this.min_items_in_row, "min_items_in_row=", arrayList);
        com.appsflyer.internal.k.q(this.max_items_in_row, "max_items_in_row=", arrayList);
        if (!this.search_items.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("search_items=", arrayList, this.search_items);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "RetryFeedbackWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/im/v1/RetryFeedbackWidget$TextStyleType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "TEXT_STYLE_TYPE_INVALID", "TEXT_STYLE_TYPE_GRADIENT", "Unrecognized", "Lcom/swiggy/im/v1/RetryFeedbackWidget$TextStyleType$TEXT_STYLE_TYPE_GRADIENT;", "Lcom/swiggy/im/v1/RetryFeedbackWidget$TextStyleType$TEXT_STYLE_TYPE_INVALID;", "Lcom/swiggy/im/v1/RetryFeedbackWidget$TextStyleType$Unrecognized;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class TextStyleType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<TextStyleType> ADAPTER = new p4(kotlin.jvm.internal.q.a(TextStyleType.class), Syntax.PROTO_3, TEXT_STYLE_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26871a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/RetryFeedbackWidget$TextStyleType$TEXT_STYLE_TYPE_GRADIENT;", "Lcom/swiggy/im/v1/RetryFeedbackWidget$TextStyleType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TEXT_STYLE_TYPE_GRADIENT extends TextStyleType {

            @NotNull
            public static final TEXT_STYLE_TYPE_GRADIENT INSTANCE = new TEXT_STYLE_TYPE_GRADIENT();

            private TEXT_STYLE_TYPE_GRADIENT() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TEXT_STYLE_TYPE_GRADIENT);
            }

            public final int hashCode() {
                return 1933141656;
            }

            public final String toString() {
                return "TEXT_STYLE_TYPE_GRADIENT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/RetryFeedbackWidget$TextStyleType$TEXT_STYLE_TYPE_INVALID;", "Lcom/swiggy/im/v1/RetryFeedbackWidget$TextStyleType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TEXT_STYLE_TYPE_INVALID extends TextStyleType {

            @NotNull
            public static final TEXT_STYLE_TYPE_INVALID INSTANCE = new TEXT_STYLE_TYPE_INVALID();

            private TEXT_STYLE_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TEXT_STYLE_TYPE_INVALID);
            }

            public final int hashCode() {
                return 79589743;
            }

            public final String toString() {
                return "TEXT_STYLE_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/RetryFeedbackWidget$TextStyleType$Unrecognized;", "Lcom/swiggy/im/v1/RetryFeedbackWidget$TextStyleType;", "", "value", "<init>", "(I)V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends TextStyleType {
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

            @Override // com.swiggy.im.v1.RetryFeedbackWidget.TextStyleType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26909a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private TextStyleType(int i2) {
            this.f26871a = i2;
        }

        @NotNull
        public static final TextStyleType fromValue(int i2) {
            if (i2 != 0) {
                return i2 != 1 ? new Unrecognized(i2) : TEXT_STYLE_TYPE_GRADIENT.INSTANCE;
            }
            return TEXT_STYLE_TYPE_INVALID.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26909a() {
            return this.f26871a;
        }

        public /* synthetic */ TextStyleType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public RetryFeedbackWidget() {
        this(null, null, null, null, 0, 0, null, null, null, 511, null);
    }

    public RetryFeedbackWidget(@NotNull String str, @NotNull String str2, @NotNull TextStyleType textStyleType, LeftToRightLinearGradient leftToRightLinearGradient, int i2, int i3, @NotNull List<SearchItem> list, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.sub_title = str2;
        this.text_style_type = textStyleType;
        this.text_gradient = leftToRightLinearGradient;
        this.min_items_in_row = i2;
        this.max_items_in_row = i3;
        this.analytics = analytics;
        this.search_items = Internal.immutableCopyOf("search_items", list);
    }
}
