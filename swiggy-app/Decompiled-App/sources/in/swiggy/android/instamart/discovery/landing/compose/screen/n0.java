package in.swiggy.android.instamart.discovery.landing.compose.screen;

import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class n0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53804a = 0;
    public final /* synthetic */ androidx.compose.ui.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f53805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f53806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f53807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f53808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f53809g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.f f53810h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f53811i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f53812j;

    public /* synthetic */ n0(in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a aVar, Function0 function0, Function1 function1, Function1 function2, androidx.compose.ui.q qVar, Function0 function3, Function0 function4, int i2, int i3) {
        this.f53807e = aVar;
        this.f53808f = function0;
        this.f53811i = function1;
        this.f53812j = function2;
        this.b = qVar;
        this.f53809g = function3;
        this.f53810h = function4;
        this.f53805c = i2;
        this.f53806d = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f53804a) {
            case 0:
                ((Integer) obj2).getClass();
                v0.d((in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a) this.f53807e, (Function0) this.f53808f, (Function1) this.f53811i, (Function1) this.f53812j, this.b, (Function0) this.f53809g, (Function0) this.f53810h, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f53805c | 1), this.f53806d);
                break;
            default:
                ((Integer) obj2).getClass();
                com.google.android.gms.ads.y.f((List) this.f53807e, (in.swiggy.android.widget.compose.factory.a) this.f53808f, this.b, (androidx.compose.foundation.lazy.d0) this.f53809g, (Function2) this.f53810h, (androidx.compose.foundation.layout.a2) this.f53811i, (Set) this.f53812j, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f53805c | 1), this.f53806d);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ n0(List list, in.swiggy.android.widget.compose.factory.a aVar, androidx.compose.ui.q qVar, androidx.compose.foundation.lazy.d0 d0Var, Function2 function2, androidx.compose.foundation.layout.a2 a2Var, Set set, int i2, int i3) {
        this.f53807e = list;
        this.f53808f = aVar;
        this.b = qVar;
        this.f53809g = d0Var;
        this.f53810h = function2;
        this.f53811i = a2Var;
        this.f53812j = set;
        this.f53805c = i2;
        this.f53806d = i3;
    }
}
