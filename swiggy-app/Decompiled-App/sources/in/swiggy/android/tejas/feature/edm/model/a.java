package in.swiggy.android.tejas.feature.edm.model;

import androidx.appcompat.widget.a1;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR*\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/android/tejas/feature/edm/model/a;", "", "", "id", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "c", "setText", "", "", "possibleRatings", "Ljava/util/List;", "b", "()Ljava/util/List;", "setPossibleRatings", "(Ljava/util/List;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName("id")
    private String id;

    @SerializedName("possible_ratings")
    private List<Integer> possibleRatings;

    @SerializedName(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT)
    private String text;

    public a(String str, String str2, List list) {
        this.id = str;
        this.text = str2;
        this.possibleRatings = list;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getPossibleRatings() {
        return this.possibleRatings;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.id, aVar.id) && Intrinsics.e(this.text, aVar.text) && Intrinsics.e(this.possibleRatings, aVar.possibleRatings);
    }

    public final int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Integer> list = this.possibleRatings;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.text;
        return a1.m(w.w("Disposition(id=", str, ", text=", str2, ", possibleRatings="), this.possibleRatings, ")");
    }

    public a() {
        this(null, null, null);
    }
}
