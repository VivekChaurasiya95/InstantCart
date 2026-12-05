package in.swiggy.android.instamart.discovery.landing.compose.screen;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class k0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53772a = 0;
    public final /* synthetic */ in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f53773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f53774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f53775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f53776f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f53777g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f53778h;

    public /* synthetic */ k0(in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar, Function0 function0, Function0 function1, Function1 function2, Function1 function3, long j2, int i2) {
        this.b = aVar;
        this.f53773c = function0;
        this.f53778h = function1;
        this.f53774d = function2;
        this.f53775e = function3;
        this.f53776f = j2;
        this.f53777g = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f53772a) {
            case 0:
                ((Integer) obj2).intValue();
                v0.a(this.b, this.f53773c, (Function0) this.f53778h, this.f53774d, this.f53775e, this.f53776f, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f53777g | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                v0.j(this.b, this.f53773c, this.f53774d, this.f53775e, this.f53776f, (androidx.compose.ui.q) this.f53778h, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f53777g | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ k0(in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar, Function0 function0, Function1 function1, Function1 function2, long j2, androidx.compose.ui.q qVar, int i2) {
        this.b = aVar;
        this.f53773c = function0;
        this.f53774d = function1;
        this.f53775e = function2;
        this.f53776f = j2;
        this.f53778h = qVar;
        this.f53777g = i2;
    }
}
