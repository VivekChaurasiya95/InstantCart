package in.swiggy.android.widget.grid.open.item.v4.compose.factory;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dagger.o0;
import in.swiggy.android.widget.compose.kit.b2;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.imCart.y f72502a;
    public final in.swiggy.android.imCart.u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b2 f72503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f72504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final javax.inject.a f72505e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.analytics.a f72506f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f72507g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final IFeatureFlags f72508h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SharedPreferences f72509i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final t f72510j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commonsui.exoplayerpool.c f72511k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.exoplayer.b f72512l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final SharedPreferences f72513m;
    public final in.swiggy.android.imCart.listeners.j n;
    public final Lazy o;
    public final Lazy p;

    public c0(in.swiggy.android.imCart.y yVar, in.swiggy.android.imCart.u uVar, b2 b2Var, in.swiggy.android.analytics.interfaces.a aVar, o0 o0Var, in.swiggy.android.widget.instamart.item.kit.analytics.a aVar2, String str, IFeatureFlags iFeatureFlags, SharedPreferences sharedPreferences, SharedPreferences sharedPreferences2, t tVar, in.swiggy.android.commonsui.exoplayerpool.c cVar, in.swiggy.android.exoplayer.b bVar) {
        yVar.getClass();
        uVar.getClass();
        b2Var.getClass();
        aVar.getClass();
        o0Var.getClass();
        aVar2.getClass();
        str.getClass();
        iFeatureFlags.getClass();
        sharedPreferences.getClass();
        sharedPreferences2.getClass();
        cVar.getClass();
        bVar.getClass();
        this.f72502a = yVar;
        this.b = uVar;
        this.f72503c = b2Var;
        this.f72504d = aVar;
        this.f72505e = o0Var;
        this.f72506f = aVar2;
        this.f72507g = str;
        this.f72508h = iFeatureFlags;
        this.f72509i = sharedPreferences2;
        this.f72510j = tVar;
        this.f72511k = cVar;
        this.f72512l = bVar;
        this.f72513m = sharedPreferences;
        this.n = new in.swiggy.android.imCart.listeners.j(yVar, null, sharedPreferences);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final int i2 = 0;
        this.o = LazyKt.lazy(lazyThreadSafetyMode, new Function0(this) { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.factory.b0
            public final /* synthetic */ c0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                c0 c0Var = this.b;
                switch (i3) {
                    case 0:
                        IFeatureFlags iFeatureFlags2 = c0Var.f72508h;
                        return Boolean.valueOf(in.swiggy.android.orderdetails.utils.b.H(iFeatureFlags2) || in.swiggy.android.orderdetails.utils.b.I(iFeatureFlags2));
                    default:
                        IFeatureFlags iFeatureFlags3 = c0Var.f72508h;
                        return com.airbnb.lottie.compose.a.i("true", iFeatureFlags3 != null ? iFeatureFlags3.getValue("android_im_auto_add_to_cart_enabled") : null, false);
                }
            }
        });
        final int i3 = 1;
        this.p = LazyKt.lazy(lazyThreadSafetyMode, new Function0(this) { // from class: in.swiggy.android.widget.grid.open.item.v4.compose.factory.b0
            public final /* synthetic */ c0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                c0 c0Var = this.b;
                switch (i4) {
                    case 0:
                        IFeatureFlags iFeatureFlags2 = c0Var.f72508h;
                        return Boolean.valueOf(in.swiggy.android.orderdetails.utils.b.H(iFeatureFlags2) || in.swiggy.android.orderdetails.utils.b.I(iFeatureFlags2));
                    default:
                        IFeatureFlags iFeatureFlags3 = c0Var.f72508h;
                        return com.airbnb.lottie.compose.a.i("true", iFeatureFlags3 != null ? iFeatureFlags3.getValue("android_im_auto_add_to_cart_enabled") : null, false);
                }
            }
        });
    }
}
