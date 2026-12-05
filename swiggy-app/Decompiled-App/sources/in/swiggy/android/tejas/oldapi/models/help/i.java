package in.swiggy.android.tejas.oldapi.models.help;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public class i {

    @SerializedName("unread_conversations")
    public ArrayList<a> unReadConversations;

    public static class a {
        public String conversationId;
        public String orderId;
        public int unread;
    }
}
