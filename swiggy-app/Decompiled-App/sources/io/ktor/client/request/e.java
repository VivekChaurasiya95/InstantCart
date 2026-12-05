package io.ktor.client.request;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends io.ktor.util.pipeline.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final androidx.camera.camera2.internal.compat.workaround.b f86054g = new androidx.camera.camera2.internal.compat.workaround.b("Before", 6, false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final androidx.camera.camera2.internal.compat.workaround.b f86055h = new androidx.camera.camera2.internal.compat.workaround.b("State", 6, false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final androidx.camera.camera2.internal.compat.workaround.b f86056i = new androidx.camera.camera2.internal.compat.workaround.b("Transform", 6, false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final androidx.camera.camera2.internal.compat.workaround.b f86057j = new androidx.camera.camera2.internal.compat.workaround.b("Render", 6, false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final androidx.camera.camera2.internal.compat.workaround.b f86058k = new androidx.camera.camera2.internal.compat.workaround.b("Send", 6, false);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final androidx.camera.camera2.internal.compat.workaround.b f86059l = new androidx.camera.camera2.internal.compat.workaround.b("Before", 6, false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final androidx.camera.camera2.internal.compat.workaround.b f86060m = new androidx.camera.camera2.internal.compat.workaround.b("State", 6, false);
    public static final androidx.camera.camera2.internal.compat.workaround.b n = new androidx.camera.camera2.internal.compat.workaround.b("Monitoring", 6, false);
    public static final androidx.camera.camera2.internal.compat.workaround.b o = new androidx.camera.camera2.internal.compat.workaround.b("Engine", 6, false);
    public static final androidx.camera.camera2.internal.compat.workaround.b p = new androidx.camera.camera2.internal.compat.workaround.b("Receive", 6, false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f86061e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f86062f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(int i2) {
        super(f86054g, f86055h, f86056i, f86057j, f86058k);
        this.f86061e = i2;
        switch (i2) {
            case 1:
                super(f86059l, f86060m, n, o, p);
                this.f86062f = true;
                break;
            default:
                this.f86062f = true;
                break;
        }
    }

    @Override // io.ktor.util.pipeline.c
    public final boolean d() {
        switch (this.f86061e) {
            case 0:
                break;
        }
        return this.f86062f;
    }
}
