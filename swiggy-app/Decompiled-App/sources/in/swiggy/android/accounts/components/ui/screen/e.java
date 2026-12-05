package in.swiggy.android.accounts.components.ui.screen;

import in.swiggy.android.widget.menu.header.compose.h0;
import in.swiggy.android.widget.rig.compose.t0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29503a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f29504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f29505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f29506e;

    public /* synthetic */ e(String str, int i2, Function0 function0, int i3) {
        this.f29503a = 1;
        this.b = str;
        this.f29504c = i2;
        this.f29505d = function0;
        this.f29506e = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f29503a;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                v.g(this.f29504c, androidx.compose.runtime.j.t(this.f29506e | 1), mVar, this.b, this.f29505d);
                break;
            case 1:
                h0.H(this.f29504c, androidx.compose.runtime.j.t(this.f29506e | 1), mVar, this.b, this.f29505d);
                break;
            default:
                t0.e(this.f29504c, androidx.compose.runtime.j.t(this.f29506e | 1), mVar, this.b, this.f29505d);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ e(int i2, String str, Function0 function0, int i3, int i4) {
        this.f29503a = i4;
        this.f29504c = i2;
        this.b = str;
        this.f29505d = function0;
        this.f29506e = i3;
    }
}
