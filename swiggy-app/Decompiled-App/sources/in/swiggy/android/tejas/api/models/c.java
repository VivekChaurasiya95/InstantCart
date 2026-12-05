package in.swiggy.android.tejas.api.models;

import com.google.firebase.messaging.Constants;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0006\u001a\u0004\u0018\u00018\u00008\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00018\u00018\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\t¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/api/models/c;", "T", "Q", "Lin/swiggy/android/tejas/commons/api/models/b;", "<init>", "()V", Constants.MessagePayloadKeys.RAW_DATA, "Ljava/lang/Object;", "l", "()Ljava/lang/Object;", "data", "k", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class c<T, Q> extends in.swiggy.android.tejas.commons.api.models.b {

    @SerializedName("data")
    private final Q data;

    @SerializedName("rawResponse")
    private final T rawData;

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Object getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Object getRawData() {
        return this.rawData;
    }
}
