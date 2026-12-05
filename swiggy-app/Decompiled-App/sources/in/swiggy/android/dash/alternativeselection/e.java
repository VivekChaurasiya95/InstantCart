package in.swiggy.android.dash.alternativeselection;

import in.swiggy.android.tejas.feature.timeline.model.DashItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40741a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DashItem f40742c;

    public /* synthetic */ e(f fVar, DashItem dashItem, int i2) {
        this.f40741a = i2;
        this.b = fVar;
        this.f40742c = dashItem;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f40741a;
        DashItem dashItem = this.f40742c;
        f fVar = this.b;
        switch (i2) {
            case 0:
                Integer statusCode = ((in.swiggy.android.tejas.commons.api.models.a) obj).getStatusCode();
                if (statusCode != null && statusCode.intValue() == 0) {
                    fVar.f40748g.m();
                } else {
                    fVar.c(new b(fVar, dashItem, 1));
                }
                break;
            default:
                fVar.c(new b(fVar, dashItem, 2));
                break;
        }
        return Unit.f87273a;
    }
}
