package androidx.compose.ui.graphics.colorspace;

import kotlin.ranges.r;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7058a;
    public final /* synthetic */ o b;

    public /* synthetic */ l(o oVar, int i2) {
        this.f7058a = i2;
        this.b = oVar;
    }

    @Override // androidx.compose.ui.graphics.colorspace.h
    public final double a(double d2) {
        int i2 = this.f7058a;
        o oVar = this.b;
        switch (i2) {
            case 0:
                return r.b(oVar.f7068k.a(d2), oVar.f7062e, oVar.f7063f);
            default:
                return oVar.n.a(r.b(d2, oVar.f7062e, oVar.f7063f));
        }
    }
}
