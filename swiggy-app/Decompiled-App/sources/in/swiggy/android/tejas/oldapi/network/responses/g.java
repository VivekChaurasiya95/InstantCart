package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/oldapi/network/responses/g;", "", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "link", "a", "type", "getType", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class g {

    @SerializedName("link")
    @NotNull
    private final String link;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    @NotNull
    private final String text;

    @SerializedName("type")
    @NotNull
    private final String type;

    public g(String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.text = str;
        this.link = str2;
        this.type = str3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.text, gVar.text) && Intrinsics.e(this.link, gVar.link) && Intrinsics.e(this.type, gVar.type);
    }

    public final int hashCode() {
        return this.type.hashCode() + defpackage.w.b(this.text.hashCode() * 31, 31, this.link);
    }

    public final String toString() {
        String str = this.text;
        String str2 = this.link;
        return androidx.camera.camera2.internal.l.v(defpackage.w.w("Cta(text=", str, ", link=", str2, ", type="), this.type, ")");
    }

    public g() {
        this(0);
    }

    public /* synthetic */ g(int i2) {
        this("", "", "");
    }
}
