package in.swiggy.android.tejas.feature.orderhelp;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.api.models.b;
import in.swiggy.android.tejas.feature.orderhelp.model.network.Profile;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\n\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/feature/orderhelp/a;", "T", "Lin/swiggy/android/tejas/commons/api/models/b;", "Lin/swiggy/android/tejas/feature/orderhelp/model/network/Profile;", "profile", "Lin/swiggy/android/tejas/feature/orderhelp/model/network/Profile;", "getProfile", "()Lin/swiggy/android/tejas/feature/orderhelp/model/network/Profile;", "setProfile", "(Lin/swiggy/android/tejas/feature/orderhelp/model/network/Profile;)V", "data", "Ljava/lang/Object;", "getData", "()Ljava/lang/Object;", "setData", "(Ljava/lang/Object;)V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class a<T> extends b {

    @SerializedName("data")
    private T data;

    @SerializedName("profile")
    private Profile profile;
}
