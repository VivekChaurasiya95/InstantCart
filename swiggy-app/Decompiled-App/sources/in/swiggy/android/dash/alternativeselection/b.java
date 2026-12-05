package in.swiggy.android.dash.alternativeselection;

import in.swiggy.android.tejas.feature.timeline.model.DashItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40736a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DashItem f40737c;

    public /* synthetic */ b(f fVar, DashItem dashItem, int i2) {
        this.f40736a = i2;
        this.b = fVar;
        this.f40737c = dashItem;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f40736a;
        DashItem dashItem = this.f40737c;
        f fVar = this.b;
        switch (i2) {
            case 0:
                fVar.b(dashItem);
                break;
            case 1:
                fVar.b(dashItem);
                break;
            default:
                fVar.b(dashItem);
                break;
        }
        return Unit.f87273a;
    }
}
