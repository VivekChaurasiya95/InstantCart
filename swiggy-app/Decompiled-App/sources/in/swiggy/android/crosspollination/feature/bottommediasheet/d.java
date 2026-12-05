package in.swiggy.android.crosspollination.feature.bottommediasheet;

import in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.EngagementStatus;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f39126a;
    public final /* synthetic */ in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a f39127c;

    public /* synthetic */ d(e eVar, in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a aVar, in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a aVar2) {
        this.f39126a = eVar;
        this.b = aVar;
        this.f39127c = aVar2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.b bVarF = this.b.f();
        String id = this.f39127c.getId();
        e eVar = this.f39126a;
        b bVar = eVar.f39135a;
        bVar.z3();
        if (bVarF != null) {
            in.swiggy.android.utils.crosspollination.a.b(eVar.f39140g, id, eVar.f39139f, bVarF, EngagementStatus.Dismissed, in.swiggy.android.utils.crosspollination.a.a(eVar.b), new BottomMediaSheetProvider$updateEngagement$1$1(0, bVar, b.class, "refreshCurrentPage", "refreshCurrentPage()V", 0));
        }
        return Unit.f87273a;
    }
}
