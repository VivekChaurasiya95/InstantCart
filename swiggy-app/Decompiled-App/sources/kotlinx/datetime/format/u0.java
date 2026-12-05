package kotlinx.datetime.format;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlinx.datetime.DateTimeFormatException;

/* JADX INFO: loaded from: classes8.dex */
public abstract class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f88348a = new s(null, null);
    public static final Lazy b = LazyKt.lazy(new kotlinx.datetime.v(11));

    public static final void a(Object obj, String str) {
        if (obj == null) {
            throw new DateTimeFormatException(androidx.camera.camera2.internal.l.q("Can not create a ", str, " from the given input: the field ", str, " is missing"));
        }
    }
}
