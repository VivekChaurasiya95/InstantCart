package io.ktor.client.statement;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends io.ktor.util.pipeline.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final androidx.camera.camera2.internal.compat.workaround.b f86088g = new androidx.camera.camera2.internal.compat.workaround.b("Before", 6, false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final androidx.camera.camera2.internal.compat.workaround.b f86089h = new androidx.camera.camera2.internal.compat.workaround.b("State", 6, false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final androidx.camera.camera2.internal.compat.workaround.b f86090i = new androidx.camera.camera2.internal.compat.workaround.b("After", 6, false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final androidx.camera.camera2.internal.compat.workaround.b f86091j = new androidx.camera.camera2.internal.compat.workaround.b("Receive", 6, false);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final androidx.camera.camera2.internal.compat.workaround.b f86092k = new androidx.camera.camera2.internal.compat.workaround.b("Parse", 6, false);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final androidx.camera.camera2.internal.compat.workaround.b f86093l = new androidx.camera.camera2.internal.compat.workaround.b("Transform", 6, false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final androidx.camera.camera2.internal.compat.workaround.b f86094m = new androidx.camera.camera2.internal.compat.workaround.b("State", 6, false);
    public static final androidx.camera.camera2.internal.compat.workaround.b n = new androidx.camera.camera2.internal.compat.workaround.b("After", 6, false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f86095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f86096f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(int i2) {
        super(f86088g, f86089h, f86090i);
        this.f86095e = i2;
        switch (i2) {
            case 1:
                super(f86091j, f86092k, f86093l, f86094m, n);
                this.f86096f = true;
                break;
            default:
                this.f86096f = true;
                break;
        }
    }

    @Override // io.ktor.util.pipeline.c
    public final boolean d() {
        switch (this.f86095e) {
            case 0:
                break;
        }
        return this.f86096f;
    }
}
