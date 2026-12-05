package in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill;

import androidx.activity.a;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.BackgroundDetailsV2;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010%\u001a\u00020\u000bHÆ\u0003J\u0015\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003J\t\u0010'\u001a\u00020\u0010HÆ\u0003Ja\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u000f\u001a\u00020\u0010HÆ\u0001J\u0013\u0010)\u001a\u00020\u00102\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u0006."}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillWidgetData;", "", "widgetId", "", "containerStyle", "Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "Lin/swiggy/android/tejas/commons/events/grid/model/BackgroundDetailsV2;", "flowConfig", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFlowConfig;", "currentState", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillWidgetState;", "states", "", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillWidgetStateConfig;", "hideCancelButton", "", "<init>", "(Ljava/lang/String;Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;Lin/swiggy/android/tejas/commons/events/grid/model/BackgroundDetailsV2;Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFlowConfig;Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillWidgetState;Ljava/util/Map;Z)V", "getWidgetId", "()Ljava/lang/String;", "getContainerStyle", "()Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "getBackground", "()Lin/swiggy/android/tejas/commons/events/grid/model/BackgroundDetailsV2;", "getFlowConfig", "()Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFlowConfig;", "getCurrentState", "()Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillWidgetState;", "getStates", "()Ljava/util/Map;", "getHideCancelButton", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GenerateBillWidgetData {
    private final BackgroundDetailsV2 background;
    private final ContainerStyleV2 containerStyle;

    @NotNull
    private final GenerateBillWidgetState currentState;
    private final GenerateBillFlowConfig flowConfig;
    private final boolean hideCancelButton;

    @NotNull
    private final Map<GenerateBillWidgetState, GenerateBillWidgetStateConfig> states;

    @NotNull
    private final String widgetId;

    public GenerateBillWidgetData(@NotNull String str, ContainerStyleV2 containerStyleV2, BackgroundDetailsV2 backgroundDetailsV2, GenerateBillFlowConfig generateBillFlowConfig, @NotNull GenerateBillWidgetState generateBillWidgetState, @NotNull Map<GenerateBillWidgetState, GenerateBillWidgetStateConfig> map, boolean z) {
        str.getClass();
        generateBillWidgetState.getClass();
        map.getClass();
        this.widgetId = str;
        this.containerStyle = containerStyleV2;
        this.background = backgroundDetailsV2;
        this.flowConfig = generateBillFlowConfig;
        this.currentState = generateBillWidgetState;
        this.states = map;
        this.hideCancelButton = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GenerateBillWidgetData copy$default(GenerateBillWidgetData generateBillWidgetData, String str, ContainerStyleV2 containerStyleV2, BackgroundDetailsV2 backgroundDetailsV2, GenerateBillFlowConfig generateBillFlowConfig, GenerateBillWidgetState generateBillWidgetState, Map map, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = generateBillWidgetData.widgetId;
        }
        if ((i2 & 2) != 0) {
            containerStyleV2 = generateBillWidgetData.containerStyle;
        }
        if ((i2 & 4) != 0) {
            backgroundDetailsV2 = generateBillWidgetData.background;
        }
        if ((i2 & 8) != 0) {
            generateBillFlowConfig = generateBillWidgetData.flowConfig;
        }
        if ((i2 & 16) != 0) {
            generateBillWidgetState = generateBillWidgetData.currentState;
        }
        if ((i2 & 32) != 0) {
            map = generateBillWidgetData.states;
        }
        if ((i2 & 64) != 0) {
            z = generateBillWidgetData.hideCancelButton;
        }
        Map map2 = map;
        boolean z2 = z;
        GenerateBillWidgetState generateBillWidgetState2 = generateBillWidgetState;
        BackgroundDetailsV2 backgroundDetailsV3 = backgroundDetailsV2;
        return generateBillWidgetData.copy(str, containerStyleV2, backgroundDetailsV3, generateBillFlowConfig, generateBillWidgetState2, map2, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWidgetId() {
        return this.widgetId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContainerStyleV2 getContainerStyle() {
        return this.containerStyle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final BackgroundDetailsV2 getBackground() {
        return this.background;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final GenerateBillFlowConfig getFlowConfig() {
        return this.flowConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final GenerateBillWidgetState getCurrentState() {
        return this.currentState;
    }

    @NotNull
    public final Map<GenerateBillWidgetState, GenerateBillWidgetStateConfig> component6() {
        return this.states;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getHideCancelButton() {
        return this.hideCancelButton;
    }

    @NotNull
    public final GenerateBillWidgetData copy(@NotNull String widgetId, ContainerStyleV2 containerStyle, BackgroundDetailsV2 background, GenerateBillFlowConfig flowConfig, @NotNull GenerateBillWidgetState currentState, @NotNull Map<GenerateBillWidgetState, GenerateBillWidgetStateConfig> states, boolean hideCancelButton) {
        widgetId.getClass();
        currentState.getClass();
        states.getClass();
        return new GenerateBillWidgetData(widgetId, containerStyle, background, flowConfig, currentState, states, hideCancelButton);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenerateBillWidgetData)) {
            return false;
        }
        GenerateBillWidgetData generateBillWidgetData = (GenerateBillWidgetData) other;
        return Intrinsics.e(this.widgetId, generateBillWidgetData.widgetId) && Intrinsics.e(this.containerStyle, generateBillWidgetData.containerStyle) && Intrinsics.e(this.background, generateBillWidgetData.background) && Intrinsics.e(this.flowConfig, generateBillWidgetData.flowConfig) && this.currentState == generateBillWidgetData.currentState && Intrinsics.e(this.states, generateBillWidgetData.states) && this.hideCancelButton == generateBillWidgetData.hideCancelButton;
    }

    public final BackgroundDetailsV2 getBackground() {
        return this.background;
    }

    public final ContainerStyleV2 getContainerStyle() {
        return this.containerStyle;
    }

    @NotNull
    public final GenerateBillWidgetState getCurrentState() {
        return this.currentState;
    }

    public final GenerateBillFlowConfig getFlowConfig() {
        return this.flowConfig;
    }

    public final boolean getHideCancelButton() {
        return this.hideCancelButton;
    }

    @NotNull
    public final Map<GenerateBillWidgetState, GenerateBillWidgetStateConfig> getStates() {
        return this.states;
    }

    @NotNull
    public final String getWidgetId() {
        return this.widgetId;
    }

    public int hashCode() {
        int iHashCode = this.widgetId.hashCode() * 31;
        ContainerStyleV2 containerStyleV2 = this.containerStyle;
        int iHashCode2 = (iHashCode + (containerStyleV2 == null ? 0 : containerStyleV2.hashCode())) * 31;
        BackgroundDetailsV2 backgroundDetailsV2 = this.background;
        int iHashCode3 = (iHashCode2 + (backgroundDetailsV2 == null ? 0 : backgroundDetailsV2.hashCode())) * 31;
        GenerateBillFlowConfig generateBillFlowConfig = this.flowConfig;
        return Boolean.hashCode(this.hideCancelButton) + a.d(this.states, (this.currentState.hashCode() + ((iHashCode3 + (generateBillFlowConfig != null ? generateBillFlowConfig.hashCode() : 0)) * 31)) * 31, 31);
    }

    @NotNull
    public String toString() {
        String str = this.widgetId;
        ContainerStyleV2 containerStyleV2 = this.containerStyle;
        BackgroundDetailsV2 backgroundDetailsV2 = this.background;
        GenerateBillFlowConfig generateBillFlowConfig = this.flowConfig;
        GenerateBillWidgetState generateBillWidgetState = this.currentState;
        Map<GenerateBillWidgetState, GenerateBillWidgetStateConfig> map = this.states;
        boolean z = this.hideCancelButton;
        StringBuilder sb = new StringBuilder("GenerateBillWidgetData(widgetId=");
        sb.append(str);
        sb.append(", containerStyle=");
        sb.append(containerStyleV2);
        sb.append(", background=");
        sb.append(backgroundDetailsV2);
        sb.append(", flowConfig=");
        sb.append(generateBillFlowConfig);
        sb.append(", currentState=");
        sb.append(generateBillWidgetState);
        sb.append(", states=");
        sb.append(map);
        sb.append(", hideCancelButton=");
        return w.q(sb, z, ")");
    }

    public /* synthetic */ GenerateBillWidgetData(String str, ContainerStyleV2 containerStyleV2, BackgroundDetailsV2 backgroundDetailsV2, GenerateBillFlowConfig generateBillFlowConfig, GenerateBillWidgetState generateBillWidgetState, Map map, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, containerStyleV2, backgroundDetailsV2, generateBillFlowConfig, generateBillWidgetState, map, (i2 & 64) != 0 ? false : z);
    }
}
