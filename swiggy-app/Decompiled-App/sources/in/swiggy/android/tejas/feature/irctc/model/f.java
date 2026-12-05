package in.swiggy.android.tejas.feature.irctc.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/feature/irctc/model/f;", "", "", EntityTileTextContainer.TITLE, "Ljava/lang/String;", "a", "()Ljava/lang/String;", "topText", "c", "topImageId", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class f {

    @SerializedName(EntityTileTextContainer.TITLE)
    @NotNull
    private final String title;

    @SerializedName("top_image_id")
    @NotNull
    private final String topImageId;

    @SerializedName("top_text")
    @NotNull
    private final String topText;

    public f(String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.title = str;
        this.topText = str2;
        this.topImageId = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTopImageId() {
        return this.topImageId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getTopText() {
        return this.topText;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.title, fVar.title) && Intrinsics.e(this.topText, fVar.topText) && Intrinsics.e(this.topImageId, fVar.topImageId);
    }

    public final int hashCode() {
        return this.topImageId.hashCode() + w.b(this.title.hashCode() * 31, 31, this.topText);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.topText;
        return l.v(w.w("IrctcMetaInfoHeader(title=", str, ", topText=", str2, ", topImageId="), this.topImageId, ")");
    }
}
