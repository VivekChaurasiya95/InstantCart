package in.swiggy.android.tejas.commons.oldapi.models.menu;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.Serializable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0005\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/menu/ImageSize;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "", ComposeSessionReplayConstants.CSS.WIDTH, "F", "getWidth", "()F", ComposeSessionReplayConstants.CSS.HEIGHT, "getHeight", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ImageSize implements Serializable, Parcelable {

    @NotNull
    public static final Parcelable.Creator<ImageSize> CREATOR = new a();

    @SerializedName(ComposeSessionReplayConstants.CSS.HEIGHT)
    private final float height;

    @SerializedName(ComposeSessionReplayConstants.CSS.WIDTH)
    private final float width;

    public static final class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new ImageSize(parcel.readFloat(), parcel.readFloat());
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i2) {
            return new ImageSize[i2];
        }
    }

    public ImageSize(float f2, float f3) {
        this.width = f2;
        this.height = f3;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageSize)) {
            return false;
        }
        ImageSize imageSize = (ImageSize) obj;
        return Float.compare(this.width, imageSize.width) == 0 && Float.compare(this.height, imageSize.height) == 0;
    }

    public final float getHeight() {
        return this.height;
    }

    public final float getWidth() {
        return this.width;
    }

    public final int hashCode() {
        return Float.hashCode(this.height) + (Float.hashCode(this.width) * 31);
    }

    public final String toString() {
        return l.n("ImageSize(width=", this.width, ", height=", this.height, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.getClass();
        parcel.writeFloat(this.width);
        parcel.writeFloat(this.height);
    }
}
