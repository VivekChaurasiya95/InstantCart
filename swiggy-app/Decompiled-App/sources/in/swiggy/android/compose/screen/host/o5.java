package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class o5 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35325a;
    public final /* synthetic */ in.swiggy.android.contextualtriggerkit.models.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f35326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f35327d;

    public /* synthetic */ o5(in.swiggy.android.contextualtriggerkit.models.a aVar, Function0 function0, int i2, int i3) {
        this.f35325a = i3;
        this.b = aVar;
        this.f35326c = function0;
        this.f35327d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f35325a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                r5.g(this.b, this.f35326c, mVar, androidx.compose.runtime.j.t(this.f35327d | 1));
                break;
            case 1:
                r5.a(this.b, this.f35326c, mVar, androidx.compose.runtime.j.t(this.f35327d | 1));
                break;
            default:
                r5.e(this.b, this.f35326c, mVar, androidx.compose.runtime.j.t(this.f35327d | 1));
                break;
        }
        return Unit.f87273a;
    }
}
