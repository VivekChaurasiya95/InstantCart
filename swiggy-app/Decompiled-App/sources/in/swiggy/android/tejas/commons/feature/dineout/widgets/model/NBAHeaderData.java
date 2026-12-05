package in.swiggy.android.tejas.commons.feature.dineout.widgets.model;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAHeaderData;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "subText", "icon", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAHeaderIconData;", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAHeaderIconData;)V", "getText", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getSubText", "getIcon", "()Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAHeaderIconData;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class NBAHeaderData {
    private final NBAHeaderIconData icon;
    private final TextInfoV2 subText;
    private final TextInfoV2 text;

    public NBAHeaderData(TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, NBAHeaderIconData nBAHeaderIconData) {
        this.text = textInfoV2;
        this.subText = textInfoV3;
        this.icon = nBAHeaderIconData;
    }

    public static /* synthetic */ NBAHeaderData copy$default(NBAHeaderData nBAHeaderData, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, NBAHeaderIconData nBAHeaderIconData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textInfoV2 = nBAHeaderData.text;
        }
        if ((i2 & 2) != 0) {
            textInfoV3 = nBAHeaderData.subText;
        }
        if ((i2 & 4) != 0) {
            nBAHeaderIconData = nBAHeaderData.icon;
        }
        return nBAHeaderData.copy(textInfoV2, textInfoV3, nBAHeaderIconData);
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
    public final NBAHeaderIconData getIcon() {
        return this.icon;
    }

    @NotNull
    public final NBAHeaderData copy(TextInfoV2 text, TextInfoV2 subText, NBAHeaderIconData icon) {
        return new NBAHeaderData(text, subText, icon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NBAHeaderData)) {
            return false;
        }
        NBAHeaderData nBAHeaderData = (NBAHeaderData) other;
        return Intrinsics.e(this.text, nBAHeaderData.text) && Intrinsics.e(this.subText, nBAHeaderData.subText) && Intrinsics.e(this.icon, nBAHeaderData.icon);
    }

    public final NBAHeaderIconData getIcon() {
        return this.icon;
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
        NBAHeaderIconData nBAHeaderIconData = this.icon;
        return iHashCode2 + (nBAHeaderIconData != null ? nBAHeaderIconData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NBAHeaderData(text=" + this.text + ", subText=" + this.subText + ", icon=" + this.icon + ")";
    }
}
