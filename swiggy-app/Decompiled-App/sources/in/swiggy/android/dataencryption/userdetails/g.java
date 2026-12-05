package in.swiggy.android.dataencryption.userdetails;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.oldapi.network.responses.m0;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ k[] f41400k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f41401a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f41402c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f41403d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f41404e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f41405f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.datastore.b f41406g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f41407h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f41408i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d f41409j;

    static {
        PropertyReference2Impl propertyReference2Impl = new PropertyReference2Impl(g.class, "userInfoDataStore", "getUserInfoDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;");
        q.f87457a.getClass();
        f41400k = new k[]{propertyReference2Impl};
    }

    public g(dagger.a aVar, dagger.a aVar2, dagger.a aVar3, dagger.a aVar4) {
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        this.f41401a = aVar;
        this.b = aVar2;
        this.f41402c = aVar3;
        final int i2 = 0;
        this.f41403d = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dataencryption.userdetails.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                g gVar = this.b;
                switch (i3) {
                    case 0:
                        return (in.swiggy.android.repositories.interfaces.a) gVar.f41401a.get();
                    case 1:
                        return (Context) gVar.b.get();
                    case 2:
                        return (IFeatureFlags) gVar.f41402c.get();
                    default:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) gVar.f41405f.getF87262a(), "enable_user_data_encrption", false);
                }
            }
        });
        final int i3 = 1;
        this.f41404e = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dataencryption.userdetails.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                g gVar = this.b;
                switch (i4) {
                    case 0:
                        return (in.swiggy.android.repositories.interfaces.a) gVar.f41401a.get();
                    case 1:
                        return (Context) gVar.b.get();
                    case 2:
                        return (IFeatureFlags) gVar.f41402c.get();
                    default:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) gVar.f41405f.getF87262a(), "enable_user_data_encrption", false);
                }
            }
        });
        final int i4 = 2;
        this.f41405f = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dataencryption.userdetails.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                g gVar = this.b;
                switch (i5) {
                    case 0:
                        return (in.swiggy.android.repositories.interfaces.a) gVar.f41401a.get();
                    case 1:
                        return (Context) gVar.b.get();
                    case 2:
                        return (IFeatureFlags) gVar.f41402c.get();
                    default:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) gVar.f41405f.getF87262a(), "enable_user_data_encrption", false);
                }
            }
        });
        this.f41406g = androidx.datastore.a.a(new e(aVar4));
        final int i5 = 3;
        this.f41407h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dataencryption.userdetails.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                g gVar = this.b;
                switch (i6) {
                    case 0:
                        return (in.swiggy.android.repositories.interfaces.a) gVar.f41401a.get();
                    case 1:
                        return (Context) gVar.b.get();
                    case 2:
                        return (IFeatureFlags) gVar.f41402c.get();
                    default:
                        return com.airbnb.lottie.compose.a.h((IFeatureFlags) gVar.f41405f.getF87262a(), "enable_user_data_encrption", false);
                }
            }
        });
        Lazy lazy = LazyKt.lazy(new in.swiggy.android.commons.utils.q(15));
        this.f41408i = lazy;
        if (h()) {
            n.w((d0) lazy.getF87262a(), null, null, new UserDetailsUseCase$1(this, null), 3);
        }
        LogInstrumentation.d("UserDetailsUseCase", "Is enabled:" + h());
    }

    public static final androidx.datastore.core.f a(g gVar, Context context) {
        return (androidx.datastore.core.f) gVar.f41406g.getValue(context, f41400k[0]);
    }

    public final boolean b() {
        if (!h()) {
            return false;
        }
        d dVarG = this.f41409j;
        if (dVarG == null) {
            dVarG = g();
        }
        String strB = dVarG.b();
        if (strB != null && strB.length() != 0) {
            return true;
        }
        String strC = dVarG.c();
        if (strC != null && strC.length() != 0) {
            return true;
        }
        String strD = dVarG.d();
        return (strD == null || strD.length() == 0) ? false : true;
    }

    public final in.swiggy.android.repositories.interfaces.a c() {
        return (in.swiggy.android.repositories.interfaces.a) this.f41403d.getF87262a();
    }

    public final String d() {
        String strB;
        if (!h()) {
            String strW = ((in.swiggy.android.repositories.saveablecontexts.f) c()).w();
            return strW == null ? "" : strW;
        }
        d dVar = this.f41409j;
        if (dVar != null && (strB = dVar.b()) != null) {
            return strB;
        }
        String strB2 = g().b();
        return strB2 == null ? "" : strB2;
    }

    public final String e() {
        String strC;
        if (!h()) {
            String strB = ((in.swiggy.android.repositories.saveablecontexts.f) c()).B();
            return strB == null ? "" : strB;
        }
        d dVar = this.f41409j;
        if (dVar != null && (strC = dVar.c()) != null) {
            return strC;
        }
        String strC2 = g().c();
        return strC2 == null ? "" : strC2;
    }

    public final String f() {
        String strD;
        if (!h()) {
            String strD2 = ((in.swiggy.android.repositories.saveablecontexts.f) c()).D();
            return strD2 == null ? "" : strD2;
        }
        d dVar = this.f41409j;
        if (dVar != null && (strD = dVar.d()) != null) {
            return strD;
        }
        String strD3 = g().d();
        return strD3 == null ? "" : strD3;
    }

    public final d g() {
        return (d) n.z(EmptyCoroutineContext.f87364a, new UserDetailsUseCase$invokeFallbackUserDetails$1(this, null));
    }

    public final boolean h() {
        return ((Boolean) this.f41407h.getF87262a()).booleanValue();
    }

    public final void i(String str) {
        if (h()) {
            d dVar = this.f41409j;
            n.w((d0) this.f41408i.getF87262a(), null, null, new UserDetailsUseCase$updatePhoneNumber$1(dVar != null ? d.a(dVar, str) : null, this, null), 3);
        }
        ((in.swiggy.android.repositories.saveablecontexts.f) c()).i0(str);
    }

    public final void j(m0 m0Var) {
        if (h()) {
            n.w((d0) this.f41408i.getF87262a(), null, null, new UserDetailsUseCase$updateUserDetails$1(this, m0Var, null), 3);
        }
    }
}
