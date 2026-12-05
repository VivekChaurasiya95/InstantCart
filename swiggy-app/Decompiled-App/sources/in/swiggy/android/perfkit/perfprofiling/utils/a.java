package in.swiggy.android.perfkit.perfprofiling.utils;

import defpackage.w;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceClass;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f61996a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f61997c;

    public a(int i2, Integer num) {
        this.f61996a = (i2 & 1) != 0 ? null : num;
        this.b = false;
        this.f61997c = LazyKt.lazy(new in.swiggy.android.nux.feature.fraudDetection.a(13));
    }

    public final String a(String str) {
        Integer num = this.f61996a;
        if (num == null) {
            return str;
        }
        int iIntValue = num.intValue();
        PerformanceClass.Companion.getClass();
        return w.m(in.swiggy.android.perfkit.perfprofiling.constants.a.a(iIntValue), " | ", str);
    }

    public final void b(Throwable th) {
        if (this.b) {
            Logger logger = (Logger) this.f61997c.getF87262a();
            Level level = Level.SEVERE;
            String message = th.getMessage();
            if (message == null) {
                message = "An error occurred";
            }
            logger.log(level, a(message), th);
        }
    }

    public final void c(String str) {
        if (this.b) {
            ((Logger) this.f61997c.getF87262a()).log(Level.INFO, a(str));
        }
    }
}
