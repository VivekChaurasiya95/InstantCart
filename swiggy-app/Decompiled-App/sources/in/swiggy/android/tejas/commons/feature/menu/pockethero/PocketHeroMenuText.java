package in.swiggy.android.tejas.commons.feature.menu.pockethero;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/menu/pockethero/PocketHeroMenuText;", "Ljava/io/Serializable;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Ljava/lang/String;", "b", "()Ljava/lang/String;", CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE, "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class PocketHeroMenuText implements Serializable {

    @SerializedName("image_id")
    private final String image;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private final String text;

    public PocketHeroMenuText(String str, String str2) {
        this.text = str;
        this.image = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PocketHeroMenuText)) {
            return false;
        }
        PocketHeroMenuText pocketHeroMenuText = (PocketHeroMenuText) obj;
        return Intrinsics.e(this.text, pocketHeroMenuText.text) && Intrinsics.e(this.image, pocketHeroMenuText.image);
    }

    public final int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.image;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return l.q("PocketHeroMenuText(text=", this.text, ", image=", this.image, ")");
    }
}
