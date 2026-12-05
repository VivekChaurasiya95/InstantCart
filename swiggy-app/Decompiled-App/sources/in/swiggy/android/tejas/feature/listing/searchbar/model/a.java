package in.swiggy.android.tejas.feature.listing.searchbar.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/feature/listing/searchbar/model/a;", "", "Lin/swiggy/android/tejas/feature/listing/searchbar/model/b;", "placeholderData", "Lin/swiggy/android/tejas/feature/listing/searchbar/model/b;", "b", "()Lin/swiggy/android/tejas/feature/listing/searchbar/model/b;", "", ComposeSessionReplayConstants.CSS.HEIGHT, "F", "a", "()F", "", "searchLink", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("placeHolder")
    @NotNull
    private final b placeholderData;

    @SerializedName(ComposeSessionReplayConstants.CSS.HEIGHT)
    private final float height = 48.0f;

    @SerializedName("searchLink")
    @NotNull
    private final String searchLink = "";

    public a(b bVar) {
        this.placeholderData = bVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final float getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final b getPlaceholderData() {
        return this.placeholderData;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getSearchLink() {
        return this.searchLink;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.placeholderData, aVar.placeholderData) && Float.compare(this.height, aVar.height) == 0 && Intrinsics.e(this.searchLink, aVar.searchLink);
    }

    public final int hashCode() {
        return this.searchLink.hashCode() + a1.c(this.height, this.placeholderData.hashCode() * 31, 31);
    }

    public final String toString() {
        b bVar = this.placeholderData;
        float f2 = this.height;
        String str = this.searchLink;
        StringBuilder sb = new StringBuilder("SearchBarConfig(placeholderData=");
        sb.append(bVar);
        sb.append(", height=");
        sb.append(f2);
        sb.append(", searchLink=");
        return l.v(sb, str, ")");
    }
}
