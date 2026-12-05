package in.swiggy.android.imCart.crouton;

import androidx.concurrent.futures.q;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.discovery.usecases.b0;
import in.swiggy.android.discovery.usecases.d1;
import in.swiggy.android.discovery.usecases.e1;
import in.swiggy.android.feature.search.n;
import in.swiggy.android.imCart.crouton.p002enum.Transition;
import in.swiggy.android.imCart.y;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastInfo;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.o0;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements in.swiggy.android.imCart.listeners.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f52104a;
    public final in.swiggy.android.commonsui.utils.dls.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.a f52105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IFeatureFlags f52106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f52107e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.k f52108f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.a f52109g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f52110h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f52111i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function0 f52112j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final d1 f52113k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f52114l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableInt f52115m;
    public final ObservableInt n;
    public final l o;
    public final Lazy p;
    public final Lazy q;
    public final d r;
    public final c s;
    public final b t;

    /* JADX WARN: Type inference failed for: r0v13, types: [in.swiggy.android.imCart.crouton.d] */
    public f(y yVar, in.swiggy.android.commonsui.utils.dls.g gVar, in.swiggy.android.commonsui.utils.dls.a aVar, IFeatureFlags iFeatureFlags, String str, in.swiggy.android.instamart.repository.k kVar, in.swiggy.android.instamart.repository.a aVar2, in.swiggy.android.analytics.interfaces.a aVar3, in.swiggy.android.instamart.repository.i iVar, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.commonsui.view.fonts.d dVar, boolean z, n nVar, d1 d1Var, d1 d1Var2, b0 b0Var, e1 e1Var) throws JSONException {
        yVar.getClass();
        iFeatureFlags.getClass();
        kVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        kVar2.getClass();
        dVar.getClass();
        this.f52104a = yVar;
        this.b = gVar;
        this.f52105c = aVar;
        this.f52106d = iFeatureFlags;
        this.f52107e = str;
        this.f52108f = kVar;
        this.f52109g = aVar2;
        this.f52110h = aVar3;
        this.f52111i = kVar2;
        this.f52112j = nVar;
        this.f52113k = d1Var2;
        final int i2 = 0;
        this.f52114l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imCart.crouton.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                f fVar = this.b;
                switch (i3) {
                    case 0:
                        return com.airbnb.lottie.compose.a.h(fVar.f52106d, "im_cancel_cart_request_on_goto_cart", false);
                    case 1:
                        return new j(fVar.f52111i);
                    case 2:
                        return new h(fVar.f52107e, fVar.f52109g, fVar.b, fVar.f52105c, fVar.f52110h, fVar.f52111i, fVar.f52104a, fVar.f52112j);
                    default:
                        if (((Boolean) fVar.f52114l.getF87262a()).booleanValue()) {
                            fVar.f52104a.K();
                        }
                        fVar.f52113k.invoke();
                        return Unit.f87273a;
                }
            }
        });
        this.f52115m = new ObservableInt(0);
        this.n = new ObservableInt(Transition.DOWN.ordinal());
        this.o = new l(gVar, aVar, aVar3, iVar, e1Var, iFeatureFlags);
        final int i3 = 1;
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imCart.crouton.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                f fVar = this.b;
                switch (i4) {
                    case 0:
                        return com.airbnb.lottie.compose.a.h(fVar.f52106d, "im_cancel_cart_request_on_goto_cart", false);
                    case 1:
                        return new j(fVar.f52111i);
                    case 2:
                        return new h(fVar.f52107e, fVar.f52109g, fVar.b, fVar.f52105c, fVar.f52110h, fVar.f52111i, fVar.f52104a, fVar.f52112j);
                    default:
                        if (((Boolean) fVar.f52114l.getF87262a()).booleanValue()) {
                            fVar.f52104a.K();
                        }
                        fVar.f52113k.invoke();
                        return Unit.f87273a;
                }
            }
        });
        final int i4 = 2;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imCart.crouton.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                f fVar = this.b;
                switch (i5) {
                    case 0:
                        return com.airbnb.lottie.compose.a.h(fVar.f52106d, "im_cancel_cart_request_on_goto_cart", false);
                    case 1:
                        return new j(fVar.f52111i);
                    case 2:
                        return new h(fVar.f52107e, fVar.f52109g, fVar.b, fVar.f52105c, fVar.f52110h, fVar.f52111i, fVar.f52104a, fVar.f52112j);
                    default:
                        if (((Boolean) fVar.f52114l.getF87262a()).booleanValue()) {
                            fVar.f52104a.K();
                        }
                        fVar.f52113k.invoke();
                        return Unit.f87273a;
                }
            }
        });
        final int i5 = 3;
        this.r = new Function0(this) { // from class: in.swiggy.android.imCart.crouton.d
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                f fVar = this.b;
                switch (i6) {
                    case 0:
                        return com.airbnb.lottie.compose.a.h(fVar.f52106d, "im_cancel_cart_request_on_goto_cart", false);
                    case 1:
                        return new j(fVar.f52111i);
                    case 2:
                        return new h(fVar.f52107e, fVar.f52109g, fVar.b, fVar.f52105c, fVar.f52110h, fVar.f52111i, fVar.f52104a, fVar.f52112j);
                    default:
                        if (((Boolean) fVar.f52114l.getF87262a()).booleanValue()) {
                            fVar.f52104a.K();
                        }
                        fVar.f52113k.invoke();
                        return Unit.f87273a;
                }
            }
        };
        this.s = new c();
        b bVar = new b(yVar, gVar, aVar, iVar, dVar, aVar3, iFeatureFlags, z, d1Var, str, new in.swiggy.android.food.pmm.g(20), nVar);
        this.t = bVar;
        bVar.b(null);
    }

    public final void a(OfferToastInfo offerToastInfo) {
        if (offerToastInfo == null) {
            return;
        }
        if (offerToastInfo.getType() == OfferToastType.INVALID) {
            l lVar = this.o;
            lVar.f52151h.f(false);
            lVar.n.f(null);
            return;
        }
        if (e.f52103a[offerToastInfo.getType().ordinal()] != 1) {
            q qVarA = kotlinx.coroutines.n.a(o0.f88175a);
            kotlinx.coroutines.n.w(qVarA, null, null, new CartCroutonHandler$updateOfferToastComms$1$1(offerToastInfo, this, qVarA, null), 3);
            return;
        }
        String text = offerToastInfo.getText();
        if (text == null) {
            text = "";
        }
        Lazy lazy = this.p;
        if (((j) lazy.getF87262a()).f52133c.b) {
            return;
        }
        ((j) lazy.getF87262a()).a(text, null, null);
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) throws JSONException {
        iVar.getClass();
        this.t.b(iVar);
    }
}
