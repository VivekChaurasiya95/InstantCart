package in.swiggy.android.swiggylynx.ui;

import android.webkit.JavascriptInterface;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.getSwiggyHeaders.GetSwiggyHeaderResponsePayload;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GetSwiggyHeaderResponsePayload f66017a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f66018c;

    public q(GetSwiggyHeaderResponsePayload getSwiggyHeaderResponsePayload, IFeatureFlags iFeatureFlags, Map map) {
        this.f66017a = getSwiggyHeaderResponsePayload;
        this.b = iFeatureFlags;
        this.f66018c = map;
    }

    @JavascriptInterface
    @NotNull
    public final String getSwiggyHeaders() {
        boolean zO = com.facebook.appevents.j.O(this.b.getValue("enable_js_and_native_bridge_new_headers_flow"), false);
        GetSwiggyHeaderResponsePayload getSwiggyHeaderResponsePayload = this.f66017a;
        return zO ? kotlinx.serialization.json.b.f88604d.d(kotlinx.serialization.json.z.Companion.serializer(), w.j(getSwiggyHeaderResponsePayload, this.f66018c)) : kotlinx.serialization.json.b.f88604d.d(GetSwiggyHeaderResponsePayload.INSTANCE.serializer(), getSwiggyHeaderResponsePayload);
    }
}
