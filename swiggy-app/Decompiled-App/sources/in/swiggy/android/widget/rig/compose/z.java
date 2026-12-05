package in.swiggy.android.widget.rig.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class z implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77925a;
    public final /* synthetic */ in.swiggy.android.widget.rig.compose.kit.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.constraintlayout.compose.d f77926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.constraintlayout.compose.d f77927d;

    public /* synthetic */ z(in.swiggy.android.widget.rig.compose.kit.q qVar, androidx.constraintlayout.compose.d dVar, androidx.constraintlayout.compose.d dVar2, int i2) {
        this.f77925a = i2;
        this.b = qVar;
        this.f77926c = dVar;
        this.f77927d = dVar2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f77925a;
        androidx.constraintlayout.compose.d dVar = this.f77927d;
        androidx.constraintlayout.compose.d dVar2 = this.f77926c;
        in.swiggy.android.widget.rig.compose.kit.q qVar = this.b;
        switch (i2) {
            case 0:
                androidx.constraintlayout.compose.c cVar = (androidx.constraintlayout.compose.c) obj;
                cVar.getClass();
                androidx.constraintlayout.compose.e eVar = cVar.f8908d;
                androidx.constraintlayout.compose.d dVar3 = cVar.f8907c;
                androidx.constraintlayout.compose.k.b(eVar, qVar.f77774e ? dVar2.f8914d : dVar3.b, 6);
                androidx.constraintlayout.compose.k.b(cVar.f8910f, dVar.b, 4);
                androidx.constraintlayout.compose.u.a(cVar.f8909e, dVar3.f8913c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6);
                cVar.b(androidx.constraintlayout.compose.r.a());
                break;
            default:
                androidx.constraintlayout.compose.c cVar2 = (androidx.constraintlayout.compose.c) obj;
                cVar2.getClass();
                androidx.constraintlayout.compose.e eVar2 = cVar2.f8908d;
                androidx.constraintlayout.compose.d dVar4 = cVar2.f8907c;
                androidx.constraintlayout.compose.k.b(eVar2, dVar4.b, 6);
                androidx.constraintlayout.compose.k.b(cVar2.f8910f, dVar4.f8914d, 6);
                String str = qVar.f77781l;
                androidx.constraintlayout.compose.e eVar3 = cVar2.f8909e;
                if (str != null) {
                    androidx.constraintlayout.compose.u.a(eVar3, dVar2.f8915e, 2.0f, 4);
                } else {
                    androidx.constraintlayout.compose.u.a(eVar3, dVar.f8915e, 2.0f, 4);
                }
                cVar2.b(androidx.constraintlayout.compose.r.a());
                break;
        }
        return Unit.f87273a;
    }
}
