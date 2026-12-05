package androidx.camera.core;

import android.util.Rational;
import android.util.Size;
import androidx.camera.core.impl.UseCaseConfigFactory$CaptureType;
import androidx.camera.core.impl.w1;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class t implements androidx.camera.core.impl.v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1920a;
    public final androidx.camera.core.impl.v0 b;

    public t(androidx.camera.core.impl.v0 v0Var, int i2) {
        Object objE;
        Object objE2;
        this.f1920a = i2;
        Object objE3 = null;
        switch (i2) {
            case 2:
                this.b = v0Var;
                try {
                    objE = v0Var.e(androidx.camera.core.internal.l.K0);
                    break;
                } catch (IllegalArgumentException unused) {
                    objE = null;
                }
                Class cls = (Class) objE;
                if (cls != null && !cls.equals(androidx.camera.core.streamsharing.d.class)) {
                    retrofit2.b.b("Invalid target class configuration for ", this, ComposeSessionReplayConstants.Formats.COLON_SPACE, cls);
                    throw null;
                }
                this.b.r(w1.F0, UseCaseConfigFactory$CaptureType.STREAM_SHARING);
                androidx.camera.core.impl.v0 v0Var2 = this.b;
                v0Var2.r(androidx.camera.core.internal.l.K0, androidx.camera.core.streamsharing.d.class);
                try {
                    objE3 = v0Var2.e(androidx.camera.core.internal.l.J0);
                    break;
                } catch (IllegalArgumentException unused2) {
                }
                if (objE3 == null) {
                    v0Var2.r(androidx.camera.core.internal.l.J0, androidx.camera.core.streamsharing.d.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
            default:
                this.b = v0Var;
                try {
                    objE2 = v0Var.e(androidx.camera.core.internal.l.K0);
                    break;
                } catch (IllegalArgumentException unused3) {
                    objE2 = null;
                }
                Class cls2 = (Class) objE2;
                if (cls2 != null && !cls2.equals(u0.class)) {
                    retrofit2.b.b("Invalid target class configuration for ", this, ComposeSessionReplayConstants.Formats.COLON_SPACE, cls2);
                    throw null;
                }
                this.b.r(w1.F0, UseCaseConfigFactory$CaptureType.IMAGE_CAPTURE);
                androidx.camera.core.impl.v0 v0Var3 = this.b;
                v0Var3.r(androidx.camera.core.internal.l.K0, u0.class);
                try {
                    objE3 = v0Var3.e(androidx.camera.core.internal.l.J0);
                    break;
                } catch (IllegalArgumentException unused4) {
                }
                if (objE3 == null) {
                    this.b.r(androidx.camera.core.internal.l.J0, u0.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
        }
    }

    @Override // androidx.camera.core.x
    public androidx.camera.core.impl.v0 a() {
        int i2 = this.f1920a;
        return this.b;
    }

    @Override // androidx.camera.core.impl.v1
    public w1 b() {
        int i2 = this.f1920a;
        androidx.camera.core.impl.v0 v0Var = this.b;
        switch (i2) {
            case 1:
                return new androidx.camera.core.impl.n0(androidx.camera.core.impl.a1.b(v0Var));
            default:
                return new androidx.camera.core.streamsharing.e(androidx.camera.core.impl.a1.b(v0Var));
        }
    }

    public u0 c() {
        Object objE;
        Object objE2;
        Object objE3;
        Object objE4;
        androidx.camera.core.impl.c cVar = androidx.camera.core.impl.n0.f1503e;
        androidx.camera.core.impl.v0 v0Var = this.b;
        v0Var.getClass();
        try {
            objE = v0Var.e(cVar);
        } catch (IllegalArgumentException unused) {
            objE = null;
        }
        Integer num = (Integer) objE;
        if (num != null) {
            v0Var.r(androidx.camera.core.impl.o0.i0, num);
        } else {
            p0 p0Var = u0.z;
            try {
                objE2 = v0Var.e(androidx.camera.core.impl.n0.f1504f);
            } catch (IllegalArgumentException unused2) {
                objE2 = null;
            }
            if (Objects.equals(objE2, 1)) {
                v0Var.r(androidx.camera.core.impl.o0.i0, 4101);
                v0Var.r(androidx.camera.core.impl.o0.j0, w.f1944c);
            } else {
                v0Var.r(androidx.camera.core.impl.o0.i0, 256);
            }
        }
        androidx.camera.core.impl.n0 n0Var = new androidx.camera.core.impl.n0(androidx.camera.core.impl.a1.b(v0Var));
        androidx.camera.core.impl.p0.n(n0Var);
        u0 u0Var = new u0(n0Var);
        try {
            objE3 = v0Var.e(androidx.camera.core.impl.p0.o0);
        } catch (IllegalArgumentException unused3) {
            objE3 = null;
        }
        Size size = (Size) objE3;
        if (size != null) {
            u0Var.s = new Rational(size.getWidth(), size.getHeight());
        }
        androidx.camera.core.impl.c cVar2 = androidx.camera.core.internal.g.I0;
        Object objT = in.swiggy.android.dodineoutwidgets.di.a.t();
        try {
            objT = v0Var.e(cVar2);
        } catch (IllegalArgumentException unused4) {
        }
        in.swiggy.android.feature.logout.a.n((Executor) objT, "The IO executor can't be null");
        androidx.camera.core.impl.c cVar3 = androidx.camera.core.impl.n0.f1501c;
        if (v0Var.f1421a.containsKey(cVar3)) {
            Integer num2 = (Integer) v0Var.e(cVar3);
            if (num2 == null || !(num2.intValue() == 0 || num2.intValue() == 1 || num2.intValue() == 3 || num2.intValue() == 2)) {
                com.facebook.appevents.h.g(num2, "The flash mode is not allowed to set: ");
                return null;
            }
            if (num2.intValue() == 3) {
                try {
                    objE4 = v0Var.e(androidx.camera.core.impl.n0.f1509k);
                } catch (IllegalArgumentException unused5) {
                    objE4 = null;
                }
                if (objE4 == null) {
                    com.google.gson.internal.c.t("The flash mode is not allowed to set to FLASH_MODE_SCREEN without setting ScreenFlash");
                    return null;
                }
            }
        }
        return u0Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t(int i2) {
        Object objE;
        this(androidx.camera.core.impl.v0.j(), 1);
        this.f1920a = i2;
        switch (i2) {
            case 1:
                return;
            default:
                androidx.camera.core.impl.v0 v0VarJ = androidx.camera.core.impl.v0.j();
                this.b = v0VarJ;
                Object objE2 = null;
                try {
                    objE = v0VarJ.e(androidx.camera.core.internal.l.K0);
                    break;
                } catch (IllegalArgumentException unused) {
                    objE = null;
                }
                Class cls = (Class) objE;
                if (cls != null && !cls.equals(s.class)) {
                    retrofit2.b.b("Invalid target class configuration for ", this, ComposeSessionReplayConstants.Formats.COLON_SPACE, cls);
                    throw null;
                }
                androidx.camera.core.impl.v0 v0Var = this.b;
                v0Var.r(androidx.camera.core.internal.l.K0, s.class);
                try {
                    objE2 = v0Var.e(androidx.camera.core.internal.l.J0);
                    break;
                } catch (IllegalArgumentException unused2) {
                }
                if (objE2 == null) {
                    v0Var.r(androidx.camera.core.internal.l.J0, s.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
        }
    }
}
