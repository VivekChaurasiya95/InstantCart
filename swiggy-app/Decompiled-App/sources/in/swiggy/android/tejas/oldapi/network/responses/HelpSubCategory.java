package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class HelpSubCategory implements Serializable {
    public long mCallWaitTime;
    public long mChatWaitTime;

    @SerializedName("options")
    public ArrayList<HelpCommunicationChannel> mCommunicationOptions = new ArrayList<>(1);

    @SerializedName("sc_desc")
    public String mDescription;

    @SerializedName("sc_to_email")
    public String mEmail;

    @SerializedName("sc_hyperlink")
    public String mHyperLink;

    @SerializedName("sc_id")
    public int mId;

    @SerializedName("sc_link")
    public String mLink;

    @SerializedName("sc_title")
    public String mTitle;

    @SerializedName("sc_tat")
    public String mTurnAroundTime;

    @SerializedName("sc_type")
    public String mType;

    public final String toString() {
        return kotlin.jvm.internal.m.t().c(this);
    }
}
