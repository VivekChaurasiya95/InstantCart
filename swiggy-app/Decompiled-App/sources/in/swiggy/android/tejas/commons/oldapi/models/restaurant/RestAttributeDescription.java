package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/RestAttributeDescription;", "Ljava/io/Serializable;", "", "icon", "Ljava/lang/String;", "getIcon", "()Ljava/lang/String;", "a", "(Ljava/lang/String;)V", EntityTileTextContainer.TITLE, "getTitle", "c", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "getText", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class RestAttributeDescription implements Serializable {

    @SerializedName("icon")
    private String icon;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private String text;

    @SerializedName(EntityTileTextContainer.TITLE)
    private String title;

    public RestAttributeDescription(int i2) {
        this.icon = null;
        this.title = null;
        this.text = null;
    }

    public final void a(String str) {
        this.icon = str;
    }

    public final void b(String str) {
        this.text = str;
    }

    public final void c(String str) {
        this.title = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RestAttributeDescription)) {
            return false;
        }
        RestAttributeDescription restAttributeDescription = (RestAttributeDescription) obj;
        return Intrinsics.e(this.icon, restAttributeDescription.icon) && Intrinsics.e(this.title, restAttributeDescription.title) && Intrinsics.e(this.text, restAttributeDescription.text);
    }

    public final int hashCode() {
        String str = this.icon;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.text;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        String str = this.icon;
        String str2 = this.title;
        return androidx.camera.camera2.internal.l.v(w.w("RestAttributeDescription(icon=", str, ", title=", str2, ", text="), this.text, ")");
    }

    public RestAttributeDescription() {
        this(0);
    }
}
