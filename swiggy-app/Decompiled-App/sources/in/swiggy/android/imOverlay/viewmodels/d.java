package in.swiggy.android.imOverlay.viewmodels;

import androidx.lifecycle.ViewModelKt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.mndutils.interfaces.p;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52714a;
    public final /* synthetic */ g b;

    public /* synthetic */ d(g gVar, int i2) {
        this.f52714a = i2;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f52714a;
        int i3 = 3;
        int i4 = 1;
        g gVar = this.b;
        switch (i2) {
            case 0:
                n.w(ViewModelKt.getViewModelScope(gVar), null, null, new MiniOverlayViewModel$refreshPage$1(gVar, null), 3);
                return Unit.f87273a;
            case 1:
                n.w(ViewModelKt.getViewModelScope(gVar), null, null, new MiniOverlayViewModel$retryDataHandler$1(gVar, null), 3);
                return Unit.f87273a;
            case 2:
                dagger.a aVar = gVar.f52722i;
                if (aVar != null) {
                    return Boolean.valueOf(!in.swiggy.android.feature.home.bookinghud.f.q((IFeatureFlags) aVar.get()).f69592a);
                }
                Intrinsics.l("featureFlags");
                throw null;
            case 3:
                dagger.a aVar2 = gVar.u;
                if (aVar2 == null) {
                    Intrinsics.l("clickActionNavigationService");
                    throw null;
                }
                Object obj = aVar2.get();
                obj.getClass();
                ((p) obj).q("item-description-instamart", false);
                io.reactivex.disposables.a aVar3 = gVar.D;
                if (aVar3 != null) {
                    aVar3.dispose();
                }
                io.reactivex.disposables.a aVar4 = new io.reactivex.disposables.a();
                gVar.D = aVar4;
                dagger.a aVar5 = gVar.o;
                if (aVar5 != null) {
                    aVar4.b(((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) aVar5.get())).O.i(io.reactivex.schedulers.f.f86927c).p(io.reactivex.android.schedulers.b.a()).k(new a(1, new c(gVar, 0))));
                    return Unit.f87273a;
                }
                Intrinsics.l(LogSubCategory.Action.USER);
                throw null;
            case 4:
                j jVar = gVar.f52717d;
                BusinessLine businessLine = BusinessLine.Instamart;
                in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) gVar.f52719f;
                return j.a(jVar, businessLine, Integer.valueOf(bVar.b.d()), Integer.valueOf(bVar.b.d()), false, false, 994);
            case 5:
                dagger.a aVar6 = gVar.f52722i;
                if (aVar6 == null) {
                    Intrinsics.l("featureFlags");
                    throw null;
                }
                boolean zO = com.facebook.appevents.j.O(((IFeatureFlags) aVar6.get()).getValue("enable_quick_pdp_image_optimization"), false);
                i iVar = gVar.f52718e;
                if (!zO) {
                    return i.c(iVar, in.swiggy.dls.im.componentkit.c.im_ck_placeholder_grey, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                }
                return i.e(iVar, in.swiggy.dls.im.componentkit.c.im_ck_placeholder_grey, false, BucketKey$BucketKeyValue.MODERATE_HIGH, BusinessLine.Instamart);
            case 6:
                in.swiggy.android.viewmodelfactoryutils.error.j jVar2 = new in.swiggy.android.viewmodelfactoryutils.error.j(in.swiggy.android.commonsui.ui.h.connection_error, "", null, new d(gVar, i4), new d(gVar, i3));
                dagger.a aVar7 = gVar.v;
                if (aVar7 != null) {
                    ((dagger.b) aVar7.get()).injectMembers(jVar2);
                    return jVar2;
                }
                Intrinsics.l("instamartErrorVmFactoryMembersInjector");
                throw null;
            default:
                return gVar.x;
        }
    }
}
