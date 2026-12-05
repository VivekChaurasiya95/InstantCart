package in.swiggy.android.tejas.api.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u001c\u0010\u0005\u001a\u0004\u0018\u00018\u00008\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/api/models/b;", "T", "Lin/swiggy/android/tejas/commons/api/models/b;", "<init>", "()V", "data", "Ljava/lang/Object;", "k", "()Ljava/lang/Object;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class b<T> extends in.swiggy.android.tejas.commons.api.models.b {

    @SerializedName("rawResponse")
    private final T data;

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Object getData() {
        return this.data;
    }
}
