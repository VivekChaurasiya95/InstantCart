package in.swiggy.android.track.deliveryInstructions;

import in.swiggy.android.referral.y;
import in.swiggy.android.track.n;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66281a;
    public final /* synthetic */ c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f66282c;

    public /* synthetic */ b(c cVar, String str, int i2) {
        this.f66281a = i2;
        this.b = cVar;
        this.f66282c = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f66281a;
        String str = this.f66282c;
        c cVar = this.b;
        switch (i2) {
            case 0:
                cVar.f66294m.i(str);
                String str2 = cVar.f66288g;
                if (str2 != null) {
                    cVar.O3(str2);
                }
                break;
            default:
                String string = cVar.f66285d.getString(n.error_saving_d2r);
                cVar.f66292k.setValue(new in.swiggy.android.composer.feature.deliveryInstructions.data.a(string, new y(11, cVar, string, str)));
                break;
        }
        return Unit.f87273a;
    }
}
