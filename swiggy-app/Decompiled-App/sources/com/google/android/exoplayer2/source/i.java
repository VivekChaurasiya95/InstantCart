package com.google.android.exoplayer2.source;

import android.os.Handler;
import android.os.Message;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18598a;
    public final /* synthetic */ Object b;

    public /* synthetic */ i(Object obj, int i2) {
        this.f18598a = i2;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i2 = this.f18598a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                o oVar = (o) obj;
                ArrayList arrayList = oVar.n;
                int i3 = message.what;
                if (i3 == 0) {
                    Object obj2 = message.obj;
                    int i4 = com.google.android.exoplayer2.util.x.f19759a;
                    n nVar = (n) obj2;
                    j1 j1Var = oVar.t;
                    int i5 = nVar.f18641a;
                    ArrayList arrayList2 = nVar.b;
                    oVar.t = j1Var.g(i5, arrayList2.size());
                    oVar.z(nVar.f18641a, arrayList2);
                    oVar.E(null);
                    return true;
                }
                if (i3 == 1) {
                    Object obj3 = message.obj;
                    int i6 = com.google.android.exoplayer2.util.x.f19759a;
                    n nVar2 = (n) obj3;
                    int i7 = nVar2.f18641a;
                    int iIntValue = ((Integer) nVar2.b).intValue();
                    if (i7 == 0 && iIntValue == oVar.t.getLength()) {
                        oVar.t = oVar.t.e();
                    } else {
                        oVar.t = oVar.t.a(i7, iIntValue);
                    }
                    for (int i8 = iIntValue - 1; i8 >= i7; i8--) {
                        m mVar = (m) arrayList.remove(i8);
                        oVar.p.remove(mVar.b);
                        oVar.B(i8, -1, -mVar.f18632a.o.b.o());
                        mVar.f18636f = true;
                        if (mVar.f18633c.isEmpty()) {
                            oVar.q.remove(mVar);
                            g gVar = (g) oVar.f18415h.remove(mVar);
                            gVar.getClass();
                            a aVar = (a) gVar.f18413a;
                            aVar.q(gVar.b);
                            androidx.appcompat.view.f fVar = gVar.f18414c;
                            aVar.u(fVar);
                            aVar.s(fVar);
                        }
                    }
                    oVar.E(null);
                    return true;
                }
                if (i3 != 2) {
                    if (i3 == 3) {
                        Object obj4 = message.obj;
                        int i9 = com.google.android.exoplayer2.util.x.f19759a;
                        oVar.t = (j1) ((n) obj4).b;
                        oVar.E(null);
                        return true;
                    }
                    if (i3 == 4) {
                        oVar.F();
                        return true;
                    }
                    if (i3 != 5) {
                        kotlinx.io.a.z();
                        return false;
                    }
                    Object obj5 = message.obj;
                    int i10 = com.google.android.exoplayer2.util.x.f19759a;
                    oVar.D((Set) obj5);
                    return true;
                }
                Object obj6 = message.obj;
                int i11 = com.google.android.exoplayer2.util.x.f19759a;
                n nVar3 = (n) obj6;
                j1 j1Var2 = oVar.t;
                int i12 = nVar3.f18641a;
                Object obj7 = nVar3.b;
                j1 j1VarA = j1Var2.a(i12, i12 + 1);
                oVar.t = j1VarA;
                Integer num = (Integer) obj7;
                oVar.t = j1VarA.g(num.intValue(), 1);
                int i13 = nVar3.f18641a;
                int iIntValue2 = num.intValue();
                int iMin = Math.min(i13, iIntValue2);
                int iMax = Math.max(i13, iIntValue2);
                int iO = ((m) arrayList.get(iMin)).f18635e;
                arrayList.add(iIntValue2, (m) arrayList.remove(i13));
                while (iMin <= iMax) {
                    m mVar2 = (m) arrayList.get(iMin);
                    mVar2.f18634d = iMin;
                    mVar2.f18635e = iO;
                    iO += mVar2.f18632a.o.b.o();
                    iMin++;
                }
                oVar.E(null);
                return true;
            default:
                com.google.android.exoplayer2.util.k kVar = (com.google.android.exoplayer2.util.k) obj;
                for (com.google.android.exoplayer2.util.j jVar : (CopyOnWriteArraySet) kVar.f19719e) {
                    com.google.android.exoplayer2.util.i iVar = (com.google.android.exoplayer2.util.i) kVar.f19718d;
                    if (!jVar.f19715d && jVar.f19714c) {
                        com.google.android.exoplayer2.util.g gVarC = jVar.b.c();
                        jVar.b = new androidx.appcompat.app.t0();
                        jVar.f19714c = false;
                        iVar.f(jVar.f19713a, gVarC);
                    }
                    if (((com.google.android.exoplayer2.util.v) kVar.f19717c).f19755a.hasMessages(0)) {
                        return true;
                    }
                }
                return true;
        }
    }
}
