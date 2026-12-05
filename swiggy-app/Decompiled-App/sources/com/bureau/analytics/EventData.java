package com.bureau.analytics;

import androidx.annotation.Keep;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import io.michaelrocks.paranoid.Deobfuscator$analytics$Release;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/bureau/analytics/EventData;", "", PayU3DS2Constants.KEY, "", "value", "Lcom/google/gson/JsonObject;", "(Ljava/lang/String;Lcom/google/gson/JsonObject;)V", "getKey", "()Ljava/lang/String;", "getValue", "()Lcom/google/gson/JsonObject;", "analytics_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EventData {

    @SerializedName(PayU3DS2Constants.KEY)
    @NotNull
    private final String key;

    @SerializedName("value")
    @NotNull
    private final JsonObject value;

    public EventData(@NotNull String str, @NotNull JsonObject jsonObject) {
        Deobfuscator$analytics$Release.getString(-37331990726L);
        str.getClass();
        Deobfuscator$analytics$Release.getString(-54511859910L);
        jsonObject.getClass();
        this.key = str;
        this.value = jsonObject;
    }

    @NotNull
    public final String getKey() {
        return this.key;
    }

    @NotNull
    public final JsonObject getValue() {
        return this.value;
    }
}
