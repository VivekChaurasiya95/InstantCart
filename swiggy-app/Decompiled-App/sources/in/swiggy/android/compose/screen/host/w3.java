package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class w3 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35822a;
    public final /* synthetic */ in.swiggy.android.widget.list.paging.j b;

    public /* synthetic */ w3(in.swiggy.android.widget.list.paging.j jVar, int i2) {
        this.f35822a = i2;
        this.b = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f35822a;
        in.swiggy.android.widget.list.paging.j jVar = this.b;
        switch (i2) {
            case 0:
                jVar.f74684a.j();
                return Unit.f87273a;
            case 1:
                jVar.f74684a.j();
                return Unit.f87273a;
            case 2:
                return Boolean.valueOf(jVar.b.f3886h.a());
            case 3:
                androidx.compose.foundation.lazy.grid.y yVar = jVar.b;
                return Boolean.valueOf(yVar.f3882d.a() > 0 || yVar.f3882d.b() > 0);
            default:
                return Boolean.valueOf(jVar.b.f3886h.a());
        }
    }
}
