package in.swiggy.android.commonapp.search.compose.presearch;

import in.swiggy.android.widget.presearchquery.compose.t;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31393a;
    public final /* synthetic */ in.swiggy.android.widget.presearchquery.compose.factory.c b;

    public /* synthetic */ b(in.swiggy.android.widget.presearchquery.compose.factory.c cVar, int i2) {
        this.f31393a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        t tVar;
        int i2 = this.f31393a;
        in.swiggy.android.widget.presearchquery.compose.factory.c cVar = this.b;
        in.swiggy.android.widget.compose.kit.b bVar = (in.swiggy.android.widget.compose.kit.b) obj;
        bVar.getClass();
        switch (i2) {
            case 0:
                tVar = bVar instanceof t ? (t) bVar : null;
                if (tVar != null) {
                    cVar.a(tVar);
                }
                break;
            case 1:
                tVar = bVar instanceof t ? (t) bVar : null;
                if (tVar != null) {
                    cVar.a(tVar);
                }
                break;
            case 2:
                tVar = bVar instanceof t ? (t) bVar : null;
                if (tVar != null) {
                    cVar.a(tVar);
                }
                break;
            default:
                tVar = bVar instanceof t ? (t) bVar : null;
                if (tVar != null) {
                    cVar.a(tVar);
                }
                break;
        }
        return Unit.f87273a;
    }
}
