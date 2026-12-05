package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aBI\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011R\u001a\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0016\u0010\u0011R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextChart;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "", "element", "Lcom/swiggy/gandalf/widgets/v2/TextChart$ChartType;", "type", "subtitle", CollectionLinkProcessor.THEME, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/TextChart$ChartType;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/TextChart$ChartType;", "getType", "()Lcom/swiggy/gandalf/widgets/v2/TextChart$ChartType;", "getSubtitle", "getTheme", "Ljava/util/List;", "getElement", "()Ljava/util/List;", "ChartType", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TextChart extends Message {

    @NotNull
    public static final ProtoAdapter<TextChart> ADAPTER = new wo(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TextChart.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.TextChart", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/text_chart.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<String> element;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String theme;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextChart$ChartType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final ChartType type;

    public TextChart(String str, List list, ChartType chartType, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? ChartType.CHART_TYPE_INVALID.INSTANCE : chartType, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static TextChart a(TextChart textChart, ByteString byteString) {
        String str = textChart.title;
        List<String> list = textChart.element;
        ChartType chartType = textChart.type;
        String str2 = textChart.subtitle;
        String str3 = textChart.theme;
        textChart.getClass();
        return new TextChart(str, list, chartType, str2, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TextChart)) {
            return false;
        }
        TextChart textChart = (TextChart) obj;
        return Intrinsics.e(unknownFields(), textChart.unknownFields()) && Intrinsics.e(this.title, textChart.title) && Intrinsics.e(this.element, textChart.element) && Intrinsics.e(this.type, textChart.type) && Intrinsics.e(this.subtitle, textChart.subtitle) && Intrinsics.e(this.theme, textChart.theme);
    }

    @NotNull
    public final List<String> getElement() {
        return this.element;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getTheme() {
        return this.theme;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final ChartType getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.theme.hashCode() + defpackage.w.b((this.type.hashCode() + androidx.camera.camera2.internal.l.d(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.element)) * 37, 37, this.subtitle);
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
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        if (!this.element.isEmpty()) {
            com.google.android.gms.internal.ads.a.v("element=", Internal.sanitize(this.element), arrayList);
        }
        arrayList.add("type=" + this.type);
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        com.google.android.gms.internal.ads.a.v("theme=", Internal.sanitize(this.theme), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "TextChart{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextChart$ChartType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "CHART_TYPE_INVALID", "CHART_TYPE_BULLET", "CHART_TYPE_NUMBERED", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/TextChart$ChartType$CHART_TYPE_BULLET;", "Lcom/swiggy/gandalf/widgets/v2/TextChart$ChartType$CHART_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/TextChart$ChartType$CHART_TYPE_NUMBERED;", "Lcom/swiggy/gandalf/widgets/v2/TextChart$ChartType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class ChartType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<ChartType> ADAPTER = new vo(kotlin.jvm.internal.q.a(ChartType.class), Syntax.PROTO_3, CHART_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26810a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextChart$ChartType$CHART_TYPE_BULLET;", "Lcom/swiggy/gandalf/widgets/v2/TextChart$ChartType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CHART_TYPE_BULLET extends ChartType {

            @NotNull
            public static final CHART_TYPE_BULLET INSTANCE = new CHART_TYPE_BULLET();

            private CHART_TYPE_BULLET() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CHART_TYPE_BULLET);
            }

            public final int hashCode() {
                return 180630576;
            }

            public final String toString() {
                return "CHART_TYPE_BULLET";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextChart$ChartType$CHART_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/TextChart$ChartType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CHART_TYPE_INVALID extends ChartType {

            @NotNull
            public static final CHART_TYPE_INVALID INSTANCE = new CHART_TYPE_INVALID();

            private CHART_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CHART_TYPE_INVALID);
            }

            public final int hashCode() {
                return -1264318359;
            }

            public final String toString() {
                return "CHART_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextChart$ChartType$CHART_TYPE_NUMBERED;", "Lcom/swiggy/gandalf/widgets/v2/TextChart$ChartType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CHART_TYPE_NUMBERED extends ChartType {

            @NotNull
            public static final CHART_TYPE_NUMBERED INSTANCE = new CHART_TYPE_NUMBERED();

            private CHART_TYPE_NUMBERED() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CHART_TYPE_NUMBERED);
            }

            public final int hashCode() {
                return 1245573462;
            }

            public final String toString() {
                return "CHART_TYPE_NUMBERED";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/TextChart$ChartType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/TextChart$ChartType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends ChartType {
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

            @Override // com.swiggy.gandalf.widgets.v2.TextChart.ChartType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26804a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private ChartType(int i2) {
            this.f26810a = i2;
        }

        @NotNull
        public static final ChartType fromValue(int i2) {
            if (i2 == 0) {
                return CHART_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : CHART_TYPE_NUMBERED.INSTANCE;
            }
            return CHART_TYPE_BULLET.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26804a() {
            return this.f26810a;
        }

        public /* synthetic */ ChartType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public TextChart() {
        this(null, null, null, null, null, null, 63, null);
    }

    public TextChart(@NotNull String str, @NotNull List<String> list, @NotNull ChartType chartType, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.type = chartType;
        this.subtitle = str2;
        this.theme = str3;
        this.element = Internal.immutableCopyOf("element", list);
    }
}
