package in.swiggy.android.widget.discovery.facets.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final class l implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70697a;
    public final /* synthetic */ Function2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.discovery.facets.compose.kit.k f70698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.discovery.facets.compose.kit.b f70699d;

    public /* synthetic */ l(Function2 function2, in.swiggy.android.widget.discovery.facets.compose.kit.k kVar, in.swiggy.android.widget.discovery.facets.compose.kit.b bVar, int i2) {
        this.f70697a = i2;
        this.b = function2;
        this.f70698c = kVar;
        this.f70699d = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f70697a;
        in.swiggy.android.widget.discovery.facets.compose.kit.b bVar = this.f70699d;
        in.swiggy.android.widget.discovery.facets.compose.kit.k kVar = this.f70698c;
        Function2 function2 = this.b;
        switch (i2) {
            case 0:
                function2.invoke(kVar.f70684a, bVar.f70641a);
                break;
            default:
                function2.invoke(kVar.f70684a, bVar.f70641a);
                break;
        }
        return Unit.f87273a;
    }
}
