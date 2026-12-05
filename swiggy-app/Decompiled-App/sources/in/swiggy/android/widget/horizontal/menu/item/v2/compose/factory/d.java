package in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.dish.compose.kit.q;
import in.swiggy.android.widget.grid.dish.first.compose.b0;
import io.reactivex.internal.operators.flowable.a0;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.Optional;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.constraintlayout.core.motion.utils.f f73257a;
    public final com.airbnb.lottie.network.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f73258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.google.net.cronet.okhttptransport.b f73259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f73260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.dineout.entityTile.ui.f f73261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IFeatureFlags f73262g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Optional f73263h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Optional f73264i;

    public d(androidx.constraintlayout.core.motion.utils.f fVar, com.airbnb.lottie.network.f fVar2, a aVar, com.google.net.cronet.okhttptransport.b bVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.mxn.feature.dineout.entityTile.ui.f fVar3, IFeatureFlags iFeatureFlags, Optional optional, Optional optional2) {
        aVar2.getClass();
        iFeatureFlags.getClass();
        optional.getClass();
        optional2.getClass();
        this.f73257a = fVar;
        this.b = fVar2;
        this.f73258c = aVar;
        this.f73259d = bVar;
        this.f73260e = aVar2;
        this.f73261f = fVar3;
        this.f73262g = iFeatureFlags;
        this.f73263h = optional;
        this.f73264i = optional2;
    }

    public final h0 a(k kVar) {
        k kVarN = in.swiggy.android.swiggylynx.utils.f.N(kVar);
        String str = kVar.b.adTrackingID;
        final int i2 = 0;
        final int i3 = 1;
        k kVarA = k.a(kVarN, null, null, null, (!com.airbnb.lottie.compose.a.C(this.f73262g, "fmp_rdg_collection_ads", false) || str == null || StringsKt.T(str)) ? false : true, 98303);
        Restaurant restaurant = kVarA.b;
        in.swiggy.android.listingkit.handlers.a aVar = kVarA.p;
        if (aVar == null) {
            aVar = (in.swiggy.android.listingkit.handlers.a) this.f73264i.orElse(null);
        }
        Optional optionalOfNullable = Optional.ofNullable(aVar);
        optionalOfNullable.getClass();
        androidx.constraintlayout.core.motion.utils.f fVar = this.f73257a;
        com.airbnb.lottie.network.f fVar2 = this.b;
        f fVar3 = new f(kVarA, fVar, fVar2, this.f73258c, this.f73259d, this.f73260e, this.f73261f, this.f73263h, optionalOfNullable);
        if (!fVar3.n && fVar3.f73276l == null && fVar3.f73277m == null) {
            String str2 = kVarA.f73292a.getMenuItem().mId;
            str2.getClass();
            HorizontalMenuItemV2ComposeViewModel$init$1 horizontalMenuItemV2ComposeViewModel$init$1 = new HorizontalMenuItemV2ComposeViewModel$init$1(0, fVar3, f.class, "onMenuItemChanged", "onMenuItemChanged()V", 0);
            final b0 b0Var = new b0(9);
            a0 a0VarI = fVar2.p(restaurant).subscribeMenuItemChanged(str2).i(io.reactivex.android.schedulers.b.a());
            final c cVar = new c(0, horizontalMenuItemV2ComposeViewModel$init$1);
            final int i4 = 2;
            io.reactivex.functions.b bVar = new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.b
                @Override // io.reactivex.functions.b
                public final void accept(Object obj) {
                    int i5 = i4;
                    Function1 function1 = cVar;
                    switch (i5) {
                        case 0:
                            ((c) function1).invoke(obj);
                            break;
                        case 1:
                            ((b0) function1).invoke(obj);
                            break;
                        case 2:
                            ((c) function1).invoke(obj);
                            break;
                        default:
                            ((b0) function1).invoke(obj);
                            break;
                    }
                }
            };
            final int i5 = 3;
            fVar3.f73276l = (LambdaSubscriber) a0VarI.l(bVar, new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.b
                @Override // io.reactivex.functions.b
                public final void accept(Object obj) {
                    int i6 = i5;
                    Function1 function1 = b0Var;
                    switch (i6) {
                        case 0:
                            ((c) function1).invoke(obj);
                            break;
                        case 1:
                            ((b0) function1).invoke(obj);
                            break;
                        case 2:
                            ((c) function1).invoke(obj);
                            break;
                        default:
                            ((b0) function1).invoke(obj);
                            break;
                    }
                }
            });
            e eVar = new e(fVar3);
            final b0 b0Var2 = new b0(10);
            a0 a0VarI2 = fVar2.p(restaurant).subscribeToCartItemChanged().i(io.reactivex.android.schedulers.b.a());
            final c cVar2 = new c(1, eVar);
            fVar3.f73277m = (LambdaSubscriber) a0VarI2.l(new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.b
                @Override // io.reactivex.functions.b
                public final void accept(Object obj) {
                    int i6 = i2;
                    Function1 function1 = cVar2;
                    switch (i6) {
                        case 0:
                            ((c) function1).invoke(obj);
                            break;
                        case 1:
                            ((b0) function1).invoke(obj);
                            break;
                        case 2:
                            ((c) function1).invoke(obj);
                            break;
                        default:
                            ((b0) function1).invoke(obj);
                            break;
                    }
                }
            }, new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.b
                @Override // io.reactivex.functions.b
                public final void accept(Object obj) {
                    int i6 = i3;
                    Function1 function1 = b0Var2;
                    switch (i6) {
                        case 0:
                            ((c) function1).invoke(obj);
                            break;
                        case 1:
                            ((b0) function1).invoke(obj);
                            break;
                        case 2:
                            ((c) function1).invoke(obj);
                            break;
                        default:
                            ((b0) function1).invoke(obj);
                            break;
                    }
                }
            });
        }
        return new h0(fVar3.f73275k, new DefaultHorizontalMenuItemV2ChildSlotFactory$create$1(1, fVar3, f.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new q(17), new DefaultHorizontalMenuItemV2ChildSlotFactory$create$3(0, fVar3, f.class, "release", "release()V", 0));
    }
}
