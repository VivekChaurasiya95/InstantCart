package in.swiggy.android.tejas.commons.feature.listing.help;

import androidx.appcompat.widget.a1;
import androidx.compose.ui.unit.a;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/listing/help/HelpCardWidget;", "Ljava/io/Serializable;", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "e", "()Ljava/lang/String;", "subTitle", PayUAnalyticsConstant.PA_CT_DATA_PARAM, CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "b", "callImage", "a", "", "phoneNo", "Ljava/util/List;", "c", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class HelpCardWidget implements Serializable {
    private final String callImage;
    private final String image;

    @NotNull
    private final List<String> phoneNo;
    private final String subTitle;

    @NotNull
    private final String title;

    public HelpCardWidget(String str, String str2, String str3, List list, String str4) {
        str.getClass();
        list.getClass();
        this.title = str;
        this.subTitle = str2;
        this.image = str3;
        this.callImage = str4;
        this.phoneNo = list;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCallImage() {
        return this.callImage;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getPhoneNo() {
        return this.phoneNo;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HelpCardWidget)) {
            return false;
        }
        HelpCardWidget helpCardWidget = (HelpCardWidget) obj;
        return Intrinsics.e(this.title, helpCardWidget.title) && Intrinsics.e(this.subTitle, helpCardWidget.subTitle) && Intrinsics.e(this.image, helpCardWidget.image) && Intrinsics.e(this.callImage, helpCardWidget.callImage) && Intrinsics.e(this.phoneNo, helpCardWidget.phoneNo);
    }

    public final int hashCode() {
        int iHashCode = this.title.hashCode() * 31;
        String str = this.subTitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.image;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.callImage;
        return this.phoneNo.hashCode() + ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.subTitle;
        String str3 = this.image;
        String str4 = this.callImage;
        List<String> list = this.phoneNo;
        StringBuilder sbW = w.w("HelpCardWidget(title=", str, ", subTitle=", str2, ", image=");
        a.z(sbW, str3, ", callImage=", str4, ", phoneNo=");
        return a1.m(sbW, list, ")");
    }
}
