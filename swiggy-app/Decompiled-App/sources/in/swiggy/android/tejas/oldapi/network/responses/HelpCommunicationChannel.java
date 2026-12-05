package in.swiggy.android.tejas.oldapi.network.responses;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class HelpCommunicationChannel implements Serializable {
    public static final String TYPE_CALL = "call";
    public static final String TYPE_CHAT = "chat";
    public static final String TYPE_EMAIL = "email";

    @SerializedName("contact_info")
    public String mContactInfo;

    @SerializedName("type")
    public String mType;

    public final String toString() {
        return kotlin.jvm.internal.m.t().c(this);
    }
}
