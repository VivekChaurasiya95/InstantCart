package app.rive.runtime.kotlin.renderers;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12912a;
    public final /* synthetic */ Renderer b;

    public /* synthetic */ a(Renderer renderer, int i2) {
        this.f12912a = i2;
        this.b = renderer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f12912a;
        Renderer renderer = this.b;
        switch (i2) {
            case 0:
                Renderer.stop$lambda$1(renderer);
                break;
            default:
                Renderer.scheduleFrame$lambda$3(renderer);
                break;
        }
    }
}
