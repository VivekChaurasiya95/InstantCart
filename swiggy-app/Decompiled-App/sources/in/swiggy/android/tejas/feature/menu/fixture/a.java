package in.swiggy.android.tejas.feature.menu.fixture;

import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.payload.AbstractFileStore;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public /* synthetic */ a(int i2) {
        this();
    }

    public static void a(String str) {
        if (!x.p(str, AbstractFileStore.FILE_SUFFIX, false)) {
            kotlinx.io.a.q("Menu comparison fixture must be a JSON asset: ".concat(str));
            return;
        }
        if (!x.x(str, "menu-comparison/", false)) {
            kotlinx.io.a.q("Menu comparison fixture must be under menu-comparison/: ".concat(str));
        } else if (StringsKt.K(str, "..", false) || x.x(str, RemoteSettings.FORWARD_SLASH_STRING, false) || StringsKt.K(str, "\\", false)) {
            kotlinx.io.a.q("Unsafe menu comparison fixture path: ".concat(str));
        }
    }

    private a() {
    }
}
