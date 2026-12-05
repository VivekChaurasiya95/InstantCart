package in.swiggy.dls.componentkit.overlay;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final OverlayGradient f81481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f81482f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str, String str2) {
        super(str, str2, null, null);
        str.getClass();
        this.f81481e = OverlayGradient.Regular;
        this.f81482f = new i(Boolean.FALSE);
    }

    @Override // in.swiggy.dls.componentkit.overlay.q
    public final OverlayGradient a() {
        return this.f81481e;
    }

    @Override // in.swiggy.dls.componentkit.overlay.q
    public final j b() {
        return this.f81482f;
    }
}
