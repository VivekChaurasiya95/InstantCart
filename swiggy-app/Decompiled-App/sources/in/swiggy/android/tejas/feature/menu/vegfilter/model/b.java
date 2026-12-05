package in.swiggy.android.tejas.feature.menu.vegfilter.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ImageViewState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/feature/menu/vegfilter/model/b;", "", "", "isSelected", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/ImageViewState;", "imageViewState", "Lin/swiggy/android/tejas/commons/oldapi/models/menu/ImageViewState;", "getImageViewState", "()Lin/swiggy/android/tejas/commons/oldapi/models/menu/ImageViewState;", "", "displayText", "Ljava/lang/String;", "getDisplayText", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class b {

    @SerializedName("display_text")
    private final String displayText;

    @SerializedName("image_view")
    private final ImageViewState imageViewState;

    @SerializedName("is_selected")
    private final Boolean isSelected;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.isSelected, bVar.isSelected) && this.imageViewState == bVar.imageViewState && Intrinsics.e(this.displayText, bVar.displayText);
    }

    public final int hashCode() {
        Boolean bool = this.isSelected;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        ImageViewState imageViewState = this.imageViewState;
        int iHashCode2 = (iHashCode + (imageViewState == null ? 0 : imageViewState.hashCode())) * 31;
        String str = this.displayText;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        Boolean bool = this.isSelected;
        ImageViewState imageViewState = this.imageViewState;
        String str = this.displayText;
        StringBuilder sb = new StringBuilder("ImageViewToggle(isSelected=");
        sb.append(bool);
        sb.append(", imageViewState=");
        sb.append(imageViewState);
        sb.append(", displayText=");
        return l.v(sb, str, ")");
    }
}
