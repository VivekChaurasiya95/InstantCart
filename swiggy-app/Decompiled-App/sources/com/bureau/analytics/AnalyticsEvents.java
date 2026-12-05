package com.bureau.analytics;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import io.michaelrocks.paranoid.Deobfuscator$analytics$Release;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/bureau/analytics/AnalyticsEvents;", "", "records", "", "Lcom/bureau/analytics/EventData;", "(Ljava/util/List;)V", "getRecords", "()Ljava/util/List;", "analytics_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AnalyticsEvents {

    @SerializedName("records")
    @NotNull
    private final List<EventData> records;

    public AnalyticsEvents(@NotNull List<EventData> list) {
        Deobfuscator$analytics$Release.getString(-2972252358L);
        list.getClass();
        this.records = list;
    }

    @NotNull
    public final List<EventData> getRecords() {
        return this.records;
    }
}
