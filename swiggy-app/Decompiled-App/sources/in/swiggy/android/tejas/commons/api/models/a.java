package in.swiggy.android.tejas.commons.api.models;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001c\u0010\u0005\u001a\u0004\u0018\u00018\u00008\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bRB\u0010\f\u001a\"\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tj\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u0001`\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lin/swiggy/android/tejas/commons/api/models/a;", "T", "Lin/swiggy/android/tejas/commons/api/models/b;", "<init>", "()V", "data", "Ljava/lang/Object;", "l", "()Ljava/lang/Object;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "appConfigList", "Ljava/util/HashMap;", "k", "()Ljava/util/HashMap;", "setAppConfigList", "(Ljava/util/HashMap;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class a<T> extends b {

    @SerializedName("appConfigList")
    private HashMap<String, String> appConfigList;

    @SerializedName("data")
    private final T data;

    public a() {
        this.data = null;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final HashMap getAppConfigList() {
        return this.appConfigList;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Object getData() {
        return this.data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(Integer num, String str, Object obj) {
        super(num, str);
        this.data = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(Integer num, Integer num2, String str, String str2, String str3, String str4, Object obj) {
        super(num, num2, str, str2, str3, str4);
        this.data = obj;
    }
}
