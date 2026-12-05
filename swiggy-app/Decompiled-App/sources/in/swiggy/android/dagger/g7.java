package in.swiggy.android.dagger;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final class g7 implements in.swiggy.android.feature.cart.callbacks.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39670a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f39671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f39672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function1 f39673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function1 f39674f;

    public /* synthetic */ g7(String str, Function1 function1, String str2, Function1 function2, Function1 function3, int i2) {
        this.f39670a = i2;
        this.b = str;
        this.f39672d = function1;
        this.f39671c = str2;
        this.f39673e = function2;
        this.f39674f = function3;
    }

    @Override // in.swiggy.android.feature.cart.callbacks.a
    public final void a(in.swiggy.android.feature.cart.clear.c cVar) {
        int i2 = this.f39670a;
        String str = this.f39671c;
        Function1 function1 = this.f39673e;
        switch (i2) {
            case 0:
                ((in.swiggy.android.compose.screen.host.l5) function1).invoke(h7.d(cVar, str));
                break;
            default:
                ((in.swiggy.android.compose.search.cart.f) function1).invoke(aa.a(cVar, str));
                break;
        }
    }

    @Override // in.swiggy.android.feature.cart.callbacks.a
    public final String b() {
        int i2 = this.f39670a;
        return this.b;
    }

    @Override // in.swiggy.android.feature.cart.callbacks.a
    public final void c(in.swiggy.android.feature.cart.clear.c cVar) {
        int i2 = this.f39670a;
        String str = this.f39671c;
        Function1 function1 = this.f39672d;
        switch (i2) {
            case 0:
                ((in.swiggy.android.compose.screen.host.l5) function1).invoke(h7.d(cVar, str));
                break;
            default:
                ((in.swiggy.android.compose.search.cart.f) function1).invoke(aa.a(cVar, str));
                break;
        }
    }

    @Override // in.swiggy.android.feature.cart.callbacks.a
    public final void d(in.swiggy.android.feature.cart.clear.c cVar) {
        int i2 = this.f39670a;
        String str = this.f39671c;
        Function1 function1 = this.f39674f;
        switch (i2) {
            case 0:
                ((in.swiggy.android.compose.screen.host.t7) function1).invoke(h7.d(cVar, str));
                break;
            default:
                ((androidx.navigation.p0) function1).invoke(aa.a(cVar, str));
                break;
        }
    }
}
