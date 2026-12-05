package in.swiggy.android.tejas.oldapi.models.help;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class c {

    @SerializedName("data")
    public List<b> data;

    @SerializedName("meta")
    public a meta;

    public class a {

        @SerializedName("limit")
        public String limit;

        @SerializedName("offset")
        public String offset;
        final /* synthetic */ c this$0;

        @SerializedName("total")
        public String total;
    }
}
