package com.swiggy.presentation.dinersone.v1;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BackgroundDetails;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bw\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010*\u001a\u0004\b+\u0010,R&\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00100\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010-\u001a\u0004\b.\u0010/¨\u00060"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/GenerateBillWidget;", "Lcom/squareup/wire/Message;", "", "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "container_style", "Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard;", "lotte", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillFlowConfig;", "flow_config", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillState;", "current_state", "", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillStateRenderConfig;", "states", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard;Lcom/swiggy/presentation/dinersone/v1/GenerateBillFlowConfig;Lcom/swiggy/presentation/dinersone/v1/GenerateBillState;Ljava/util/Map;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Ljava/lang/String;", "getWidget_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "getContainer_style", "()Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", "getBackground", "()Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard;", "getLotte", "()Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard;", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillFlowConfig;", "getFlow_config", "()Lcom/swiggy/presentation/dinersone/v1/GenerateBillFlowConfig;", "Lcom/swiggy/presentation/dinersone/v1/GenerateBillState;", "getCurrent_state", "()Lcom/swiggy/presentation/dinersone/v1/GenerateBillState;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/util/Map;", "getStates", "()Ljava/util/Map;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GenerateBillWidget extends Message {

    @NotNull
    public static final ProtoAdapter<GenerateBillWidget> ADAPTER = new n1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(GenerateBillWidget.class), Syntax.PROTO_3);
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BackgroundDetails#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final BackgroundDetails background;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContainerStyle#ADAPTER", jsonName = "containerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final ContainerStyle container_style;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.GenerateBillState#ADAPTER", jsonName = "currentState", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final GenerateBillState current_state;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.GenerateBillFlowConfig#ADAPTER", jsonName = "flowConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final GenerateBillFlowConfig flow_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final LotteInfoLayoutCard lotte;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.GenerateBillStateRenderConfig#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 6, tag = 7)
    @NotNull
    private final Map<String, GenerateBillStateRenderConfig> states;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String widget_id;

    public /* synthetic */ GenerateBillWidget(String str, ContainerStyle containerStyle, BackgroundDetails backgroundDetails, LotteInfoLayoutCard lotteInfoLayoutCard, GenerateBillFlowConfig generateBillFlowConfig, GenerateBillState generateBillState, Map map, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : containerStyle, (i2 & 4) != 0 ? null : backgroundDetails, (i2 & 8) != 0 ? null : lotteInfoLayoutCard, (i2 & 16) != 0 ? null : generateBillFlowConfig, (i2 & 32) != 0 ? GenerateBillState.GENERATE_BILL_STATE_INVALID.INSTANCE : generateBillState, (i2 & 64) != 0 ? kotlin.collections.p0.c() : map, (i2 & 128) != 0 ? null : analytics, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static GenerateBillWidget a(GenerateBillWidget generateBillWidget, ContainerStyle containerStyle, BackgroundDetails backgroundDetails, LotteInfoLayoutCard lotteInfoLayoutCard, GenerateBillFlowConfig generateBillFlowConfig, Map map, Analytics analytics, ByteString byteString) {
        String str = generateBillWidget.widget_id;
        GenerateBillState generateBillState = generateBillWidget.current_state;
        generateBillWidget.getClass();
        return new GenerateBillWidget(str, containerStyle, backgroundDetails, lotteInfoLayoutCard, generateBillFlowConfig, generateBillState, map, analytics, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GenerateBillWidget)) {
            return false;
        }
        GenerateBillWidget generateBillWidget = (GenerateBillWidget) obj;
        return Intrinsics.e(unknownFields(), generateBillWidget.unknownFields()) && Intrinsics.e(this.widget_id, generateBillWidget.widget_id) && Intrinsics.e(this.container_style, generateBillWidget.container_style) && Intrinsics.e(this.background, generateBillWidget.background) && Intrinsics.e(this.lotte, generateBillWidget.lotte) && Intrinsics.e(this.flow_config, generateBillWidget.flow_config) && Intrinsics.e(this.current_state, generateBillWidget.current_state) && Intrinsics.e(this.states, generateBillWidget.states) && Intrinsics.e(this.analytics, generateBillWidget.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final BackgroundDetails getBackground() {
        return this.background;
    }

    public final ContainerStyle getContainer_style() {
        return this.container_style;
    }

    @NotNull
    public final GenerateBillState getCurrent_state() {
        return this.current_state;
    }

    public final GenerateBillFlowConfig getFlow_config() {
        return this.flow_config;
    }

    public final LotteInfoLayoutCard getLotte() {
        return this.lotte;
    }

    @NotNull
    public final Map<String, GenerateBillStateRenderConfig> getStates() {
        return this.states;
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
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.widget_id);
        ContainerStyle containerStyle = this.container_style;
        int iHashCode = (iB + (containerStyle != null ? containerStyle.hashCode() : 0)) * 37;
        BackgroundDetails backgroundDetails = this.background;
        int iHashCode2 = (iHashCode + (backgroundDetails != null ? backgroundDetails.hashCode() : 0)) * 37;
        LotteInfoLayoutCard lotteInfoLayoutCard = this.lotte;
        int iHashCode3 = (iHashCode2 + (lotteInfoLayoutCard != null ? lotteInfoLayoutCard.hashCode() : 0)) * 37;
        GenerateBillFlowConfig generateBillFlowConfig = this.flow_config;
        int iD = androidx.activity.a.d(this.states, (this.current_state.hashCode() + ((iHashCode3 + (generateBillFlowConfig != null ? generateBillFlowConfig.hashCode() : 0)) * 37)) * 37, 37);
        Analytics analytics = this.analytics;
        int iHashCode4 = iD + (analytics != null ? analytics.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        ContainerStyle containerStyle = this.container_style;
        if (containerStyle != null) {
            com.swiggy.assure.v1.x0.x("container_style=", containerStyle, arrayList);
        }
        BackgroundDetails backgroundDetails = this.background;
        if (backgroundDetails != null) {
            arrayList.add("background=" + backgroundDetails);
        }
        LotteInfoLayoutCard lotteInfoLayoutCard = this.lotte;
        if (lotteInfoLayoutCard != null) {
            arrayList.add("lotte=" + lotteInfoLayoutCard);
        }
        GenerateBillFlowConfig generateBillFlowConfig = this.flow_config;
        if (generateBillFlowConfig != null) {
            arrayList.add("flow_config=" + generateBillFlowConfig);
        }
        arrayList.add("current_state=" + this.current_state);
        if (!this.states.isEmpty()) {
            com.swiggy.assure.v1.x0.A("states=", this.states, arrayList);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "GenerateBillWidget{", "}", null, 56);
    }

    public GenerateBillWidget() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public GenerateBillWidget(@NotNull String str, ContainerStyle containerStyle, BackgroundDetails backgroundDetails, LotteInfoLayoutCard lotteInfoLayoutCard, GenerateBillFlowConfig generateBillFlowConfig, @NotNull GenerateBillState generateBillState, @NotNull Map<String, GenerateBillStateRenderConfig> map, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.widget_id = str;
        this.container_style = containerStyle;
        this.background = backgroundDetails;
        this.lotte = lotteInfoLayoutCard;
        this.flow_config = generateBillFlowConfig;
        this.current_state = generateBillState;
        this.analytics = analytics;
        this.states = Internal.immutableCopyOf("states", map);
    }
}
