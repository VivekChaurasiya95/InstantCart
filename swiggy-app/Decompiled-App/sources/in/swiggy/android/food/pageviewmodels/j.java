package in.swiggy.android.food.pageviewmodels;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50942a;
    public final /* synthetic */ y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.feature.search.facets.u f50943c;

    public /* synthetic */ j(y yVar, in.swiggy.android.feature.search.facets.u uVar, int i2) {
        this.f50942a = i2;
        this.b = yVar;
        this.f50943c = uVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f50942a;
        in.swiggy.android.feature.search.facets.u uVar = this.f50943c;
        y yVar = this.b;
        switch (i2) {
            case 0:
                yVar.t3.add(uVar);
                break;
            default:
                yVar.t3.add(uVar);
                break;
        }
        return Unit.f87273a;
    }
}
