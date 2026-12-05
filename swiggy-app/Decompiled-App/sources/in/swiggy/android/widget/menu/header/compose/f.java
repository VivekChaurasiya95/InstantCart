package in.swiggy.android.widget.menu.header.compose;

import in.swiggy.android.widget.menu.header.compose.kit.m1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75402a;
    public final /* synthetic */ m1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f75403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f75404d;

    public /* synthetic */ f(m1 m1Var, Function0 function0, int i2, int i3) {
        this.f75402a = i3;
        this.b = m1Var;
        this.f75403c = function0;
        this.f75404d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f75402a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                h0.i(this.b, this.f75403c, mVar, androidx.compose.runtime.j.t(this.f75404d | 1));
                break;
            case 1:
                h0.i(this.b, this.f75403c, mVar, androidx.compose.runtime.j.t(this.f75404d | 1));
                break;
            case 2:
                h0.t(this.b, this.f75403c, mVar, androidx.compose.runtime.j.t(this.f75404d | 1));
                break;
            default:
                h0.t(this.b, this.f75403c, mVar, androidx.compose.runtime.j.t(this.f75404d | 1));
                break;
        }
        return Unit.f87273a;
    }
}
