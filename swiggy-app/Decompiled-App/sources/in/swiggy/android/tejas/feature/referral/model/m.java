package in.swiggy.android.tejas.feature.referral.model;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/feature/referral/model/m;", "", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "()Ljava/lang/String;", "subTitle", "c", "Lin/swiggy/android/tejas/feature/referral/model/e;", "didYouKnowModel", "Lin/swiggy/android/tejas/feature/referral/model/e;", "a", "()Lin/swiggy/android/tejas/feature/referral/model/e;", "Lswiggy/android/tejas/feature/referral/model/a;", "info", "Lswiggy/android/tejas/feature/referral/model/a;", "b", "()Lswiggy/android/tejas/feature/referral/model/a;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class m {

    @SerializedName("did_you_know")
    private final e didYouKnowModel;

    @SerializedName("info")
    private final swiggy.android.tejas.feature.referral.model.a info;

    @SerializedName("subtitle")
    @NotNull
    private final String subTitle;

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final e getDidYouKnowModel() {
        return this.didYouKnowModel;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final swiggy.android.tejas.feature.referral.model.a getInfo() {
        return this.info;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getSubTitle() {
        return this.subTitle;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }
}
