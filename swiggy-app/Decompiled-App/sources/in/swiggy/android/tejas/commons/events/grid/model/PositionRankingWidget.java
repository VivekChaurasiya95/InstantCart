package in.swiggy.android.tejas.commons.events.grid.model;

import androidx.camera.camera2.internal.l;
import com.google.android.gms.internal.ads.a;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.tejas.commons.model.LabelFont;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0006HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\rHÆ\u0003Jw\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0006HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006*"}, d2 = {"Lin/swiggy/android/tejas/commons/events/grid/model/PositionRankingWidget;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "assetId", "outerStroke", "", "innerStroke", "outerGradientColours", "", "innerGradientColours", "fillGradientColours", "fontName", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/util/List;Ljava/util/List;Ljava/util/List;Lin/swiggy/android/tejas/commons/model/LabelFont;)V", "getText", "()Ljava/lang/String;", "getAssetId", "getOuterStroke", "()I", "getInnerStroke", "getOuterGradientColours", "()Ljava/util/List;", "getInnerGradientColours", "getFillGradientColours", "getFontName", "()Lin/swiggy/android/tejas/commons/model/LabelFont;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PositionRankingWidget {
    private final String assetId;
    private final List<String> fillGradientColours;
    private final LabelFont fontName;
    private final List<String> innerGradientColours;
    private final int innerStroke;
    private final List<String> outerGradientColours;
    private final int outerStroke;
    private final String text;

    public PositionRankingWidget(String str, String str2, int i2, int i3, List<String> list, List<String> list2, List<String> list3, LabelFont labelFont) {
        this.text = str;
        this.assetId = str2;
        this.outerStroke = i2;
        this.innerStroke = i3;
        this.outerGradientColours = list;
        this.innerGradientColours = list2;
        this.fillGradientColours = list3;
        this.fontName = labelFont;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PositionRankingWidget copy$default(PositionRankingWidget positionRankingWidget, String str, String str2, int i2, int i3, List list, List list2, List list3, LabelFont labelFont, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = positionRankingWidget.text;
        }
        if ((i4 & 2) != 0) {
            str2 = positionRankingWidget.assetId;
        }
        if ((i4 & 4) != 0) {
            i2 = positionRankingWidget.outerStroke;
        }
        if ((i4 & 8) != 0) {
            i3 = positionRankingWidget.innerStroke;
        }
        if ((i4 & 16) != 0) {
            list = positionRankingWidget.outerGradientColours;
        }
        if ((i4 & 32) != 0) {
            list2 = positionRankingWidget.innerGradientColours;
        }
        if ((i4 & 64) != 0) {
            list3 = positionRankingWidget.fillGradientColours;
        }
        if ((i4 & 128) != 0) {
            labelFont = positionRankingWidget.fontName;
        }
        List list4 = list3;
        LabelFont labelFont2 = labelFont;
        List list5 = list;
        List list6 = list2;
        return positionRankingWidget.copy(str, str2, i2, i3, list5, list6, list4, labelFont2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAssetId() {
        return this.assetId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getOuterStroke() {
        return this.outerStroke;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getInnerStroke() {
        return this.innerStroke;
    }

    public final List<String> component5() {
        return this.outerGradientColours;
    }

    public final List<String> component6() {
        return this.innerGradientColours;
    }

    public final List<String> component7() {
        return this.fillGradientColours;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final LabelFont getFontName() {
        return this.fontName;
    }

    @NotNull
    public final PositionRankingWidget copy(String text, String assetId, int outerStroke, int innerStroke, List<String> outerGradientColours, List<String> innerGradientColours, List<String> fillGradientColours, LabelFont fontName) {
        return new PositionRankingWidget(text, assetId, outerStroke, innerStroke, outerGradientColours, innerGradientColours, fillGradientColours, fontName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PositionRankingWidget)) {
            return false;
        }
        PositionRankingWidget positionRankingWidget = (PositionRankingWidget) other;
        return Intrinsics.e(this.text, positionRankingWidget.text) && Intrinsics.e(this.assetId, positionRankingWidget.assetId) && this.outerStroke == positionRankingWidget.outerStroke && this.innerStroke == positionRankingWidget.innerStroke && Intrinsics.e(this.outerGradientColours, positionRankingWidget.outerGradientColours) && Intrinsics.e(this.innerGradientColours, positionRankingWidget.innerGradientColours) && Intrinsics.e(this.fillGradientColours, positionRankingWidget.fillGradientColours) && this.fontName == positionRankingWidget.fontName;
    }

    public final String getAssetId() {
        return this.assetId;
    }

    public final List<String> getFillGradientColours() {
        return this.fillGradientColours;
    }

    public final LabelFont getFontName() {
        return this.fontName;
    }

    public final List<String> getInnerGradientColours() {
        return this.innerGradientColours;
    }

    public final int getInnerStroke() {
        return this.innerStroke;
    }

    public final List<String> getOuterGradientColours() {
        return this.outerGradientColours;
    }

    public final int getOuterStroke() {
        return this.outerStroke;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.assetId;
        int iB = l.b(this.innerStroke, l.b(this.outerStroke, (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31);
        List<String> list = this.outerGradientColours;
        int iHashCode2 = (iB + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.innerGradientColours;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.fillGradientColours;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        LabelFont labelFont = this.fontName;
        return iHashCode4 + (labelFont != null ? labelFont.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.text;
        String str2 = this.assetId;
        int i2 = this.outerStroke;
        int i3 = this.innerStroke;
        List<String> list = this.outerGradientColours;
        List<String> list2 = this.innerGradientColours;
        List<String> list3 = this.fillGradientColours;
        LabelFont labelFont = this.fontName;
        StringBuilder sbW = w.w("PositionRankingWidget(text=", str, ", assetId=", str2, ", outerStroke=");
        l.B(i2, i3, ", innerStroke=", ", outerGradientColours=", sbW);
        a.y(sbW, list, ", innerGradientColours=", list2, ", fillGradientColours=");
        sbW.append(list3);
        sbW.append(", fontName=");
        sbW.append(labelFont);
        sbW.append(")");
        return sbW.toString();
    }
}
