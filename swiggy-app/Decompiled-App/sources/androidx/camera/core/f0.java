package androidx.camera.core;

import androidx.camera.core.impl.UseCaseConfigFactory$CaptureType;
import androidx.camera.core.impl.w1;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class f0 implements androidx.camera.core.impl.v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1323a;
    public final androidx.camera.core.impl.v0 b;

    public f0(androidx.camera.core.impl.v0 v0Var, int i2) {
        Object objE;
        Object objE2;
        this.f1323a = i2;
        Object objE3 = null;
        switch (i2) {
            case 1:
                this.b = v0Var;
                try {
                    objE = v0Var.e(androidx.camera.core.internal.l.K0);
                    break;
                } catch (IllegalArgumentException unused) {
                    objE = null;
                }
                Class cls = (Class) objE;
                if (cls != null && !cls.equals(g1.class)) {
                    retrofit2.b.b("Invalid target class configuration for ", this, ComposeSessionReplayConstants.Formats.COLON_SPACE, cls);
                    throw null;
                }
                this.b.r(w1.F0, UseCaseConfigFactory$CaptureType.PREVIEW);
                androidx.camera.core.impl.v0 v0Var2 = this.b;
                v0Var2.r(androidx.camera.core.internal.l.K0, g1.class);
                try {
                    objE3 = v0Var2.e(androidx.camera.core.internal.l.J0);
                    break;
                } catch (IllegalArgumentException unused2) {
                }
                if (objE3 == null) {
                    this.b.r(androidx.camera.core.internal.l.J0, g1.class.getCanonicalName() + "-" + UUID.randomUUID());
                }
                Object objE4 = -1;
                try {
                    objE4 = v0Var.e(androidx.camera.core.impl.p0.n0);
                    break;
                } catch (IllegalArgumentException unused3) {
                }
                if (((Integer) objE4).intValue() == -1) {
                    v0Var.r(androidx.camera.core.impl.p0.n0, 2);
                    return;
                }
                return;
            default:
                this.b = v0Var;
                try {
                    objE2 = v0Var.e(androidx.camera.core.internal.l.K0);
                    break;
                } catch (IllegalArgumentException unused4) {
                    objE2 = null;
                }
                Class cls2 = (Class) objE2;
                if (cls2 != null && !cls2.equals(i0.class)) {
                    retrofit2.b.b("Invalid target class configuration for ", this, ComposeSessionReplayConstants.Formats.COLON_SPACE, cls2);
                    throw null;
                }
                this.b.r(w1.F0, UseCaseConfigFactory$CaptureType.IMAGE_ANALYSIS);
                androidx.camera.core.impl.v0 v0Var3 = this.b;
                v0Var3.r(androidx.camera.core.internal.l.K0, i0.class);
                try {
                    objE3 = v0Var3.e(androidx.camera.core.internal.l.J0);
                    break;
                } catch (IllegalArgumentException unused5) {
                }
                if (objE3 == null) {
                    v0Var3.r(androidx.camera.core.internal.l.J0, i0.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
        }
    }

    @Override // androidx.camera.core.x
    public final androidx.camera.core.impl.v0 a() {
        switch (this.f1323a) {
            case 0:
                break;
        }
        return this.b;
    }

    @Override // androidx.camera.core.impl.v1
    public final w1 b() {
        int i2 = this.f1323a;
        androidx.camera.core.impl.v0 v0Var = this.b;
        switch (i2) {
            case 0:
                return new androidx.camera.core.impl.m0(androidx.camera.core.impl.a1.b(v0Var));
            default:
                return new androidx.camera.core.impl.b1(androidx.camera.core.impl.a1.b(v0Var));
        }
    }

    public g1 c() {
        androidx.camera.core.impl.b1 b1Var = new androidx.camera.core.impl.b1(androidx.camera.core.impl.a1.b(this.b));
        androidx.camera.core.impl.p0.n(b1Var);
        g1 g1Var = new g1(b1Var);
        g1Var.p = g1.w;
        return g1Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f0(int i2) {
        this(androidx.camera.core.impl.v0.j(), 0);
        this.f1323a = i2;
        switch (i2) {
            case 1:
                this(androidx.camera.core.impl.v0.j(), 1);
                break;
            default:
                break;
        }
    }
}
