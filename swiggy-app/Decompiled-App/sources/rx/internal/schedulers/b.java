package rx.internal.schedulers;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements rx.functions.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f91020a;
    public final /* synthetic */ rx.functions.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ rx.h f91021c;

    public /* synthetic */ b(rx.h hVar, rx.functions.a aVar, int i2) {
        this.f91020a = i2;
        this.f91021c = hVar;
        this.b = aVar;
    }

    @Override // rx.functions.a
    public final void call() {
        switch (this.f91020a) {
            case 0:
                if (!((c) this.f91021c).b.b) {
                    this.b.call();
                    break;
                }
                break;
            case 1:
                if (!((rx.internal.util.f) ((c) this.f91021c).f91024d).b) {
                    this.b.call();
                    break;
                }
                break;
            default:
                if (!((rx.internal.util.f) ((c) this.f91021c).f91024d).b) {
                    ((rx.g) this.b).call();
                    break;
                }
                break;
        }
    }
}
