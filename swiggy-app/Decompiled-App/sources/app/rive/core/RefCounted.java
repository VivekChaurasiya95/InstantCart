package app.rive.core;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlinx.io.a;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\u001a\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\fH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004R\u0012\u0010\u0005\u001a\u00020\u0006X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\u000f"}, d2 = {"Lapp/rive/core/RefCounted;", "", "isDisposed", "", "()Z", "refCount", "", "getRefCount", "()I", "acquire", "", "source", "", "release", AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, "kotlin_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface RefCounted {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class DefaultImpls {
        public static /* synthetic */ void release$default(RefCounted refCounted, String str, String str2, int i2, Object obj) {
            if (obj != null) {
                a.y("Super calls with default arguments not supported in this target, function: release");
                return;
            }
            if ((i2 & 2) != 0) {
                str2 = "";
            }
            refCounted.release(str, str2);
        }
    }

    void acquire(@NotNull String source);

    int getRefCount();

    boolean isDisposed();

    void release(@NotNull String source, @NotNull String reason);
}
