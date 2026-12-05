package com.swiggy.gandalf.widgets.v2;

import com.google.firebase.messaging.Constants;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\n&'()*+,-./BY\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b!\u0010\"R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010%¨\u00060"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Facet;", "facets", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Icon;", "icon", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FacetWidgetType;", "type", "Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "background_gradient", "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Icon;Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FacetWidgetType;Lcom/swiggy/gandalf/widgets/v2/GradientStyle;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Icon;", "getIcon", "()Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Icon;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FacetWidgetType;", "getType", "()Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FacetWidgetType;", "Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "getBackground_gradient", "()Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "Ljava/lang/String;", "getWidget_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/util/List;", "getFacets", "()Ljava/util/List;", "Facet", "FilterToolTip", "FtueBehaviour", "FacetInfo", "RangeSelection", "SelectType", "ViewType", "Type", "Icon", "FacetWidgetType", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FacetWidget extends Message {

    @NotNull
    public static final ProtoAdapter<FacetWidget> ADAPTER = new v6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FacetWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FacetWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/facet_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GradientStyle#ADAPTER", jsonName = "backgroundGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final GradientStyle background_gradient;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FacetWidget$Facet#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<Facet> facets;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FacetWidget$Icon#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Icon icon;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FacetWidget$FacetWidgetType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final FacetWidgetType type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String widget_id;

    public FacetWidget(List list, Icon icon, FacetWidgetType facetWidgetType, GradientStyle gradientStyle, String str, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : icon, (i2 & 4) != 0 ? FacetWidgetType.FACET_WIDGET_TYPE_INVALID.INSTANCE : facetWidgetType, (i2 & 8) != 0 ? null : gradientStyle, (i2 & 16) != 0 ? "" : str, (i2 & 32) != 0 ? null : analytics, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static FacetWidget a(FacetWidget facetWidget, List list, Icon icon, GradientStyle gradientStyle, Analytics analytics, ByteString byteString) {
        FacetWidgetType facetWidgetType = facetWidget.type;
        String str = facetWidget.widget_id;
        facetWidget.getClass();
        return new FacetWidget(list, icon, facetWidgetType, gradientStyle, str, analytics, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FacetWidget)) {
            return false;
        }
        FacetWidget facetWidget = (FacetWidget) obj;
        return Intrinsics.e(unknownFields(), facetWidget.unknownFields()) && Intrinsics.e(this.facets, facetWidget.facets) && Intrinsics.e(this.icon, facetWidget.icon) && Intrinsics.e(this.type, facetWidget.type) && Intrinsics.e(this.background_gradient, facetWidget.background_gradient) && Intrinsics.e(this.widget_id, facetWidget.widget_id) && Intrinsics.e(this.analytics, facetWidget.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final GradientStyle getBackground_gradient() {
        return this.background_gradient;
    }

    @NotNull
    public final List<Facet> getFacets() {
        return this.facets;
    }

    public final Icon getIcon() {
        return this.icon;
    }

    @NotNull
    public final FacetWidgetType getType() {
        return this.type;
    }

    @NotNull
    public final String getWidget_id() {
        return this.widget_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.facets);
        Icon icon = this.icon;
        int iHashCode = (this.type.hashCode() + ((iD + (icon != null ? icon.hashCode() : 0)) * 37)) * 37;
        GradientStyle gradientStyle = this.background_gradient;
        int iB = defpackage.w.b((iHashCode + (gradientStyle != null ? gradientStyle.hashCode() : 0)) * 37, 37, this.widget_id);
        Analytics analytics = this.analytics;
        int iHashCode2 = iB + (analytics != null ? analytics.hashCode() : 0);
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
        if (!this.facets.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("facets=", arrayList, this.facets);
        }
        Icon icon = this.icon;
        if (icon != null) {
            arrayList.add("icon=" + icon);
        }
        arrayList.add("type=" + this.type);
        GradientStyle gradientStyle = this.background_gradient;
        if (gradientStyle != null) {
            arrayList.add("background_gradient=" + gradientStyle);
        }
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "FacetWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FacetWidgetType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "FACET_WIDGET_TYPE_INVALID", "FACET_WIDGET_TYPE_DEFAULT", "FACET_WIDGET_TYPE_FLATTENED", "FACET_WIDGET_TYPE_FLATTENED_CIRCLE", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FacetWidgetType$FACET_WIDGET_TYPE_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FacetWidgetType$FACET_WIDGET_TYPE_FLATTENED;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FacetWidgetType$FACET_WIDGET_TYPE_FLATTENED_CIRCLE;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FacetWidgetType$FACET_WIDGET_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FacetWidgetType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class FacetWidgetType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<FacetWidgetType> ADAPTER = new y6(kotlin.jvm.internal.q.a(FacetWidgetType.class), Syntax.PROTO_3, FACET_WIDGET_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26721a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FacetWidgetType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FacetWidgetType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static FacetWidgetType a(int i2) {
                if (i2 == 0) {
                    return FACET_WIDGET_TYPE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return FACET_WIDGET_TYPE_DEFAULT.INSTANCE;
                }
                if (i2 != 2) {
                    return i2 != 3 ? new Unrecognized(i2) : FACET_WIDGET_TYPE_FLATTENED_CIRCLE.INSTANCE;
                }
                return FACET_WIDGET_TYPE_FLATTENED.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FacetWidgetType$FACET_WIDGET_TYPE_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FacetWidgetType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FACET_WIDGET_TYPE_DEFAULT extends FacetWidgetType {

            @NotNull
            public static final FACET_WIDGET_TYPE_DEFAULT INSTANCE = new FACET_WIDGET_TYPE_DEFAULT();

            private FACET_WIDGET_TYPE_DEFAULT() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FACET_WIDGET_TYPE_DEFAULT);
            }

            public final int hashCode() {
                return -915941440;
            }

            public final String toString() {
                return "FACET_WIDGET_TYPE_DEFAULT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FacetWidgetType$FACET_WIDGET_TYPE_FLATTENED;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FacetWidgetType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FACET_WIDGET_TYPE_FLATTENED extends FacetWidgetType {

            @NotNull
            public static final FACET_WIDGET_TYPE_FLATTENED INSTANCE = new FACET_WIDGET_TYPE_FLATTENED();

            private FACET_WIDGET_TYPE_FLATTENED() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FACET_WIDGET_TYPE_FLATTENED);
            }

            public final int hashCode() {
                return 643667810;
            }

            public final String toString() {
                return "FACET_WIDGET_TYPE_FLATTENED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FacetWidgetType$FACET_WIDGET_TYPE_FLATTENED_CIRCLE;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FacetWidgetType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FACET_WIDGET_TYPE_FLATTENED_CIRCLE extends FacetWidgetType {

            @NotNull
            public static final FACET_WIDGET_TYPE_FLATTENED_CIRCLE INSTANCE = new FACET_WIDGET_TYPE_FLATTENED_CIRCLE();

            private FACET_WIDGET_TYPE_FLATTENED_CIRCLE() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FACET_WIDGET_TYPE_FLATTENED_CIRCLE);
            }

            public final int hashCode() {
                return 345859149;
            }

            public final String toString() {
                return "FACET_WIDGET_TYPE_FLATTENED_CIRCLE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FacetWidgetType$FACET_WIDGET_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FacetWidgetType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class FACET_WIDGET_TYPE_INVALID extends FacetWidgetType {

            @NotNull
            public static final FACET_WIDGET_TYPE_INVALID INSTANCE = new FACET_WIDGET_TYPE_INVALID();

            private FACET_WIDGET_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof FACET_WIDGET_TYPE_INVALID);
            }

            public final int hashCode() {
                return -500960394;
            }

            public final String toString() {
                return "FACET_WIDGET_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FacetWidgetType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FacetWidgetType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends FacetWidgetType {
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

            @Override // com.swiggy.gandalf.widgets.v2.FacetWidget.FacetWidgetType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26724a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private FacetWidgetType(int i2) {
            this.f26721a = i2;
        }

        @NotNull
        public static final FacetWidgetType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26724a() {
            return this.f26721a;
        }

        public /* synthetic */ FacetWidgetType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$SelectType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "SELECT_TYPE_INVALID", "SELECT_TYPE_SINGLESELECT", "SELECT_TYPE_MULTISELECT", "SELECT_TYPE_RANGE", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$SelectType$SELECT_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$SelectType$SELECT_TYPE_MULTISELECT;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$SelectType$SELECT_TYPE_RANGE;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$SelectType$SELECT_TYPE_SINGLESELECT;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$SelectType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class SelectType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<SelectType> ADAPTER = new d7(kotlin.jvm.internal.q.a(SelectType.class), Syntax.PROTO_3, SELECT_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26722a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$SelectType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$SelectType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static SelectType a(int i2) {
                if (i2 == 0) {
                    return SELECT_TYPE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return SELECT_TYPE_SINGLESELECT.INSTANCE;
                }
                if (i2 != 2) {
                    return i2 != 3 ? new Unrecognized(i2) : SELECT_TYPE_RANGE.INSTANCE;
                }
                return SELECT_TYPE_MULTISELECT.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$SelectType$SELECT_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$SelectType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class SELECT_TYPE_INVALID extends SelectType {

            @NotNull
            public static final SELECT_TYPE_INVALID INSTANCE = new SELECT_TYPE_INVALID();

            private SELECT_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof SELECT_TYPE_INVALID);
            }

            public final int hashCode() {
                return -130713421;
            }

            public final String toString() {
                return "SELECT_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$SelectType$SELECT_TYPE_MULTISELECT;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$SelectType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class SELECT_TYPE_MULTISELECT extends SelectType {

            @NotNull
            public static final SELECT_TYPE_MULTISELECT INSTANCE = new SELECT_TYPE_MULTISELECT();

            private SELECT_TYPE_MULTISELECT() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof SELECT_TYPE_MULTISELECT);
            }

            public final int hashCode() {
                return -641582031;
            }

            public final String toString() {
                return "SELECT_TYPE_MULTISELECT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$SelectType$SELECT_TYPE_RANGE;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$SelectType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class SELECT_TYPE_RANGE extends SelectType {

            @NotNull
            public static final SELECT_TYPE_RANGE INSTANCE = new SELECT_TYPE_RANGE();

            private SELECT_TYPE_RANGE() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof SELECT_TYPE_RANGE);
            }

            public final int hashCode() {
                return 1710572281;
            }

            public final String toString() {
                return "SELECT_TYPE_RANGE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$SelectType$SELECT_TYPE_SINGLESELECT;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$SelectType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class SELECT_TYPE_SINGLESELECT extends SelectType {

            @NotNull
            public static final SELECT_TYPE_SINGLESELECT INSTANCE = new SELECT_TYPE_SINGLESELECT();

            private SELECT_TYPE_SINGLESELECT() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof SELECT_TYPE_SINGLESELECT);
            }

            public final int hashCode() {
                return 1570814440;
            }

            public final String toString() {
                return "SELECT_TYPE_SINGLESELECT";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$SelectType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$SelectType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends SelectType {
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

            @Override // com.swiggy.gandalf.widgets.v2.FacetWidget.SelectType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26724a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private SelectType(int i2) {
            this.f26722a = i2;
        }

        @NotNull
        public static final SelectType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26724a() {
            return this.f26722a;
        }

        public /* synthetic */ SelectType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Type;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "TYPE_INVALID", "TYPE_FIXED", "TYPE_QUICK", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Type$TYPE_FIXED;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Type$TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Type$TYPE_QUICK;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Type$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class Type implements WireEnum {

        @NotNull
        public static final ProtoAdapter<Type> ADAPTER = new e7(kotlin.jvm.internal.q.a(Type.class), Syntax.PROTO_3, TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26723a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Type$TYPE_FIXED;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Type;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TYPE_FIXED extends Type {

            @NotNull
            public static final TYPE_FIXED INSTANCE = new TYPE_FIXED();

            private TYPE_FIXED() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TYPE_FIXED);
            }

            public final int hashCode() {
                return 1303261165;
            }

            public final String toString() {
                return "TYPE_FIXED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Type$TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Type;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TYPE_INVALID extends Type {

            @NotNull
            public static final TYPE_INVALID INSTANCE = new TYPE_INVALID();

            private TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TYPE_INVALID);
            }

            public final int hashCode() {
                return 1107229744;
            }

            public final String toString() {
                return "TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Type$TYPE_QUICK;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Type;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TYPE_QUICK extends Type {

            @NotNull
            public static final TYPE_QUICK INSTANCE = new TYPE_QUICK();

            private TYPE_QUICK() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TYPE_QUICK);
            }

            public final int hashCode() {
                return 1313762918;
            }

            public final String toString() {
                return "TYPE_QUICK";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Type$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Type;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends Type {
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

            @Override // com.swiggy.gandalf.widgets.v2.FacetWidget.Type, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26724a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private Type(int i2) {
            this.f26723a = i2;
        }

        @NotNull
        public static final Type fromValue(int i2) {
            if (i2 == 0) {
                return TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : TYPE_QUICK.INSTANCE;
            }
            return TYPE_FIXED.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26724a() {
            return this.f26723a;
        }

        public /* synthetic */ Type(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$ViewType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "VIEW_TYPE_INVALID", "VIEW_TYPE_HALF_CARD", "VIEW_TYPE_POP_UP", "VIEW_TYPE_FLATTENED", "VIEW_TYPE_OVERLAY", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$ViewType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$ViewType$VIEW_TYPE_FLATTENED;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$ViewType$VIEW_TYPE_HALF_CARD;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$ViewType$VIEW_TYPE_OVERLAY;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$ViewType$VIEW_TYPE_POP_UP;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class ViewType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<ViewType> ADAPTER = new f7(kotlin.jvm.internal.q.a(ViewType.class), Syntax.PROTO_3, VIEW_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26724a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$ViewType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$ViewType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static ViewType a(int i2) {
                if (i2 == 0) {
                    return VIEW_TYPE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return VIEW_TYPE_HALF_CARD.INSTANCE;
                }
                if (i2 == 2) {
                    return VIEW_TYPE_POP_UP.INSTANCE;
                }
                if (i2 != 3) {
                    return i2 != 4 ? new Unrecognized(i2) : VIEW_TYPE_OVERLAY.INSTANCE;
                }
                return VIEW_TYPE_FLATTENED.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$ViewType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$ViewType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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

            @Override // com.swiggy.gandalf.widgets.v2.FacetWidget.ViewType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26724a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$ViewType$VIEW_TYPE_FLATTENED;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$ViewType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_FLATTENED extends ViewType {

            @NotNull
            public static final VIEW_TYPE_FLATTENED INSTANCE = new VIEW_TYPE_FLATTENED();

            private VIEW_TYPE_FLATTENED() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_FLATTENED);
            }

            public final int hashCode() {
                return 1345069119;
            }

            public final String toString() {
                return "VIEW_TYPE_FLATTENED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$ViewType$VIEW_TYPE_HALF_CARD;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$ViewType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_HALF_CARD extends ViewType {

            @NotNull
            public static final VIEW_TYPE_HALF_CARD INSTANCE = new VIEW_TYPE_HALF_CARD();

            private VIEW_TYPE_HALF_CARD() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_HALF_CARD);
            }

            public final int hashCode() {
                return 815967832;
            }

            public final String toString() {
                return "VIEW_TYPE_HALF_CARD";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$ViewType$VIEW_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$ViewType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
                return 550047635;
            }

            public final String toString() {
                return "VIEW_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$ViewType$VIEW_TYPE_OVERLAY;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$ViewType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_OVERLAY extends ViewType {

            @NotNull
            public static final VIEW_TYPE_OVERLAY INSTANCE = new VIEW_TYPE_OVERLAY();

            private VIEW_TYPE_OVERLAY() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_OVERLAY);
            }

            public final int hashCode() {
                return 1793941996;
            }

            public final String toString() {
                return "VIEW_TYPE_OVERLAY";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$ViewType$VIEW_TYPE_POP_UP;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$ViewType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class VIEW_TYPE_POP_UP extends ViewType {

            @NotNull
            public static final VIEW_TYPE_POP_UP INSTANCE = new VIEW_TYPE_POP_UP();

            private VIEW_TYPE_POP_UP() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof VIEW_TYPE_POP_UP);
            }

            public final int hashCode() {
                return -750909907;
            }

            public final String toString() {
                return "VIEW_TYPE_POP_UP";
            }
        }

        private ViewType(int i2) {
            this.f26724a = i2;
        }

        @NotNull
        public static final ViewType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26724a() {
            return this.f26724a;
        }

        public /* synthetic */ ViewType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b4\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BÇ\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u000b\u0012\b\b\u0002\u0010!\u001a\u00020 \u0012\b\b\u0002\u0010\"\u001a\u00020\u0003\u0012\b\b\u0002\u0010#\u001a\u00020\u0003\u0012\b\b\u0002\u0010$\u001a\u00020\u0003\u0012\b\b\u0002\u0010%\u001a\u00020\u0003\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(\u0012\b\b\u0002\u0010*\u001a\u00020\u0010\u0012\b\b\u0002\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010/\u001a\u0004\b0\u00101R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010/\u001a\u0004\b2\u00101R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00103\u001a\u0004\b4\u00105R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00106\u001a\u0004\b7\u00108R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00109\u001a\u0004\b:\u0010;R\u001a\u0010\u000f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00106\u001a\u0004\b<\u00108R\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010/\u001a\u0004\b@\u00101R\u001a\u0010\u0013\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00106\u001a\u0004\bA\u00108R\u001a\u0010\u0014\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00106\u001a\u0004\bB\u00108R\u001a\u0010\u0015\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010/\u001a\u0004\bC\u00101R\u001a\u0010\u0016\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010/\u001a\u0004\bD\u00101R\u001a\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010/\u001a\u0004\bE\u00101R\u001a\u0010\u0018\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010/\u001a\u0004\bF\u00101R\u001a\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010/\u001a\u0004\bG\u00101R\u001a\u0010\u001a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010/\u001a\u0004\bH\u00101R\u001a\u0010\u001b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010/\u001a\u0004\bI\u00101R\u001a\u0010\u001c\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010/\u001a\u0004\bJ\u00101R\u001a\u0010\u001d\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010/\u001a\u0004\bK\u00101R\u001a\u0010\u001e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010/\u001a\u0004\bL\u00101R\u001a\u0010\u001f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u00106\u001a\u0004\bM\u00108R\u001a\u0010!\u001a\u00020 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010N\u001a\u0004\bO\u0010PR\u001a\u0010\"\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010/\u001a\u0004\bQ\u00101R\u001a\u0010#\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010/\u001a\u0004\bR\u00101R\u001a\u0010$\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010/\u001a\u0004\bS\u00101R\u001a\u0010%\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010/\u001a\u0004\bT\u00101R\u001c\u0010'\u001a\u0004\u0018\u00010&8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010U\u001a\u0004\bV\u0010WR\u001c\u0010)\u001a\u0004\u0018\u00010(8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010X\u001a\u0004\bY\u0010ZR\u001a\u0010*\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010=\u001a\u0004\b[\u0010?R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\\\u001a\u0004\b]\u0010^¨\u0006_"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Facet;", "Lcom/squareup/wire/Message;", "", "", Constants.ScionAnalytics.PARAM_LABEL, "id", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$SelectType;", "selection", "", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FacetInfo;", "facet_info", "", "hidden", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$ViewType;", "view_type", "can_search", "", "first_view_length", "sub_label", "all_filters", "open_filter", "icon", "selected_icon", "tool_tip_text", "default_selection", "lottie", "selected_lottie", "shadow_color", "selected_shadow_color", "highlight_color", "selected_highlight_color", "filter_animate", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Type;", "type", "selected_text_color", "unselected_text_color", "selected_background_color", "unselected_background_color", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$RangeSelection;", "range", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FilterToolTip;", "tool_tip", "ranking", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FacetWidget$SelectType;Ljava/util/List;ZLcom/swiggy/gandalf/widgets/v2/FacetWidget$ViewType;ZILjava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/swiggy/gandalf/widgets/v2/FacetWidget$Type;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FacetWidget$RangeSelection;Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FilterToolTip;ILokio/ByteString;)V", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "getId", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$SelectType;", "getSelection", "()Lcom/swiggy/gandalf/widgets/v2/FacetWidget$SelectType;", "Z", "getHidden", "()Z", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$ViewType;", "getView_type", "()Lcom/swiggy/gandalf/widgets/v2/FacetWidget$ViewType;", "getCan_search", "I", "getFirst_view_length", "()I", "getSub_label", "getAll_filters", "getOpen_filter", "getIcon", "getSelected_icon", "getTool_tip_text", "getDefault_selection", "getLottie", "getSelected_lottie", "getShadow_color", "getSelected_shadow_color", "getHighlight_color", "getSelected_highlight_color", "getFilter_animate", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Type;", "getType", "()Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Type;", "getSelected_text_color", "getUnselected_text_color", "getSelected_background_color", "getUnselected_background_color", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$RangeSelection;", "getRange", "()Lcom/swiggy/gandalf/widgets/v2/FacetWidget$RangeSelection;", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FilterToolTip;", "getTool_tip", "()Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FilterToolTip;", "getRanking", "Ljava/util/List;", "getFacet_info", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Facet extends Message {

        @NotNull
        public static final ProtoAdapter<Facet> ADAPTER = new w6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Facet.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FacetWidget.Facet", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/facet_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "allFilters", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
        private final boolean all_filters;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "canSearch", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        private final boolean can_search;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "defaultSelection", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
        @NotNull
        private final String default_selection;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FacetWidget$FacetInfo#ADAPTER", jsonName = "facetInfo", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
        @NotNull
        private final List<FacetInfo> facet_info;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "filterAnimate", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 21, tag = 22)
        private final boolean filter_animate;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "firstViewLength", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        private final int first_view_length;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final boolean hidden;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "highlightColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
        @NotNull
        private final String highlight_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
        @NotNull
        private final String icon;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String label;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
        @NotNull
        private final String lottie;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "openFilter", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
        private final boolean open_filter;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FacetWidget$RangeSelection#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED, tag = 28)
        private final RangeSelection range;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 29, tag = 30)
        private final int ranking;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedBackgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 25, tag = 26)
        @NotNull
        private final String selected_background_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedHighlightColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = 21)
        @NotNull
        private final String selected_highlight_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
        @NotNull
        private final String selected_icon;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedLottie", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
        @NotNull
        private final String selected_lottie;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedShadowColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
        @NotNull
        private final String selected_shadow_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 23, tag = 24)
        @NotNull
        private final String selected_text_color;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FacetWidget$SelectType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final SelectType selection;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "shadowColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
        @NotNull
        private final String shadow_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subLabel", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
        @NotNull
        private final String sub_label;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FacetWidget$FilterToolTip#ADAPTER", jsonName = "toolTip", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 28, tag = 29)
        private final FilterToolTip tool_tip;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "toolTipText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
        @NotNull
        private final String tool_tip_text;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FacetWidget$Type#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 22, tag = 23)
        @NotNull
        private final Type type;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedBackgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 26, tag = GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED)
        @NotNull
        private final String unselected_background_color;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 24, tag = 25)
        @NotNull
        private final String unselected_text_color;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FacetWidget$ViewType#ADAPTER", jsonName = "viewType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        @NotNull
        private final ViewType view_type;

        public Facet(String str, String str2, SelectType selectType, List list, boolean z, ViewType viewType, boolean z2, int i2, String str3, boolean z3, boolean z4, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, boolean z5, Type type, String str14, String str15, String str16, String str17, RangeSelection rangeSelection, FilterToolTip filterToolTip, int i3, ByteString byteString, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this((i4 & 1) != 0 ? "" : str, (i4 & 2) != 0 ? "" : str2, (i4 & 4) != 0 ? SelectType.SELECT_TYPE_INVALID.INSTANCE : selectType, (i4 & 8) != 0 ? EmptyList.f87280a : list, (i4 & 16) != 0 ? false : z, (i4 & 32) != 0 ? ViewType.VIEW_TYPE_INVALID.INSTANCE : viewType, (i4 & 64) != 0 ? false : z2, (i4 & 128) != 0 ? 0 : i2, (i4 & 256) != 0 ? "" : str3, (i4 & 512) != 0 ? false : z3, (i4 & 1024) != 0 ? false : z4, (i4 & Barcode.FORMAT_PDF417) != 0 ? "" : str4, (i4 & 4096) != 0 ? "" : str5, (i4 & 8192) != 0 ? "" : str6, (i4 & 16384) != 0 ? "" : str7, (i4 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? "" : str8, (i4 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? "" : str9, (i4 & 131072) != 0 ? "" : str10, (i4 & 262144) != 0 ? "" : str11, (i4 & 524288) != 0 ? "" : str12, (i4 & 1048576) != 0 ? "" : str13, (i4 & 2097152) != 0 ? false : z5, (i4 & 4194304) != 0 ? Type.TYPE_INVALID.INSTANCE : type, (i4 & 8388608) != 0 ? "" : str14, (i4 & 16777216) != 0 ? "" : str15, (i4 & 33554432) != 0 ? "" : str16, (i4 & 67108864) == 0 ? str17 : "", (i4 & 134217728) != 0 ? null : rangeSelection, (i4 & 268435456) == 0 ? filterToolTip : null, (i4 & 536870912) != 0 ? 0 : i3, (i4 & 1073741824) != 0 ? ByteString.f88811d : byteString);
        }

        public static Facet a(Facet facet, List list, RangeSelection rangeSelection, FilterToolTip filterToolTip, ByteString byteString) {
            String str = facet.label;
            String str2 = facet.id;
            SelectType selectType = facet.selection;
            boolean z = facet.hidden;
            ViewType viewType = facet.view_type;
            boolean z2 = facet.can_search;
            int i2 = facet.first_view_length;
            String str3 = facet.sub_label;
            boolean z3 = facet.all_filters;
            boolean z4 = facet.open_filter;
            String str4 = facet.icon;
            String str5 = facet.selected_icon;
            String str6 = facet.tool_tip_text;
            String str7 = facet.default_selection;
            String str8 = facet.lottie;
            String str9 = facet.selected_lottie;
            String str10 = facet.shadow_color;
            String str11 = facet.selected_shadow_color;
            String str12 = facet.highlight_color;
            String str13 = facet.selected_highlight_color;
            boolean z5 = facet.filter_animate;
            Type type = facet.type;
            String str14 = facet.selected_text_color;
            String str15 = facet.unselected_text_color;
            String str16 = facet.selected_background_color;
            String str17 = facet.unselected_background_color;
            int i3 = facet.ranking;
            facet.getClass();
            return new Facet(str, str2, selectType, list, z, viewType, z2, i2, str3, z3, z4, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, z5, type, str14, str15, str16, str17, rangeSelection, filterToolTip, i3, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Facet)) {
                return false;
            }
            Facet facet = (Facet) obj;
            return Intrinsics.e(unknownFields(), facet.unknownFields()) && Intrinsics.e(this.label, facet.label) && Intrinsics.e(this.id, facet.id) && Intrinsics.e(this.selection, facet.selection) && Intrinsics.e(this.facet_info, facet.facet_info) && this.hidden == facet.hidden && Intrinsics.e(this.view_type, facet.view_type) && this.can_search == facet.can_search && this.first_view_length == facet.first_view_length && Intrinsics.e(this.sub_label, facet.sub_label) && this.all_filters == facet.all_filters && this.open_filter == facet.open_filter && Intrinsics.e(this.icon, facet.icon) && Intrinsics.e(this.selected_icon, facet.selected_icon) && Intrinsics.e(this.tool_tip_text, facet.tool_tip_text) && Intrinsics.e(this.default_selection, facet.default_selection) && Intrinsics.e(this.lottie, facet.lottie) && Intrinsics.e(this.selected_lottie, facet.selected_lottie) && Intrinsics.e(this.shadow_color, facet.shadow_color) && Intrinsics.e(this.selected_shadow_color, facet.selected_shadow_color) && Intrinsics.e(this.highlight_color, facet.highlight_color) && Intrinsics.e(this.selected_highlight_color, facet.selected_highlight_color) && this.filter_animate == facet.filter_animate && Intrinsics.e(this.type, facet.type) && Intrinsics.e(this.selected_text_color, facet.selected_text_color) && Intrinsics.e(this.unselected_text_color, facet.unselected_text_color) && Intrinsics.e(this.selected_background_color, facet.selected_background_color) && Intrinsics.e(this.unselected_background_color, facet.unselected_background_color) && Intrinsics.e(this.range, facet.range) && Intrinsics.e(this.tool_tip, facet.tool_tip) && this.ranking == facet.ranking;
        }

        public final boolean getAll_filters() {
            return this.all_filters;
        }

        public final boolean getCan_search() {
            return this.can_search;
        }

        @NotNull
        public final String getDefault_selection() {
            return this.default_selection;
        }

        @NotNull
        public final List<FacetInfo> getFacet_info() {
            return this.facet_info;
        }

        public final boolean getFilter_animate() {
            return this.filter_animate;
        }

        public final int getFirst_view_length() {
            return this.first_view_length;
        }

        public final boolean getHidden() {
            return this.hidden;
        }

        @NotNull
        public final String getHighlight_color() {
            return this.highlight_color;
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
        public final String getLabel() {
            return this.label;
        }

        @NotNull
        public final String getLottie() {
            return this.lottie;
        }

        public final boolean getOpen_filter() {
            return this.open_filter;
        }

        public final RangeSelection getRange() {
            return this.range;
        }

        public final int getRanking() {
            return this.ranking;
        }

        @NotNull
        public final String getSelected_background_color() {
            return this.selected_background_color;
        }

        @NotNull
        public final String getSelected_highlight_color() {
            return this.selected_highlight_color;
        }

        @NotNull
        public final String getSelected_icon() {
            return this.selected_icon;
        }

        @NotNull
        public final String getSelected_lottie() {
            return this.selected_lottie;
        }

        @NotNull
        public final String getSelected_shadow_color() {
            return this.selected_shadow_color;
        }

        @NotNull
        public final String getSelected_text_color() {
            return this.selected_text_color;
        }

        @NotNull
        public final SelectType getSelection() {
            return this.selection;
        }

        @NotNull
        public final String getShadow_color() {
            return this.shadow_color;
        }

        @NotNull
        public final String getSub_label() {
            return this.sub_label;
        }

        public final FilterToolTip getTool_tip() {
            return this.tool_tip;
        }

        @NotNull
        public final String getTool_tip_text() {
            return this.tool_tip_text;
        }

        @NotNull
        public final Type getType() {
            return this.type;
        }

        @NotNull
        public final String getUnselected_background_color() {
            return this.unselected_background_color;
        }

        @NotNull
        public final String getUnselected_text_color() {
            return this.unselected_text_color;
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
            int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b((this.type.hashCode() + defpackage.w.c(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.c(defpackage.w.c(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.first_view_length, defpackage.w.c((this.view_type.hashCode() + defpackage.w.c(androidx.camera.camera2.internal.l.d((this.selection.hashCode() + defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.label), 37, this.id)) * 37, 37, this.facet_info), 37, this.hidden)) * 37, 37, this.can_search), 37), 37, this.sub_label), 37, this.all_filters), 37, this.open_filter), 37, this.icon), 37, this.selected_icon), 37, this.tool_tip_text), 37, this.default_selection), 37, this.lottie), 37, this.selected_lottie), 37, this.shadow_color), 37, this.selected_shadow_color), 37, this.highlight_color), 37, this.selected_highlight_color), 37, this.filter_animate)) * 37, 37, this.selected_text_color), 37, this.unselected_text_color), 37, this.selected_background_color), 37, this.unselected_background_color);
            RangeSelection rangeSelection = this.range;
            int iHashCode = (iB + (rangeSelection != null ? rangeSelection.hashCode() : 0)) * 37;
            FilterToolTip filterToolTip = this.tool_tip;
            int iHashCode2 = Integer.hashCode(this.ranking) + ((iHashCode + (filterToolTip != null ? filterToolTip.hashCode() : 0)) * 37);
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
            com.google.android.gms.internal.ads.a.v("label=", Internal.sanitize(this.label), arrayList);
            com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
            arrayList.add("selection=" + this.selection);
            if (!this.facet_info.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("facet_info=", arrayList, this.facet_info);
            }
            com.appsflyer.internal.k.y("hidden=", arrayList, this.hidden);
            arrayList.add("view_type=" + this.view_type);
            com.appsflyer.internal.k.y("can_search=", arrayList, this.can_search);
            com.appsflyer.internal.k.q(this.first_view_length, "first_view_length=", arrayList);
            com.google.android.gms.internal.ads.a.v("sub_label=", Internal.sanitize(this.sub_label), arrayList);
            com.appsflyer.internal.k.y("all_filters=", arrayList, this.all_filters);
            com.appsflyer.internal.k.y("open_filter=", arrayList, this.open_filter);
            com.google.android.gms.internal.ads.a.v("icon=", Internal.sanitize(this.icon), arrayList);
            com.google.android.gms.internal.ads.a.v("selected_icon=", Internal.sanitize(this.selected_icon), arrayList);
            com.google.android.gms.internal.ads.a.v("tool_tip_text=", Internal.sanitize(this.tool_tip_text), arrayList);
            com.google.android.gms.internal.ads.a.v("default_selection=", Internal.sanitize(this.default_selection), arrayList);
            com.google.android.gms.internal.ads.a.v("lottie=", Internal.sanitize(this.lottie), arrayList);
            com.google.android.gms.internal.ads.a.v("selected_lottie=", Internal.sanitize(this.selected_lottie), arrayList);
            com.google.android.gms.internal.ads.a.v("shadow_color=", Internal.sanitize(this.shadow_color), arrayList);
            com.google.android.gms.internal.ads.a.v("selected_shadow_color=", Internal.sanitize(this.selected_shadow_color), arrayList);
            com.google.android.gms.internal.ads.a.v("highlight_color=", Internal.sanitize(this.highlight_color), arrayList);
            com.google.android.gms.internal.ads.a.v("selected_highlight_color=", Internal.sanitize(this.selected_highlight_color), arrayList);
            com.appsflyer.internal.k.y("filter_animate=", arrayList, this.filter_animate);
            arrayList.add("type=" + this.type);
            com.google.android.gms.internal.ads.a.v("selected_text_color=", Internal.sanitize(this.selected_text_color), arrayList);
            com.google.android.gms.internal.ads.a.v("unselected_text_color=", Internal.sanitize(this.unselected_text_color), arrayList);
            com.google.android.gms.internal.ads.a.v("selected_background_color=", Internal.sanitize(this.selected_background_color), arrayList);
            com.google.android.gms.internal.ads.a.v("unselected_background_color=", Internal.sanitize(this.unselected_background_color), arrayList);
            RangeSelection rangeSelection = this.range;
            if (rangeSelection != null) {
                arrayList.add("range=" + rangeSelection);
            }
            FilterToolTip filterToolTip = this.tool_tip;
            if (filterToolTip != null) {
                arrayList.add("tool_tip=" + filterToolTip);
            }
            com.appsflyer.internal.k.q(this.ranking, "ranking=", arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Facet{", "}", null, 56);
        }

        public Facet() {
            this(null, null, null, null, false, null, false, 0, null, false, false, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, 0, null, Integer.MAX_VALUE, null);
        }

        public Facet(@NotNull String str, @NotNull String str2, @NotNull SelectType selectType, @NotNull List<FacetInfo> list, boolean z, @NotNull ViewType viewType, boolean z2, int i2, @NotNull String str3, boolean z3, boolean z4, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9, @NotNull String str10, @NotNull String str11, @NotNull String str12, @NotNull String str13, boolean z5, @NotNull Type type, @NotNull String str14, @NotNull String str15, @NotNull String str16, @NotNull String str17, RangeSelection rangeSelection, FilterToolTip filterToolTip, int i3, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.label = str;
            this.id = str2;
            this.selection = selectType;
            this.hidden = z;
            this.view_type = viewType;
            this.can_search = z2;
            this.first_view_length = i2;
            this.sub_label = str3;
            this.all_filters = z3;
            this.open_filter = z4;
            this.icon = str4;
            this.selected_icon = str5;
            this.tool_tip_text = str6;
            this.default_selection = str7;
            this.lottie = str8;
            this.selected_lottie = str9;
            this.shadow_color = str10;
            this.selected_shadow_color = str11;
            this.highlight_color = str12;
            this.selected_highlight_color = str13;
            this.filter_animate = z5;
            this.type = type;
            this.selected_text_color = str14;
            this.unselected_text_color = str15;
            this.selected_background_color = str16;
            this.unselected_background_color = str17;
            this.range = rangeSelection;
            this.tool_tip = filterToolTip;
            this.ranking = i3;
            this.facet_info = Internal.immutableCopyOf("facet_info", list);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FtueBehaviour;", "Lcom/squareup/wire/Message;", "", "", "enabled", "should_auto_scroll", "Lokio/ByteString;", "unknownFields", "<init>", "(ZZLokio/ByteString;)V", "Z", "getEnabled", "()Z", "getShould_auto_scroll", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class FtueBehaviour extends Message {

        @NotNull
        public static final ProtoAdapter<FtueBehaviour> ADAPTER = new a7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FtueBehaviour.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FacetWidget.FtueBehaviour", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/facet_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final boolean enabled;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "shouldAutoScroll", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final boolean should_auto_scroll;

        public /* synthetic */ FtueBehaviour(boolean z, boolean z2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static FtueBehaviour a(FtueBehaviour ftueBehaviour, ByteString byteString) {
            boolean z = ftueBehaviour.enabled;
            boolean z2 = ftueBehaviour.should_auto_scroll;
            ftueBehaviour.getClass();
            return new FtueBehaviour(z, z2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof FtueBehaviour)) {
                return false;
            }
            FtueBehaviour ftueBehaviour = (FtueBehaviour) obj;
            return Intrinsics.e(unknownFields(), ftueBehaviour.unknownFields()) && this.enabled == ftueBehaviour.enabled && this.should_auto_scroll == ftueBehaviour.should_auto_scroll;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final boolean getShould_auto_scroll() {
            return this.should_auto_scroll;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = Boolean.hashCode(this.should_auto_scroll) + defpackage.w.c(unknownFields().hashCode() * 37, 37, this.enabled);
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
            com.appsflyer.internal.k.y("enabled=", arrayList, this.enabled);
            com.appsflyer.internal.k.y("should_auto_scroll=", arrayList, this.should_auto_scroll);
            return CollectionsKt.b0(arrayList, ", ", "FtueBehaviour{", "}", null, 56);
        }

        public FtueBehaviour() {
            this(false, false, null, 7, null);
        }

        public FtueBehaviour(boolean z, boolean z2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.enabled = z;
            this.should_auto_scroll = z2;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Icon;", "Lcom/squareup/wire/Message;", "", "", "filter_icon", "close_icon", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getFilter_icon", "()Ljava/lang/String;", "getClose_icon", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Icon extends Message {

        @NotNull
        public static final ProtoAdapter<Icon> ADAPTER = new b7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Icon.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FacetWidget.Icon", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/facet_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "closeIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String close_icon;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "filterIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String filter_icon;

        public /* synthetic */ Icon(String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static Icon a(Icon icon, ByteString byteString) {
            String str = icon.filter_icon;
            String str2 = icon.close_icon;
            icon.getClass();
            return new Icon(str, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) obj;
            return Intrinsics.e(unknownFields(), icon.unknownFields()) && Intrinsics.e(this.filter_icon, icon.filter_icon) && Intrinsics.e(this.close_icon, icon.close_icon);
        }

        @NotNull
        public final String getClose_icon() {
            return this.close_icon;
        }

        @NotNull
        public final String getFilter_icon() {
            return this.filter_icon;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.close_icon.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.filter_icon);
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
            com.google.android.gms.internal.ads.a.v("filter_icon=", Internal.sanitize(this.filter_icon), arrayList);
            com.google.android.gms.internal.ads.a.v("close_icon=", Internal.sanitize(this.close_icon), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Icon{", "}", null, 56);
        }

        public Icon() {
            this(null, null, null, 7, null);
        }

        public Icon(@NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.filter_icon = str;
            this.close_icon = str2;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\f\u001a\u0004\b\u0011\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$RangeSelection;", "Lcom/squareup/wire/Message;", "", "", "min_value", "max_value", "selected_min_value", "selected_max_value", "Lokio/ByteString;", "unknownFields", "<init>", "(JJJJLokio/ByteString;)V", "J", "getMin_value", "()J", "getMax_value", "getSelected_min_value", "getSelected_max_value", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class RangeSelection extends Message {

        @NotNull
        public static final ProtoAdapter<RangeSelection> ADAPTER = new c7(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RangeSelection.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FacetWidget.RangeSelection", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/facet_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "maxValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final long max_value;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "minValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final long min_value;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "selectedMaxValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final long selected_max_value;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "selectedMinValue", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final long selected_min_value;

        public /* synthetic */ RangeSelection(long j2, long j3, long j4, long j5, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 0L : j2, (i2 & 2) != 0 ? 0L : j3, (i2 & 4) != 0 ? 0L : j4, (i2 & 8) != 0 ? 0L : j5, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static RangeSelection a(RangeSelection rangeSelection, ByteString byteString) {
            long j2 = rangeSelection.min_value;
            long j3 = rangeSelection.max_value;
            long j4 = rangeSelection.selected_min_value;
            long j5 = rangeSelection.selected_max_value;
            rangeSelection.getClass();
            return new RangeSelection(j2, j3, j4, j5, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RangeSelection)) {
                return false;
            }
            RangeSelection rangeSelection = (RangeSelection) obj;
            return Intrinsics.e(unknownFields(), rangeSelection.unknownFields()) && this.min_value == rangeSelection.min_value && this.max_value == rangeSelection.max_value && this.selected_min_value == rangeSelection.selected_min_value && this.selected_max_value == rangeSelection.selected_max_value;
        }

        public final long getMax_value() {
            return this.max_value;
        }

        public final long getMin_value() {
            return this.min_value;
        }

        public final long getSelected_max_value() {
            return this.selected_max_value;
        }

        public final long getSelected_min_value() {
            return this.selected_min_value;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = Long.hashCode(this.selected_max_value) + androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(unknownFields().hashCode() * 37, 37, this.min_value), 37, this.max_value), 37, this.selected_min_value);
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
            com.google.android.gms.internal.ads.a.o(this.min_value, "min_value=", arrayList);
            com.google.android.gms.internal.ads.a.o(this.max_value, "max_value=", arrayList);
            com.google.android.gms.internal.ads.a.o(this.selected_min_value, "selected_min_value=", arrayList);
            com.google.android.gms.internal.ads.a.o(this.selected_max_value, "selected_max_value=", arrayList);
            return CollectionsKt.b0(arrayList, ", ", "RangeSelection{", "}", null, 56);
        }

        public RangeSelection() {
            this(0L, 0L, 0L, 0L, null, 31, null);
        }

        public RangeSelection(long j2, long j3, long j4, long j5, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.min_value = j2;
            this.max_value = j3;
            this.selected_min_value = j4;
            this.selected_max_value = j5;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BE\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FilterToolTip;", "Lcom/squareup/wire/Message;", "", "", "enabled", "", "display_text", "tooltip_frequency", "image_id", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FtueBehaviour;", "ftue_behaviour", "Lokio/ByteString;", "unknownFields", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FtueBehaviour;Lokio/ByteString;)V", "Z", "getEnabled", "()Z", "Ljava/lang/String;", "getDisplay_text", "()Ljava/lang/String;", "getTooltip_frequency", "getImage_id", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FtueBehaviour;", "getFtue_behaviour", "()Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FtueBehaviour;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class FilterToolTip extends Message {

        @NotNull
        public static final ProtoAdapter<FilterToolTip> ADAPTER = new z6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FilterToolTip.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FacetWidget.FilterToolTip", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/facet_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "displayText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String display_text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final boolean enabled;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FacetWidget$FtueBehaviour#ADAPTER", jsonName = "ftueBehaviour", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final FtueBehaviour ftue_behaviour;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String image_id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "tooltipFrequency", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String tooltip_frequency;

        public /* synthetic */ FilterToolTip(boolean z, String str, String str2, String str3, FtueBehaviour ftueBehaviour, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? null : ftueBehaviour, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
        }

        public static FilterToolTip a(FilterToolTip filterToolTip, FtueBehaviour ftueBehaviour, ByteString byteString) {
            boolean z = filterToolTip.enabled;
            String str = filterToolTip.display_text;
            String str2 = filterToolTip.tooltip_frequency;
            String str3 = filterToolTip.image_id;
            filterToolTip.getClass();
            return new FilterToolTip(z, str, str2, str3, ftueBehaviour, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof FilterToolTip)) {
                return false;
            }
            FilterToolTip filterToolTip = (FilterToolTip) obj;
            return Intrinsics.e(unknownFields(), filterToolTip.unknownFields()) && this.enabled == filterToolTip.enabled && Intrinsics.e(this.display_text, filterToolTip.display_text) && Intrinsics.e(this.tooltip_frequency, filterToolTip.tooltip_frequency) && Intrinsics.e(this.image_id, filterToolTip.image_id) && Intrinsics.e(this.ftue_behaviour, filterToolTip.ftue_behaviour);
        }

        @NotNull
        public final String getDisplay_text() {
            return this.display_text;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        public final FtueBehaviour getFtue_behaviour() {
            return this.ftue_behaviour;
        }

        @NotNull
        public final String getImage_id() {
            return this.image_id;
        }

        @NotNull
        public final String getTooltip_frequency() {
            return this.tooltip_frequency;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.c(unknownFields().hashCode() * 37, 37, this.enabled), 37, this.display_text), 37, this.tooltip_frequency), 37, this.image_id);
            FtueBehaviour ftueBehaviour = this.ftue_behaviour;
            int iHashCode = iB + (ftueBehaviour != null ? ftueBehaviour.hashCode() : 0);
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
            com.appsflyer.internal.k.y("enabled=", arrayList, this.enabled);
            com.google.android.gms.internal.ads.a.v("display_text=", Internal.sanitize(this.display_text), arrayList);
            com.google.android.gms.internal.ads.a.v("tooltip_frequency=", Internal.sanitize(this.tooltip_frequency), arrayList);
            com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
            FtueBehaviour ftueBehaviour = this.ftue_behaviour;
            if (ftueBehaviour != null) {
                arrayList.add("ftue_behaviour=" + ftueBehaviour);
            }
            return CollectionsKt.b0(arrayList, ", ", "FilterToolTip{", "}", null, 56);
        }

        public FilterToolTip() {
            this(false, null, null, null, null, null, 63, null);
        }

        public FilterToolTip(boolean z, @NotNull String str, @NotNull String str2, @NotNull String str3, FtueBehaviour ftueBehaviour, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.enabled = z;
            this.display_text = str;
            this.tooltip_frequency = str2;
            this.image_id = str3;
            this.ftue_behaviour = ftueBehaviour;
        }
    }

    public FacetWidget() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public FacetWidget(@NotNull List<Facet> list, Icon icon, @NotNull FacetWidgetType facetWidgetType, GradientStyle gradientStyle, @NotNull String str, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.icon = icon;
        this.type = facetWidgetType;
        this.background_gradient = gradientStyle;
        this.widget_id = str;
        this.analytics = analytics;
        this.facets = Internal.immutableCopyOf("facets", list);
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B¡\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\"\u0010\u001dR\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b#\u0010\u001dR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b'\u0010!R\u001a\u0010\r\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b(\u0010!R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001b\u001a\u0004\b,\u0010\u001dR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010-\u001a\u0004\b.\u0010/R\u001a\u0010\u0013\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u001b\u001a\u0004\b0\u0010\u001dR\u001a\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u001b\u001a\u0004\b1\u0010\u001dR\u001a\u0010\u0016\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00102\u001a\u0004\b3\u00104¨\u00065"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FacetWidget$FacetInfo;", "Lcom/squareup/wire/Message;", "", "", Constants.ScionAnalytics.PARAM_LABEL, "id", "", "selected", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "operator_", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "quick_selectable", "open_filter", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Type;", "type", "icon", "Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "corner_radius", "selected_icon", "unselected_background_color", "", "ranking", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Analytics;ZZLcom/swiggy/gandalf/widgets/v2/FacetWidget$Type;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/CornerRadius;Ljava/lang/String;Ljava/lang/String;ILokio/ByteString;)V", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "getId", "Z", "getSelected", "()Z", "getDescription", "getOperator_", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getQuick_selectable", "getOpen_filter", "Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Type;", "getType", "()Lcom/swiggy/gandalf/widgets/v2/FacetWidget$Type;", "getIcon", "Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "getCorner_radius", "()Lcom/swiggy/gandalf/widgets/v2/CornerRadius;", "getSelected_icon", "getUnselected_background_color", "I", "getRanking", "()I", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class FacetInfo extends Message {

        @NotNull
        public static final ProtoAdapter<FacetInfo> ADAPTER = new x6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(FacetInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.FacetWidget.FacetInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/facet_widget.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final Analytics analytics;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CornerRadius#ADAPTER", jsonName = "cornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
        private final CornerRadius corner_radius;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String description;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
        @NotNull
        private final String icon;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String id;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String label;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "openFilter", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        private final boolean open_filter;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", declaredName = "operator", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String operator_;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "quickSelectable", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        private final boolean quick_selectable;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
        private final int ranking;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final boolean selected;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "selectedIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
        @NotNull
        private final String selected_icon;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FacetWidget$Type#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
        @NotNull
        private final Type type;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "unselectedBackgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
        @NotNull
        private final String unselected_background_color;

        public /* synthetic */ FacetInfo(String str, String str2, boolean z, String str3, String str4, Analytics analytics, boolean z2, boolean z3, Type type, String str5, CornerRadius cornerRadius, String str6, String str7, int i2, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? false : z, (i3 & 8) != 0 ? "" : str3, (i3 & 16) != 0 ? "" : str4, (i3 & 32) != 0 ? null : analytics, (i3 & 64) != 0 ? false : z2, (i3 & 128) != 0 ? false : z3, (i3 & 256) != 0 ? Type.TYPE_INVALID.INSTANCE : type, (i3 & 512) != 0 ? "" : str5, (i3 & 1024) == 0 ? cornerRadius : null, (i3 & Barcode.FORMAT_PDF417) != 0 ? "" : str6, (i3 & 4096) == 0 ? str7 : "", (i3 & 8192) == 0 ? i2 : 0, (i3 & 16384) != 0 ? ByteString.f88811d : byteString);
        }

        public static FacetInfo a(FacetInfo facetInfo, Analytics analytics, CornerRadius cornerRadius, ByteString byteString) {
            String str = facetInfo.label;
            String str2 = facetInfo.id;
            boolean z = facetInfo.selected;
            String str3 = facetInfo.description;
            String str4 = facetInfo.operator_;
            boolean z2 = facetInfo.quick_selectable;
            boolean z3 = facetInfo.open_filter;
            Type type = facetInfo.type;
            String str5 = facetInfo.icon;
            String str6 = facetInfo.selected_icon;
            String str7 = facetInfo.unselected_background_color;
            int i2 = facetInfo.ranking;
            facetInfo.getClass();
            return new FacetInfo(str, str2, z, str3, str4, analytics, z2, z3, type, str5, cornerRadius, str6, str7, i2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof FacetInfo)) {
                return false;
            }
            FacetInfo facetInfo = (FacetInfo) obj;
            return Intrinsics.e(unknownFields(), facetInfo.unknownFields()) && Intrinsics.e(this.label, facetInfo.label) && Intrinsics.e(this.id, facetInfo.id) && this.selected == facetInfo.selected && Intrinsics.e(this.description, facetInfo.description) && Intrinsics.e(this.operator_, facetInfo.operator_) && Intrinsics.e(this.analytics, facetInfo.analytics) && this.quick_selectable == facetInfo.quick_selectable && this.open_filter == facetInfo.open_filter && Intrinsics.e(this.type, facetInfo.type) && Intrinsics.e(this.icon, facetInfo.icon) && Intrinsics.e(this.corner_radius, facetInfo.corner_radius) && Intrinsics.e(this.selected_icon, facetInfo.selected_icon) && Intrinsics.e(this.unselected_background_color, facetInfo.unselected_background_color) && this.ranking == facetInfo.ranking;
        }

        public final Analytics getAnalytics() {
            return this.analytics;
        }

        public final CornerRadius getCorner_radius() {
            return this.corner_radius;
        }

        @NotNull
        public final String getDescription() {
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
        public final String getLabel() {
            return this.label;
        }

        public final boolean getOpen_filter() {
            return this.open_filter;
        }

        @NotNull
        public final String getOperator_() {
            return this.operator_;
        }

        public final boolean getQuick_selectable() {
            return this.quick_selectable;
        }

        public final int getRanking() {
            return this.ranking;
        }

        public final boolean getSelected() {
            return this.selected;
        }

        @NotNull
        public final String getSelected_icon() {
            return this.selected_icon;
        }

        @NotNull
        public final Type getType() {
            return this.type;
        }

        @NotNull
        public final String getUnselected_background_color() {
            return this.unselected_background_color;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(defpackage.w.b(defpackage.w.c(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.label), 37, this.id), 37, this.selected), 37, this.description), 37, this.operator_);
            Analytics analytics = this.analytics;
            int iB2 = defpackage.w.b((this.type.hashCode() + defpackage.w.c(defpackage.w.c((iB + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.quick_selectable), 37, this.open_filter)) * 37, 37, this.icon);
            CornerRadius cornerRadius = this.corner_radius;
            int iHashCode = Integer.hashCode(this.ranking) + defpackage.w.b(defpackage.w.b((iB2 + (cornerRadius != null ? cornerRadius.hashCode() : 0)) * 37, 37, this.selected_icon), 37, this.unselected_background_color);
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
            com.google.android.gms.internal.ads.a.v("label=", Internal.sanitize(this.label), arrayList);
            com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
            com.appsflyer.internal.k.y("selected=", arrayList, this.selected);
            com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
            com.google.android.gms.internal.ads.a.v("operator_=", Internal.sanitize(this.operator_), arrayList);
            Analytics analytics = this.analytics;
            if (analytics != null) {
                com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
            }
            com.appsflyer.internal.k.y("quick_selectable=", arrayList, this.quick_selectable);
            com.appsflyer.internal.k.y("open_filter=", arrayList, this.open_filter);
            arrayList.add("type=" + this.type);
            com.google.android.gms.internal.ads.a.v("icon=", Internal.sanitize(this.icon), arrayList);
            CornerRadius cornerRadius = this.corner_radius;
            if (cornerRadius != null) {
                arrayList.add("corner_radius=" + cornerRadius);
            }
            com.google.android.gms.internal.ads.a.v("selected_icon=", Internal.sanitize(this.selected_icon), arrayList);
            com.google.android.gms.internal.ads.a.v("unselected_background_color=", Internal.sanitize(this.unselected_background_color), arrayList);
            com.appsflyer.internal.k.q(this.ranking, "ranking=", arrayList);
            return CollectionsKt.b0(arrayList, ", ", "FacetInfo{", "}", null, 56);
        }

        public FacetInfo() {
            this(null, null, false, null, null, null, false, false, null, null, null, null, null, 0, null, 32767, null);
        }

        public FacetInfo(@NotNull String str, @NotNull String str2, boolean z, @NotNull String str3, @NotNull String str4, Analytics analytics, boolean z2, boolean z3, @NotNull Type type, @NotNull String str5, CornerRadius cornerRadius, @NotNull String str6, @NotNull String str7, int i2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.label = str;
            this.id = str2;
            this.selected = z;
            this.description = str3;
            this.operator_ = str4;
            this.analytics = analytics;
            this.quick_selectable = z2;
            this.open_filter = z3;
            this.type = type;
            this.icon = str5;
            this.corner_radius = cornerRadius;
            this.selected_icon = str6;
            this.unselected_background_color = str7;
            this.ranking = i2;
        }
    }
}
