package in.swiggy.android.tejas.commons.oldapi.models.restaurant;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0004\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0004\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/restaurant/UserLastRatingDetails;", "Ljava/io/Serializable;", "", "titleString", "Ljava/lang/String;", "getTitleString", "()Ljava/lang/String;", "c", "(Ljava/lang/String;)V", "date", "getDate", "a", "rating", "getRating", "b", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class UserLastRatingDetails implements Serializable {

    @SerializedName("dateStr")
    private String date;

    @SerializedName("rating")
    private String rating;

    @SerializedName("str")
    private String titleString;

    public UserLastRatingDetails(int i2) {
        this.titleString = null;
        this.date = null;
        this.rating = null;
    }

    public final void a(String str) {
        this.date = str;
    }

    public final void b(String str) {
        this.rating = str;
    }

    public final void c(String str) {
        this.titleString = str;
    }

    public UserLastRatingDetails() {
        this(0);
    }
}
