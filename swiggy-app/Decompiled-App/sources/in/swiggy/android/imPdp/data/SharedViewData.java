package in.swiggy.android.imPdp.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import com.google.android.material.internal.f;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002R\u001a\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0005\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0005\u001a\u0004\b\u000b\u0010\u0006R\u001a\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0005\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/imPdp/data/SharedViewData;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", "a", "I", "()I", "positionX", "b", "positionY", "c", "getWidth", ComposeSessionReplayConstants.CSS.WIDTH, PayUAnalyticsConstant.PA_CT_DATA_PARAM, "getHeight", ComposeSessionReplayConstants.CSS.HEIGHT, "instamart-pdp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class SharedViewData implements Serializable, Parcelable {

    @NotNull
    public static final Parcelable.Creator<SharedViewData> CREATOR = new f(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("positionX")
    private final int positionX;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("positionY")
    private final int positionY;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName(ComposeSessionReplayConstants.CSS.WIDTH)
    private final int width;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName(ComposeSessionReplayConstants.CSS.HEIGHT)
    private final int height;

    public SharedViewData(int i2, int i3, int i4, int i5) {
        this.positionX = i2;
        this.positionY = i3;
        this.width = i4;
        this.height = i5;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getPositionX() {
        return this.positionX;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getPositionY() {
        return this.positionY;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SharedViewData)) {
            return false;
        }
        SharedViewData sharedViewData = (SharedViewData) obj;
        return this.positionX == sharedViewData.positionX && this.positionY == sharedViewData.positionY && this.width == sharedViewData.width && this.height == sharedViewData.height;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int hashCode() {
        return Integer.hashCode(this.height) + l.b(this.width, l.b(this.positionY, Integer.hashCode(this.positionX) * 31, 31), 31);
    }

    public final String toString() {
        return a.h(this.width, this.height, ", height=", ")", w.u("SharedViewData(positionX=", ", positionY=", this.positionX, this.positionY, ", width="));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeInt(this.positionX);
        parcel.writeInt(this.positionY);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
    }

    public SharedViewData() {
        this(0, 0, 0, 0);
    }

    public /* synthetic */ SharedViewData(int i2) {
        this(0, 0, 0, 0);
    }
}
