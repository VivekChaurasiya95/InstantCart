package in.swiggy.android.analytics.newrelic.models;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\"\u0010\u000f\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/analytics/newrelic/models/a;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "setEventParameter", "(Ljava/lang/String;)V", "eventParameter", "", "b", "I", "()I", "setSampling", "(I)V", "sampling", "analytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("eventParameter")
    @NotNull
    private String eventParameter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("sampling")
    private int sampling;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getEventParameter() {
        return this.eventParameter;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getSampling() {
        return this.sampling;
    }
}
