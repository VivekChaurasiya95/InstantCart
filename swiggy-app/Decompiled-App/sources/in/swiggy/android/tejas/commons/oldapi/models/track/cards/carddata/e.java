package in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/e;", "", "<init>", "()V", "", "header", "Ljava/lang/String;", "getHeader", "()Ljava/lang/String;", "", "numberOfBanners", "Ljava/lang/Integer;", "getNumberOfBanners", "()Ljava/lang/Integer;", "", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/d;", "bannerInfo", "Ljava/util/List;", "getBannerInfo", "()Ljava/util/List;", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/c;", "autoScrollConfig", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/c;", "getAutoScrollConfig", "()Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class e {

    @SerializedName("autoScrollConfig")
    private final c autoScrollConfig;

    @SerializedName("bannerInfo")
    private final List<d> bannerInfo;

    @SerializedName("header")
    private final String header;

    @SerializedName("numberOfBanners")
    private final Integer numberOfBanners;
}
