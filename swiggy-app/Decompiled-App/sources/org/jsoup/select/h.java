package org.jsoup.select;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f90372a;
    public final /* synthetic */ int b;

    public h(int i2, int i3) {
        this.b = i3;
        this.f90372a = i2;
    }

    @Override // org.jsoup.select.m
    public final boolean a(org.jsoup.nodes.i iVar, org.jsoup.nodes.i iVar2) {
        int i2 = this.b;
        int i3 = this.f90372a;
        switch (i2) {
            case 0:
                return iVar2.F() == i3;
            case 1:
                return iVar2.F() > i3;
            default:
                return iVar != iVar2 && iVar2.F() < i3;
        }
    }

    public final String toString() {
        int i2 = this.b;
        int i3 = this.f90372a;
        switch (i2) {
            case 0:
                return String.format(":eq(%d)", Integer.valueOf(i3));
            case 1:
                return String.format(":gt(%d)", Integer.valueOf(i3));
            default:
                return String.format(":lt(%d)", Integer.valueOf(i3));
        }
    }
}
