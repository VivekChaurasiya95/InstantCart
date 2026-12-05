package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import java.io.Serializable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0017\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u000b\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u000f¨\u0006\u001a"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/IconData;", "Ljava/io/Serializable;", "", "imageId", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "f", "(Ljava/lang/String;)V", "", "animation", "Z", "getAnimation", "()Z", "c", "(Z)V", "", "animationCount", "I", "getAnimationCount", "()I", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "(I)V", "clickable", "a", "e", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class IconData implements Serializable {

    @SerializedName("animation")
    private boolean animation;

    @SerializedName("animationCount")
    private int animationCount;

    @SerializedName("clickable")
    private boolean clickable;

    @SerializedName("imageId")
    private String imageId;

    public IconData(int i2) {
        this.imageId = null;
        this.animation = false;
        this.animationCount = 0;
        this.clickable = false;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getClickable() {
        return this.clickable;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getImageId() {
        return this.imageId;
    }

    public final void c(boolean z) {
        this.animation = z;
    }

    public final void d(int i2) {
        this.animationCount = i2;
    }

    public final void e(boolean z) {
        this.clickable = z;
    }

    public final void f(String str) {
        this.imageId = str;
    }

    public IconData() {
        this(0);
    }
}
