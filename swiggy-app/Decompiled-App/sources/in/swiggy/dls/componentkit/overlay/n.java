package in.swiggy.dls.componentkit.overlay;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final OverlayGradient f81483e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f81484f;

    public n(j jVar, String str, String str2) {
        super(str, str2, null, null);
        this.f81483e = OverlayGradient.Inactive;
        this.f81484f = jVar;
    }

    @Override // in.swiggy.dls.componentkit.overlay.q
    public final OverlayGradient a() {
        return this.f81483e;
    }

    @Override // in.swiggy.dls.componentkit.overlay.q
    public final j b() {
        return this.f81484f;
    }
}
