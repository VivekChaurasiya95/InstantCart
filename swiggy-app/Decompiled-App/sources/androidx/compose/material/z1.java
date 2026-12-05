package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class z1 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6105a = 0;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f6106c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6107d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f6108e;

    public /* synthetic */ z1(long j2, Function0 function0, boolean z, int i2) {
        this.b = j2;
        this.f6107d = function0;
        this.f6106c = z;
        this.f6108e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f6105a) {
            case 0:
                Function0 function0 = (Function0) this.f6107d;
                ((Integer) obj2).intValue();
                f0.k(androidx.compose.runtime.j.t(this.f6108e | 1), this.b, (androidx.compose.runtime.m) obj, function0, this.f6106c);
                break;
            case 1:
                Function0 function1 = (Function0) this.f6107d;
                ((Integer) obj2).intValue();
                in.swiggy.android.widget.menu.header.compose.h0.m(androidx.compose.runtime.j.t(this.f6108e | 1), this.b, (androidx.compose.runtime.m) obj, function1, this.f6106c);
                break;
            default:
                ((Integer) obj2).intValue();
                in.swiggy.android.instamart.discovery.landing.compose.screen.d0.a(this.f6106c, (androidx.compose.runtime.y2) this.f6107d, this.b, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f6108e | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ z1(long j2, boolean z, Function0 function0, int i2) {
        this.b = j2;
        this.f6106c = z;
        this.f6107d = function0;
        this.f6108e = i2;
    }

    public /* synthetic */ z1(boolean z, androidx.compose.runtime.y2 y2Var, long j2, int i2) {
        this.f6106c = z;
        this.f6107d = y2Var;
        this.b = j2;
        this.f6108e = i2;
    }
}
