package in.swiggy.android.tejas.oldapi.models;

import androidx.appcompat.widget.a1;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class f {

    @SerializedName("id")
    public String mId;

    @SerializedName(FirebaseAnalytics.Param.ITEMS)
    public List<MenuItem> mMealCompletionItems = new ArrayList();

    @SerializedName("name")
    public String mName;

    public final String toString() {
        StringBuilder sb = new StringBuilder("{\n mId = ");
        sb.append(this.mId);
        sb.append("\n mName = ");
        sb.append(this.mName);
        sb.append("\n mMealCompletionItems = ");
        return a1.m(sb, this.mMealCompletionItems, "\n}");
    }
}
