package in.swiggy.android.perfkit.perfprofiling.frame;

import android.content.Context;
import in.swiggy.android.perfkit.perfprofiling.base.b;
import in.swiggy.android.perfkit.perfprofiling.constants.PerformanceLevel;
import in.swiggy.android.widget.compact.item.v2.compose.factory.j;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.perfkit.perfprofiling.base.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f61974f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f61975g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f61976h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile PerformanceLevel f61977i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f61978j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, String str, j jVar, int i2) {
        super(jVar);
        this.f61974f = i2;
        context.getClass();
        str.getClass();
        switch (i2) {
            case 1:
                super(jVar);
                this.f61975g = context;
                this.f61976h = str;
                this.f61978j = LazyKt.lazy(new in.swiggy.android.nux.loginsignup.ui.otp.a(this, 14));
                break;
            default:
                this.f61975g = context;
                this.f61976h = str;
                this.f61978j = LazyKt.lazy(new in.swiggy.android.nux.loginsignup.ui.otp.a(this, 13));
                break;
        }
    }

    @Override // in.swiggy.android.perfkit.perfprofiling.base.a
    public final float a() {
        switch (this.f61974f) {
        }
        return 600.0f;
    }

    @Override // in.swiggy.android.perfkit.perfprofiling.base.a
    public final int c() {
        switch (this.f61974f) {
            case 0:
                return 1;
            default:
                return 0;
        }
    }

    @Override // in.swiggy.android.perfkit.perfprofiling.base.a
    public final b d() {
        PerformanceLevel performanceLevelB;
        PerformanceLevel performanceLevelB2;
        switch (this.f61974f) {
            case 0:
                synchronized (this) {
                    performanceLevelB = this.f61977i;
                    String str = this.f61976h;
                    if (performanceLevelB != null) {
                        b().c("DEVICE MODEL CACHE HIT (FRAME): " + str);
                    } else {
                        b().c("DEVICE MODEL (FRAME): " + str);
                        in.swiggy.android.perfkit.perfprofiling.db.a aVar = (in.swiggy.android.perfkit.perfprofiling.db.a) this.f61978j.getF87262a();
                        String str2 = this.f61976h;
                        aVar.getClass();
                        str2.getClass();
                        performanceLevelB = aVar.b(str2, "frame");
                        if (performanceLevelB == null) {
                            b().c("DEVICE MODEL NOT FOUND (FRAME): " + this.f61976h);
                            performanceLevelB = PerformanceLevel.UNKNOWN;
                            this.f61977i = performanceLevelB;
                        } else {
                            this.f61977i = performanceLevelB;
                        }
                    }
                }
                return new b(performanceLevelB);
            default:
                synchronized (this) {
                    performanceLevelB2 = this.f61977i;
                    String str3 = this.f61976h;
                    if (performanceLevelB2 != null) {
                        b().c("DEVICE MODEL CACHE HIT (LAUNCH): " + str3);
                    } else {
                        b().c("DEVICE MODEL (LAUNCH): " + str3);
                        in.swiggy.android.perfkit.perfprofiling.db.a aVar2 = (in.swiggy.android.perfkit.perfprofiling.db.a) this.f61978j.getF87262a();
                        String str4 = this.f61976h;
                        aVar2.getClass();
                        str4.getClass();
                        performanceLevelB2 = aVar2.b(str4, "launch");
                        if (performanceLevelB2 == null) {
                            b().c("DEVICE MODEL NOT FOUND (LAUNCH): " + this.f61976h);
                            performanceLevelB2 = PerformanceLevel.UNKNOWN;
                            this.f61977i = performanceLevelB2;
                        } else {
                            this.f61977i = performanceLevelB2;
                        }
                    }
                }
                return new b(performanceLevelB2);
        }
    }
}
