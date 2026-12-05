package in.swiggy.android.compose.screen.host;

import kotlin.Triple;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g7 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34958a;
    public final /* synthetic */ androidx.compose.foundation.lazy.grid.y b;

    public /* synthetic */ g7(androidx.compose.foundation.lazy.grid.y yVar, int i2) {
        this.f34958a = i2;
        this.b = yVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f34958a;
        androidx.compose.foundation.lazy.grid.y yVar = this.b;
        switch (i2) {
            case 0:
                Float fValueOf = Float.valueOf(100.0f);
                yVar.getClass();
                if (!yVar.b()) {
                    return null;
                }
                if (!yVar.d()) {
                    return fValueOf;
                }
                androidx.compose.foundation.lazy.grid.p pVarH = yVar.h();
                int size = pVarH.p - pVarH.f3849m.size();
                return size <= 0 ? fValueOf : Float.valueOf(kotlin.ranges.r.c((yVar.f3882d.a() * 100.0f) / size, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 100.0f));
            case 1:
                return Boolean.valueOf(yVar.f3886h.a());
            case 2:
                boolean zA = yVar.f3886h.a();
                androidx.compose.foundation.lazy.z zVar = yVar.f3882d;
                return Boolean.valueOf(zA || zVar.a() > 0 || zVar.b() > 0);
            case 3:
                return Integer.valueOf(yVar.f3882d.a());
            case 4:
                return new Triple(Integer.valueOf(yVar.f3882d.a()), Integer.valueOf(yVar.f3882d.b()), Boolean.valueOf(yVar.f3886h.a()));
            case 5:
                return new Triple(Integer.valueOf(yVar.f3882d.a()), Integer.valueOf(yVar.f3882d.b()), Boolean.valueOf(yVar.f3886h.a()));
            default:
                return Boolean.valueOf(yVar.f3886h.a());
        }
    }
}
