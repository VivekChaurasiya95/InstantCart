package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes7.dex */
public class n<T> extends in.swiggy.android.tejas.commons.api.models.b {

    @SerializedName("data")
    public T data;

    @SerializedName("profile")
    public in.swiggy.android.tejas.oldapi.models.help.m profile;

    public final String toString() {
        return kotlin.jvm.internal.m.t().c(this);
    }
}
