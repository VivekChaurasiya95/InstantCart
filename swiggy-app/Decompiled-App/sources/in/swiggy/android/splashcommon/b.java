package in.swiggy.android.splashcommon;

import com.facebook.appevents.j;
import in.swiggy.android.differentialapps.c;
import in.swiggy.android.splashcommon.models.e;
import in.swiggy.android.tejas.feature.listing.v;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f64510a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f64511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f64512d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f64513e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f64514f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f64515g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f64516h;

    public b(dagger.a aVar) {
        aVar.getClass();
        this.f64510a = aVar;
        this.f64511c = new t();
        final int i2 = 0;
        this.f64513e = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.splashcommon.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                b bVar = this.b;
                switch (i3) {
                    case 0:
                        dagger.a aVar2 = bVar.f64510a;
                        String value = ((c) ((in.swiggy.android.differentialapps.b) aVar2.get())).b.getValue("enable_splash_revamp");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(j.O(value, false) ? e.a(((c) ((in.swiggy.android.differentialapps.b) aVar2.get())).b()).a() : false);
                    case 1:
                        ((in.swiggy.android.differentialapps.b) bVar.f64510a.get()).getClass();
                        return Boolean.FALSE;
                    default:
                        return Boolean.valueOf(in.swiggy.android.perfmetrics.utils.b.f62146a.a(((c) ((in.swiggy.android.differentialapps.b) bVar.f64510a.get())).b));
                }
            }
        });
        final int i3 = 1;
        this.f64515g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.splashcommon.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                b bVar = this.b;
                switch (i4) {
                    case 0:
                        dagger.a aVar2 = bVar.f64510a;
                        String value = ((c) ((in.swiggy.android.differentialapps.b) aVar2.get())).b.getValue("enable_splash_revamp");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(j.O(value, false) ? e.a(((c) ((in.swiggy.android.differentialapps.b) aVar2.get())).b()).a() : false);
                    case 1:
                        ((in.swiggy.android.differentialapps.b) bVar.f64510a.get()).getClass();
                        return Boolean.FALSE;
                    default:
                        return Boolean.valueOf(in.swiggy.android.perfmetrics.utils.b.f62146a.a(((c) ((in.swiggy.android.differentialapps.b) bVar.f64510a.get())).b));
                }
            }
        });
        final int i4 = 2;
        this.f64516h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.splashcommon.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                b bVar = this.b;
                switch (i5) {
                    case 0:
                        dagger.a aVar2 = bVar.f64510a;
                        String value = ((c) ((in.swiggy.android.differentialapps.b) aVar2.get())).b.getValue("enable_splash_revamp");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(j.O(value, false) ? e.a(((c) ((in.swiggy.android.differentialapps.b) aVar2.get())).b()).a() : false);
                    case 1:
                        ((in.swiggy.android.differentialapps.b) bVar.f64510a.get()).getClass();
                        return Boolean.FALSE;
                    default:
                        return Boolean.valueOf(in.swiggy.android.perfmetrics.utils.b.f62146a.a(((c) ((in.swiggy.android.differentialapps.b) bVar.f64510a.get())).b));
                }
            }
        });
    }

    public final boolean a() {
        return ((Boolean) this.f64516h.getF87262a()).booleanValue();
    }

    public final boolean b() {
        return ((Boolean) this.f64515g.getF87262a()).booleanValue();
    }

    public final boolean c() {
        return ((Boolean) this.f64513e.getF87262a()).booleanValue();
    }

    public final void d(boolean z) {
        boolean z2 = this.f64514f;
        this.f64514f = z;
        if (!z2 || z) {
            return;
        }
        this.f64511c.W(Unit.f87273a);
    }
}
