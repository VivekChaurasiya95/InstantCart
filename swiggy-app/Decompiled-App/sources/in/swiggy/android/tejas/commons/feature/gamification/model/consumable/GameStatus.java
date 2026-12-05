package in.swiggy.android.tejas.commons.feature.gamification.model.consumable;

import kotlin.Metadata;
import kotlin.enums.a;
import kotlin.enums.b;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/gamification/model/consumable/GameStatus;", "", "gameStatus", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getGameStatus", "()Ljava/lang/String;", "GAME_ENDED", "LIMIT_EXCEED", "PLAY_GAME", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum GameStatus {
    GAME_ENDED("gameEnded"),
    LIMIT_EXCEED("limitExceed"),
    PLAY_GAME("playGame");

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    private final String gameStatus;

    GameStatus(String str) {
        this.gameStatus = str;
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getGameStatus() {
        return this.gameStatus;
    }
}
