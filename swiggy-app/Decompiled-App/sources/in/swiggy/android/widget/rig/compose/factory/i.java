package in.swiggy.android.widget.rig.compose.factory;

import in.swiggy.android.tejas.feature.listing.rig.model.RIGEntity;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class i implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77512a;
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RIGEntity f77513c;

    public /* synthetic */ i(in.swiggy.android.widget.compose.kit.h hVar, RIGEntity rIGEntity, int i2) {
        this.f77512a = i2;
        this.b = hVar;
        this.f77513c = rIGEntity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f77512a;
        RIGEntity rIGEntity = this.f77513c;
        in.swiggy.android.widget.compose.kit.h hVar = this.b;
        in.swiggy.android.listingkit.interfaces.e eVar = (in.swiggy.android.listingkit.interfaces.e) obj;
        switch (i2) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
        }
        return (in.swiggy.android.analytics.attribution.b) eVar.a(hVar.f69877a, rIGEntity);
    }
}
