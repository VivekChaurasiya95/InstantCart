package in.swiggy.android.widget.stacked.widget.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class i implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78402a;
    public final /* synthetic */ in.swiggy.android.widget.stacked.widget.compose.kit.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f78403c;

    public /* synthetic */ i(in.swiggy.android.widget.stacked.widget.compose.kit.e eVar, Function0 function0, int i2, int i3) {
        this.f78402a = i3;
        this.b = eVar;
        this.f78403c = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f78402a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).getClass();
        switch (i2) {
            case 0:
                v.n(this.b, this.f78403c, mVar, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                v.d(this.b, this.f78403c, mVar, androidx.compose.runtime.j.t(1));
                break;
            default:
                v.g(this.b, this.f78403c, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }
}
