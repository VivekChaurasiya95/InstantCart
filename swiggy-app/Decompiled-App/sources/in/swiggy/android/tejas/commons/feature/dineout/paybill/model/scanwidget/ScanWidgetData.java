package in.swiggy.android.tejas.commons.feature.dineout.paybill.model.scanwidget;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/scanwidget/ScanWidgetData;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "subText", "scanBox", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/scanwidget/ScanBoxEntity;", "errorState", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/scanwidget/AccessInfoEntity;", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/scanwidget/ScanBoxEntity;Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/scanwidget/AccessInfoEntity;)V", "getText", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getSubText", "getScanBox", "()Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/scanwidget/ScanBoxEntity;", "getErrorState", "()Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/scanwidget/AccessInfoEntity;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ScanWidgetData {
    private final AccessInfoEntity errorState;
    private final ScanBoxEntity scanBox;
    private final TextInfoV2 subText;
    private final TextInfoV2 text;

    public ScanWidgetData(TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, ScanBoxEntity scanBoxEntity, AccessInfoEntity accessInfoEntity) {
        this.text = textInfoV2;
        this.subText = textInfoV3;
        this.scanBox = scanBoxEntity;
        this.errorState = accessInfoEntity;
    }

    public static /* synthetic */ ScanWidgetData copy$default(ScanWidgetData scanWidgetData, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, ScanBoxEntity scanBoxEntity, AccessInfoEntity accessInfoEntity, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textInfoV2 = scanWidgetData.text;
        }
        if ((i2 & 2) != 0) {
            textInfoV3 = scanWidgetData.subText;
        }
        if ((i2 & 4) != 0) {
            scanBoxEntity = scanWidgetData.scanBox;
        }
        if ((i2 & 8) != 0) {
            accessInfoEntity = scanWidgetData.errorState;
        }
        return scanWidgetData.copy(textInfoV2, textInfoV3, scanBoxEntity, accessInfoEntity);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextInfoV2 getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextInfoV2 getSubText() {
        return this.subText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ScanBoxEntity getScanBox() {
        return this.scanBox;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final AccessInfoEntity getErrorState() {
        return this.errorState;
    }

    @NotNull
    public final ScanWidgetData copy(TextInfoV2 text, TextInfoV2 subText, ScanBoxEntity scanBox, AccessInfoEntity errorState) {
        return new ScanWidgetData(text, subText, scanBox, errorState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScanWidgetData)) {
            return false;
        }
        ScanWidgetData scanWidgetData = (ScanWidgetData) other;
        return Intrinsics.e(this.text, scanWidgetData.text) && Intrinsics.e(this.subText, scanWidgetData.subText) && Intrinsics.e(this.scanBox, scanWidgetData.scanBox) && Intrinsics.e(this.errorState, scanWidgetData.errorState);
    }

    public final AccessInfoEntity getErrorState() {
        return this.errorState;
    }

    public final ScanBoxEntity getScanBox() {
        return this.scanBox;
    }

    public final TextInfoV2 getSubText() {
        return this.subText;
    }

    public final TextInfoV2 getText() {
        return this.text;
    }

    public int hashCode() {
        TextInfoV2 textInfoV2 = this.text;
        int iHashCode = (textInfoV2 == null ? 0 : textInfoV2.hashCode()) * 31;
        TextInfoV2 textInfoV3 = this.subText;
        int iHashCode2 = (iHashCode + (textInfoV3 == null ? 0 : textInfoV3.hashCode())) * 31;
        ScanBoxEntity scanBoxEntity = this.scanBox;
        int iHashCode3 = (iHashCode2 + (scanBoxEntity == null ? 0 : scanBoxEntity.hashCode())) * 31;
        AccessInfoEntity accessInfoEntity = this.errorState;
        return iHashCode3 + (accessInfoEntity != null ? accessInfoEntity.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ScanWidgetData(text=" + this.text + ", subText=" + this.subText + ", scanBox=" + this.scanBox + ", errorState=" + this.errorState + ")";
    }
}
