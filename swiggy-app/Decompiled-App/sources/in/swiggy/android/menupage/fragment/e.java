package in.swiggy.android.menupage.fragment;

import in.swiggy.android.feature.menuv2.viewmodel.h;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.menupage.viewmodel.s;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56303a;
    public final /* synthetic */ MenuFragmentV4 b;

    public /* synthetic */ e(MenuFragmentV4 menuFragmentV4, int i2) {
        this.f56303a = i2;
        this.b = menuFragmentV4;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f56303a;
        MenuFragmentV4 menuFragmentV4 = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                int i3 = MenuFragmentV4.p2;
                str.getClass();
                in.swiggy.android.commons.utils.contextservice.c cVar = menuFragmentV4.p1;
                if (cVar != null) {
                    ((in.swiggy.android.commons.utils.contextservice.b) cVar).M(MenuFragmentV4.class, str);
                    return Unit.f87273a;
                }
                Intrinsics.l("contextService");
                throw null;
            case 1:
                h hVar = (h) obj;
                int i4 = MenuFragmentV4.p2;
                hVar.getClass();
                if (hVar instanceof h) {
                    CTA cta = hVar.f49596a;
                    if (hVar.a()) {
                        dagger.a aVar = ((s) menuFragmentV4.u1()).i2;
                        if (aVar == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        Object obj2 = aVar.get();
                        obj2.getClass();
                        androidx.camera.core.c.u((k) obj2, cta.getType(), cta.getLink(), new e(menuFragmentV4, 2));
                    } else if (Intrinsics.e(cta.getType(), CTAData.TYPE_REFRESH_MENU_AND_RESET_OFFER_EXPIRY)) {
                        in.swiggy.android.menupage.provider.e eVarC5 = ((s) menuFragmentV4.u1()).c5();
                        eVarC5.f56518c.invoke(null, Boolean.TRUE, eVarC5.Z, "store-selector");
                        eVarC5.Z = "";
                    }
                }
                return Unit.f87273a;
            default:
                int i5 = MenuFragmentV4.p2;
                s sVar = (s) menuFragmentV4.u1();
                sVar.w4(sVar.l4, sVar.f5().getSubSource(), true, true);
                return Unit.f87273a;
        }
    }
}
