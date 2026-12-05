package in.swiggy.android.nux.loginsignup.ui.otp;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.HandlerThread;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableInt;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dagger.z2;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.mvvm.home.viewmodel.s;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.nux.databinding.p;
import in.swiggy.android.nux.onboarding.viewmodel.j;
import in.swiggy.android.payment.services.eligibility.g;
import in.swiggy.android.perfkit.jankstats.internal.i;
import in.swiggy.android.print.DocumentUploadStatusBottomSheetFragment;
import in.swiggy.android.referral.faq.FaqBottomSheetFragment;
import in.swiggy.android.screenshotcapture.internal.capture.l;
import in.swiggy.android.searchlandingkit.db.RecentsDatabase_Impl;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60845a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(int i2, Object obj, Object obj2) {
        this.f60845a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Resources resources;
        int i2 = this.f60845a;
        in.swiggy.android.mxn.feature.floatingwidget.view.a aVar = in.swiggy.android.perfkit.perfprofiling.db.a.f61971c;
        int dimensionPixelSize = 0;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return (p) ((OtpFragmentV3) ((in.swiggy.android.nux.loginsignup.giftreveal.a) obj).f60665d).t1();
            case 1:
                return new in.swiggy.android.dls.button.c(ButtonType.Primary, ((j) obj).d4().getString(in.swiggy.android.nux_kit.c.continue_text), null, null, true, null, 224);
            case 2:
                in.swiggy.android.orderdetails.controllerservices.impl.b bVar = (in.swiggy.android.orderdetails.controllerservices.impl.b) obj;
                AppCompatActivity appCompatActivityA0 = bVar.f61174a.a0();
                appCompatActivityA0.getClass();
                return new in.swiggy.android.dash.orderdetails.b(appCompatActivityA0, bVar.b);
            case 3:
                in.swiggy.android.overlays.imRatingCrouton.ui.a aVar2 = (in.swiggy.android.overlays.imRatingCrouton.ui.a) obj;
                ObservableInt observableInt = aVar2.f61392j;
                int i3 = observableInt.b;
                List list = (List) aVar2.f61386d.getValue();
                Integer numValueOf = list != null ? Integer.valueOf((i3 + 1) % list.size()) : null;
                observableInt.f(numValueOf != null ? numValueOf.intValue() : 0);
                return Unit.f87273a;
            case 4:
                return (in.swiggy.android.cappingsdk.b) obj;
            case 5:
                return ((k) obj).f(com.bumptech.glide.d.Q());
            case 6:
                io.reactivex.functions.a aVar3 = (io.reactivex.functions.a) obj;
                if (aVar3 != null) {
                    try {
                        aVar3.run();
                    } catch (Exception e2) {
                        w.l("BindingAdapters", e2);
                    }
                    break;
                }
                return Unit.f87273a;
            case 7:
                ((in.swiggy.android.payment.services.eligibility.e) obj).a(false);
                return Unit.f87273a;
            case 8:
                ((g) obj).a(false);
                return Unit.f87273a;
            case 9:
                ((in.swiggy.android.payment.utility.placeorder.f) obj).f61814g.getClass();
                return Unit.f87273a;
            case 10:
                if (((s) obj) != null) {
                    return Unit.f87273a;
                }
                return null;
            case 11:
                return new in.swiggy.android.perfkit.jankstats.internal.a((i) obj);
            case 12:
                return new in.swiggy.android.perfkit.perfprofiling.utils.a(2, Integer.valueOf(((in.swiggy.android.perfkit.perfprofiling.base.a) obj).c()));
            case 13:
                in.swiggy.android.perfkit.perfprofiling.frame.a aVar4 = (in.swiggy.android.perfkit.perfprofiling.frame.a) obj;
                return aVar.c(aVar4.f61975g, aVar4.b());
            case 14:
                in.swiggy.android.perfkit.perfprofiling.frame.a aVar5 = (in.swiggy.android.perfkit.perfprofiling.frame.a) obj;
                return aVar.c(aVar5.f61975g, aVar5.b());
            case 15:
                Object systemService = ((in.swiggy.android.perfkit.perfprofiling.memory.a) obj).f61979f.getSystemService("activity");
                if (systemService instanceof ActivityManager) {
                    return (ActivityManager) systemService;
                }
                return null;
            case 16:
                dagger.a aVar6 = ((DocumentUploadStatusBottomSheetFragment) obj).a2;
                if (aVar6 != null) {
                    return Integer.valueOf((int) (((double) ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar6.get())).b.c()) * 0.65d));
                }
                Intrinsics.l("contextService");
                throw null;
            case 17:
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar7 = FaqBottomSheetFragment.c2;
                ((FaqBottomSheetFragment) obj).dismiss();
                return Unit.f87273a;
            case 18:
                in.swiggy.android.restaurantlistingpage.f fVar = ((in.swiggy.android.restaurantlistingpage.i) obj).D;
                in.swiggy.android.commonapp.providers.b bVar2 = fVar.f62860g;
                if (bVar2 == null) {
                    Intrinsics.l("workerService");
                    throw null;
                }
                Context context = fVar.f62858e.getContext();
                IFeatureFlags iFeatureFlags = fVar.f62859f;
                if (iFeatureFlags != null) {
                    bVar2.a(context, iFeatureFlags);
                    return Unit.f87273a;
                }
                Intrinsics.l("featureFlags");
                throw null;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return new Handler(((HandlerThread) ((l) obj).f63052c.getF87262a()).getLooper());
            case 20:
                in.swiggy.android.searchcommons.emoji.a aVar8 = (in.swiggy.android.searchcommons.emoji.a) obj;
                List listD = aVar8.f63492c.d();
                if (listD != null) {
                    aVar8.f63493d.addAll(listD);
                }
                return Unit.f87273a;
            case 21:
                ((in.swiggy.android.searchcommons.tabs.j) obj).e(true, true);
                return Unit.f87273a;
            case 22:
                ConstraintLayout constraintLayout = ((in.swiggy.android.searchlanding.helper.d) obj).f63688a;
                if (constraintLayout != null && (resources = constraintLayout.getResources()) != null) {
                    dimensionPixelSize = resources.getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_5dp);
                }
                return Integer.valueOf(dimensionPixelSize);
            case 23:
                k kVar = ((in.swiggy.android.searchlanding.pmm.b) obj).b;
                if (kVar != null) {
                    return kVar.f(com.bumptech.glide.d.Q());
                }
                Intrinsics.l("resourceService");
                throw null;
            case 24:
                in.swiggy.android.searchlanding.recents.e eVar = (in.swiggy.android.searchlanding.recents.e) obj;
                String strE = eVar.b().e();
                in.swiggy.android.nux.login.b bVar3 = new in.swiggy.android.nux.login.b(eVar, 20);
                k kVar2 = eVar.f63748i;
                if (kVar2 != null) {
                    return new in.swiggy.android.searchlanding.recents.c(strE, bVar3, kVar2, eVar.k());
                }
                Intrinsics.l("resourcesService");
                throw null;
            case 25:
                return new in.swiggy.android.searchlandingkit.db.a((RecentsDatabase_Impl) obj);
            case 26:
                return a0.j((LinearLayout) ((z2) obj).f40680h, null, null, null);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.searchpagecommons.filterpopup.e eVar2 = (in.swiggy.android.searchpagecommons.filterpopup.e) obj;
                in.swiggy.android.tejas.feature.listing.facets.model.e eVar3 = eVar2.b;
                kotlin.jvm.functions.d dVar = eVar2.f63837e;
                HashMap map = eVar2.f63835c;
                if (eVar3 == null || !map.containsKey(eVar3.j())) {
                    Boolean bool = Boolean.TRUE;
                    dVar.invoke(null, map, bool, bool);
                } else {
                    eVar2.a();
                    dVar.invoke(null, map, Boolean.FALSE, Boolean.TRUE);
                }
                return Unit.f87273a;
            case 28:
                return in.swiggy.android.commonsui.utils.dls.j.a(((in.swiggy.android.searchresults.aisearchloader.g) obj).b, BusinessLine.Food, 336, 336, false, false, 1010);
            default:
                return ((in.swiggy.android.searchresults.instamartoos.a) obj).p;
        }
    }

    public /* synthetic */ a(Object obj, int i2) {
        this.f60845a = i2;
        this.b = obj;
    }
}
