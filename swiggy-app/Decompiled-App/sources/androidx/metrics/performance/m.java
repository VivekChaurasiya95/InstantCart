package androidx.metrics.performance;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10939a;
    public final String b;

    static {
        new LinkedHashMap();
    }

    public m(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f10939a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!m.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        m mVar = (m) obj;
        return Intrinsics.e(this.f10939a, mVar.f10939a) && Intrinsics.e(this.b, mVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f10939a.hashCode() * 31);
    }

    public final String toString() {
        return this.f10939a + ComposeSessionReplayConstants.Formats.COLON_SPACE + this.b;
    }
}
