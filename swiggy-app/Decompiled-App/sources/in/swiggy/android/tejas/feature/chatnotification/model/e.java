package in.swiggy.android.tejas.feature.chatnotification.model;

import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/chatnotification/model/e;", "", "", "type", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "Lin/swiggy/android/tejas/feature/chatnotification/model/a;", Constants.SessionReplay.OFFLINE_KEY_BODY, "Lin/swiggy/android/tejas/feature/chatnotification/model/a;", "getBody", "()Lin/swiggy/android/tejas/feature/chatnotification/model/a;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class e {

    @SerializedName(Constants.SessionReplay.OFFLINE_KEY_BODY)
    @NotNull
    private final a body;

    @SerializedName("type")
    private final String type;

    public e(String str, a aVar) {
        this.type = str;
        this.body = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.type, eVar.type) && Intrinsics.e(this.body, eVar.body);
    }

    public final int hashCode() {
        String str = this.type;
        return this.body.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "Part(type=" + this.type + ", body=" + this.body + ")";
    }
}
