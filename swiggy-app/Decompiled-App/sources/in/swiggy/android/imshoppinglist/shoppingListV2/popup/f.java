package in.swiggy.android.imshoppinglist.shoppingListV2.popup;

import android.view.View;
import app.rive.runtime.kotlin.core.RiveEvent;
import com.payu.threedsui.constants.UIConstant;
import in.swiggy.android.tejas.commons.feature.referral.model.ReferralMediaCta;
import in.swiggy.android.widget.instamart.item.grid.viewModel.q;
import io.reactivex.internal.schedulers.s;
import io.reactivex.internal.schedulers.t;
import io.reactivex.r;
import java.util.concurrent.ExecutionException;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.m;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53163a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f53164c;

    public f(in.swiggy.android.rive.h hVar, in.swiggy.android.rive.j jVar, RiveEvent riveEvent) {
        this.f53163a = 2;
        this.b = jVar;
        this.f53164c = riveEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = 0;
        switch (this.f53163a) {
            case 0:
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                SaveShoppingListPopup saveShoppingListPopup = (SaveShoppingListPopup) this.b;
                dagger.a aVar = saveShoppingListPopup.Z1;
                if (aVar == null) {
                    Intrinsics.l("resourcesService");
                    throw null;
                }
                in.swiggy.dls.componentkit.snackbar.datamodels.g gVar = new in.swiggy.dls.componentkit.snackbar.datamodels.g((String) this.f53164c, (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.b(((in.swiggy.android.mvvm.services.k) aVar.get()).f(in.swiggy.android.commonsui.ui.h.ic_close_icon_explicit_signal), new g(ref$ObjectRef, i2)), UIConstant.DOUBLE_CLICK_TIME_INTERVAL, false, (in.swiggy.android.dls.a) null, 82);
                View view = ((in.swiggy.android.imshoppinglist.databinding.e) saveShoppingListPopup.D1()).f10142e;
                view.getClass();
                in.swiggy.dls.componentkit.snackbar.helpers.e eVarE = in.swiggy.dls.componentkit.snackbar.helpers.c.e(view, gVar, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 28);
                ref$ObjectRef.f87429a = eVarE;
                eVarE.c();
                return;
            case 1:
                ReferralMediaCta referralMediaCta = (ReferralMediaCta) this.f53164c;
                referralMediaCta.getType();
                referralMediaCta.getValue();
                return;
            case 2:
                in.swiggy.android.rive.j.a((in.swiggy.android.rive.j) this.b, ((RiveEvent) this.f53164c).getName(), false);
                return;
            case 3:
                in.swiggy.android.widget.instamart.item.dependencies.a aVar2 = ((q) this.b).f74277j;
                in.swiggy.dls.componentkit.snackbar.datamodels.g gVar2 = new in.swiggy.dls.componentkit.snackbar.datamodels.g((String) this.f53164c, (in.swiggy.dls.componentkit.snackbar.datamodels.e) new in.swiggy.dls.componentkit.snackbar.datamodels.b(aVar2.f74130h.f(in.swiggy.dls.componentkit.f.dls_ck_error_filled), null), (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, 1500L, false, (in.swiggy.android.dls.a) null, 84);
                in.swiggy.android.listingkit.handlers.c cVarA = aVar2.a();
                if (cVarA != null) {
                    cVarA.h(gVar2);
                    return;
                }
                return;
            case 4:
                io.reactivex.internal.operators.flowable.g gVar3 = (io.reactivex.internal.operators.flowable.g) this.f53164c;
                r rVar = gVar3.f86599d;
                try {
                    gVar3.f86597a.onError((Throwable) this.b);
                    return;
                } finally {
                    rVar.dispose();
                }
            case 5:
                ((s) this.b).f86844d = true;
                ((t) this.f53164c).f86845a.remove((s) this.b);
                return;
            default:
                com.google.common.util.concurrent.j jVar = (com.google.common.util.concurrent.j) this.b;
                boolean zIsCancelled = jVar.isCancelled();
                m mVar = (m) this.f53164c;
                if (zIsCancelled) {
                    mVar.b(null);
                    return;
                }
                try {
                    kotlin.k kVar = Result.b;
                    mVar.resumeWith(com.facebook.appevents.f.F(jVar));
                    return;
                } catch (ExecutionException e2) {
                    kotlin.k kVar2 = Result.b;
                    Throwable cause = e2.getCause();
                    cause.getClass();
                    mVar.resumeWith(new Result.Failure(cause));
                    return;
                }
        }
    }

    public /* synthetic */ f(int i2, Object obj, Object obj2) {
        this.f53163a = i2;
        this.b = obj;
        this.f53164c = obj2;
    }

    public /* synthetic */ f(Object obj, Object obj2, boolean z, int i2) {
        this.f53163a = i2;
        this.f53164c = obj;
        this.b = obj2;
    }
}
