package org.jsoup.select;

/* JADX INFO: loaded from: classes8.dex */
public class k extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f90373a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f90374c;

    public k(int i2, int i3, int i4) {
        this.f90374c = i4;
        this.f90373a = i2;
        this.b = i3;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a7 A[RETURN] */
    @Override // org.jsoup.select.m
    public final boolean a(org.jsoup.nodes.i iVar, org.jsoup.nodes.i iVar2) {
        int iF;
        org.jsoup.nodes.i iVar3 = (org.jsoup.nodes.i) iVar2.f90290a;
        if (iVar3 != null && !(iVar3 instanceof org.jsoup.nodes.g)) {
            switch (this.f90374c) {
                case 0:
                    iF = iVar2.F() + 1;
                    break;
                case 1:
                    org.jsoup.nodes.i iVar4 = (org.jsoup.nodes.i) iVar2.f90290a;
                    iVar4.getClass();
                    iF = new Elements(iVar4.B()).size() - iVar2.F();
                    break;
                case 2:
                    org.jsoup.nodes.i iVar5 = (org.jsoup.nodes.i) iVar2.f90290a;
                    iVar5.getClass();
                    Elements elements = new Elements(iVar5.B());
                    int i2 = 0;
                    for (int iF2 = iVar2.F(); iF2 < elements.size(); iF2++) {
                        if (elements.get(iF2).f90281c.equals(iVar2.f90281c)) {
                            i2++;
                        }
                    }
                    iF = i2;
                    break;
                default:
                    org.jsoup.nodes.i iVar6 = (org.jsoup.nodes.i) iVar2.f90290a;
                    iVar6.getClass();
                    iF = 0;
                    for (org.jsoup.nodes.i iVar7 : new Elements(iVar6.B())) {
                        if (iVar7.f90281c.equals(iVar2.f90281c)) {
                            iF++;
                        }
                        if (iVar7 == iVar2) {
                            break;
                        }
                    }
                    break;
            }
            int i3 = this.f90373a;
            int i4 = this.b;
            if (i3 != 0) {
                int i5 = iF - i4;
                if (i5 * i3 >= 0 && i5 % i3 == 0) {
                    return true;
                }
            } else if (iF == i4) {
                return true;
            }
        }
        return false;
    }

    public final String b() {
        switch (this.f90374c) {
            case 0:
                return "nth-child";
            case 1:
                return "nth-last-child";
            case 2:
                return "nth-last-of-type";
            default:
                return "nth-of-type";
        }
    }

    public String toString() {
        int i2 = this.b;
        int i3 = this.f90373a;
        if (i3 == 0) {
            return String.format(":%s(%d)", b(), Integer.valueOf(i2));
        }
        return i2 == 0 ? String.format(":%s(%dn)", b(), Integer.valueOf(i3)) : String.format(":%s(%dn%+d)", b(), Integer.valueOf(i3), Integer.valueOf(i2));
    }
}
