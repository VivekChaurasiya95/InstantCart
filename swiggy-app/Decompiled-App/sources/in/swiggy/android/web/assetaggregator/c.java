package in.swiggy.android.web.assetaggregator;

import in.swiggy.android.track.v4.service.a0;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@g
public final class c {

    @NotNull
    public static final b Companion = new b();
    public static final Lazy[] b = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new a0(9))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f68541a;

    public /* synthetic */ c(int i2, Map map) {
        if ((i2 & 1) == 0) {
            this.f68541a = p0.c();
        } else {
            this.f68541a = map;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Intrinsics.e(this.f68541a, ((c) obj).f68541a);
    }

    public final int hashCode() {
        return this.f68541a.hashCode();
    }

    public final String toString() {
        return "AssetAggregatorUrlsConfig(urls=" + this.f68541a + ")";
    }
}
