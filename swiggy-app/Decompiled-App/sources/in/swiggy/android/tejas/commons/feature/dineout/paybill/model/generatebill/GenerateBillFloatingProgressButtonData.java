package in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill;

import androidx.activity.a;
import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B}\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u00105\u001a\u00020\tHÆ\u0003J\t\u00106\u001a\u00020\u000bHÆ\u0003J\t\u00107\u001a\u00020\u000bHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010(J\u000b\u0010:\u001a\u0004\u0018\u00010\u0011HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0013HÆ\u0003J\t\u0010<\u001a\u00020\u0015HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u0096\u0001\u0010>\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÆ\u0001¢\u0006\u0002\u0010?J\u0013\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010C\u001a\u00020\u000bHÖ\u0001J\t\u0010D\u001a\u00020\u000eHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010)\u001a\u0004\b'\u0010(R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b0\u00101¨\u0006E"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingProgressButtonData;", "", "strokeConfig", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingProgressStrokeConfig;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "time", "", "minProgress", "", "maxProgress", "centerIcon", "", "diameter", "button", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingButton;", "containerStyle", "Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "mode", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingProgressButtonMode;", "analytics", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingProgressStrokeConfig;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/model/TextInfoV2;FIILjava/lang/String;Ljava/lang/Integer;Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingButton;Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingProgressButtonMode;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)V", "getStrokeConfig", "()Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingProgressStrokeConfig;", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "getText", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getTime", "()F", "getMinProgress", "()I", "getMaxProgress", "getCenterIcon", "()Ljava/lang/String;", "getDiameter", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getButton", "()Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingButton;", "getContainerStyle", "()Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;", "getMode", "()Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingProgressButtonMode;", "getAnalytics", "()Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingProgressStrokeConfig;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;Lin/swiggy/android/tejas/commons/model/TextInfoV2;FIILjava/lang/String;Ljava/lang/Integer;Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingButton;Lin/swiggy/android/tejas/commons/events/grid/model/ContainerStyleV2;Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingProgressButtonMode;Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;)Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFloatingProgressButtonData;", "equals", "", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GenerateBillFloatingProgressButtonData {
    private final AnalyticsData analytics;
    private final GenerateBillFloatingButton button;
    private final String centerIcon;
    private final ContainerStyleV2 containerStyle;
    private final CTA cta;
    private final Integer diameter;
    private final int maxProgress;
    private final int minProgress;

    @NotNull
    private final GenerateBillFloatingProgressButtonMode mode;
    private final GenerateBillFloatingProgressStrokeConfig strokeConfig;
    private final TextInfoV2 text;
    private final float time;

    public /* synthetic */ GenerateBillFloatingProgressButtonData(GenerateBillFloatingProgressStrokeConfig generateBillFloatingProgressStrokeConfig, CTA cta, TextInfoV2 textInfoV2, float f2, int i2, int i3, String str, Integer num, GenerateBillFloatingButton generateBillFloatingButton, ContainerStyleV2 containerStyleV2, GenerateBillFloatingProgressButtonMode generateBillFloatingProgressButtonMode, AnalyticsData analyticsData, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(generateBillFloatingProgressStrokeConfig, cta, textInfoV2, f2, (i4 & 16) != 0 ? 0 : i2, (i4 & 32) != 0 ? 100 : i3, str, num, generateBillFloatingButton, containerStyleV2, generateBillFloatingProgressButtonMode, (i4 & Barcode.FORMAT_PDF417) != 0 ? null : analyticsData);
    }

    public static /* synthetic */ GenerateBillFloatingProgressButtonData copy$default(GenerateBillFloatingProgressButtonData generateBillFloatingProgressButtonData, GenerateBillFloatingProgressStrokeConfig generateBillFloatingProgressStrokeConfig, CTA cta, TextInfoV2 textInfoV2, float f2, int i2, int i3, String str, Integer num, GenerateBillFloatingButton generateBillFloatingButton, ContainerStyleV2 containerStyleV2, GenerateBillFloatingProgressButtonMode generateBillFloatingProgressButtonMode, AnalyticsData analyticsData, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            generateBillFloatingProgressStrokeConfig = generateBillFloatingProgressButtonData.strokeConfig;
        }
        if ((i4 & 2) != 0) {
            cta = generateBillFloatingProgressButtonData.cta;
        }
        if ((i4 & 4) != 0) {
            textInfoV2 = generateBillFloatingProgressButtonData.text;
        }
        if ((i4 & 8) != 0) {
            f2 = generateBillFloatingProgressButtonData.time;
        }
        if ((i4 & 16) != 0) {
            i2 = generateBillFloatingProgressButtonData.minProgress;
        }
        if ((i4 & 32) != 0) {
            i3 = generateBillFloatingProgressButtonData.maxProgress;
        }
        if ((i4 & 64) != 0) {
            str = generateBillFloatingProgressButtonData.centerIcon;
        }
        if ((i4 & 128) != 0) {
            num = generateBillFloatingProgressButtonData.diameter;
        }
        if ((i4 & 256) != 0) {
            generateBillFloatingButton = generateBillFloatingProgressButtonData.button;
        }
        if ((i4 & 512) != 0) {
            containerStyleV2 = generateBillFloatingProgressButtonData.containerStyle;
        }
        if ((i4 & 1024) != 0) {
            generateBillFloatingProgressButtonMode = generateBillFloatingProgressButtonData.mode;
        }
        if ((i4 & Barcode.FORMAT_PDF417) != 0) {
            analyticsData = generateBillFloatingProgressButtonData.analytics;
        }
        GenerateBillFloatingProgressButtonMode generateBillFloatingProgressButtonMode2 = generateBillFloatingProgressButtonMode;
        AnalyticsData analyticsData2 = analyticsData;
        GenerateBillFloatingButton generateBillFloatingButton2 = generateBillFloatingButton;
        ContainerStyleV2 containerStyleV3 = containerStyleV2;
        String str2 = str;
        Integer num2 = num;
        int i5 = i2;
        int i6 = i3;
        return generateBillFloatingProgressButtonData.copy(generateBillFloatingProgressStrokeConfig, cta, textInfoV2, f2, i5, i6, str2, num2, generateBillFloatingButton2, containerStyleV3, generateBillFloatingProgressButtonMode2, analyticsData2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GenerateBillFloatingProgressStrokeConfig getStrokeConfig() {
        return this.strokeConfig;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ContainerStyleV2 getContainerStyle() {
        return this.containerStyle;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final GenerateBillFloatingProgressButtonMode getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextInfoV2 getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getMinProgress() {
        return this.minProgress;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getMaxProgress() {
        return this.maxProgress;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCenterIcon() {
        return this.centerIcon;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getDiameter() {
        return this.diameter;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final GenerateBillFloatingButton getButton() {
        return this.button;
    }

    @NotNull
    public final GenerateBillFloatingProgressButtonData copy(GenerateBillFloatingProgressStrokeConfig strokeConfig, CTA cta, TextInfoV2 text, float time, int minProgress, int maxProgress, String centerIcon, Integer diameter, GenerateBillFloatingButton button, ContainerStyleV2 containerStyle, @NotNull GenerateBillFloatingProgressButtonMode mode, AnalyticsData analytics) {
        mode.getClass();
        return new GenerateBillFloatingProgressButtonData(strokeConfig, cta, text, time, minProgress, maxProgress, centerIcon, diameter, button, containerStyle, mode, analytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenerateBillFloatingProgressButtonData)) {
            return false;
        }
        GenerateBillFloatingProgressButtonData generateBillFloatingProgressButtonData = (GenerateBillFloatingProgressButtonData) other;
        return Intrinsics.e(this.strokeConfig, generateBillFloatingProgressButtonData.strokeConfig) && Intrinsics.e(this.cta, generateBillFloatingProgressButtonData.cta) && Intrinsics.e(this.text, generateBillFloatingProgressButtonData.text) && Float.compare(this.time, generateBillFloatingProgressButtonData.time) == 0 && this.minProgress == generateBillFloatingProgressButtonData.minProgress && this.maxProgress == generateBillFloatingProgressButtonData.maxProgress && Intrinsics.e(this.centerIcon, generateBillFloatingProgressButtonData.centerIcon) && Intrinsics.e(this.diameter, generateBillFloatingProgressButtonData.diameter) && Intrinsics.e(this.button, generateBillFloatingProgressButtonData.button) && Intrinsics.e(this.containerStyle, generateBillFloatingProgressButtonData.containerStyle) && this.mode == generateBillFloatingProgressButtonData.mode && Intrinsics.e(this.analytics, generateBillFloatingProgressButtonData.analytics);
    }

    public final AnalyticsData getAnalytics() {
        return this.analytics;
    }

    public final GenerateBillFloatingButton getButton() {
        return this.button;
    }

    public final String getCenterIcon() {
        return this.centerIcon;
    }

    public final ContainerStyleV2 getContainerStyle() {
        return this.containerStyle;
    }

    public final CTA getCta() {
        return this.cta;
    }

    public final Integer getDiameter() {
        return this.diameter;
    }

    public final int getMaxProgress() {
        return this.maxProgress;
    }

    public final int getMinProgress() {
        return this.minProgress;
    }

    @NotNull
    public final GenerateBillFloatingProgressButtonMode getMode() {
        return this.mode;
    }

    public final GenerateBillFloatingProgressStrokeConfig getStrokeConfig() {
        return this.strokeConfig;
    }

    public final TextInfoV2 getText() {
        return this.text;
    }

    public final float getTime() {
        return this.time;
    }

    public int hashCode() {
        GenerateBillFloatingProgressStrokeConfig generateBillFloatingProgressStrokeConfig = this.strokeConfig;
        int iHashCode = (generateBillFloatingProgressStrokeConfig == null ? 0 : generateBillFloatingProgressStrokeConfig.hashCode()) * 31;
        CTA cta = this.cta;
        int iHashCode2 = (iHashCode + (cta == null ? 0 : cta.hashCode())) * 31;
        TextInfoV2 textInfoV2 = this.text;
        int iB = l.b(this.maxProgress, l.b(this.minProgress, a1.c(this.time, (iHashCode2 + (textInfoV2 == null ? 0 : textInfoV2.hashCode())) * 31, 31), 31), 31);
        String str = this.centerIcon;
        int iHashCode3 = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.diameter;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        GenerateBillFloatingButton generateBillFloatingButton = this.button;
        int iHashCode5 = (iHashCode4 + (generateBillFloatingButton == null ? 0 : generateBillFloatingButton.hashCode())) * 31;
        ContainerStyleV2 containerStyleV2 = this.containerStyle;
        int iHashCode6 = (this.mode.hashCode() + ((iHashCode5 + (containerStyleV2 == null ? 0 : containerStyleV2.hashCode())) * 31)) * 31;
        AnalyticsData analyticsData = this.analytics;
        return iHashCode6 + (analyticsData != null ? analyticsData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        GenerateBillFloatingProgressStrokeConfig generateBillFloatingProgressStrokeConfig = this.strokeConfig;
        CTA cta = this.cta;
        TextInfoV2 textInfoV2 = this.text;
        float f2 = this.time;
        int i2 = this.minProgress;
        int i3 = this.maxProgress;
        String str = this.centerIcon;
        Integer num = this.diameter;
        GenerateBillFloatingButton generateBillFloatingButton = this.button;
        ContainerStyleV2 containerStyleV2 = this.containerStyle;
        GenerateBillFloatingProgressButtonMode generateBillFloatingProgressButtonMode = this.mode;
        AnalyticsData analyticsData = this.analytics;
        StringBuilder sb = new StringBuilder("GenerateBillFloatingProgressButtonData(strokeConfig=");
        sb.append(generateBillFloatingProgressStrokeConfig);
        sb.append(", cta=");
        sb.append(cta);
        sb.append(", text=");
        sb.append(textInfoV2);
        sb.append(", time=");
        sb.append(f2);
        sb.append(", minProgress=");
        l.B(i2, i3, ", maxProgress=", ", centerIcon=", sb);
        a.y(num, str, ", diameter=", ", button=", sb);
        sb.append(generateBillFloatingButton);
        sb.append(", containerStyle=");
        sb.append(containerStyleV2);
        sb.append(", mode=");
        sb.append(generateBillFloatingProgressButtonMode);
        sb.append(", analytics=");
        sb.append(analyticsData);
        sb.append(")");
        return sb.toString();
    }

    public GenerateBillFloatingProgressButtonData(GenerateBillFloatingProgressStrokeConfig generateBillFloatingProgressStrokeConfig, CTA cta, TextInfoV2 textInfoV2, float f2, int i2, int i3, String str, Integer num, GenerateBillFloatingButton generateBillFloatingButton, ContainerStyleV2 containerStyleV2, @NotNull GenerateBillFloatingProgressButtonMode generateBillFloatingProgressButtonMode, AnalyticsData analyticsData) {
        generateBillFloatingProgressButtonMode.getClass();
        this.strokeConfig = generateBillFloatingProgressStrokeConfig;
        this.cta = cta;
        this.text = textInfoV2;
        this.time = f2;
        this.minProgress = i2;
        this.maxProgress = i3;
        this.centerIcon = str;
        this.diameter = num;
        this.button = generateBillFloatingButton;
        this.containerStyle = containerStyleV2;
        this.mode = generateBillFloatingProgressButtonMode;
        this.analytics = analyticsData;
    }
}
