package in.swiggy.android.tejas.feature.listing.rig.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/feature/listing/rig/model/ExploreEntity;", "Ljava/io/Serializable;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Ljava/lang/String;", "c", "()Ljava/lang/String;", "", "imageIds", "Ljava/util/List;", "b", "()Ljava/util/List;", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "cta", "Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "a", "()Lin/swiggy/android/tejas/commons/listing/cta/model/CTA;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ExploreEntity implements Serializable {

    @SerializedName("cta")
    private final CTA cta;

    @SerializedName("imageIds")
    @NotNull
    private final List<String> imageIds;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    @NotNull
    private final String text;

    public ExploreEntity(String str, List list, CTA cta) {
        list.getClass();
        this.text = str;
        this.imageIds = list;
        this.cta = cta;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final CTA getCta() {
        return this.cta;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getImageIds() {
        return this.imageIds;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExploreEntity)) {
            return false;
        }
        ExploreEntity exploreEntity = (ExploreEntity) obj;
        return Intrinsics.e(this.text, exploreEntity.text) && Intrinsics.e(this.imageIds, exploreEntity.imageIds) && Intrinsics.e(this.cta, exploreEntity.cta);
    }

    public final int hashCode() {
        int iD = l.d(this.text.hashCode() * 31, 31, this.imageIds);
        CTA cta = this.cta;
        return iD + (cta == null ? 0 : cta.hashCode());
    }

    public final String toString() {
        String str = this.text;
        List<String> list = this.imageIds;
        CTA cta = this.cta;
        StringBuilder sbQ = a1.q("ExploreEntity(text=", str, ", imageIds=", list, ", cta=");
        sbQ.append(cta);
        sbQ.append(")");
        return sbQ.toString();
    }
}
