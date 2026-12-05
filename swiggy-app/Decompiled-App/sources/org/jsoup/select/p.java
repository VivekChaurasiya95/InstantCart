package org.jsoup.select;

/* JADX INFO: loaded from: classes8.dex */
public final class p extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f90382a;
    public final /* synthetic */ int b;

    @Override // org.jsoup.select.m
    public final boolean a(org.jsoup.nodes.i iVar, org.jsoup.nodes.i iVar2) {
        org.jsoup.nodes.i iVar3;
        org.jsoup.nodes.i iVarI;
        switch (this.b) {
            case 0:
                iVar2.getClass();
                d dVar = new d(0);
                Elements elements = new Elements();
                coil3.svg.internal.a.Y(new in.swiggy.android.searchresults.guidedsearch.d(iVar2, elements, dVar), iVar2);
                for (org.jsoup.nodes.i iVar4 : elements) {
                    if (iVar4 != iVar2 && this.f90382a.a(iVar2, iVar4)) {
                        return true;
                    }
                }
                return false;
            case 1:
                return (iVar == iVar2 || (iVar3 = (org.jsoup.nodes.i) iVar2.f90290a) == null || !this.f90382a.a(iVar, iVar3)) ? false : true;
            case 2:
                return (iVar == iVar2 || (iVarI = iVar2.I()) == null || !this.f90382a.a(iVar, iVarI)) ? false : true;
            case 3:
                return !this.f90382a.a(iVar, iVar2);
            case 4:
                if (iVar != iVar2) {
                    org.jsoup.nodes.n nVar = iVar2.f90290a;
                    while (true) {
                        org.jsoup.nodes.i iVar5 = (org.jsoup.nodes.i) nVar;
                        if (this.f90382a.a(iVar, iVar5)) {
                            return true;
                        }
                        if (iVar5 != iVar) {
                            nVar = iVar5.f90290a;
                        }
                    }
                }
                return false;
            default:
                if (iVar != iVar2) {
                    for (org.jsoup.nodes.i iVarI2 = iVar2.I(); iVarI2 != null; iVarI2 = iVarI2.I()) {
                        if (this.f90382a.a(iVar, iVarI2)) {
                            return true;
                        }
                    }
                }
                return false;
        }
    }

    public final String toString() {
        switch (this.b) {
            case 0:
                return String.format(":has(%s)", this.f90382a);
            case 1:
                return String.format(":ImmediateParent%s", this.f90382a);
            case 2:
                return String.format(":prev%s", this.f90382a);
            case 3:
                return String.format(":not%s", this.f90382a);
            case 4:
                return String.format(":parent%s", this.f90382a);
            default:
                return String.format(":prev*%s", this.f90382a);
        }
    }
}
