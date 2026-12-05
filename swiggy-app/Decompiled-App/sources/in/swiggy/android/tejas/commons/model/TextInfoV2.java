package in.swiggy.android.tejas.commons.model;

import androidx.camera.camera2.internal.l;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0014\u0010\u0006¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/tejas/commons/model/TextInfoV2;", "Ljava/io/Serializable;", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "e", "()Ljava/lang/String;", "color", "b", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "font", "Lin/swiggy/android/tejas/commons/model/LabelFont;", "c", "()Lin/swiggy/android/tejas/commons/model/LabelFont;", "", "strikeThrough", "Ljava/lang/Boolean;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/Boolean;", "backgroundColor", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class TextInfoV2 implements Serializable {
    private final String backgroundColor;
    private final String color;
    private final LabelFont font;
    private final Boolean strikeThrough;
    private final String title;

    public /* synthetic */ TextInfoV2(String str, String str2, LabelFont labelFont, int i2) {
        this(str, str2, (i2 & 4) != 0 ? null : labelFont, null, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getColor() {
        return this.color;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final LabelFont getFont() {
        return this.font;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getStrikeThrough() {
        return this.strikeThrough;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextInfoV2)) {
            return false;
        }
        TextInfoV2 textInfoV2 = (TextInfoV2) obj;
        return Intrinsics.e(this.title, textInfoV2.title) && Intrinsics.e(this.color, textInfoV2.color) && this.font == textInfoV2.font && Intrinsics.e(this.strikeThrough, textInfoV2.strikeThrough) && Intrinsics.e(this.backgroundColor, textInfoV2.backgroundColor);
    }

    public final int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.color;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        LabelFont labelFont = this.font;
        int iHashCode3 = (iHashCode2 + (labelFont == null ? 0 : labelFont.hashCode())) * 31;
        Boolean bool = this.strikeThrough;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.backgroundColor;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.color;
        LabelFont labelFont = this.font;
        Boolean bool = this.strikeThrough;
        String str3 = this.backgroundColor;
        StringBuilder sbW = w.w("TextInfoV2(title=", str, ", color=", str2, ", font=");
        sbW.append(labelFont);
        sbW.append(", strikeThrough=");
        sbW.append(bool);
        sbW.append(", backgroundColor=");
        return l.v(sbW, str3, ")");
    }

    public TextInfoV2(String str, String str2, LabelFont labelFont, Boolean bool, String str3) {
        this.title = str;
        this.color = str2;
        this.font = labelFont;
        this.strikeThrough = bool;
        this.backgroundColor = str3;
    }
}
