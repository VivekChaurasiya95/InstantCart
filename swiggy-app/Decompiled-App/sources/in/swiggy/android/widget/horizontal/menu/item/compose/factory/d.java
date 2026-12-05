package in.swiggy.android.widget.horizontal.menu.item.compose.factory;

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
    public final androidx.constraintlayout.core.motion.utils.f f73126a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f73127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a f73128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f73129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mxn_common.helpers.b f73130f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IFeatureFlags f73131g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Optional f73132h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Optional f73133i;

    public d(androidx.constraintlayout.core.motion.utils.f fVar, a aVar, a aVar2, in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar3, in.swiggy.android.analytics.interfaces.a aVar4, in.swiggy.android.mxn_common.helpers.b bVar, IFeatureFlags iFeatureFlags, Optional optional, Optional optional2) {
        aVar4.getClass();
        iFeatureFlags.getClass();
        optional.getClass();
        optional2.getClass();
        this.f73126a = fVar;
        this.b = aVar;
        this.f73127c = aVar2;
        this.f73128d = aVar3;
        this.f73129e = aVar4;
        this.f73130f = bVar;
        this.f73131g = iFeatureFlags;
        this.f73132h = optional;
        this.f73133i = optional2;
    }

    public final h0 a(j jVar) {
        j jVarL = com.bumptech.glide.f.L(jVar);
        String str = jVar.b.adTrackingID;
        final int i2 = 0;
        final int i3 = 1;
        j jVarA = j.a(jVarL, null, null, null, (!com.airbnb.lottie.compose.a.C(this.f73131g, "fmp_rdg_collection_ads", false) || str == null || StringsKt.T(str)) ? false : true, 98303);
        in.swiggy.android.listingkit.handlers.a aVar = jVarA.p;
        if (aVar == null) {
            aVar = (in.swiggy.android.listingkit.handlers.a) this.f73133i.orElse(null);
        }
        Optional optionalOfNullable = Optional.ofNullable(aVar);
        optionalOfNullable.getClass();
        androidx.constraintlayout.core.motion.utils.f fVar = this.f73126a;
        a aVar2 = this.b;
        e eVar = new e(jVarA, fVar, aVar2, this.f73127c, this.f73128d, this.f73129e, this.f73130f, this.f73132h, optionalOfNullable);
        if (!eVar.f73145m && eVar.f73144l == null) {
            Restaurant restaurant = jVarA.b;
            String str2 = jVarA.f73160a.getMenuItem().mId;
            str2.getClass();
            HorizontalMenuItemComposeViewModel$init$1 horizontalMenuItemComposeViewModel$init$1 = new HorizontalMenuItemComposeViewModel$init$1(0, eVar, e.class, "onMenuItemChanged", "onMenuItemChanged()V", 0);
            final b0 b0Var = new b0(8);
            a0 a0VarI = aVar2.d(restaurant).subscribeMenuItemChanged(str2).i(io.reactivex.android.schedulers.b.a());
            final b bVar = new b(horizontalMenuItemComposeViewModel$init$1);
            eVar.f73144l = (LambdaSubscriber) a0VarI.l(new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.horizontal.menu.item.compose.factory.c
                @Override // io.reactivex.functions.b
                public final void accept(Object obj) {
                    int i4 = i2;
                    Function1 function1 = bVar;
                    switch (i4) {
                        case 0:
                            ((b) function1).invoke(obj);
                            break;
                        default:
                            ((b0) function1).invoke(obj);
                            break;
                    }
                }
            }, new io.reactivex.functions.b() { // from class: in.swiggy.android.widget.horizontal.menu.item.compose.factory.c
                @Override // io.reactivex.functions.b
                public final void accept(Object obj) {
                    int i4 = i3;
                    Function1 function1 = b0Var;
                    switch (i4) {
                        case 0:
                            ((b) function1).invoke(obj);
                            break;
                        default:
                            ((b0) function1).invoke(obj);
                            break;
                    }
                }
            });
        }
        return new h0(eVar.f73143k, new DefaultHorizontalMenuItemChildSlotFactory$create$1(1, eVar, e.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0), new q(16), new DefaultHorizontalMenuItemChildSlotFactory$create$3(0, eVar, e.class, "release", "release()V", 0));
    }
}
