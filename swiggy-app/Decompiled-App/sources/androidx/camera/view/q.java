package androidx.camera.view;

import android.util.Size;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.camera.core.impl.i0;
import androidx.camera.core.r1;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Size f2018a;
    public r1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r1 f2019c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i0 f2020d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Size f2021e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2022f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2023g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r f2024h;

    public q(r rVar) {
        this.f2024h = rVar;
    }

    public final void a() {
        if (this.b != null) {
            in.swiggy.android.instamart_widgets.di.b.s("SurfaceViewImpl", "Request canceled: " + this.b);
            this.b.c();
        }
    }

    public final boolean b() {
        r rVar = this.f2024h;
        Surface surface = rVar.f2025e.getHolder().getSurface();
        if (this.f2022f || this.b == null || !Objects.equals(this.f2018a, this.f2021e)) {
            return false;
        }
        in.swiggy.android.instamart_widgets.di.b.s("SurfaceViewImpl", "Surface set on Preview.");
        i0 i0Var = this.f2020d;
        r1 r1Var = this.b;
        Objects.requireNonNull(r1Var);
        r1Var.a(surface, androidx.compose.ui.graphics.b.d(rVar.f2025e.getContext()), new androidx.camera.core.processing.p(i0Var, 1));
        this.f2022f = true;
        rVar.f2006d = true;
        rVar.f();
        return true;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        in.swiggy.android.instamart_widgets.di.b.s("SurfaceViewImpl", "Surface changed. Size: " + i3 + ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR + i4);
        this.f2021e = new Size(i3, i4);
        b();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        r1 r1Var;
        in.swiggy.android.instamart_widgets.di.b.s("SurfaceViewImpl", "Surface created.");
        if (!this.f2023g || (r1Var = this.f2019c) == null) {
            return;
        }
        r1Var.c();
        r1Var.f1867i.b(null);
        this.f2019c = null;
        this.f2023g = false;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        in.swiggy.android.instamart_widgets.di.b.s("SurfaceViewImpl", "Surface destroyed.");
        if (!this.f2022f) {
            a();
        } else if (this.b != null) {
            in.swiggy.android.instamart_widgets.di.b.s("SurfaceViewImpl", "Surface closed " + this.b);
            this.b.f1869k.a();
        }
        this.f2023g = true;
        r1 r1Var = this.b;
        if (r1Var != null) {
            this.f2019c = r1Var;
        }
        this.f2022f = false;
        this.b = null;
        this.f2020d = null;
        this.f2021e = null;
        this.f2018a = null;
    }
}
