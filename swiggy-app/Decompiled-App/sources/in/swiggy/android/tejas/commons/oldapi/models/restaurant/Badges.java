package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0006R*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR*\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0005\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR*\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0005\u001a\u0004\b\u000f\u0010\u0007\"\u0004\b\u0010\u0010\t¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/Badges;", "Ljava/io/Serializable;", "", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/ImageBadge;", "imageBadges", "Ljava/util/List;", "a", "()Ljava/util/List;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "(Ljava/util/List;)V", "Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/TextBadge;", "textBadges", "b", "e", Badges.TEXT_EXTENDED_BADGE, "c", "f", "Companion", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Badges implements Serializable {

    @NotNull
    public static final String IMAGE_BADGE = "imageBased";

    @NotNull
    public static final String TEXT_BADGE = "textBased";

    @NotNull
    public static final String TEXT_EXTENDED_BADGE = "textExtendedBadges";

    @SerializedName(IMAGE_BADGE)
    private List<ImageBadge> imageBadges;

    @SerializedName(TEXT_BADGE)
    private List<TextBadge> textBadges;

    @SerializedName(TEXT_EXTENDED_BADGE)
    private List<TextBadge> textExtendedBadges;

    public Badges(int i2) {
        this.imageBadges = null;
        this.textBadges = null;
        this.textExtendedBadges = null;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getImageBadges() {
        return this.imageBadges;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getTextBadges() {
        return this.textBadges;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final List getTextExtendedBadges() {
        return this.textExtendedBadges;
    }

    public final void d(ArrayList arrayList) {
        this.imageBadges = arrayList;
    }

    public final void e(ArrayList arrayList) {
        this.textBadges = arrayList;
    }

    public final void f(ArrayList arrayList) {
        this.textExtendedBadges = arrayList;
    }

    public Badges() {
        this(0);
    }
}
