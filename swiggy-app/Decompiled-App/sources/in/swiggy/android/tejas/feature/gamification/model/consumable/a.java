package in.swiggy.android.tejas.feature.gamification.model.consumable;

import com.google.gson.annotations.SerializedName;
import in.swiggy.android.tejas.commons.feature.gamification.model.consumable.GameStatus;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 02\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001c\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001d\u0010\u000f\"\u0004\b\u001e\u0010\u0011R\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010'\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u0010-\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010\r\u001a\u0004\b.\u0010\u000f\"\u0004\b/\u0010\u0011¨\u00062"}, d2 = {"Lin/swiggy/android/tejas/feature/gamification/model/consumable/a;", "", "<init>", "()V", "Lin/swiggy/android/tejas/commons/feature/gamification/model/consumable/GameStatus;", "gameStatus", "Lin/swiggy/android/tejas/commons/feature/gamification/model/consumable/GameStatus;", "getGameStatus", "()Lin/swiggy/android/tejas/commons/feature/gamification/model/consumable/GameStatus;", "setGameStatus", "(Lin/swiggy/android/tejas/commons/feature/gamification/model/consumable/GameStatus;)V", "", "interactionType", "Ljava/lang/String;", "getInteractionType", "()Ljava/lang/String;", "setInteractionType", "(Ljava/lang/String;)V", "gameName", "getGameName", "setGameName", "", "gameId", "Ljava/lang/Long;", "getGameId", "()Ljava/lang/Long;", "setGameId", "(Ljava/lang/Long;)V", "orderId", "getOrderId", "setOrderId", "", "redirect", "Z", "getRedirect", "()Z", "setRedirect", "(Z)V", "Lin/swiggy/android/tejas/feature/gamification/model/consumable/b;", "gameUIAssets", "Lin/swiggy/android/tejas/feature/gamification/model/consumable/b;", "getGameUIAssets", "()Lin/swiggy/android/tejas/feature/gamification/model/consumable/b;", "setGameUIAssets", "(Lin/swiggy/android/tejas/feature/gamification/model/consumable/b;)V", "gameUrl", "getGameUrl", "setGameUrl", "Companion", "a", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class a {

    @NotNull
    public static final String GAME_NOT_PLAYED = "notPlayed";

    @NotNull
    public static final String GAME_PLAYED = "played";

    @SerializedName("gameId")
    private Long gameId;

    @SerializedName("gameName")
    private String gameName;

    @SerializedName("gameStatus")
    private GameStatus gameStatus;

    @SerializedName("gameUIAssets")
    private b gameUIAssets;

    @SerializedName("gameUrl")
    private String gameUrl;

    @SerializedName("interactionType")
    private String interactionType;

    @SerializedName("orderId")
    private String orderId;

    @SerializedName("redirect")
    private boolean redirect;
}
