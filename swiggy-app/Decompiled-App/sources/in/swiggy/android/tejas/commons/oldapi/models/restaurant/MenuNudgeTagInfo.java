package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.model.LabelFont;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/MenuNudgeTagInfo;", "Ljava/io/Serializable;", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "e", "()Ljava/lang/String;", "j", "(Ljava/lang/String;)V", "textColor", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "i", "backgroundColor", "a", "f", "separatorColor", "c", "h", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "fontName", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "b", "()Lin/swiggy/android/tejas/commons/model/LabelFont;", "g", "(Lin/swiggy/android/tejas/commons/model/LabelFont;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class MenuNudgeTagInfo implements Serializable {
    private String backgroundColor;
    private LabelFont fontName;
    private String separatorColor;
    private String textColor;
    private String title;

    public MenuNudgeTagInfo(int i2) {
        this.title = null;
        this.textColor = null;
        this.backgroundColor = null;
        this.separatorColor = null;
        this.fontName = null;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final LabelFont getFontName() {
        return this.fontName;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getSeparatorColor() {
        return this.separatorColor;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTextColor() {
        return this.textColor;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MenuNudgeTagInfo)) {
            return false;
        }
        MenuNudgeTagInfo menuNudgeTagInfo = (MenuNudgeTagInfo) obj;
        return Intrinsics.e(this.title, menuNudgeTagInfo.title) && Intrinsics.e(this.textColor, menuNudgeTagInfo.textColor) && Intrinsics.e(this.backgroundColor, menuNudgeTagInfo.backgroundColor) && Intrinsics.e(this.separatorColor, menuNudgeTagInfo.separatorColor) && this.fontName == menuNudgeTagInfo.fontName;
    }

    public final void f(String str) {
        this.backgroundColor = str;
    }

    public final void g(LabelFont labelFont) {
        this.fontName = labelFont;
    }

    public final void h(String str) {
        this.separatorColor = str;
    }

    public final int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.textColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.backgroundColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.separatorColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        LabelFont labelFont = this.fontName;
        return iHashCode4 + (labelFont != null ? labelFont.hashCode() : 0);
    }

    public final void i(String str) {
        this.textColor = str;
    }

    public final void j(String str) {
        this.title = str;
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.textColor;
        String str3 = this.backgroundColor;
        String str4 = this.separatorColor;
        LabelFont labelFont = this.fontName;
        StringBuilder sbW = w.w("MenuNudgeTagInfo(title=", str, ", textColor=", str2, ", backgroundColor=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", separatorColor=", str4, ", fontName=");
        sbW.append(labelFont);
        sbW.append(")");
        return sbW.toString();
    }

    public MenuNudgeTagInfo() {
        this(0);
    }
}
