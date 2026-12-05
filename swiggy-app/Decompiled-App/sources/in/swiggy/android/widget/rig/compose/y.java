package in.swiggy.android.widget.rig.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class y implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77924a;
    public final /* synthetic */ androidx.constraintlayout.compose.d b;

    public /* synthetic */ y(androidx.constraintlayout.compose.d dVar, int i2) {
        this.f77924a = i2;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f77924a;
        androidx.constraintlayout.compose.d dVar = this.b;
        switch (i2) {
            case 0:
                androidx.constraintlayout.compose.c cVar = (androidx.constraintlayout.compose.c) obj;
                cVar.getClass();
                androidx.constraintlayout.compose.k.b(cVar.f8908d, cVar.f8907c.b, 6);
                androidx.constraintlayout.compose.u.a(cVar.f8909e, dVar.f8913c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6);
                break;
            case 1:
                androidx.constraintlayout.compose.c cVar2 = (androidx.constraintlayout.compose.c) obj;
                cVar2.getClass();
                androidx.constraintlayout.compose.k.b(cVar2.f8910f, cVar2.f8907c.f8914d, 6);
                androidx.constraintlayout.compose.u.a(cVar2.f8909e, dVar.f8913c, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6);
                break;
            case 2:
                androidx.constraintlayout.compose.c cVar3 = (androidx.constraintlayout.compose.c) obj;
                cVar3.getClass();
                androidx.constraintlayout.compose.k.b(cVar3.f8910f, dVar.f8914d, 6);
                androidx.constraintlayout.compose.u.a(cVar3.f8909e, dVar.f8915e, 4.0f, 4);
                break;
            default:
                androidx.constraintlayout.compose.c cVar4 = (androidx.constraintlayout.compose.c) obj;
                cVar4.getClass();
                androidx.constraintlayout.compose.k.b(cVar4.f8908d, cVar4.f8907c.b, 6);
                androidx.constraintlayout.compose.u.a(cVar4.f8909e, dVar.f8915e, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 6);
                break;
        }
        return Unit.f87273a;
    }
}
