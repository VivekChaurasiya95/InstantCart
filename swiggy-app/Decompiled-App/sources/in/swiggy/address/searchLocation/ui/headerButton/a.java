package in.swiggy.address.searchLocation.ui.headerButton;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28791a;
    public final /* synthetic */ q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.address.ui.addAddress.b f28792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f28793d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f28794e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function0 f28795f;

    public /* synthetic */ a(q qVar, in.swiggy.address.ui.addAddress.b bVar, Function0 function0, Function0 function1, Function0 function2, int i2, int i3) {
        this.f28791a = i3;
        this.b = qVar;
        this.f28792c = bVar;
        this.f28793d = function0;
        this.f28794e = function1;
        this.f28795f = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f28791a) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = j.t(1);
                h.e(this.b, this.f28792c, this.f28793d, this.f28794e, this.f28795f, (m) obj, iT);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT2 = j.t(1);
                h.d(this.b, this.f28792c, this.f28793d, this.f28794e, this.f28795f, (m) obj, iT2);
                break;
        }
        return Unit.f87273a;
    }
}
