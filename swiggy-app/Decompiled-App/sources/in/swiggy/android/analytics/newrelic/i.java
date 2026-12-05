package in.swiggy.android.analytics.newrelic;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30096a;
    public final /* synthetic */ l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f30097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f30098d;

    public /* synthetic */ i(l lVar, String str, Map map, int i2) {
        this.f30096a = i2;
        this.b = lVar;
        this.f30097c = str;
        this.f30098d = map;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f30096a;
        Map map = this.f30098d;
        String str = this.f30097c;
        l lVar = this.b;
        switch (i2) {
            case 0:
                lVar.q("swiggy_api_logs", str, map);
                break;
            default:
                lVar.q("swiggy_error_event", str, map);
                break;
        }
        return Unit.f87273a;
    }
}
