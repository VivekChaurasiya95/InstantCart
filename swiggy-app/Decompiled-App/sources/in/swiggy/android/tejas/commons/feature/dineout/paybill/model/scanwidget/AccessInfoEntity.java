package in.swiggy.android.tejas.commons.feature.dineout.paybill.model.scanwidget;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/scanwidget/AccessInfoEntity;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "subText", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "<init>", "(Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/model/TextInfoV2;Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;)V", "getText", "()Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "getSubText", "getCta", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class AccessInfoEntity {
    private final CTA cta;
    private final TextInfoV2 subText;
    private final TextInfoV2 text;

    public AccessInfoEntity(TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, CTA cta) {
        this.text = textInfoV2;
        this.subText = textInfoV3;
        this.cta = cta;
    }

    public static /* synthetic */ AccessInfoEntity copy$default(AccessInfoEntity accessInfoEntity, TextInfoV2 textInfoV2, TextInfoV2 textInfoV3, CTA cta, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            textInfoV2 = accessInfoEntity.text;
        }
        if ((i2 & 2) != 0) {
            textInfoV3 = accessInfoEntity.subText;
        }
        if ((i2 & 4) != 0) {
            cta = accessInfoEntity.cta;
        }
        return accessInfoEntity.copy(textInfoV2, textInfoV3, cta);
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
    public final CTA getCta() {
        return this.cta;
    }

    @NotNull
    public final AccessInfoEntity copy(TextInfoV2 text, TextInfoV2 subText, CTA cta) {
        return new AccessInfoEntity(text, subText, cta);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccessInfoEntity)) {
            return false;
        }
        AccessInfoEntity accessInfoEntity = (AccessInfoEntity) other;
        return Intrinsics.e(this.text, accessInfoEntity.text) && Intrinsics.e(this.subText, accessInfoEntity.subText) && Intrinsics.e(this.cta, accessInfoEntity.cta);
    }

    public final CTA getCta() {
        return this.cta;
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
        CTA cta = this.cta;
        return iHashCode2 + (cta != null ? cta.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AccessInfoEntity(text=" + this.text + ", subText=" + this.subText + ", cta=" + this.cta + ")";
    }
}
