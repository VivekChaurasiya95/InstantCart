package in.swiggy.dls.componentkit.overlay;

import in.swiggy.android.dls.textview.TextColor;

/* JADX INFO: loaded from: classes8.dex */
public final class o extends p {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final OverlayGradient f81485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f81486f;

    /* JADX WARN: Illegal instructions before constructor call */
    public o(j jVar, String str, String str2, in.swiggy.dls.componentkit.nuggets.imagechicletcard.g gVar, TextColor textColor, int i2) {
        gVar = (i2 & 8) != 0 ? null : gVar;
        textColor = (i2 & 16) != 0 ? null : textColor;
        str.getClass();
        super(str, str2, gVar, textColor);
        this.f81485e = OverlayGradient.Regular;
        this.f81486f = jVar;
    }

    @Override // in.swiggy.dls.componentkit.overlay.q
    public final OverlayGradient a() {
        return this.f81485e;
    }

    @Override // in.swiggy.dls.componentkit.overlay.q
    public final j b() {
        return this.f81486f;
    }
}
