package in.swiggy.android.discovery.contextualtrigger.triggers;

import android.animation.ValueAnimator;
import in.swiggy.android.imCart.y;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f41743a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y f41744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f41745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f41746e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f41747f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p0 f41748g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f41749h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f41750i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ValueAnimator f41751j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f41752k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f41753l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f41754m;
    public final Lazy n;

    public k(d0 d0Var, dagger.a aVar, y yVar, in.swiggy.android.mvvm.services.k kVar, p0 p0Var, int i2) {
        p0Var = (i2 & 64) != 0 ? kotlinx.coroutines.flow.i.a(FloatyOffsetBlockReason.None) : p0Var;
        final int i3 = 0;
        final int i4 = 1;
        boolean z = (i2 & 128) == 0;
        d0Var.getClass();
        yVar.getClass();
        kVar.getClass();
        p0Var.getClass();
        this.f41743a = d0Var;
        this.b = aVar;
        this.f41744c = yVar;
        this.f41745d = kVar;
        this.f41746e = 60L;
        this.f41747f = 200L;
        this.f41748g = p0Var;
        this.f41749h = z;
        this.f41753l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.contextualtrigger.triggers.h
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN;
                int i5 = i3;
                k kVar2 = this.b;
                switch (i5) {
                    case 0:
                        iN = kVar2.f41745d.n(in.swiggy.android.commonsui.ui.g.dimen_20dp);
                        break;
                    case 1:
                        iN = kVar2.f41745d.n(in.swiggy.android.commonsui.ui.g.dimen_20dp);
                        break;
                    default:
                        iN = kVar2.f41745d.n(in.swiggy.android.commonsui.ui.g.dimen_22dp);
                        break;
                }
                return Integer.valueOf(-iN);
            }
        });
        this.f41754m = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.contextualtrigger.triggers.h
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN;
                int i5 = i4;
                k kVar2 = this.b;
                switch (i5) {
                    case 0:
                        iN = kVar2.f41745d.n(in.swiggy.android.commonsui.ui.g.dimen_20dp);
                        break;
                    case 1:
                        iN = kVar2.f41745d.n(in.swiggy.android.commonsui.ui.g.dimen_20dp);
                        break;
                    default:
                        iN = kVar2.f41745d.n(in.swiggy.android.commonsui.ui.g.dimen_22dp);
                        break;
                }
                return Integer.valueOf(-iN);
            }
        });
        final int i5 = 2;
        this.n = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.discovery.contextualtrigger.triggers.h
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN;
                int i6 = i5;
                k kVar2 = this.b;
                switch (i6) {
                    case 0:
                        iN = kVar2.f41745d.n(in.swiggy.android.commonsui.ui.g.dimen_20dp);
                        break;
                    case 1:
                        iN = kVar2.f41745d.n(in.swiggy.android.commonsui.ui.g.dimen_20dp);
                        break;
                    default:
                        iN = kVar2.f41745d.n(in.swiggy.android.commonsui.ui.g.dimen_22dp);
                        break;
                }
                return Integer.valueOf(-iN);
            }
        });
    }

    public static final void a(k kVar, int i2) {
        if (i2 == kVar.f41752k) {
            return;
        }
        d0 d0Var = kVar.f41743a;
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        n.w(d0Var, kotlinx.coroutines.internal.m.f88127a.f87714d, null, new FloatyCartOffsetHandler$animateTo$1(kVar, i2, null), 2);
    }

    public final void b() {
        if (this.f41750i) {
            return;
        }
        this.f41750i = true;
        n.w(this.f41743a, null, null, new FloatyCartOffsetHandler$setup$1(this, null), 3);
    }
}
