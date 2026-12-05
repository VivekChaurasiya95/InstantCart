package in.swiggy.android.mxn.grid.model;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/mxn/grid/model/a;", "", "", "a", "Ljava/lang/String;", "getAutomationTag", "()Ljava/lang/String;", "automationTag", "b", "getContentDescription", "contentDescription", "mxn"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("automation_tag")
    private final String automationTag;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("content_description")
    private final String contentDescription;

    public a(String str, String str2) {
        this.automationTag = str;
        this.contentDescription = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.automationTag, aVar.automationTag) && Intrinsics.e(this.contentDescription, aVar.contentDescription);
    }

    public final int hashCode() {
        String str = this.automationTag;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.contentDescription;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return l.q("GridImageAutomationData(automationTag=", this.automationTag, ", contentDescription=", this.contentDescription, ")");
    }
}
