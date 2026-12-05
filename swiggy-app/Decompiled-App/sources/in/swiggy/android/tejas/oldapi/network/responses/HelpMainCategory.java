package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class HelpMainCategory implements Serializable {

    @SerializedName("call_wait_time")
    public long mCallWaitTime;

    @SerializedName("chat_wait_time")
    public long mChatWaitTime;

    @SerializedName("mc_desc")
    public String mDescription;

    @SerializedName("sc")
    public ArrayList<HelpSubCategory> mHelpSubCategories;

    @SerializedName("mc_id")
    public int mId;

    @SerializedName("mc_title")
    public String mTitle;

    @SerializedName("skip_main_category")
    public int skipMainCategory;

    public final String toString() {
        return kotlin.jvm.internal.m.t().c(this);
    }
}
