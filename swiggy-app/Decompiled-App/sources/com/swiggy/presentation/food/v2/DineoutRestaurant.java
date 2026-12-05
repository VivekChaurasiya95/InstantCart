package com.swiggy.presentation.food.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 BK\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/swiggy/presentation/food/v2/DineoutRestaurant;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo;", "info", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/presentation/food/v2/DineoutRestaurant$WidgetType;", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_TYPE, "Lcom/swiggy/presentation/food/v2/Style;", ComposeSessionReplayConstants.CSS.STYLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/presentation/food/v2/DineoutRestaurant$WidgetType;Lcom/swiggy/presentation/food/v2/Style;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo;", "getInfo", "()Lcom/swiggy/presentation/food/v2/DineoutRestaurantInfo;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/presentation/food/v2/DineoutRestaurant$WidgetType;", "getWidget_type", "()Lcom/swiggy/presentation/food/v2/DineoutRestaurant$WidgetType;", "Lcom/swiggy/presentation/food/v2/Style;", "getStyle", "()Lcom/swiggy/presentation/food/v2/Style;", "WidgetType", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineoutRestaurant extends Message {

    @NotNull
    public static final ProtoAdapter<DineoutRestaurant> ADAPTER = new j2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DineoutRestaurant.class), "type.googleapis.com/swiggy.presentation.food.v2.DineoutRestaurant", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dineout.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DineoutRestaurantInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final DineoutRestaurantInfo info;

    @WireField(adapter = "com.swiggy.presentation.food.v2.Style#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Style style;

    @WireField(adapter = "com.swiggy.presentation.food.v2.DineoutRestaurant$WidgetType#ADAPTER", jsonName = "widgetType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final WidgetType widget_type;

    public /* synthetic */ DineoutRestaurant(DineoutRestaurantInfo dineoutRestaurantInfo, Analytics analytics, Cta cta, WidgetType widgetType, Style style, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : dineoutRestaurantInfo, (i2 & 2) != 0 ? null : analytics, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? WidgetType.WIDGET_TYPE_INVALID.INSTANCE : widgetType, (i2 & 16) != 0 ? null : style, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static DineoutRestaurant a(DineoutRestaurant dineoutRestaurant, DineoutRestaurantInfo dineoutRestaurantInfo, Analytics analytics, Cta cta, WidgetType.WIDGET_TYPE_SMALL_TILE widget_type_small_tile, Style style, ByteString byteString, int i2) {
        if ((i2 & 1) != 0) {
            dineoutRestaurantInfo = dineoutRestaurant.info;
        }
        DineoutRestaurantInfo dineoutRestaurantInfo2 = dineoutRestaurantInfo;
        if ((i2 & 2) != 0) {
            analytics = dineoutRestaurant.analytics;
        }
        Analytics analytics2 = analytics;
        if ((i2 & 4) != 0) {
            cta = dineoutRestaurant.cta;
        }
        Cta cta2 = cta;
        WidgetType widgetType = widget_type_small_tile;
        if ((i2 & 8) != 0) {
            widgetType = dineoutRestaurant.widget_type;
        }
        WidgetType widgetType2 = widgetType;
        if ((i2 & 16) != 0) {
            style = dineoutRestaurant.style;
        }
        Style style2 = style;
        if ((i2 & 32) != 0) {
            byteString = dineoutRestaurant.unknownFields();
        }
        dineoutRestaurant.getClass();
        return new DineoutRestaurant(dineoutRestaurantInfo2, analytics2, cta2, widgetType2, style2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DineoutRestaurant)) {
            return false;
        }
        DineoutRestaurant dineoutRestaurant = (DineoutRestaurant) obj;
        return Intrinsics.e(unknownFields(), dineoutRestaurant.unknownFields()) && Intrinsics.e(this.info, dineoutRestaurant.info) && Intrinsics.e(this.analytics, dineoutRestaurant.analytics) && Intrinsics.e(this.cta, dineoutRestaurant.cta) && Intrinsics.e(this.widget_type, dineoutRestaurant.widget_type) && Intrinsics.e(this.style, dineoutRestaurant.style);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final DineoutRestaurantInfo getInfo() {
        return this.info;
    }

    public final Style getStyle() {
        return this.style;
    }

    @NotNull
    public final WidgetType getWidget_type() {
        return this.widget_type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        DineoutRestaurantInfo dineoutRestaurantInfo = this.info;
        int iHashCode2 = (iHashCode + (dineoutRestaurantInfo != null ? dineoutRestaurantInfo.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode3 = (iHashCode2 + (analytics != null ? analytics.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode4 = (this.widget_type.hashCode() + ((iHashCode3 + (cta != null ? cta.hashCode() : 0)) * 37)) * 37;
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
        DineoutRestaurantInfo dineoutRestaurantInfo = this.info;
        if (dineoutRestaurantInfo != null) {
            arrayList.add("info=" + dineoutRestaurantInfo);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        arrayList.add("widget_type=" + this.widget_type);
        Style style = this.style;
        if (style != null) {
            arrayList.add("style=" + style);
        }
        return CollectionsKt.b0(arrayList, ", ", "DineoutRestaurant{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/presentation/food/v2/DineoutRestaurant$WidgetType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "WIDGET_TYPE_INVALID", "WIDGET_TYPE_LARGE_TILE", "WIDGET_TYPE_SMALL_TILE", "WIDGET_TYPE_LUXE", "WIDGET_TYPE_SMALL_FLAT_TILE", "Unrecognized", "Companion", "Lcom/swiggy/presentation/food/v2/DineoutRestaurant$WidgetType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/DineoutRestaurant$WidgetType$WIDGET_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/DineoutRestaurant$WidgetType$WIDGET_TYPE_LARGE_TILE;", "Lcom/swiggy/presentation/food/v2/DineoutRestaurant$WidgetType$WIDGET_TYPE_LUXE;", "Lcom/swiggy/presentation/food/v2/DineoutRestaurant$WidgetType$WIDGET_TYPE_SMALL_FLAT_TILE;", "Lcom/swiggy/presentation/food/v2/DineoutRestaurant$WidgetType$WIDGET_TYPE_SMALL_TILE;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class WidgetType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<WidgetType> ADAPTER = new k2(kotlin.jvm.internal.q.a(WidgetType.class), Syntax.PROTO_3, WIDGET_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27088a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/DineoutRestaurant$WidgetType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/food/v2/DineoutRestaurant$WidgetType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static WidgetType a(int i2) {
                if (i2 == 0) {
                    return WIDGET_TYPE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return WIDGET_TYPE_LARGE_TILE.INSTANCE;
                }
                if (i2 == 2) {
                    return WIDGET_TYPE_SMALL_TILE.INSTANCE;
                }
                if (i2 != 3) {
                    return i2 != 4 ? new Unrecognized(i2) : WIDGET_TYPE_SMALL_FLAT_TILE.INSTANCE;
                }
                return WIDGET_TYPE_LUXE.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/DineoutRestaurant$WidgetType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/DineoutRestaurant$WidgetType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends WidgetType {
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

            @Override // com.swiggy.presentation.food.v2.DineoutRestaurant.WidgetType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27103a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DineoutRestaurant$WidgetType$WIDGET_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/DineoutRestaurant$WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class WIDGET_TYPE_INVALID extends WidgetType {

            @NotNull
            public static final WIDGET_TYPE_INVALID INSTANCE = new WIDGET_TYPE_INVALID();

            private WIDGET_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof WIDGET_TYPE_INVALID);
            }

            public final int hashCode() {
                return -603153979;
            }

            public final String toString() {
                return "WIDGET_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DineoutRestaurant$WidgetType$WIDGET_TYPE_LARGE_TILE;", "Lcom/swiggy/presentation/food/v2/DineoutRestaurant$WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class WIDGET_TYPE_LARGE_TILE extends WidgetType {

            @NotNull
            public static final WIDGET_TYPE_LARGE_TILE INSTANCE = new WIDGET_TYPE_LARGE_TILE();

            private WIDGET_TYPE_LARGE_TILE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof WIDGET_TYPE_LARGE_TILE);
            }

            public final int hashCode() {
                return 1189752484;
            }

            public final String toString() {
                return "WIDGET_TYPE_LARGE_TILE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DineoutRestaurant$WidgetType$WIDGET_TYPE_LUXE;", "Lcom/swiggy/presentation/food/v2/DineoutRestaurant$WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class WIDGET_TYPE_LUXE extends WidgetType {

            @NotNull
            public static final WIDGET_TYPE_LUXE INSTANCE = new WIDGET_TYPE_LUXE();

            private WIDGET_TYPE_LUXE() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof WIDGET_TYPE_LUXE);
            }

            public final int hashCode() {
                return -1209798392;
            }

            public final String toString() {
                return "WIDGET_TYPE_LUXE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DineoutRestaurant$WidgetType$WIDGET_TYPE_SMALL_FLAT_TILE;", "Lcom/swiggy/presentation/food/v2/DineoutRestaurant$WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class WIDGET_TYPE_SMALL_FLAT_TILE extends WidgetType {

            @NotNull
            public static final WIDGET_TYPE_SMALL_FLAT_TILE INSTANCE = new WIDGET_TYPE_SMALL_FLAT_TILE();

            private WIDGET_TYPE_SMALL_FLAT_TILE() {
                super(4, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof WIDGET_TYPE_SMALL_FLAT_TILE);
            }

            public final int hashCode() {
                return 1954807882;
            }

            public final String toString() {
                return "WIDGET_TYPE_SMALL_FLAT_TILE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/DineoutRestaurant$WidgetType$WIDGET_TYPE_SMALL_TILE;", "Lcom/swiggy/presentation/food/v2/DineoutRestaurant$WidgetType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class WIDGET_TYPE_SMALL_TILE extends WidgetType {

            @NotNull
            public static final WIDGET_TYPE_SMALL_TILE INSTANCE = new WIDGET_TYPE_SMALL_TILE();

            private WIDGET_TYPE_SMALL_TILE() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof WIDGET_TYPE_SMALL_TILE);
            }

            public final int hashCode() {
                return 379491416;
            }

            public final String toString() {
                return "WIDGET_TYPE_SMALL_TILE";
            }
        }

        private WidgetType(int i2) {
            this.f27088a = i2;
        }

        @NotNull
        public static final WidgetType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27103a() {
            return this.f27088a;
        }

        public /* synthetic */ WidgetType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public DineoutRestaurant() {
        this(null, null, null, null, null, null, 63, null);
    }

    public DineoutRestaurant(DineoutRestaurantInfo dineoutRestaurantInfo, Analytics analytics, Cta cta, @NotNull WidgetType widgetType, Style style, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.info = dineoutRestaurantInfo;
        this.analytics = analytics;
        this.cta = cta;
        this.widget_type = widgetType;
        this.style = style;
    }
}
