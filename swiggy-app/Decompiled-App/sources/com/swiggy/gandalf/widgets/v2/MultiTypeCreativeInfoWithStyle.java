package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.AnyMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0005$%&'(B_\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\"R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010 \u001a\u0004\b#\u0010\"¨\u0006)"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$MultiTypeCreative;", "info", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$CreativeScrollConfiguration;", "creative_scroll_config", "Lcom/swiggy/gandalf/widgets/v2/Tab;", "tabs", "Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeLayout;", "layout", "", "id", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$CreativeScrollConfiguration;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeLayout;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$CreativeScrollConfiguration;", "getCreative_scroll_config", "()Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$CreativeScrollConfiguration;", "Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeLayout;", "getLayout", "()Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeLayout;", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Ljava/util/List;", "getInfo", "()Ljava/util/List;", "getTabs", "MultiTypeCreative", "RenderableInfo", "Callout", "CalloutType", "CreativeScrollConfiguration", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MultiTypeCreativeInfoWithStyle extends Message {

    @NotNull
    public static final ProtoAdapter<MultiTypeCreativeInfoWithStyle> ADAPTER = new jf(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MultiTypeCreativeInfoWithStyle.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.MultiTypeCreativeInfoWithStyle", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/multi_type_creative_info_with_style.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MultiTypeCreativeInfoWithStyle$CreativeScrollConfiguration#ADAPTER", jsonName = "creativeScrollConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final CreativeScrollConfiguration creative_scroll_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MultiTypeCreativeInfoWithStyle$MultiTypeCreative#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<MultiTypeCreative> info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MultiTypeCreativeLayout#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final MultiTypeCreativeLayout layout;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final ImageInfoLayoutCard.ItemStyle style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Tab#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
    @NotNull
    private final List<Tab> tabs;

    public MultiTypeCreativeInfoWithStyle(List list, ImageInfoLayoutCard.ItemStyle itemStyle, CreativeScrollConfiguration creativeScrollConfiguration, List list2, MultiTypeCreativeLayout multiTypeCreativeLayout, String str, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : itemStyle, (i2 & 4) != 0 ? null : creativeScrollConfiguration, (i2 & 8) != 0 ? EmptyList.f87280a : list2, (i2 & 16) != 0 ? null : multiTypeCreativeLayout, (i2 & 32) != 0 ? "" : str, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static MultiTypeCreativeInfoWithStyle a(MultiTypeCreativeInfoWithStyle multiTypeCreativeInfoWithStyle, List list, ImageInfoLayoutCard.ItemStyle itemStyle, CreativeScrollConfiguration creativeScrollConfiguration, List list2, MultiTypeCreativeLayout multiTypeCreativeLayout, ByteString byteString) {
        String str = multiTypeCreativeInfoWithStyle.id;
        multiTypeCreativeInfoWithStyle.getClass();
        return new MultiTypeCreativeInfoWithStyle(list, itemStyle, creativeScrollConfiguration, list2, multiTypeCreativeLayout, str, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MultiTypeCreativeInfoWithStyle)) {
            return false;
        }
        MultiTypeCreativeInfoWithStyle multiTypeCreativeInfoWithStyle = (MultiTypeCreativeInfoWithStyle) obj;
        return Intrinsics.e(unknownFields(), multiTypeCreativeInfoWithStyle.unknownFields()) && Intrinsics.e(this.info, multiTypeCreativeInfoWithStyle.info) && Intrinsics.e(this.style, multiTypeCreativeInfoWithStyle.style) && Intrinsics.e(this.creative_scroll_config, multiTypeCreativeInfoWithStyle.creative_scroll_config) && Intrinsics.e(this.tabs, multiTypeCreativeInfoWithStyle.tabs) && Intrinsics.e(this.layout, multiTypeCreativeInfoWithStyle.layout) && Intrinsics.e(this.id, multiTypeCreativeInfoWithStyle.id);
    }

    public final CreativeScrollConfiguration getCreative_scroll_config() {
        return this.creative_scroll_config;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<MultiTypeCreative> getInfo() {
        return this.info;
    }

    public final MultiTypeCreativeLayout getLayout() {
        return this.layout;
    }

    public final ImageInfoLayoutCard.ItemStyle getStyle() {
        return this.style;
    }

    @NotNull
    public final List<Tab> getTabs() {
        return this.tabs;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.info);
        ImageInfoLayoutCard.ItemStyle itemStyle = this.style;
        int iHashCode = (iD + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37;
        CreativeScrollConfiguration creativeScrollConfiguration = this.creative_scroll_config;
        int iD2 = androidx.camera.camera2.internal.l.d((iHashCode + (creativeScrollConfiguration != null ? creativeScrollConfiguration.hashCode() : 0)) * 37, 37, this.tabs);
        MultiTypeCreativeLayout multiTypeCreativeLayout = this.layout;
        int iHashCode2 = this.id.hashCode() + ((iD2 + (multiTypeCreativeLayout != null ? multiTypeCreativeLayout.hashCode() : 0)) * 37);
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
        if (!this.info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("info=", arrayList, this.info);
        }
        ImageInfoLayoutCard.ItemStyle itemStyle = this.style;
        if (itemStyle != null) {
            com.google.android.gms.internal.ads.a.t("style=", itemStyle, arrayList);
        }
        CreativeScrollConfiguration creativeScrollConfiguration = this.creative_scroll_config;
        if (creativeScrollConfiguration != null) {
            arrayList.add("creative_scroll_config=" + creativeScrollConfiguration);
        }
        if (!this.tabs.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("tabs=", arrayList, this.tabs);
        }
        MultiTypeCreativeLayout multiTypeCreativeLayout = this.layout;
        if (multiTypeCreativeLayout != null) {
            arrayList.add("layout=" + multiTypeCreativeLayout);
        }
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "MultiTypeCreativeInfoWithStyle{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$CalloutType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "CALLOUT_TYPE_INVALID", "CALLOUT_TYPE_DISH", "CALLOUT_TYPE_OUTLET", "CALLOUT_TYPE_RESTAURANT", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$CalloutType$CALLOUT_TYPE_DISH;", "Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$CalloutType$CALLOUT_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$CalloutType$CALLOUT_TYPE_OUTLET;", "Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$CalloutType$CALLOUT_TYPE_RESTAURANT;", "Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$CalloutType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class CalloutType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<CalloutType> ADAPTER = new hf(kotlin.jvm.internal.q.a(CalloutType.class), Syntax.PROTO_3, CALLOUT_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26770a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$CalloutType$CALLOUT_TYPE_DISH;", "Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$CalloutType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CALLOUT_TYPE_DISH extends CalloutType {

            @NotNull
            public static final CALLOUT_TYPE_DISH INSTANCE = new CALLOUT_TYPE_DISH();

            private CALLOUT_TYPE_DISH() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CALLOUT_TYPE_DISH);
            }

            public final int hashCode() {
                return 2083798876;
            }

            public final String toString() {
                return "CALLOUT_TYPE_DISH";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$CalloutType$CALLOUT_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$CalloutType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CALLOUT_TYPE_INVALID extends CalloutType {

            @NotNull
            public static final CALLOUT_TYPE_INVALID INSTANCE = new CALLOUT_TYPE_INVALID();

            private CALLOUT_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CALLOUT_TYPE_INVALID);
            }

            public final int hashCode() {
                return -716647211;
            }

            public final String toString() {
                return "CALLOUT_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$CalloutType$CALLOUT_TYPE_OUTLET;", "Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$CalloutType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CALLOUT_TYPE_OUTLET extends CalloutType {

            @NotNull
            public static final CALLOUT_TYPE_OUTLET INSTANCE = new CALLOUT_TYPE_OUTLET();

            private CALLOUT_TYPE_OUTLET() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CALLOUT_TYPE_OUTLET);
            }

            public final int hashCode() {
                return 1401998671;
            }

            public final String toString() {
                return "CALLOUT_TYPE_OUTLET";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$CalloutType$CALLOUT_TYPE_RESTAURANT;", "Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$CalloutType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CALLOUT_TYPE_RESTAURANT extends CalloutType {

            @NotNull
            public static final CALLOUT_TYPE_RESTAURANT INSTANCE = new CALLOUT_TYPE_RESTAURANT();

            private CALLOUT_TYPE_RESTAURANT() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CALLOUT_TYPE_RESTAURANT);
            }

            public final int hashCode() {
                return 704812927;
            }

            public final String toString() {
                return "CALLOUT_TYPE_RESTAURANT";
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$CalloutType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$CalloutType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static CalloutType a(int i2) {
                if (i2 == 0) {
                    return CALLOUT_TYPE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return CALLOUT_TYPE_DISH.INSTANCE;
                }
                if (i2 != 2) {
                    return i2 != 3 ? new Unrecognized(i2) : CALLOUT_TYPE_RESTAURANT.INSTANCE;
                }
                return CALLOUT_TYPE_OUTLET.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$CalloutType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$CalloutType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends CalloutType {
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

            @Override // com.swiggy.gandalf.widgets.v2.MultiTypeCreativeInfoWithStyle.CalloutType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26770a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private CalloutType(int i2) {
            this.f26770a = i2;
        }

        @NotNull
        public static final CalloutType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26770a() {
            return this.f26770a;
        }

        public /* synthetic */ CalloutType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000b\u001a\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$CreativeScrollConfiguration;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "image_scroll_config", "lotte_scroll_config", "video_scroll_config", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "getImage_scroll_config", "()Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "getLotte_scroll_config", "getVideo_scroll_config", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class CreativeScrollConfiguration extends Message {

        @NotNull
        public static final ProtoAdapter<CreativeScrollConfiguration> ADAPTER = new kf(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CreativeScrollConfiguration.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.MultiTypeCreativeInfoWithStyle.CreativeScrollConfiguration", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/multi_type_creative_info_with_style.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$AutoScrollConfig#ADAPTER", jsonName = "imageScrollConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final Layout.AutoScrollConfig image_scroll_config;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$AutoScrollConfig#ADAPTER", jsonName = "lotteScrollConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final Layout.AutoScrollConfig lotte_scroll_config;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$AutoScrollConfig#ADAPTER", jsonName = "videoScrollConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final Layout.AutoScrollConfig video_scroll_config;

        public /* synthetic */ CreativeScrollConfiguration(Layout.AutoScrollConfig autoScrollConfig, Layout.AutoScrollConfig autoScrollConfig2, Layout.AutoScrollConfig autoScrollConfig3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : autoScrollConfig, (i2 & 2) != 0 ? null : autoScrollConfig2, (i2 & 4) != 0 ? null : autoScrollConfig3, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CreativeScrollConfiguration)) {
                return false;
            }
            CreativeScrollConfiguration creativeScrollConfiguration = (CreativeScrollConfiguration) obj;
            return Intrinsics.e(unknownFields(), creativeScrollConfiguration.unknownFields()) && Intrinsics.e(this.image_scroll_config, creativeScrollConfiguration.image_scroll_config) && Intrinsics.e(this.lotte_scroll_config, creativeScrollConfiguration.lotte_scroll_config) && Intrinsics.e(this.video_scroll_config, creativeScrollConfiguration.video_scroll_config);
        }

        public final Layout.AutoScrollConfig getImage_scroll_config() {
            return this.image_scroll_config;
        }

        public final Layout.AutoScrollConfig getLotte_scroll_config() {
            return this.lotte_scroll_config;
        }

        public final Layout.AutoScrollConfig getVideo_scroll_config() {
            return this.video_scroll_config;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            Layout.AutoScrollConfig autoScrollConfig = this.image_scroll_config;
            int iHashCode2 = (iHashCode + (autoScrollConfig != null ? autoScrollConfig.hashCode() : 0)) * 37;
            Layout.AutoScrollConfig autoScrollConfig2 = this.lotte_scroll_config;
            int iHashCode3 = (iHashCode2 + (autoScrollConfig2 != null ? autoScrollConfig2.hashCode() : 0)) * 37;
            Layout.AutoScrollConfig autoScrollConfig3 = this.video_scroll_config;
            int iHashCode4 = iHashCode3 + (autoScrollConfig3 != null ? autoScrollConfig3.hashCode() : 0);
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
            Layout.AutoScrollConfig autoScrollConfig = this.image_scroll_config;
            if (autoScrollConfig != null) {
                arrayList.add("image_scroll_config=" + autoScrollConfig);
            }
            Layout.AutoScrollConfig autoScrollConfig2 = this.lotte_scroll_config;
            if (autoScrollConfig2 != null) {
                arrayList.add("lotte_scroll_config=" + autoScrollConfig2);
            }
            Layout.AutoScrollConfig autoScrollConfig3 = this.video_scroll_config;
            if (autoScrollConfig3 != null) {
                arrayList.add("video_scroll_config=" + autoScrollConfig3);
            }
            return CollectionsKt.b0(arrayList, ", ", "CreativeScrollConfiguration{", "}", null, 56);
        }

        public CreativeScrollConfiguration() {
            this(null, null, null, null, 15, null);
        }

        public CreativeScrollConfiguration(Layout.AutoScrollConfig autoScrollConfig, Layout.AutoScrollConfig autoScrollConfig2, Layout.AutoScrollConfig autoScrollConfig3, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.image_scroll_config = autoScrollConfig;
            this.lotte_scroll_config = autoScrollConfig2;
            this.video_scroll_config = autoScrollConfig3;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0017\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$Callout;", "Lcom/squareup/wire/Message;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$CalloutType;", "type", "Lcom/swiggy/gandalf/widgets/v2/LeftToRightLinearGradient;", "background_gradient", "text_color", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$CalloutType;Lcom/swiggy/gandalf/widgets/v2/LeftToRightLinearGradient;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$CalloutType;", "getType", "()Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$CalloutType;", "Lcom/swiggy/gandalf/widgets/v2/LeftToRightLinearGradient;", "getBackground_gradient", "()Lcom/swiggy/gandalf/widgets/v2/LeftToRightLinearGradient;", "getText_color", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Callout extends Message {

        @NotNull
        public static final ProtoAdapter<Callout> ADAPTER = new gf(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Callout.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.MultiTypeCreativeInfoWithStyle.Callout", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/multi_type_creative_info_with_style.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LeftToRightLinearGradient#ADAPTER", jsonName = "backgroundGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final LeftToRightLinearGradient background_gradient;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String text;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "textColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String text_color;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MultiTypeCreativeInfoWithStyle$CalloutType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final CalloutType type;

        public /* synthetic */ Callout(String str, CalloutType calloutType, LeftToRightLinearGradient leftToRightLinearGradient, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? CalloutType.CALLOUT_TYPE_INVALID.INSTANCE : calloutType, (i2 & 4) != 0 ? null : leftToRightLinearGradient, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static Callout a(Callout callout, LeftToRightLinearGradient leftToRightLinearGradient, ByteString byteString) {
            String str = callout.text;
            CalloutType calloutType = callout.type;
            String str2 = callout.text_color;
            callout.getClass();
            return new Callout(str, calloutType, leftToRightLinearGradient, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Callout)) {
                return false;
            }
            Callout callout = (Callout) obj;
            return Intrinsics.e(unknownFields(), callout.unknownFields()) && Intrinsics.e(this.text, callout.text) && Intrinsics.e(this.type, callout.type) && Intrinsics.e(this.background_gradient, callout.background_gradient) && Intrinsics.e(this.text_color, callout.text_color);
        }

        public final LeftToRightLinearGradient getBackground_gradient() {
            return this.background_gradient;
        }

        @NotNull
        public final String getText() {
            return this.text;
        }

        @NotNull
        public final String getText_color() {
            return this.text_color;
        }

        @NotNull
        public final CalloutType getType() {
            return this.type;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = (this.type.hashCode() + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.text)) * 37;
            LeftToRightLinearGradient leftToRightLinearGradient = this.background_gradient;
            int iHashCode2 = this.text_color.hashCode() + ((iHashCode + (leftToRightLinearGradient != null ? leftToRightLinearGradient.hashCode() : 0)) * 37);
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
            com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
            arrayList.add("type=" + this.type);
            LeftToRightLinearGradient leftToRightLinearGradient = this.background_gradient;
            if (leftToRightLinearGradient != null) {
                arrayList.add("background_gradient=" + leftToRightLinearGradient);
            }
            com.google.android.gms.internal.ads.a.v("text_color=", Internal.sanitize(this.text_color), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Callout{", "}", null, 56);
        }

        public Callout() {
            this(null, null, null, null, null, 31, null);
        }

        public Callout(@NotNull String str, @NotNull CalloutType calloutType, LeftToRightLinearGradient leftToRightLinearGradient, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.text = str;
            this.type = calloutType;
            this.background_gradient = leftToRightLinearGradient;
            this.text_color = str2;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$MultiTypeCreative;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$RenderableInfo;", "renderable_info", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "creative_type", "", "tab_id", "Lcom/squareup/wire/AnyMessage;", "card_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$RenderableInfo;Lcom/swiggy/gandalf/widgets/v2/CreativeType;Ljava/lang/String;Lcom/squareup/wire/AnyMessage;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$RenderableInfo;", "getRenderable_info", "()Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$RenderableInfo;", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "getCreative_type", "()Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "Ljava/lang/String;", "getTab_id", "()Ljava/lang/String;", "Lcom/squareup/wire/AnyMessage;", "getCard_info", "()Lcom/squareup/wire/AnyMessage;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class MultiTypeCreative extends Message {

        @NotNull
        public static final ProtoAdapter<MultiTypeCreative> ADAPTER = new lf(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MultiTypeCreative.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.MultiTypeCreativeInfoWithStyle.MultiTypeCreative", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/multi_type_creative_info_with_style.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.AnyMessage#ADAPTER", jsonName = "cardInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final AnyMessage card_info;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.CreativeType#ADAPTER", jsonName = "creativeType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final CreativeType creative_type;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MultiTypeCreativeInfoWithStyle$RenderableInfo#ADAPTER", jsonName = "renderableInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final RenderableInfo renderable_info;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "tabId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String tab_id;

        public /* synthetic */ MultiTypeCreative(RenderableInfo renderableInfo, CreativeType creativeType, String str, AnyMessage anyMessage, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : renderableInfo, (i2 & 2) != 0 ? CreativeType.CREATIVE_TYPE_INVALID.INSTANCE : creativeType, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? null : anyMessage, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static MultiTypeCreative a(MultiTypeCreative multiTypeCreative, RenderableInfo renderableInfo, AnyMessage anyMessage, ByteString byteString) {
            CreativeType creativeType = multiTypeCreative.creative_type;
            String str = multiTypeCreative.tab_id;
            multiTypeCreative.getClass();
            return new MultiTypeCreative(renderableInfo, creativeType, str, anyMessage, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof MultiTypeCreative)) {
                return false;
            }
            MultiTypeCreative multiTypeCreative = (MultiTypeCreative) obj;
            return Intrinsics.e(unknownFields(), multiTypeCreative.unknownFields()) && Intrinsics.e(this.renderable_info, multiTypeCreative.renderable_info) && Intrinsics.e(this.creative_type, multiTypeCreative.creative_type) && Intrinsics.e(this.tab_id, multiTypeCreative.tab_id) && Intrinsics.e(this.card_info, multiTypeCreative.card_info);
        }

        public final AnyMessage getCard_info() {
            return this.card_info;
        }

        @NotNull
        public final CreativeType getCreative_type() {
            return this.creative_type;
        }

        public final RenderableInfo getRenderable_info() {
            return this.renderable_info;
        }

        @NotNull
        public final String getTab_id() {
            return this.tab_id;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            RenderableInfo renderableInfo = this.renderable_info;
            int iB = defpackage.w.b((this.creative_type.hashCode() + ((iHashCode + (renderableInfo != null ? renderableInfo.hashCode() : 0)) * 37)) * 37, 37, this.tab_id);
            AnyMessage anyMessage = this.card_info;
            int iHashCode2 = iB + (anyMessage != null ? anyMessage.hashCode() : 0);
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
            RenderableInfo renderableInfo = this.renderable_info;
            if (renderableInfo != null) {
                arrayList.add("renderable_info=" + renderableInfo);
            }
            arrayList.add("creative_type=" + this.creative_type);
            com.google.android.gms.internal.ads.a.v("tab_id=", Internal.sanitize(this.tab_id), arrayList);
            AnyMessage anyMessage = this.card_info;
            if (anyMessage != null) {
                arrayList.add("card_info=" + anyMessage);
            }
            return CollectionsKt.b0(arrayList, ", ", "MultiTypeCreative{", "}", null, 56);
        }

        public MultiTypeCreative() {
            this(null, null, null, null, null, 31, null);
        }

        public MultiTypeCreative(RenderableInfo renderableInfo, @NotNull CreativeType creativeType, @NotNull String str, AnyMessage anyMessage, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.renderable_info = renderableInfo;
            this.creative_type = creativeType;
            this.tab_id = str;
            this.card_info = anyMessage;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$RenderableInfo;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "subtitle", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$Callout;", "callout", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$Callout;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$Callout;", "getCallout", "()Lcom/swiggy/gandalf/widgets/v2/MultiTypeCreativeInfoWithStyle$Callout;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class RenderableInfo extends Message {

        @NotNull
        public static final ProtoAdapter<RenderableInfo> ADAPTER = new mf(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RenderableInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.MultiTypeCreativeInfoWithStyle.RenderableInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/multi_type_creative_info_with_style.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final Cta action;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MultiTypeCreativeInfoWithStyle$Callout#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final Callout callout;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        @NotNull
        private final String subtitle;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String title;

        public /* synthetic */ RenderableInfo(String str, String str2, Cta cta, Callout callout, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? null : callout, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static RenderableInfo a(RenderableInfo renderableInfo, Cta cta, Callout callout, ByteString byteString) {
            String str = renderableInfo.title;
            String str2 = renderableInfo.subtitle;
            renderableInfo.getClass();
            return new RenderableInfo(str, str2, cta, callout, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof RenderableInfo)) {
                return false;
            }
            RenderableInfo renderableInfo = (RenderableInfo) obj;
            return Intrinsics.e(unknownFields(), renderableInfo.unknownFields()) && Intrinsics.e(this.title, renderableInfo.title) && Intrinsics.e(this.subtitle, renderableInfo.subtitle) && Intrinsics.e(this.action, renderableInfo.action) && Intrinsics.e(this.callout, renderableInfo.callout);
        }

        public final Cta getAction() {
            return this.action;
        }

        public final Callout getCallout() {
            return this.callout;
        }

        @NotNull
        public final String getSubtitle() {
            return this.subtitle;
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
            int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.subtitle);
            Cta cta = this.action;
            int iHashCode = (iB + (cta != null ? cta.hashCode() : 0)) * 37;
            Callout callout = this.callout;
            int iHashCode2 = iHashCode + (callout != null ? callout.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
            Cta cta = this.action;
            if (cta != null) {
                com.appsflyer.internal.k.u("action=", cta, arrayList);
            }
            Callout callout = this.callout;
            if (callout != null) {
                arrayList.add("callout=" + callout);
            }
            return CollectionsKt.b0(arrayList, ", ", "RenderableInfo{", "}", null, 56);
        }

        public RenderableInfo() {
            this(null, null, null, null, null, 31, null);
        }

        public RenderableInfo(@NotNull String str, @NotNull String str2, Cta cta, Callout callout, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.title = str;
            this.subtitle = str2;
            this.action = cta;
            this.callout = callout;
        }
    }

    public MultiTypeCreativeInfoWithStyle() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public MultiTypeCreativeInfoWithStyle(@NotNull List<MultiTypeCreative> list, ImageInfoLayoutCard.ItemStyle itemStyle, CreativeScrollConfiguration creativeScrollConfiguration, @NotNull List<Tab> list2, MultiTypeCreativeLayout multiTypeCreativeLayout, @NotNull String str, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.style = itemStyle;
        this.creative_scroll_config = creativeScrollConfiguration;
        this.layout = multiTypeCreativeLayout;
        this.id = str;
        this.info = Internal.immutableCopyOf("info", list);
        this.tabs = Internal.immutableCopyOf("tabs", list2);
    }
}
