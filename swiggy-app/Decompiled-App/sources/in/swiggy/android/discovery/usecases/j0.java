package in.swiggy.android.discovery.usecases;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j0 implements dagger.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42859a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j0(Object obj, int i2) {
        this.f42859a = i2;
        this.b = obj;
    }

    @Override // dagger.a
    public final Object get() {
        int i2 = this.f42859a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return (in.swiggy.android.clusterwidget.masthead.b) ((o0) obj).f42915k.get();
            default:
                Object obj2 = ((h1) obj).f42834f.get();
                obj2.getClass();
                return new in.swiggy.android.overlays.trackCrouton.store.a((in.swiggy.android.overlays.trackCrouton.store.b) obj2);
        }
    }
}
