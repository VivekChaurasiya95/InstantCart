package org.jsoup.select;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f90367a;

    @Override // org.jsoup.select.m
    public final boolean a(org.jsoup.nodes.i iVar, org.jsoup.nodes.i iVar2) {
        Elements elements;
        switch (this.f90367a) {
            case 0:
                return true;
            case 1:
                for (org.jsoup.nodes.n nVar : Collections.unmodifiableList(iVar2.k())) {
                    if (!(nVar instanceof org.jsoup.nodes.d) && !(nVar instanceof org.jsoup.nodes.h)) {
                        return false;
                    }
                }
                return true;
            case 2:
                org.jsoup.nodes.i iVar3 = (org.jsoup.nodes.i) iVar2.f90290a;
                return (iVar3 == null || (iVar3 instanceof org.jsoup.nodes.g) || iVar2.F() != 0) ? false : true;
            case 3:
                org.jsoup.nodes.i iVar4 = (org.jsoup.nodes.i) iVar2.f90290a;
                return (iVar4 == null || (iVar4 instanceof org.jsoup.nodes.g) || iVar2.F() != new Elements(iVar4.B()).size() - 1) ? false : true;
            case 4:
                org.jsoup.nodes.n nVar2 = iVar2.f90290a;
                org.jsoup.nodes.i iVar5 = (org.jsoup.nodes.i) nVar2;
                if (iVar5 == null || (iVar5 instanceof org.jsoup.nodes.g)) {
                    return false;
                }
                if (nVar2 == null) {
                    elements = new Elements(0);
                } else {
                    List<org.jsoup.nodes.i> listB = ((org.jsoup.nodes.i) nVar2).B();
                    Elements elements2 = new Elements(listB.size() - 1);
                    for (org.jsoup.nodes.i iVar6 : listB) {
                        if (iVar6 != iVar2) {
                            elements2.add(iVar6);
                        }
                    }
                    elements = elements2;
                }
                return elements.isEmpty();
            case 5:
                org.jsoup.nodes.i iVar7 = (org.jsoup.nodes.i) iVar2.f90290a;
                if (iVar7 == null || (iVar7 instanceof org.jsoup.nodes.g)) {
                    return false;
                }
                Iterator<org.jsoup.nodes.i> it = new Elements(iVar7.B()).iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    if (it.next().f90281c.equals(iVar2.f90281c)) {
                        i2++;
                    }
                }
                return i2 == 1;
            case 6:
                if (iVar instanceof org.jsoup.nodes.g) {
                    iVar = (org.jsoup.nodes.i) iVar.B().get(0);
                }
                return iVar2 == iVar;
            case 7:
                if (iVar2 instanceof org.jsoup.nodes.o) {
                    return true;
                }
                iVar2.getClass();
                ArrayList arrayList = new ArrayList();
                for (org.jsoup.nodes.n nVar3 : iVar2.f90283e) {
                    if (nVar3 instanceof org.jsoup.nodes.p) {
                        arrayList.add((org.jsoup.nodes.p) nVar3);
                    }
                }
                for (org.jsoup.nodes.p pVar : Collections.unmodifiableList(arrayList)) {
                    org.jsoup.nodes.o oVar = new org.jsoup.nodes.o(org.jsoup.parser.g.valueOf(iVar2.f90281c.f90323a), iVar2.f(), iVar2.e());
                    pVar.getClass();
                    coil3.network.g.M(pVar.f90290a);
                    org.jsoup.nodes.n nVar4 = pVar.f90290a;
                    nVar4.getClass();
                    coil3.network.g.F(pVar.f90290a == nVar4);
                    org.jsoup.nodes.n nVar5 = oVar.f90290a;
                    if (nVar5 != null) {
                        nVar5.w(oVar);
                    }
                    int i3 = pVar.b;
                    nVar4.k().set(i3, oVar);
                    oVar.f90290a = nVar4;
                    oVar.b = i3;
                    pVar.f90290a = null;
                    oVar.z(pVar);
                }
                return false;
            default:
                return iVar == iVar2;
        }
    }

    public String toString() {
        switch (this.f90367a) {
            case 0:
                return ComposeSessionReplayConstants.Masking.MASK_CHARACTER;
            case 1:
                return ":empty";
            case 2:
                return ":first-child";
            case 3:
                return ":last-child";
            case 4:
                return ":only-child";
            case 5:
                return ":only-of-type";
            case 6:
                return ":root";
            case 7:
                return ":matchText";
            default:
                return super.toString();
        }
    }
}
