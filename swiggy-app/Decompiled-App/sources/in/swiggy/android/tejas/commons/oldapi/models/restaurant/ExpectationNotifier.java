package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0004\u001a\u0004\b\u0018\u0010\u0006\"\u0004\b\u0019\u0010\bR$\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010(\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010\u000b\u001a\u0004\b)\u0010\r\"\u0004\b*\u0010\u000f¨\u0006+"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/ExpectationNotifier;", "Ljava/io/Serializable;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "k", "(Ljava/lang/String;)V", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/IconData;", "icon", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/IconData;", "c", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/IconData;", "h", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/IconData;)V", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/PopUpData;", "popUp", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/PopUpData;", "getPopUp", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/PopUpData;", "i", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/PopUpData;)V", "enrichedText", "a", "f", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/HalfCardPopUpInfoData;", "halfCardPopUpInfoData", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/HalfCardPopUpInfoData;", "b", "()Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/HalfCardPopUpInfoData;", "g", "(Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/HalfCardPopUpInfoData;)V", "Lin/swiggy/android/tejas/commons/feature/home/grid/model/remotelottie/RemoteLottieEntity;", "remoteLotteEntity", "Lin/swiggy/android/tejas/commons/feature/home/grid/model/remotelottie/RemoteLottieEntity;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Lin/swiggy/android/tejas/commons/feature/home/grid/model/remotelottie/RemoteLottieEntity;", "j", "(Lin/swiggy/android/tejas/commons/feature/home/grid/model/remotelottie/RemoteLottieEntity;)V", "trailingIcon", "e", "l", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ExpectationNotifier implements Serializable {

    @SerializedName("enriched_text")
    private String enrichedText;

    @SerializedName("half_card_popup")
    private HalfCardPopUpInfoData halfCardPopUpInfoData;

    @SerializedName("icon")
    private IconData icon;

    @SerializedName("popUp")
    private PopUpData popUp;

    @SerializedName("lotte")
    private RemoteLottieEntity remoteLotteEntity;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private String text;

    @SerializedName("trailing_icon")
    private IconData trailingIcon;

    public ExpectationNotifier(int i2) {
        this.text = null;
        this.icon = null;
        this.popUp = null;
        this.enrichedText = null;
        this.halfCardPopUpInfoData = null;
        this.remoteLotteEntity = null;
        this.trailingIcon = null;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEnrichedText() {
        return this.enrichedText;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final HalfCardPopUpInfoData getHalfCardPopUpInfoData() {
        return this.halfCardPopUpInfoData;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final IconData getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final RemoteLottieEntity getRemoteLotteEntity() {
        return this.remoteLotteEntity;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final IconData getTrailingIcon() {
        return this.trailingIcon;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExpectationNotifier)) {
            return false;
        }
        ExpectationNotifier expectationNotifier = (ExpectationNotifier) obj;
        return Intrinsics.e(this.text, expectationNotifier.text) && Intrinsics.e(this.icon, expectationNotifier.icon) && Intrinsics.e(this.popUp, expectationNotifier.popUp) && Intrinsics.e(this.enrichedText, expectationNotifier.enrichedText) && Intrinsics.e(this.halfCardPopUpInfoData, expectationNotifier.halfCardPopUpInfoData) && Intrinsics.e(this.remoteLotteEntity, expectationNotifier.remoteLotteEntity) && Intrinsics.e(this.trailingIcon, expectationNotifier.trailingIcon);
    }

    public final void f(String str) {
        this.enrichedText = str;
    }

    public final void g(HalfCardPopUpInfoData halfCardPopUpInfoData) {
        this.halfCardPopUpInfoData = halfCardPopUpInfoData;
    }

    public final void h(IconData iconData) {
        this.icon = iconData;
    }

    public final int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        IconData iconData = this.icon;
        int iHashCode2 = (iHashCode + (iconData == null ? 0 : iconData.hashCode())) * 31;
        PopUpData popUpData = this.popUp;
        int iHashCode3 = (iHashCode2 + (popUpData == null ? 0 : popUpData.hashCode())) * 31;
        String str2 = this.enrichedText;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        HalfCardPopUpInfoData halfCardPopUpInfoData = this.halfCardPopUpInfoData;
        int iHashCode5 = (iHashCode4 + (halfCardPopUpInfoData == null ? 0 : halfCardPopUpInfoData.hashCode())) * 31;
        RemoteLottieEntity remoteLottieEntity = this.remoteLotteEntity;
        int iHashCode6 = (iHashCode5 + (remoteLottieEntity == null ? 0 : remoteLottieEntity.hashCode())) * 31;
        IconData iconData2 = this.trailingIcon;
        return iHashCode6 + (iconData2 != null ? iconData2.hashCode() : 0);
    }

    public final void i(PopUpData popUpData) {
        this.popUp = popUpData;
    }

    public final void j(RemoteLottieEntity remoteLottieEntity) {
        this.remoteLotteEntity = remoteLottieEntity;
    }

    public final void k(String str) {
        this.text = str;
    }

    public final void l(IconData iconData) {
        this.trailingIcon = iconData;
    }

    public final String toString() {
        return "ExpectationNotifier(text=" + this.text + ", icon=" + this.icon + ", popUp=" + this.popUp + ", enrichedText=" + this.enrichedText + ", halfCardPopUpInfoData=" + this.halfCardPopUpInfoData + ", remoteLotteEntity=" + this.remoteLotteEntity + ", trailingIcon=" + this.trailingIcon + ")";
    }

    public ExpectationNotifier() {
        this(0);
    }
}
