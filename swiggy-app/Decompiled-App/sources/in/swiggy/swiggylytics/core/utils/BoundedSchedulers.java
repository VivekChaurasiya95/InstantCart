package in.swiggy.swiggylytics.core.utils;

import in.swiggy.android.tejas.network.utils.g;
import io.reactivex.s;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/swiggylytics/core/utils/BoundedSchedulers;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BoundedSchedulers {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicInteger f85692a = new AtomicInteger(0);
    public static volatile boolean b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Lazy f85693c = LazyKt.lazy(new g(13));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy f85694d = LazyKt.lazy(new g(14));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Lazy f85695e = LazyKt.lazy(new g(15));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Lazy f85696f = LazyKt.lazy(new g(16));

    public static final s a() {
        return (s) f85693c.getF87262a();
    }
}
