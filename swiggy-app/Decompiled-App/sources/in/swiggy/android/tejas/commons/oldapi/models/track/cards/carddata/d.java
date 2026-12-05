package in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.gamification.model.consumable.GameStatus;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001d\u0010\bR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010#\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u001c\u0010&\u001a\u0004\u0018\u00010%8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010+\u001a\u0004\u0018\u00010*8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001c\u00100\u001a\u0004\u0018\u00010/8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001c\u00104\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b4\u0010\u0006\u001a\u0004\b5\u0010\bR\u001c\u00107\u001a\u0004\u0018\u0001068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:¨\u0006;"}, d2 = {"Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/d;", "", "<init>", "()V", "", "titleMainTextColor", "Ljava/lang/String;", "getTitleMainTextColor", "()Ljava/lang/String;", "titleSubTextColor", "getTitleSubTextColor", "subTitleColor", "getSubTitleColor", "backgroundImageId", "getBackgroundImageId", "", "subtitle", "Ljava/util/List;", "getSubtitle", "()Ljava/util/List;", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/a;", EntityTileTextContainer.TITLE, "getTitle", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/PLCardCTA;", "cta", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/PLCardCTA;", "getCta", "()Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/PLCardCTA;", "bannerType", "getBannerType", "", "titleAnimationDuration", "Ljava/lang/Long;", "getTitleAnimationDuration", "()Ljava/lang/Long;", "subtitleAnimationDuration", "getSubtitleAnimationDuration", "Lin/swiggy/android/tejas/commons/feature/gamification/model/consumable/GameStatus;", "gameStatus", "Lin/swiggy/android/tejas/commons/feature/gamification/model/consumable/GameStatus;", "getGameStatus", "()Lin/swiggy/android/tejas/commons/feature/gamification/model/consumable/GameStatus;", "", "gameId", "Ljava/lang/Integer;", "getGameId", "()Ljava/lang/Integer;", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/b;", "lottie", "Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/b;", "getLottie", "()Lin/swiggy/android/tejas/commons/oldapi/models/track/cards/carddata/b;", "entityType", "getEntityType", "Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "frequencyCapping", "Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "getFrequencyCapping", "()Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class d {

    @SerializedName("backgroundImageId")
    private final String backgroundImageId;

    @SerializedName("bannerType")
    private final String bannerType;

    @SerializedName("cta")
    private final PLCardCTA cta;

    @SerializedName("entityType")
    private final String entityType;

    @SerializedName("frequencyCapping")
    private final FrequencyCapping frequencyCapping;

    @SerializedName("gameId")
    private final Integer gameId;

    @SerializedName("gameStatus")
    private final GameStatus gameStatus;

    @SerializedName("lottie")
    private final b lottie;

    @SerializedName("subtitleColor")
    private final String subTitleColor;

    @SerializedName("subtitle")
    private final List<String> subtitle;

    @SerializedName("subtitleAnimationDuration")
    private final Long subtitleAnimationDuration;

    @SerializedName(EntityTileTextContainer.TITLE)
    private final List<a> title;

    @SerializedName("titleAnimationDuration")
    private final Long titleAnimationDuration;

    @SerializedName("titleMainTextColor")
    private final String titleMainTextColor;

    @SerializedName("titleSubTextColor")
    private final String titleSubTextColor;
}
