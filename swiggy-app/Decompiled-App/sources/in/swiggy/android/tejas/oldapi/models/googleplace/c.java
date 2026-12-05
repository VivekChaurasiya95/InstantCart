package in.swiggy.android.tejas.oldapi.models.googleplace;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public class c {
    public static final String OK_RESPONSE = "OK";

    @SerializedName("routes")
    public List<a> googleDirectionList;

    @SerializedName("status")
    public String status;

    public final String toString() {
        return m.t().c(this);
    }
}
