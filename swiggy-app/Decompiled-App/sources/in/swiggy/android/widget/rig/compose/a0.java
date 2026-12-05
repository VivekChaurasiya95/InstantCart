package in.swiggy.android.widget.rig.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.rig.compose.kit.q f77423a;
    public final /* synthetic */ androidx.constraintlayout.compose.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.constraintlayout.compose.d f77424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.constraintlayout.compose.d f77425d;

    public a0(in.swiggy.android.widget.rig.compose.kit.q qVar, androidx.constraintlayout.compose.d dVar, androidx.constraintlayout.compose.d dVar2, androidx.constraintlayout.compose.d dVar3) {
        this.f77423a = qVar;
        this.b = dVar;
        this.f77424c = dVar2;
        this.f77425d = dVar3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        androidx.constraintlayout.compose.c cVar = (androidx.constraintlayout.compose.c) obj;
        cVar.getClass();
        androidx.constraintlayout.compose.e eVar = cVar.f8908d;
        androidx.constraintlayout.compose.e eVar2 = cVar.f8909e;
        androidx.constraintlayout.compose.d dVar = cVar.f8907c;
        androidx.constraintlayout.compose.k.b(eVar, dVar.b, 6);
        androidx.constraintlayout.compose.k.b(cVar.f8910f, dVar.f8914d, 6);
        in.swiggy.android.widget.rig.compose.kit.q qVar = this.f77423a;
        if (qVar.p != null) {
            androidx.constraintlayout.compose.u.a(eVar2, this.b.f8915e, 6.0f, 4);
        } else if (qVar.f77781l != null) {
            androidx.constraintlayout.compose.u.a(eVar2, this.f77424c.f8915e, 6.0f, 4);
        } else {
            androidx.constraintlayout.compose.u.a(eVar2, this.f77425d.f8915e, 6.0f, 4);
        }
        cVar.b(androidx.constraintlayout.compose.r.a());
        return Unit.f87273a;
    }
}
