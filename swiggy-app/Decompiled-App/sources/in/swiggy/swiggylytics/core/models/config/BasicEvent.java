package in.swiggy.swiggylytics.core.models.config;

import com.google.gson.annotations.SerializedName;
import in.swiggy.swiggylytics.core.models.Event;
import in.swiggy.swiggylytics.core.utils.StringUtils;

/* JADX INFO: loaded from: classes3.dex */
public class BasicEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("event_type")
    public String f85629a;

    @SerializedName("object_name")
    public String b;

    public final boolean a(Event event) {
        return (event == null || StringUtils.a(this.f85629a) || StringUtils.a(this.b) || !b().equals(event.f())) ? false : true;
    }

    public final String b() {
        return this.f85629a + "," + this.b;
    }
}
