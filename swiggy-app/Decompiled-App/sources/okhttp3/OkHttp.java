package okhttp3;

import android.content.Context;
import com.payu.threedsbase.constants.APIConstants;
import kotlin.Metadata;
import okhttp3.internal.platform.PlatformRegistry;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087D¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lokhttp3/OkHttp;", "", "<init>", "()V", "VERSION", "", APIConstants.INITIAILIZE, "", "applicationContext", "Landroid/content/Context;", "okhttp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OkHttp {

    @NotNull
    public static final OkHttp INSTANCE = new OkHttp();

    @NotNull
    public static final String VERSION = "5.3.2";

    private OkHttp() {
    }

    public final void initialize(@NotNull Context applicationContext) {
        applicationContext.getClass();
        PlatformRegistry platformRegistry = PlatformRegistry.INSTANCE;
        if (platformRegistry.getApplicationContext() == null) {
            platformRegistry.setApplicationContext(applicationContext.getApplicationContext());
        }
    }
}
