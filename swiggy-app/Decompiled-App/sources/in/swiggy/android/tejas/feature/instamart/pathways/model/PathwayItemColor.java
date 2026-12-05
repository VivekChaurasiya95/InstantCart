package in.swiggy.android.tejas.feature.instamart.pathways.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/feature/instamart/pathways/model/PathwayItemColor;", "Ljava/io/Serializable;", "", "selectedTitleColor", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "unselectedTitleColor", "c", "unselectedBarColor", "getUnselectedBarColor", "selectedBackgroundColor", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PathwayItemColor implements Serializable {

    @SerializedName("selected_background_color")
    @NotNull
    private final String selectedBackgroundColor;

    @SerializedName("selected_title_color")
    @NotNull
    private final String selectedTitleColor;

    @SerializedName("unselected_bar_color")
    @NotNull
    private final String unselectedBarColor;

    @SerializedName("unselected_title_color")
    @NotNull
    private final String unselectedTitleColor;

    public PathwayItemColor(String str, String str2, String str3, String str4) {
        this.selectedTitleColor = str;
        this.unselectedTitleColor = str2;
        this.unselectedBarColor = str3;
        this.selectedBackgroundColor = str4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getSelectedBackgroundColor() {
        return this.selectedBackgroundColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getSelectedTitleColor() {
        return this.selectedTitleColor;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getUnselectedTitleColor() {
        return this.unselectedTitleColor;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PathwayItemColor)) {
            return false;
        }
        PathwayItemColor pathwayItemColor = (PathwayItemColor) obj;
        return Intrinsics.e(this.selectedTitleColor, pathwayItemColor.selectedTitleColor) && Intrinsics.e(this.unselectedTitleColor, pathwayItemColor.unselectedTitleColor) && Intrinsics.e(this.unselectedBarColor, pathwayItemColor.unselectedBarColor) && Intrinsics.e(this.selectedBackgroundColor, pathwayItemColor.selectedBackgroundColor);
    }

    public final int hashCode() {
        return this.selectedBackgroundColor.hashCode() + w.b(w.b(this.selectedTitleColor.hashCode() * 31, 31, this.unselectedTitleColor), 31, this.unselectedBarColor);
    }

    public final String toString() {
        String str = this.selectedTitleColor;
        String str2 = this.unselectedTitleColor;
        return l.w(w.w("PathwayItemColor(selectedTitleColor=", str, ", unselectedTitleColor=", str2, ", unselectedBarColor="), this.unselectedBarColor, ", selectedBackgroundColor=", this.selectedBackgroundColor, ")");
    }
}
