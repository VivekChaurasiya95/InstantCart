package in.swiggy.android.analytics.newrelic;

import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30092a;
    public final /* synthetic */ l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f30093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f30094d;

    public /* synthetic */ g(l lVar, String str, HashMap map, int i2) {
        this.f30092a = i2;
        this.b = lVar;
        this.f30093c = str;
        this.f30094d = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f30092a;
        HashMap map = this.f30094d;
        String str = this.f30093c;
        l lVar = this.b;
        switch (i2) {
            case 0:
                lVar.q("swiggy_page_load", str, map);
                break;
            case 1:
                lVar.q("swiggy_status_codes", str, map);
                break;
            default:
                lVar.q("swiggy_status_codes", str, map);
                break;
        }
        return Unit.f87273a;
    }
}
