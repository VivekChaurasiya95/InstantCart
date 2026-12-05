package in.swiggy.android.accounts.viewmodel;

import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes3.dex */
public final class p0 extends m {
    public final in.swiggy.android.analytics.interfaces.a D3;
    public final Lazy E3;
    public final Lazy F3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(SharedPreferences sharedPreferences, androidx.camera.core.imagecapture.k kVar, dagger.a aVar, in.swiggy.android.accounts.fragmentservices.interfaces.a aVar2, in.swiggy.android.accounts.servicelines.responsehandler.a aVar3, in.swiggy.android.analytics.interfaces.a aVar4, in.swiggy.android.analytics_sdk.a aVar5, in.swiggy.android.commoninterfaces.d dVar, in.swiggy.android.commoninterfaces.l lVar, IFeatureFlags iFeatureFlags, in.swiggy.android.commons.utils.a aVar6, in.swiggy.android.differentialapps.b bVar, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.repositories.interfaces.b bVar2, in.swiggy.android.repositories.nps.service.a aVar7, in.swiggy.android.tejas.apiServices.f fVar, in.swiggy.android.tejas.feature.referral.a aVar8, io.reactivex.processors.a aVar9) {
        super(aVar2, fVar, aVar7, lVar, sharedPreferences, kVar2, aVar6, kVar, aVar8, aVar5, iFeatureFlags, aVar4, aVar3, bVar, aVar, dVar);
        aVar2.getClass();
        fVar.getClass();
        aVar7.getClass();
        lVar.getClass();
        sharedPreferences.getClass();
        kVar2.getClass();
        aVar6.getClass();
        aVar9.getClass();
        aVar5.getClass();
        bVar2.getClass();
        iFeatureFlags.getClass();
        aVar4.getClass();
        aVar3.getClass();
        bVar.getClass();
        aVar.getClass();
        dVar.getClass();
        this.D3 = aVar4;
        this.E3 = LazyKt.lazy(new in.swiggy.android.accounts.instamart.a(1, iFeatureFlags));
        this.F3 = LazyKt.lazy(new o0(this, 0));
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final s C4() {
        int iS = (int) f4().s(in.swiggy.android.accounts.c.font_size_20sp);
        return new s(f4().getString(((Number) this.F3.getF87262a()).intValue()), "", f4().getString(in.swiggy.android.accounts.h.test_tag_item_swiggy_cbcc), false, iS, Integer.valueOf(in.swiggy.android.composer.c.ic_eatlist), new o0(this, 1), false, 640);
    }

    @Override // in.swiggy.android.accounts.viewmodel.m
    public final s z4() {
        int iS = (int) f4().s(in.swiggy.android.accounts.c.font_size_20sp);
        return new s(f4().getString(in.swiggy.android.accounts.h.account_controller__e_gift_cards_label), "", f4().getString(in.swiggy.android.accounts.h.test_tag_item_im_gift_card), false, iS, Integer.valueOf(in.swiggy.android.composer.c.ic_gift_card), new o0(this, 2), false, 640);
    }
}
