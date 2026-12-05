package in.swiggy.android.nux.loginsignup.giftreveal.fragment;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.activity.d0;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.work.impl.model.p;
import com.facebook.appevents.f;
import in.swiggy.android.apputils.deeplink.DeeplinkSource;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.constants.h;
import in.swiggy.android.deeplink.c;
import in.swiggy.android.menu.header.s;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.nux.databinding.m;
import in.swiggy.android.nux.g;
import in.swiggy.android.nux.onboarding.n;
import in.swiggy.android.permission.e;
import in.swiggy.android.permission.gps.d;
import in.swiggy.android.permission.i;
import in.swiggy.android.permission.j;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.listing.accessibility.models.AccessibilityData;
import in.swiggy.android.tejas.commons.listing.grid.model.GiftRevealCard;
import in.swiggy.android.tejas.commons.listing.grid.model.GiftRevealCardEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.Offer;
import in.swiggy.android.tejas.commons.listing.grid.model.Timer;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.tejas.oldapi.network.responses.z;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/nux/loginsignup/giftreveal/fragment/GiftRevealFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/nux/loginsignup/giftreveal/viewmodel/e;", "Lin/swiggy/android/nux/databinding/m;", "Lin/swiggy/android/commonsFeature/b;", "", "<init>", "()V", "nux"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GiftRevealFragment extends BaseFragment implements in.swiggy.android.commonsFeature.b {
    public static final /* synthetic */ int y1 = 0;
    public c A0;
    public in.swiggy.android.nux.onboarding.services.interfaces.a C0;
    public final Lazy c0;
    public d c1;
    public final e e1;
    public final in.swiggy.android.mvvm.viewmodels.address.e g1;
    public in.swiggy.android.nux.onboarding.services.c p0;
    public final b p1;
    public final Lazy x1;

    /* JADX WARN: Type inference failed for: r0v5, types: [in.swiggy.android.nux.loginsignup.giftreveal.fragment.b] */
    public GiftRevealFragment() {
        super(g.fragment_gift_reveal_onboarding, q.a(in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e.class));
        final int i2 = 0;
        this.c0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.nux.loginsignup.giftreveal.fragment.b
            public final /* synthetic */ GiftRevealFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                GiftRevealFragment giftRevealFragment = this.b;
                switch (i3) {
                    case 0:
                        int i4 = GiftRevealFragment.y1;
                        return f.A(giftRevealFragment);
                    case 1:
                        int i5 = GiftRevealFragment.y1;
                        ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).h4();
                        return Unit.f87273a;
                    default:
                        int i6 = GiftRevealFragment.y1;
                        return new in.swiggy.android.accounts.fragment.d(giftRevealFragment, 3);
                }
            }
        });
        this.e1 = new e(this, a0.j("android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"));
        this.g1 = new in.swiggy.android.mvvm.viewmodels.address.e(this, 6);
        final int i3 = 1;
        this.p1 = new Function0(this) { // from class: in.swiggy.android.nux.loginsignup.giftreveal.fragment.b
            public final /* synthetic */ GiftRevealFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                GiftRevealFragment giftRevealFragment = this.b;
                switch (i4) {
                    case 0:
                        int i5 = GiftRevealFragment.y1;
                        return f.A(giftRevealFragment);
                    case 1:
                        int i6 = GiftRevealFragment.y1;
                        ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).h4();
                        return Unit.f87273a;
                    default:
                        int i7 = GiftRevealFragment.y1;
                        return new in.swiggy.android.accounts.fragment.d(giftRevealFragment, 3);
                }
            }
        };
        final int i4 = 2;
        this.x1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.nux.loginsignup.giftreveal.fragment.b
            public final /* synthetic */ GiftRevealFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                GiftRevealFragment giftRevealFragment = this.b;
                switch (i5) {
                    case 0:
                        int i6 = GiftRevealFragment.y1;
                        return f.A(giftRevealFragment);
                    case 1:
                        int i7 = GiftRevealFragment.y1;
                        ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).h4();
                        return Unit.f87273a;
                    default:
                        int i8 = GiftRevealFragment.y1;
                        return new in.swiggy.android.accounts.fragment.d(giftRevealFragment, 3);
                }
            }
        });
    }

    public final in.swiggy.android.nux.loginsignup.g A1() {
        return (in.swiggy.android.nux.loginsignup.g) this.c0.getF87262a();
    }

    @Override // in.swiggy.android.mvvm.services.h
    public final ComponentName getComponentName() {
        ComponentName componentName = requireActivity().getComponentName();
        componentName.getClass();
        return componentName;
    }

    @Override // in.swiggy.android.commonsFeature.b
    public final in.swiggy.android.tejas.network.c j0() {
        return (in.swiggy.android.tejas.network.c) this.x1.getF87262a();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVarZ = ((m) t1()).Z();
        if (eVarZ != null) {
            eVarZ.K3(i2, i3, intent);
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        super.onAttach(context);
        in.swiggy.android.analytics.gtm.b.d(h.a("GiftRevealFragment"));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.c1 = new d(this, new GiftRevealFragment$initialiseGpsRequest$1(u1()));
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        in.swiggy.android.widget.grid.rxcards.view.di.b.i0(requireActivity(), false);
        in.swiggy.android.widget.grid.rxcards.view.di.b.g0(requireActivity(), true);
        super.onDestroyView();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        MutableLiveData mutableLiveData3;
        view.getClass();
        super.onViewCreated(view, bundle);
        in.swiggy.android.nux.loginsignup.g gVarA1 = A1();
        if (gVarA1 != null) {
            ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) u1()).i4(gVarA1.t4());
            ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) u1()).getClass();
            ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) u1()).getClass();
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        fragmentActivityRequireActivity.getClass();
        final int i2 = 8;
        s.d(fragmentActivityRequireActivity, new Function1(this) { // from class: in.swiggy.android.nux.loginsignup.giftreveal.fragment.a
            public final /* synthetic */ GiftRevealFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                in.swiggy.android.composer.feature.onboarding.data.c cVarS3;
                in.swiggy.android.analytics.gtm.c cVarF;
                in.swiggy.android.analytics.interfaces.a aVar;
                String upperCase;
                String str;
                String upperCase2;
                Boolean boolIsTimerEnabled;
                String prefixOfferText;
                String title;
                int i3 = i2;
                in.swiggy.android.nux.loginsignup.giftreveal.navigation.c cVar = in.swiggy.android.nux.loginsignup.giftreveal.navigation.c.f60675a;
                GiftRevealFragment giftRevealFragment = this.b;
                switch (i3) {
                    case 0:
                        in.swiggy.android.nux.loginsignup.giftreveal.navigation.f fVar = (in.swiggy.android.nux.loginsignup.giftreveal.navigation.f) obj;
                        int i4 = GiftRevealFragment.y1;
                        if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.b) {
                            in.swiggy.android.nux.loginsignup.g gVarA2 = giftRevealFragment.A1();
                            if (gVarA2 != null) {
                                gVarA2.q4();
                            }
                        } else if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.a) {
                            in.swiggy.android.nux.loginsignup.g gVarA3 = giftRevealFragment.A1();
                            if (gVarA3 != null) {
                                gVarA3.p4();
                            }
                        } else if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.c) {
                            in.swiggy.android.nux.loginsignup.g gVarA4 = giftRevealFragment.A1();
                            if (gVarA4 != null) {
                                gVarA4.r4();
                            }
                        } else if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.e) {
                            in.swiggy.android.composer.feature.onboarding.data.c cVar2 = ((in.swiggy.android.nux.loginsignup.giftreveal.navigation.e) fVar).f60677a;
                            in.swiggy.android.widget.grid.rxcards.view.di.b.i0(giftRevealFragment.requireActivity(), true);
                            in.swiggy.android.widget.grid.rxcards.view.di.b.g0(giftRevealFragment.requireActivity(), false);
                            ComposeView composeView = ((m) giftRevealFragment.t1()).z;
                            composeView.setViewCompositionStrategy(n2.f8101a);
                            composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.instamartcommons.fragments.b(3, cVar2, giftRevealFragment), true, 2067079285));
                        }
                        return Unit.f87273a;
                    case 1:
                        String str2 = (String) obj;
                        int i5 = GiftRevealFragment.y1;
                        if (com.google.android.play.core.appupdate.b.v0(str2) && (giftRevealFragment.getActivity() instanceof AppCompatActivity)) {
                            c cVar3 = giftRevealFragment.A0;
                            if (cVar3 == null) {
                                Intrinsics.l("deepLinkHandler");
                                throw null;
                            }
                            Intent intent = new Intent();
                            intent.setData(Uri.parse(str2));
                            FragmentActivity activity = giftRevealFragment.getActivity();
                            activity.getClass();
                            cVar3.a(intent, (AppCompatActivity) activity, true);
                        }
                        return Unit.f87273a;
                    case 2:
                        j jVar = (j) obj;
                        int i6 = GiftRevealFragment.y1;
                        if ((jVar instanceof i) || (jVar instanceof in.swiggy.android.permission.h)) {
                            ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).f60699g.b();
                            ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).K.setValue(new l(new n(24, false, false)));
                        } else {
                            in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                            jVar.getClass();
                            eVar.getClass();
                            in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.a aVar2 = (in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.a) eVar.w.getF87262a();
                            aVar2.getClass();
                            boolean z = jVar instanceof in.swiggy.android.permission.g;
                            if (z) {
                                aVar2.f60839i.setValue(Boolean.TRUE);
                            } else if ((jVar instanceof in.swiggy.android.permission.h) || (jVar instanceof i)) {
                                aVar2.d();
                            }
                            if (z) {
                                eVar.f60699g.a();
                            }
                        }
                        return Unit.f87273a;
                    case 3:
                        int i7 = GiftRevealFragment.y1;
                        if (((Boolean) obj).booleanValue()) {
                            d dVar = giftRevealFragment.c1;
                            if (dVar == null) {
                                Intrinsics.l("gpsRequest");
                                throw null;
                            }
                            dVar.c();
                        }
                        return Unit.f87273a;
                    case 4:
                        in.swiggy.android.tejas.f fVar2 = (in.swiggy.android.tejas.f) obj;
                        int i8 = GiftRevealFragment.y1;
                        in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar2 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                        fVar2.getClass();
                        eVar2.getClass();
                        if (fVar2 instanceof in.swiggy.android.tejas.h) {
                            in.swiggy.android.tejas.commons.api.models.a aVar3 = (in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar2).c();
                            Integer statusCode = aVar3.getStatusCode();
                            if (statusCode != null && statusCode.intValue() == 0) {
                                z zVar = (z) aVar3.getData();
                                in.swiggy.android.tejas.oldapi.network.responses.l giftRevealData = zVar != null ? zVar.getGiftRevealData() : null;
                                if (giftRevealData != null) {
                                    String type = giftRevealData.getType();
                                    if (type != null) {
                                        int iHashCode = type.hashCode();
                                        if (iHashCode != -722568291) {
                                            if (iHashCode != 340052512) {
                                                eVar2.b4((z) aVar3.getData());
                                            } else {
                                                eVar2.b4((z) aVar3.getData());
                                            }
                                        } else if (type.equals(CTAData.TYPE_REFERRAL)) {
                                            eVar2.f60702j = null;
                                            eVar2.P.postValue(cVar);
                                        }
                                    }
                                } else {
                                    eVar2.B.f(8);
                                    eVar2.b4((z) aVar3.getData());
                                }
                            } else {
                                eVar2.a4(new in.swiggy.android.tejas.commons.error.q("", null, null, null, null, 30));
                            }
                        } else {
                            if (!(fVar2 instanceof in.swiggy.android.tejas.g)) {
                                p.j();
                                return null;
                            }
                            eVar2.a4(((in.swiggy.android.tejas.g) fVar2).a());
                        }
                        return Unit.f87273a;
                    case 5:
                        in.swiggy.android.tejas.f fVar3 = (in.swiggy.android.tejas.f) obj;
                        int i9 = GiftRevealFragment.y1;
                        in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar3 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                        fVar3.getClass();
                        eVar3.getClass();
                        if ((fVar3 instanceof in.swiggy.android.tejas.h) || (fVar3 instanceof in.swiggy.android.tejas.g)) {
                            eVar3.P.postValue(cVar);
                            return Unit.f87273a;
                        }
                        p.j();
                        return null;
                    case 6:
                        in.swiggy.android.tejas.f fVar4 = (in.swiggy.android.tejas.f) obj;
                        int i10 = GiftRevealFragment.y1;
                        final in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar4 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                        fVar4.getClass();
                        eVar4.getClass();
                        eVar4.B.f(8);
                        if (fVar4 instanceof in.swiggy.android.tejas.h) {
                            if (eVar4.f60701i) {
                                io.reactivex.processors.a aVar4 = eVar4.q;
                                if (aVar4 == null) {
                                    Intrinsics.l("deeplinkProcessor");
                                    throw null;
                                }
                                aVar4.onNext(new in.swiggy.android.apputils.deeplink.a("", DeeplinkSource.NORMAL_DEEPLINK));
                            }
                            in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar4).c();
                            lVar.getClass();
                            if (lVar.i().isEmpty()) {
                                cVarS3 = eVar4.S3();
                            } else {
                                ListingCardEntity listingCardEntity = (ListingCardEntity) CollectionsKt.firstOrNull(lVar.i());
                                if (listingCardEntity instanceof GiftRevealCardEntity) {
                                    GiftRevealCard data = ((GiftRevealCardEntity) listingCardEntity).getData();
                                    k kVar = eVar4.f60703k;
                                    if (kVar == null) {
                                        Intrinsics.l("resourceService");
                                        throw null;
                                    }
                                    String string = kVar.getString(in.swiggy.android.nux_kit.c.explore_swiggy);
                                    String widgetId = data.getWidgetId();
                                    String bannerId = data.getBannerId();
                                    String title2 = data.getTitle();
                                    String subTitle = data.getSubTitle();
                                    String str3 = eVar4.f60702j;
                                    Offer offer = data.getOffer();
                                    if (offer == null || (title = offer.getTitle()) == null) {
                                        upperCase = null;
                                    } else {
                                        upperCase = title.toUpperCase(Locale.ROOT);
                                        upperCase.getClass();
                                    }
                                    Offer offer2 = data.getOffer();
                                    String subTitle2 = offer2 != null ? offer2.getSubTitle() : null;
                                    Offer offer3 = data.getOffer();
                                    if (offer3 == null || (prefixOfferText = offer3.getPrefixOfferText()) == null) {
                                        str = null;
                                        upperCase2 = null;
                                    } else {
                                        str = null;
                                        upperCase2 = prefixOfferText.toUpperCase(Locale.ROOT);
                                        upperCase2.getClass();
                                    }
                                    Offer offer4 = data.getOffer();
                                    in.swiggy.android.composer.feature.onboarding.data.d dVar2 = new in.swiggy.android.composer.feature.onboarding.data.d(upperCase, subTitle2, upperCase2, offer4 != null ? offer4.getCouponCode() : str);
                                    Timer timer = data.getTimer();
                                    boolean zBooleanValue = (timer == null || (boolIsTimerEnabled = timer.isTimerEnabled()) == null) ? true : boolIsTimerEnabled.booleanValue();
                                    Timer timer2 = data.getTimer();
                                    Long expiryInSeconds = timer2 != null ? timer2.getExpiryInSeconds() : str;
                                    Timer timer3 = data.getTimer();
                                    in.swiggy.android.composer.feature.onboarding.data.e eVar5 = new in.swiggy.android.composer.feature.onboarding.data.e(zBooleanValue, expiryInSeconds, timer3 != null ? timer3.getPrefixText() : str);
                                    AccessibilityData accessibility = data.getAccessibility();
                                    String altText = accessibility != null ? accessibility.getAltText() : str;
                                    AccessibilityData accessibility2 = data.getAccessibility();
                                    in.swiggy.android.composer.feature.onboarding.data.a aVar5 = new in.swiggy.android.composer.feature.onboarding.data.a(altText, accessibility2 != null ? accessibility2.getAltTextCta() : str);
                                    CTAInfo action = data.getAction();
                                    String link = action != null ? action.getLink() : str;
                                    CTAInfo action2 = data.getAction();
                                    String type2 = action2 != null ? action2.getType() : str;
                                    CTAInfo action3 = data.getAction();
                                    if (!com.google.android.play.core.appupdate.b.t0(action3 != null ? action3.getText() : str)) {
                                        CTAInfo action4 = data.getAction();
                                        string = action4 != null ? action4.getText() : str;
                                    }
                                    cVarS3 = new in.swiggy.android.composer.feature.onboarding.data.c(widgetId, bannerId, title2, subTitle, str3, dVar2, eVar5, aVar5, new in.swiggy.android.composer.feature.onboarding.data.b(link, type2, string), data.getLottieId(), new Function2() { // from class: in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.c
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj2, Object obj3) {
                                            in.swiggy.android.analytics.gtm.c cVarF2;
                                            in.swiggy.android.analytics.interfaces.a aVar6;
                                            String str4 = (String) obj2;
                                            String str5 = (String) obj3;
                                            if (str4 == null) {
                                                str4 = "";
                                            }
                                            if (str5 == null) {
                                                str5 = "";
                                            }
                                            e eVar6 = eVar4;
                                            eVar6.getClass();
                                            in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar7 = eVar6.f60696d;
                                            aVar7.getClass();
                                            String strH = com.google.common.util.concurrent.c.h(com.google.common.util.concurrent.c.h("{}", "banner_id", str4), "banner_details", str5);
                                            in.swiggy.android.analytics.interfaces.a aVar8 = aVar7.f39125a;
                                            if (aVar8 != null && (cVarF2 = aVar8.f(9999, "onboarding-gift-reveal", "impression-offer-banner", "-", strH)) != null && (aVar6 = aVar7.f39125a) != null) {
                                                aVar6.a(cVarF2);
                                            }
                                            return Unit.f87273a;
                                        }
                                    });
                                } else {
                                    cVarS3 = eVar4.S3();
                                }
                            }
                            in.swiggy.android.composer.feature.onboarding.data.e eVar6 = cVarS3.f38114g;
                            String strValueOf = eVar6.f38122a ? String.valueOf(eVar6.b) : "";
                            String str4 = cVarS3.f38110c;
                            String str5 = str4 != null ? str4 : "";
                            in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar6 = eVar4.f60696d;
                            aVar6.getClass();
                            String strH = com.google.common.util.concurrent.c.h(com.google.common.util.concurrent.c.h("{}", "header", str5), "timer", strValueOf);
                            in.swiggy.android.analytics.interfaces.a aVar7 = aVar6.f39125a;
                            if (aVar7 != null && (cVarF = aVar7.f(9999, "onboarding-gift-reveal", "-", "-", strH)) != null && (aVar = aVar6.f39125a) != null) {
                                aVar.p(cVarF);
                            }
                            eVar4.P.postValue(new in.swiggy.android.nux.loginsignup.giftreveal.navigation.e(cVarS3));
                        } else {
                            if (!(fVar4 instanceof in.swiggy.android.tejas.g)) {
                                p.j();
                                return null;
                            }
                            eVar4.a4(new in.swiggy.android.tejas.commons.error.q("", null, null, null, null, 30));
                        }
                        return Unit.f87273a;
                    case 7:
                        int i11 = GiftRevealFragment.y1;
                        if (((Boolean) obj).booleanValue()) {
                            giftRevealFragment.e1.f62154d.invoke();
                        }
                        return Unit.f87273a;
                    default:
                        int i12 = GiftRevealFragment.y1;
                        ((d0) obj).getClass();
                        ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).g4();
                        return Unit.f87273a;
                }
            }
        });
        in.swiggy.android.nux.loginsignup.g gVarA2 = A1();
        final int i3 = 3;
        if (gVarA2 != null && (mutableLiveData3 = gVarA2.N) != null) {
            final int i4 = 4;
            mutableLiveData3.observe(getViewLifecycleOwner(), new in.swiggy.android.mvvm.lifecycle.c(3, new Function1(this) { // from class: in.swiggy.android.nux.loginsignup.giftreveal.fragment.a
                public final /* synthetic */ GiftRevealFragment b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    in.swiggy.android.composer.feature.onboarding.data.c cVarS3;
                    in.swiggy.android.analytics.gtm.c cVarF;
                    in.swiggy.android.analytics.interfaces.a aVar;
                    String upperCase;
                    String str;
                    String upperCase2;
                    Boolean boolIsTimerEnabled;
                    String prefixOfferText;
                    String title;
                    int i5 = i4;
                    in.swiggy.android.nux.loginsignup.giftreveal.navigation.c cVar = in.swiggy.android.nux.loginsignup.giftreveal.navigation.c.f60675a;
                    GiftRevealFragment giftRevealFragment = this.b;
                    switch (i5) {
                        case 0:
                            in.swiggy.android.nux.loginsignup.giftreveal.navigation.f fVar = (in.swiggy.android.nux.loginsignup.giftreveal.navigation.f) obj;
                            int i6 = GiftRevealFragment.y1;
                            if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.b) {
                                in.swiggy.android.nux.loginsignup.g gVarA3 = giftRevealFragment.A1();
                                if (gVarA3 != null) {
                                    gVarA3.q4();
                                }
                            } else if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.a) {
                                in.swiggy.android.nux.loginsignup.g gVarA4 = giftRevealFragment.A1();
                                if (gVarA4 != null) {
                                    gVarA4.p4();
                                }
                            } else if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.c) {
                                in.swiggy.android.nux.loginsignup.g gVarA5 = giftRevealFragment.A1();
                                if (gVarA5 != null) {
                                    gVarA5.r4();
                                }
                            } else if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.e) {
                                in.swiggy.android.composer.feature.onboarding.data.c cVar2 = ((in.swiggy.android.nux.loginsignup.giftreveal.navigation.e) fVar).f60677a;
                                in.swiggy.android.widget.grid.rxcards.view.di.b.i0(giftRevealFragment.requireActivity(), true);
                                in.swiggy.android.widget.grid.rxcards.view.di.b.g0(giftRevealFragment.requireActivity(), false);
                                ComposeView composeView = ((m) giftRevealFragment.t1()).z;
                                composeView.setViewCompositionStrategy(n2.f8101a);
                                composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.instamartcommons.fragments.b(3, cVar2, giftRevealFragment), true, 2067079285));
                            }
                            return Unit.f87273a;
                        case 1:
                            String str2 = (String) obj;
                            int i7 = GiftRevealFragment.y1;
                            if (com.google.android.play.core.appupdate.b.v0(str2) && (giftRevealFragment.getActivity() instanceof AppCompatActivity)) {
                                c cVar3 = giftRevealFragment.A0;
                                if (cVar3 == null) {
                                    Intrinsics.l("deepLinkHandler");
                                    throw null;
                                }
                                Intent intent = new Intent();
                                intent.setData(Uri.parse(str2));
                                FragmentActivity activity = giftRevealFragment.getActivity();
                                activity.getClass();
                                cVar3.a(intent, (AppCompatActivity) activity, true);
                            }
                            return Unit.f87273a;
                        case 2:
                            j jVar = (j) obj;
                            int i8 = GiftRevealFragment.y1;
                            if ((jVar instanceof i) || (jVar instanceof in.swiggy.android.permission.h)) {
                                ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).f60699g.b();
                                ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).K.setValue(new l(new n(24, false, false)));
                            } else {
                                in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                                jVar.getClass();
                                eVar.getClass();
                                in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.a aVar2 = (in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.a) eVar.w.getF87262a();
                                aVar2.getClass();
                                boolean z = jVar instanceof in.swiggy.android.permission.g;
                                if (z) {
                                    aVar2.f60839i.setValue(Boolean.TRUE);
                                } else if ((jVar instanceof in.swiggy.android.permission.h) || (jVar instanceof i)) {
                                    aVar2.d();
                                }
                                if (z) {
                                    eVar.f60699g.a();
                                }
                            }
                            return Unit.f87273a;
                        case 3:
                            int i9 = GiftRevealFragment.y1;
                            if (((Boolean) obj).booleanValue()) {
                                d dVar = giftRevealFragment.c1;
                                if (dVar == null) {
                                    Intrinsics.l("gpsRequest");
                                    throw null;
                                }
                                dVar.c();
                            }
                            return Unit.f87273a;
                        case 4:
                            in.swiggy.android.tejas.f fVar2 = (in.swiggy.android.tejas.f) obj;
                            int i10 = GiftRevealFragment.y1;
                            in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar2 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                            fVar2.getClass();
                            eVar2.getClass();
                            if (fVar2 instanceof in.swiggy.android.tejas.h) {
                                in.swiggy.android.tejas.commons.api.models.a aVar3 = (in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar2).c();
                                Integer statusCode = aVar3.getStatusCode();
                                if (statusCode != null && statusCode.intValue() == 0) {
                                    z zVar = (z) aVar3.getData();
                                    in.swiggy.android.tejas.oldapi.network.responses.l giftRevealData = zVar != null ? zVar.getGiftRevealData() : null;
                                    if (giftRevealData != null) {
                                        String type = giftRevealData.getType();
                                        if (type != null) {
                                            int iHashCode = type.hashCode();
                                            if (iHashCode != -722568291) {
                                                if (iHashCode != 340052512) {
                                                    eVar2.b4((z) aVar3.getData());
                                                } else {
                                                    eVar2.b4((z) aVar3.getData());
                                                }
                                            } else if (type.equals(CTAData.TYPE_REFERRAL)) {
                                                eVar2.f60702j = null;
                                                eVar2.P.postValue(cVar);
                                            }
                                        }
                                    } else {
                                        eVar2.B.f(8);
                                        eVar2.b4((z) aVar3.getData());
                                    }
                                } else {
                                    eVar2.a4(new in.swiggy.android.tejas.commons.error.q("", null, null, null, null, 30));
                                }
                            } else {
                                if (!(fVar2 instanceof in.swiggy.android.tejas.g)) {
                                    p.j();
                                    return null;
                                }
                                eVar2.a4(((in.swiggy.android.tejas.g) fVar2).a());
                            }
                            return Unit.f87273a;
                        case 5:
                            in.swiggy.android.tejas.f fVar3 = (in.swiggy.android.tejas.f) obj;
                            int i11 = GiftRevealFragment.y1;
                            in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar3 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                            fVar3.getClass();
                            eVar3.getClass();
                            if ((fVar3 instanceof in.swiggy.android.tejas.h) || (fVar3 instanceof in.swiggy.android.tejas.g)) {
                                eVar3.P.postValue(cVar);
                                return Unit.f87273a;
                            }
                            p.j();
                            return null;
                        case 6:
                            in.swiggy.android.tejas.f fVar4 = (in.swiggy.android.tejas.f) obj;
                            int i12 = GiftRevealFragment.y1;
                            final in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar4 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                            fVar4.getClass();
                            eVar4.getClass();
                            eVar4.B.f(8);
                            if (fVar4 instanceof in.swiggy.android.tejas.h) {
                                if (eVar4.f60701i) {
                                    io.reactivex.processors.a aVar4 = eVar4.q;
                                    if (aVar4 == null) {
                                        Intrinsics.l("deeplinkProcessor");
                                        throw null;
                                    }
                                    aVar4.onNext(new in.swiggy.android.apputils.deeplink.a("", DeeplinkSource.NORMAL_DEEPLINK));
                                }
                                in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar4).c();
                                lVar.getClass();
                                if (lVar.i().isEmpty()) {
                                    cVarS3 = eVar4.S3();
                                } else {
                                    ListingCardEntity listingCardEntity = (ListingCardEntity) CollectionsKt.firstOrNull(lVar.i());
                                    if (listingCardEntity instanceof GiftRevealCardEntity) {
                                        GiftRevealCard data = ((GiftRevealCardEntity) listingCardEntity).getData();
                                        k kVar = eVar4.f60703k;
                                        if (kVar == null) {
                                            Intrinsics.l("resourceService");
                                            throw null;
                                        }
                                        String string = kVar.getString(in.swiggy.android.nux_kit.c.explore_swiggy);
                                        String widgetId = data.getWidgetId();
                                        String bannerId = data.getBannerId();
                                        String title2 = data.getTitle();
                                        String subTitle = data.getSubTitle();
                                        String str3 = eVar4.f60702j;
                                        Offer offer = data.getOffer();
                                        if (offer == null || (title = offer.getTitle()) == null) {
                                            upperCase = null;
                                        } else {
                                            upperCase = title.toUpperCase(Locale.ROOT);
                                            upperCase.getClass();
                                        }
                                        Offer offer2 = data.getOffer();
                                        String subTitle2 = offer2 != null ? offer2.getSubTitle() : null;
                                        Offer offer3 = data.getOffer();
                                        if (offer3 == null || (prefixOfferText = offer3.getPrefixOfferText()) == null) {
                                            str = null;
                                            upperCase2 = null;
                                        } else {
                                            str = null;
                                            upperCase2 = prefixOfferText.toUpperCase(Locale.ROOT);
                                            upperCase2.getClass();
                                        }
                                        Offer offer4 = data.getOffer();
                                        in.swiggy.android.composer.feature.onboarding.data.d dVar2 = new in.swiggy.android.composer.feature.onboarding.data.d(upperCase, subTitle2, upperCase2, offer4 != null ? offer4.getCouponCode() : str);
                                        Timer timer = data.getTimer();
                                        boolean zBooleanValue = (timer == null || (boolIsTimerEnabled = timer.isTimerEnabled()) == null) ? true : boolIsTimerEnabled.booleanValue();
                                        Timer timer2 = data.getTimer();
                                        Long expiryInSeconds = timer2 != null ? timer2.getExpiryInSeconds() : str;
                                        Timer timer3 = data.getTimer();
                                        in.swiggy.android.composer.feature.onboarding.data.e eVar5 = new in.swiggy.android.composer.feature.onboarding.data.e(zBooleanValue, expiryInSeconds, timer3 != null ? timer3.getPrefixText() : str);
                                        AccessibilityData accessibility = data.getAccessibility();
                                        String altText = accessibility != null ? accessibility.getAltText() : str;
                                        AccessibilityData accessibility2 = data.getAccessibility();
                                        in.swiggy.android.composer.feature.onboarding.data.a aVar5 = new in.swiggy.android.composer.feature.onboarding.data.a(altText, accessibility2 != null ? accessibility2.getAltTextCta() : str);
                                        CTAInfo action = data.getAction();
                                        String link = action != null ? action.getLink() : str;
                                        CTAInfo action2 = data.getAction();
                                        String type2 = action2 != null ? action2.getType() : str;
                                        CTAInfo action3 = data.getAction();
                                        if (!com.google.android.play.core.appupdate.b.t0(action3 != null ? action3.getText() : str)) {
                                            CTAInfo action4 = data.getAction();
                                            string = action4 != null ? action4.getText() : str;
                                        }
                                        cVarS3 = new in.swiggy.android.composer.feature.onboarding.data.c(widgetId, bannerId, title2, subTitle, str3, dVar2, eVar5, aVar5, new in.swiggy.android.composer.feature.onboarding.data.b(link, type2, string), data.getLottieId(), new Function2() { // from class: in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.c
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj2, Object obj3) {
                                                in.swiggy.android.analytics.gtm.c cVarF2;
                                                in.swiggy.android.analytics.interfaces.a aVar6;
                                                String str4 = (String) obj2;
                                                String str5 = (String) obj3;
                                                if (str4 == null) {
                                                    str4 = "";
                                                }
                                                if (str5 == null) {
                                                    str5 = "";
                                                }
                                                e eVar6 = eVar4;
                                                eVar6.getClass();
                                                in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar7 = eVar6.f60696d;
                                                aVar7.getClass();
                                                String strH = com.google.common.util.concurrent.c.h(com.google.common.util.concurrent.c.h("{}", "banner_id", str4), "banner_details", str5);
                                                in.swiggy.android.analytics.interfaces.a aVar8 = aVar7.f39125a;
                                                if (aVar8 != null && (cVarF2 = aVar8.f(9999, "onboarding-gift-reveal", "impression-offer-banner", "-", strH)) != null && (aVar6 = aVar7.f39125a) != null) {
                                                    aVar6.a(cVarF2);
                                                }
                                                return Unit.f87273a;
                                            }
                                        });
                                    } else {
                                        cVarS3 = eVar4.S3();
                                    }
                                }
                                in.swiggy.android.composer.feature.onboarding.data.e eVar6 = cVarS3.f38114g;
                                String strValueOf = eVar6.f38122a ? String.valueOf(eVar6.b) : "";
                                String str4 = cVarS3.f38110c;
                                String str5 = str4 != null ? str4 : "";
                                in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar6 = eVar4.f60696d;
                                aVar6.getClass();
                                String strH = com.google.common.util.concurrent.c.h(com.google.common.util.concurrent.c.h("{}", "header", str5), "timer", strValueOf);
                                in.swiggy.android.analytics.interfaces.a aVar7 = aVar6.f39125a;
                                if (aVar7 != null && (cVarF = aVar7.f(9999, "onboarding-gift-reveal", "-", "-", strH)) != null && (aVar = aVar6.f39125a) != null) {
                                    aVar.p(cVarF);
                                }
                                eVar4.P.postValue(new in.swiggy.android.nux.loginsignup.giftreveal.navigation.e(cVarS3));
                            } else {
                                if (!(fVar4 instanceof in.swiggy.android.tejas.g)) {
                                    p.j();
                                    return null;
                                }
                                eVar4.a4(new in.swiggy.android.tejas.commons.error.q("", null, null, null, null, 30));
                            }
                            return Unit.f87273a;
                        case 7:
                            int i13 = GiftRevealFragment.y1;
                            if (((Boolean) obj).booleanValue()) {
                                giftRevealFragment.e1.f62154d.invoke();
                            }
                            return Unit.f87273a;
                        default:
                            int i14 = GiftRevealFragment.y1;
                            ((d0) obj).getClass();
                            ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).g4();
                            return Unit.f87273a;
                    }
                }
            }));
        }
        in.swiggy.android.nux.loginsignup.g gVarA3 = A1();
        if (gVarA3 != null && (mutableLiveData2 = gVarA3.P) != null) {
            final int i5 = 5;
            mutableLiveData2.observe(getViewLifecycleOwner(), new in.swiggy.android.mvvm.lifecycle.c(3, new Function1(this) { // from class: in.swiggy.android.nux.loginsignup.giftreveal.fragment.a
                public final /* synthetic */ GiftRevealFragment b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    in.swiggy.android.composer.feature.onboarding.data.c cVarS3;
                    in.swiggy.android.analytics.gtm.c cVarF;
                    in.swiggy.android.analytics.interfaces.a aVar;
                    String upperCase;
                    String str;
                    String upperCase2;
                    Boolean boolIsTimerEnabled;
                    String prefixOfferText;
                    String title;
                    int i6 = i5;
                    in.swiggy.android.nux.loginsignup.giftreveal.navigation.c cVar = in.swiggy.android.nux.loginsignup.giftreveal.navigation.c.f60675a;
                    GiftRevealFragment giftRevealFragment = this.b;
                    switch (i6) {
                        case 0:
                            in.swiggy.android.nux.loginsignup.giftreveal.navigation.f fVar = (in.swiggy.android.nux.loginsignup.giftreveal.navigation.f) obj;
                            int i7 = GiftRevealFragment.y1;
                            if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.b) {
                                in.swiggy.android.nux.loginsignup.g gVarA4 = giftRevealFragment.A1();
                                if (gVarA4 != null) {
                                    gVarA4.q4();
                                }
                            } else if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.a) {
                                in.swiggy.android.nux.loginsignup.g gVarA5 = giftRevealFragment.A1();
                                if (gVarA5 != null) {
                                    gVarA5.p4();
                                }
                            } else if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.c) {
                                in.swiggy.android.nux.loginsignup.g gVarA6 = giftRevealFragment.A1();
                                if (gVarA6 != null) {
                                    gVarA6.r4();
                                }
                            } else if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.e) {
                                in.swiggy.android.composer.feature.onboarding.data.c cVar2 = ((in.swiggy.android.nux.loginsignup.giftreveal.navigation.e) fVar).f60677a;
                                in.swiggy.android.widget.grid.rxcards.view.di.b.i0(giftRevealFragment.requireActivity(), true);
                                in.swiggy.android.widget.grid.rxcards.view.di.b.g0(giftRevealFragment.requireActivity(), false);
                                ComposeView composeView = ((m) giftRevealFragment.t1()).z;
                                composeView.setViewCompositionStrategy(n2.f8101a);
                                composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.instamartcommons.fragments.b(3, cVar2, giftRevealFragment), true, 2067079285));
                            }
                            return Unit.f87273a;
                        case 1:
                            String str2 = (String) obj;
                            int i8 = GiftRevealFragment.y1;
                            if (com.google.android.play.core.appupdate.b.v0(str2) && (giftRevealFragment.getActivity() instanceof AppCompatActivity)) {
                                c cVar3 = giftRevealFragment.A0;
                                if (cVar3 == null) {
                                    Intrinsics.l("deepLinkHandler");
                                    throw null;
                                }
                                Intent intent = new Intent();
                                intent.setData(Uri.parse(str2));
                                FragmentActivity activity = giftRevealFragment.getActivity();
                                activity.getClass();
                                cVar3.a(intent, (AppCompatActivity) activity, true);
                            }
                            return Unit.f87273a;
                        case 2:
                            j jVar = (j) obj;
                            int i9 = GiftRevealFragment.y1;
                            if ((jVar instanceof i) || (jVar instanceof in.swiggy.android.permission.h)) {
                                ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).f60699g.b();
                                ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).K.setValue(new l(new n(24, false, false)));
                            } else {
                                in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                                jVar.getClass();
                                eVar.getClass();
                                in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.a aVar2 = (in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.a) eVar.w.getF87262a();
                                aVar2.getClass();
                                boolean z = jVar instanceof in.swiggy.android.permission.g;
                                if (z) {
                                    aVar2.f60839i.setValue(Boolean.TRUE);
                                } else if ((jVar instanceof in.swiggy.android.permission.h) || (jVar instanceof i)) {
                                    aVar2.d();
                                }
                                if (z) {
                                    eVar.f60699g.a();
                                }
                            }
                            return Unit.f87273a;
                        case 3:
                            int i10 = GiftRevealFragment.y1;
                            if (((Boolean) obj).booleanValue()) {
                                d dVar = giftRevealFragment.c1;
                                if (dVar == null) {
                                    Intrinsics.l("gpsRequest");
                                    throw null;
                                }
                                dVar.c();
                            }
                            return Unit.f87273a;
                        case 4:
                            in.swiggy.android.tejas.f fVar2 = (in.swiggy.android.tejas.f) obj;
                            int i11 = GiftRevealFragment.y1;
                            in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar2 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                            fVar2.getClass();
                            eVar2.getClass();
                            if (fVar2 instanceof in.swiggy.android.tejas.h) {
                                in.swiggy.android.tejas.commons.api.models.a aVar3 = (in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar2).c();
                                Integer statusCode = aVar3.getStatusCode();
                                if (statusCode != null && statusCode.intValue() == 0) {
                                    z zVar = (z) aVar3.getData();
                                    in.swiggy.android.tejas.oldapi.network.responses.l giftRevealData = zVar != null ? zVar.getGiftRevealData() : null;
                                    if (giftRevealData != null) {
                                        String type = giftRevealData.getType();
                                        if (type != null) {
                                            int iHashCode = type.hashCode();
                                            if (iHashCode != -722568291) {
                                                if (iHashCode != 340052512) {
                                                    eVar2.b4((z) aVar3.getData());
                                                } else {
                                                    eVar2.b4((z) aVar3.getData());
                                                }
                                            } else if (type.equals(CTAData.TYPE_REFERRAL)) {
                                                eVar2.f60702j = null;
                                                eVar2.P.postValue(cVar);
                                            }
                                        }
                                    } else {
                                        eVar2.B.f(8);
                                        eVar2.b4((z) aVar3.getData());
                                    }
                                } else {
                                    eVar2.a4(new in.swiggy.android.tejas.commons.error.q("", null, null, null, null, 30));
                                }
                            } else {
                                if (!(fVar2 instanceof in.swiggy.android.tejas.g)) {
                                    p.j();
                                    return null;
                                }
                                eVar2.a4(((in.swiggy.android.tejas.g) fVar2).a());
                            }
                            return Unit.f87273a;
                        case 5:
                            in.swiggy.android.tejas.f fVar3 = (in.swiggy.android.tejas.f) obj;
                            int i12 = GiftRevealFragment.y1;
                            in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar3 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                            fVar3.getClass();
                            eVar3.getClass();
                            if ((fVar3 instanceof in.swiggy.android.tejas.h) || (fVar3 instanceof in.swiggy.android.tejas.g)) {
                                eVar3.P.postValue(cVar);
                                return Unit.f87273a;
                            }
                            p.j();
                            return null;
                        case 6:
                            in.swiggy.android.tejas.f fVar4 = (in.swiggy.android.tejas.f) obj;
                            int i13 = GiftRevealFragment.y1;
                            final in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar4 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                            fVar4.getClass();
                            eVar4.getClass();
                            eVar4.B.f(8);
                            if (fVar4 instanceof in.swiggy.android.tejas.h) {
                                if (eVar4.f60701i) {
                                    io.reactivex.processors.a aVar4 = eVar4.q;
                                    if (aVar4 == null) {
                                        Intrinsics.l("deeplinkProcessor");
                                        throw null;
                                    }
                                    aVar4.onNext(new in.swiggy.android.apputils.deeplink.a("", DeeplinkSource.NORMAL_DEEPLINK));
                                }
                                in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar4).c();
                                lVar.getClass();
                                if (lVar.i().isEmpty()) {
                                    cVarS3 = eVar4.S3();
                                } else {
                                    ListingCardEntity listingCardEntity = (ListingCardEntity) CollectionsKt.firstOrNull(lVar.i());
                                    if (listingCardEntity instanceof GiftRevealCardEntity) {
                                        GiftRevealCard data = ((GiftRevealCardEntity) listingCardEntity).getData();
                                        k kVar = eVar4.f60703k;
                                        if (kVar == null) {
                                            Intrinsics.l("resourceService");
                                            throw null;
                                        }
                                        String string = kVar.getString(in.swiggy.android.nux_kit.c.explore_swiggy);
                                        String widgetId = data.getWidgetId();
                                        String bannerId = data.getBannerId();
                                        String title2 = data.getTitle();
                                        String subTitle = data.getSubTitle();
                                        String str3 = eVar4.f60702j;
                                        Offer offer = data.getOffer();
                                        if (offer == null || (title = offer.getTitle()) == null) {
                                            upperCase = null;
                                        } else {
                                            upperCase = title.toUpperCase(Locale.ROOT);
                                            upperCase.getClass();
                                        }
                                        Offer offer2 = data.getOffer();
                                        String subTitle2 = offer2 != null ? offer2.getSubTitle() : null;
                                        Offer offer3 = data.getOffer();
                                        if (offer3 == null || (prefixOfferText = offer3.getPrefixOfferText()) == null) {
                                            str = null;
                                            upperCase2 = null;
                                        } else {
                                            str = null;
                                            upperCase2 = prefixOfferText.toUpperCase(Locale.ROOT);
                                            upperCase2.getClass();
                                        }
                                        Offer offer4 = data.getOffer();
                                        in.swiggy.android.composer.feature.onboarding.data.d dVar2 = new in.swiggy.android.composer.feature.onboarding.data.d(upperCase, subTitle2, upperCase2, offer4 != null ? offer4.getCouponCode() : str);
                                        Timer timer = data.getTimer();
                                        boolean zBooleanValue = (timer == null || (boolIsTimerEnabled = timer.isTimerEnabled()) == null) ? true : boolIsTimerEnabled.booleanValue();
                                        Timer timer2 = data.getTimer();
                                        Long expiryInSeconds = timer2 != null ? timer2.getExpiryInSeconds() : str;
                                        Timer timer3 = data.getTimer();
                                        in.swiggy.android.composer.feature.onboarding.data.e eVar5 = new in.swiggy.android.composer.feature.onboarding.data.e(zBooleanValue, expiryInSeconds, timer3 != null ? timer3.getPrefixText() : str);
                                        AccessibilityData accessibility = data.getAccessibility();
                                        String altText = accessibility != null ? accessibility.getAltText() : str;
                                        AccessibilityData accessibility2 = data.getAccessibility();
                                        in.swiggy.android.composer.feature.onboarding.data.a aVar5 = new in.swiggy.android.composer.feature.onboarding.data.a(altText, accessibility2 != null ? accessibility2.getAltTextCta() : str);
                                        CTAInfo action = data.getAction();
                                        String link = action != null ? action.getLink() : str;
                                        CTAInfo action2 = data.getAction();
                                        String type2 = action2 != null ? action2.getType() : str;
                                        CTAInfo action3 = data.getAction();
                                        if (!com.google.android.play.core.appupdate.b.t0(action3 != null ? action3.getText() : str)) {
                                            CTAInfo action4 = data.getAction();
                                            string = action4 != null ? action4.getText() : str;
                                        }
                                        cVarS3 = new in.swiggy.android.composer.feature.onboarding.data.c(widgetId, bannerId, title2, subTitle, str3, dVar2, eVar5, aVar5, new in.swiggy.android.composer.feature.onboarding.data.b(link, type2, string), data.getLottieId(), new Function2() { // from class: in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.c
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj2, Object obj3) {
                                                in.swiggy.android.analytics.gtm.c cVarF2;
                                                in.swiggy.android.analytics.interfaces.a aVar6;
                                                String str4 = (String) obj2;
                                                String str5 = (String) obj3;
                                                if (str4 == null) {
                                                    str4 = "";
                                                }
                                                if (str5 == null) {
                                                    str5 = "";
                                                }
                                                e eVar6 = eVar4;
                                                eVar6.getClass();
                                                in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar7 = eVar6.f60696d;
                                                aVar7.getClass();
                                                String strH = com.google.common.util.concurrent.c.h(com.google.common.util.concurrent.c.h("{}", "banner_id", str4), "banner_details", str5);
                                                in.swiggy.android.analytics.interfaces.a aVar8 = aVar7.f39125a;
                                                if (aVar8 != null && (cVarF2 = aVar8.f(9999, "onboarding-gift-reveal", "impression-offer-banner", "-", strH)) != null && (aVar6 = aVar7.f39125a) != null) {
                                                    aVar6.a(cVarF2);
                                                }
                                                return Unit.f87273a;
                                            }
                                        });
                                    } else {
                                        cVarS3 = eVar4.S3();
                                    }
                                }
                                in.swiggy.android.composer.feature.onboarding.data.e eVar6 = cVarS3.f38114g;
                                String strValueOf = eVar6.f38122a ? String.valueOf(eVar6.b) : "";
                                String str4 = cVarS3.f38110c;
                                String str5 = str4 != null ? str4 : "";
                                in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar6 = eVar4.f60696d;
                                aVar6.getClass();
                                String strH = com.google.common.util.concurrent.c.h(com.google.common.util.concurrent.c.h("{}", "header", str5), "timer", strValueOf);
                                in.swiggy.android.analytics.interfaces.a aVar7 = aVar6.f39125a;
                                if (aVar7 != null && (cVarF = aVar7.f(9999, "onboarding-gift-reveal", "-", "-", strH)) != null && (aVar = aVar6.f39125a) != null) {
                                    aVar.p(cVarF);
                                }
                                eVar4.P.postValue(new in.swiggy.android.nux.loginsignup.giftreveal.navigation.e(cVarS3));
                            } else {
                                if (!(fVar4 instanceof in.swiggy.android.tejas.g)) {
                                    p.j();
                                    return null;
                                }
                                eVar4.a4(new in.swiggy.android.tejas.commons.error.q("", null, null, null, null, 30));
                            }
                            return Unit.f87273a;
                        case 7:
                            int i14 = GiftRevealFragment.y1;
                            if (((Boolean) obj).booleanValue()) {
                                giftRevealFragment.e1.f62154d.invoke();
                            }
                            return Unit.f87273a;
                        default:
                            int i15 = GiftRevealFragment.y1;
                            ((d0) obj).getClass();
                            ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).g4();
                            return Unit.f87273a;
                    }
                }
            }));
        }
        in.swiggy.android.nux.loginsignup.g gVarA4 = A1();
        if (gVarA4 != null && (mutableLiveData = gVarA4.R) != null) {
            final int i6 = 6;
            mutableLiveData.observe(getViewLifecycleOwner(), new in.swiggy.android.mvvm.lifecycle.c(3, new Function1(this) { // from class: in.swiggy.android.nux.loginsignup.giftreveal.fragment.a
                public final /* synthetic */ GiftRevealFragment b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    in.swiggy.android.composer.feature.onboarding.data.c cVarS3;
                    in.swiggy.android.analytics.gtm.c cVarF;
                    in.swiggy.android.analytics.interfaces.a aVar;
                    String upperCase;
                    String str;
                    String upperCase2;
                    Boolean boolIsTimerEnabled;
                    String prefixOfferText;
                    String title;
                    int i7 = i6;
                    in.swiggy.android.nux.loginsignup.giftreveal.navigation.c cVar = in.swiggy.android.nux.loginsignup.giftreveal.navigation.c.f60675a;
                    GiftRevealFragment giftRevealFragment = this.b;
                    switch (i7) {
                        case 0:
                            in.swiggy.android.nux.loginsignup.giftreveal.navigation.f fVar = (in.swiggy.android.nux.loginsignup.giftreveal.navigation.f) obj;
                            int i8 = GiftRevealFragment.y1;
                            if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.b) {
                                in.swiggy.android.nux.loginsignup.g gVarA5 = giftRevealFragment.A1();
                                if (gVarA5 != null) {
                                    gVarA5.q4();
                                }
                            } else if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.a) {
                                in.swiggy.android.nux.loginsignup.g gVarA6 = giftRevealFragment.A1();
                                if (gVarA6 != null) {
                                    gVarA6.p4();
                                }
                            } else if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.c) {
                                in.swiggy.android.nux.loginsignup.g gVarA7 = giftRevealFragment.A1();
                                if (gVarA7 != null) {
                                    gVarA7.r4();
                                }
                            } else if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.e) {
                                in.swiggy.android.composer.feature.onboarding.data.c cVar2 = ((in.swiggy.android.nux.loginsignup.giftreveal.navigation.e) fVar).f60677a;
                                in.swiggy.android.widget.grid.rxcards.view.di.b.i0(giftRevealFragment.requireActivity(), true);
                                in.swiggy.android.widget.grid.rxcards.view.di.b.g0(giftRevealFragment.requireActivity(), false);
                                ComposeView composeView = ((m) giftRevealFragment.t1()).z;
                                composeView.setViewCompositionStrategy(n2.f8101a);
                                composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.instamartcommons.fragments.b(3, cVar2, giftRevealFragment), true, 2067079285));
                            }
                            return Unit.f87273a;
                        case 1:
                            String str2 = (String) obj;
                            int i9 = GiftRevealFragment.y1;
                            if (com.google.android.play.core.appupdate.b.v0(str2) && (giftRevealFragment.getActivity() instanceof AppCompatActivity)) {
                                c cVar3 = giftRevealFragment.A0;
                                if (cVar3 == null) {
                                    Intrinsics.l("deepLinkHandler");
                                    throw null;
                                }
                                Intent intent = new Intent();
                                intent.setData(Uri.parse(str2));
                                FragmentActivity activity = giftRevealFragment.getActivity();
                                activity.getClass();
                                cVar3.a(intent, (AppCompatActivity) activity, true);
                            }
                            return Unit.f87273a;
                        case 2:
                            j jVar = (j) obj;
                            int i10 = GiftRevealFragment.y1;
                            if ((jVar instanceof i) || (jVar instanceof in.swiggy.android.permission.h)) {
                                ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).f60699g.b();
                                ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).K.setValue(new l(new n(24, false, false)));
                            } else {
                                in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                                jVar.getClass();
                                eVar.getClass();
                                in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.a aVar2 = (in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.a) eVar.w.getF87262a();
                                aVar2.getClass();
                                boolean z = jVar instanceof in.swiggy.android.permission.g;
                                if (z) {
                                    aVar2.f60839i.setValue(Boolean.TRUE);
                                } else if ((jVar instanceof in.swiggy.android.permission.h) || (jVar instanceof i)) {
                                    aVar2.d();
                                }
                                if (z) {
                                    eVar.f60699g.a();
                                }
                            }
                            return Unit.f87273a;
                        case 3:
                            int i11 = GiftRevealFragment.y1;
                            if (((Boolean) obj).booleanValue()) {
                                d dVar = giftRevealFragment.c1;
                                if (dVar == null) {
                                    Intrinsics.l("gpsRequest");
                                    throw null;
                                }
                                dVar.c();
                            }
                            return Unit.f87273a;
                        case 4:
                            in.swiggy.android.tejas.f fVar2 = (in.swiggy.android.tejas.f) obj;
                            int i12 = GiftRevealFragment.y1;
                            in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar2 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                            fVar2.getClass();
                            eVar2.getClass();
                            if (fVar2 instanceof in.swiggy.android.tejas.h) {
                                in.swiggy.android.tejas.commons.api.models.a aVar3 = (in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar2).c();
                                Integer statusCode = aVar3.getStatusCode();
                                if (statusCode != null && statusCode.intValue() == 0) {
                                    z zVar = (z) aVar3.getData();
                                    in.swiggy.android.tejas.oldapi.network.responses.l giftRevealData = zVar != null ? zVar.getGiftRevealData() : null;
                                    if (giftRevealData != null) {
                                        String type = giftRevealData.getType();
                                        if (type != null) {
                                            int iHashCode = type.hashCode();
                                            if (iHashCode != -722568291) {
                                                if (iHashCode != 340052512) {
                                                    eVar2.b4((z) aVar3.getData());
                                                } else {
                                                    eVar2.b4((z) aVar3.getData());
                                                }
                                            } else if (type.equals(CTAData.TYPE_REFERRAL)) {
                                                eVar2.f60702j = null;
                                                eVar2.P.postValue(cVar);
                                            }
                                        }
                                    } else {
                                        eVar2.B.f(8);
                                        eVar2.b4((z) aVar3.getData());
                                    }
                                } else {
                                    eVar2.a4(new in.swiggy.android.tejas.commons.error.q("", null, null, null, null, 30));
                                }
                            } else {
                                if (!(fVar2 instanceof in.swiggy.android.tejas.g)) {
                                    p.j();
                                    return null;
                                }
                                eVar2.a4(((in.swiggy.android.tejas.g) fVar2).a());
                            }
                            return Unit.f87273a;
                        case 5:
                            in.swiggy.android.tejas.f fVar3 = (in.swiggy.android.tejas.f) obj;
                            int i13 = GiftRevealFragment.y1;
                            in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar3 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                            fVar3.getClass();
                            eVar3.getClass();
                            if ((fVar3 instanceof in.swiggy.android.tejas.h) || (fVar3 instanceof in.swiggy.android.tejas.g)) {
                                eVar3.P.postValue(cVar);
                                return Unit.f87273a;
                            }
                            p.j();
                            return null;
                        case 6:
                            in.swiggy.android.tejas.f fVar4 = (in.swiggy.android.tejas.f) obj;
                            int i14 = GiftRevealFragment.y1;
                            final in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar4 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                            fVar4.getClass();
                            eVar4.getClass();
                            eVar4.B.f(8);
                            if (fVar4 instanceof in.swiggy.android.tejas.h) {
                                if (eVar4.f60701i) {
                                    io.reactivex.processors.a aVar4 = eVar4.q;
                                    if (aVar4 == null) {
                                        Intrinsics.l("deeplinkProcessor");
                                        throw null;
                                    }
                                    aVar4.onNext(new in.swiggy.android.apputils.deeplink.a("", DeeplinkSource.NORMAL_DEEPLINK));
                                }
                                in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar4).c();
                                lVar.getClass();
                                if (lVar.i().isEmpty()) {
                                    cVarS3 = eVar4.S3();
                                } else {
                                    ListingCardEntity listingCardEntity = (ListingCardEntity) CollectionsKt.firstOrNull(lVar.i());
                                    if (listingCardEntity instanceof GiftRevealCardEntity) {
                                        GiftRevealCard data = ((GiftRevealCardEntity) listingCardEntity).getData();
                                        k kVar = eVar4.f60703k;
                                        if (kVar == null) {
                                            Intrinsics.l("resourceService");
                                            throw null;
                                        }
                                        String string = kVar.getString(in.swiggy.android.nux_kit.c.explore_swiggy);
                                        String widgetId = data.getWidgetId();
                                        String bannerId = data.getBannerId();
                                        String title2 = data.getTitle();
                                        String subTitle = data.getSubTitle();
                                        String str3 = eVar4.f60702j;
                                        Offer offer = data.getOffer();
                                        if (offer == null || (title = offer.getTitle()) == null) {
                                            upperCase = null;
                                        } else {
                                            upperCase = title.toUpperCase(Locale.ROOT);
                                            upperCase.getClass();
                                        }
                                        Offer offer2 = data.getOffer();
                                        String subTitle2 = offer2 != null ? offer2.getSubTitle() : null;
                                        Offer offer3 = data.getOffer();
                                        if (offer3 == null || (prefixOfferText = offer3.getPrefixOfferText()) == null) {
                                            str = null;
                                            upperCase2 = null;
                                        } else {
                                            str = null;
                                            upperCase2 = prefixOfferText.toUpperCase(Locale.ROOT);
                                            upperCase2.getClass();
                                        }
                                        Offer offer4 = data.getOffer();
                                        in.swiggy.android.composer.feature.onboarding.data.d dVar2 = new in.swiggy.android.composer.feature.onboarding.data.d(upperCase, subTitle2, upperCase2, offer4 != null ? offer4.getCouponCode() : str);
                                        Timer timer = data.getTimer();
                                        boolean zBooleanValue = (timer == null || (boolIsTimerEnabled = timer.isTimerEnabled()) == null) ? true : boolIsTimerEnabled.booleanValue();
                                        Timer timer2 = data.getTimer();
                                        Long expiryInSeconds = timer2 != null ? timer2.getExpiryInSeconds() : str;
                                        Timer timer3 = data.getTimer();
                                        in.swiggy.android.composer.feature.onboarding.data.e eVar5 = new in.swiggy.android.composer.feature.onboarding.data.e(zBooleanValue, expiryInSeconds, timer3 != null ? timer3.getPrefixText() : str);
                                        AccessibilityData accessibility = data.getAccessibility();
                                        String altText = accessibility != null ? accessibility.getAltText() : str;
                                        AccessibilityData accessibility2 = data.getAccessibility();
                                        in.swiggy.android.composer.feature.onboarding.data.a aVar5 = new in.swiggy.android.composer.feature.onboarding.data.a(altText, accessibility2 != null ? accessibility2.getAltTextCta() : str);
                                        CTAInfo action = data.getAction();
                                        String link = action != null ? action.getLink() : str;
                                        CTAInfo action2 = data.getAction();
                                        String type2 = action2 != null ? action2.getType() : str;
                                        CTAInfo action3 = data.getAction();
                                        if (!com.google.android.play.core.appupdate.b.t0(action3 != null ? action3.getText() : str)) {
                                            CTAInfo action4 = data.getAction();
                                            string = action4 != null ? action4.getText() : str;
                                        }
                                        cVarS3 = new in.swiggy.android.composer.feature.onboarding.data.c(widgetId, bannerId, title2, subTitle, str3, dVar2, eVar5, aVar5, new in.swiggy.android.composer.feature.onboarding.data.b(link, type2, string), data.getLottieId(), new Function2() { // from class: in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.c
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj2, Object obj3) {
                                                in.swiggy.android.analytics.gtm.c cVarF2;
                                                in.swiggy.android.analytics.interfaces.a aVar6;
                                                String str4 = (String) obj2;
                                                String str5 = (String) obj3;
                                                if (str4 == null) {
                                                    str4 = "";
                                                }
                                                if (str5 == null) {
                                                    str5 = "";
                                                }
                                                e eVar6 = eVar4;
                                                eVar6.getClass();
                                                in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar7 = eVar6.f60696d;
                                                aVar7.getClass();
                                                String strH = com.google.common.util.concurrent.c.h(com.google.common.util.concurrent.c.h("{}", "banner_id", str4), "banner_details", str5);
                                                in.swiggy.android.analytics.interfaces.a aVar8 = aVar7.f39125a;
                                                if (aVar8 != null && (cVarF2 = aVar8.f(9999, "onboarding-gift-reveal", "impression-offer-banner", "-", strH)) != null && (aVar6 = aVar7.f39125a) != null) {
                                                    aVar6.a(cVarF2);
                                                }
                                                return Unit.f87273a;
                                            }
                                        });
                                    } else {
                                        cVarS3 = eVar4.S3();
                                    }
                                }
                                in.swiggy.android.composer.feature.onboarding.data.e eVar6 = cVarS3.f38114g;
                                String strValueOf = eVar6.f38122a ? String.valueOf(eVar6.b) : "";
                                String str4 = cVarS3.f38110c;
                                String str5 = str4 != null ? str4 : "";
                                in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar6 = eVar4.f60696d;
                                aVar6.getClass();
                                String strH = com.google.common.util.concurrent.c.h(com.google.common.util.concurrent.c.h("{}", "header", str5), "timer", strValueOf);
                                in.swiggy.android.analytics.interfaces.a aVar7 = aVar6.f39125a;
                                if (aVar7 != null && (cVarF = aVar7.f(9999, "onboarding-gift-reveal", "-", "-", strH)) != null && (aVar = aVar6.f39125a) != null) {
                                    aVar.p(cVarF);
                                }
                                eVar4.P.postValue(new in.swiggy.android.nux.loginsignup.giftreveal.navigation.e(cVarS3));
                            } else {
                                if (!(fVar4 instanceof in.swiggy.android.tejas.g)) {
                                    p.j();
                                    return null;
                                }
                                eVar4.a4(new in.swiggy.android.tejas.commons.error.q("", null, null, null, null, 30));
                            }
                            return Unit.f87273a;
                        case 7:
                            int i15 = GiftRevealFragment.y1;
                            if (((Boolean) obj).booleanValue()) {
                                giftRevealFragment.e1.f62154d.invoke();
                            }
                            return Unit.f87273a;
                        default:
                            int i16 = GiftRevealFragment.y1;
                            ((d0) obj).getClass();
                            ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).g4();
                            return Unit.f87273a;
                    }
                }
            }));
        }
        final int i7 = 0;
        ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) u1()).T3().observe(getViewLifecycleOwner(), new in.swiggy.android.mvvm.lifecycle.c(3, new Function1(this) { // from class: in.swiggy.android.nux.loginsignup.giftreveal.fragment.a
            public final /* synthetic */ GiftRevealFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                in.swiggy.android.composer.feature.onboarding.data.c cVarS3;
                in.swiggy.android.analytics.gtm.c cVarF;
                in.swiggy.android.analytics.interfaces.a aVar;
                String upperCase;
                String str;
                String upperCase2;
                Boolean boolIsTimerEnabled;
                String prefixOfferText;
                String title;
                int i8 = i7;
                in.swiggy.android.nux.loginsignup.giftreveal.navigation.c cVar = in.swiggy.android.nux.loginsignup.giftreveal.navigation.c.f60675a;
                GiftRevealFragment giftRevealFragment = this.b;
                switch (i8) {
                    case 0:
                        in.swiggy.android.nux.loginsignup.giftreveal.navigation.f fVar = (in.swiggy.android.nux.loginsignup.giftreveal.navigation.f) obj;
                        int i9 = GiftRevealFragment.y1;
                        if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.b) {
                            in.swiggy.android.nux.loginsignup.g gVarA5 = giftRevealFragment.A1();
                            if (gVarA5 != null) {
                                gVarA5.q4();
                            }
                        } else if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.a) {
                            in.swiggy.android.nux.loginsignup.g gVarA6 = giftRevealFragment.A1();
                            if (gVarA6 != null) {
                                gVarA6.p4();
                            }
                        } else if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.c) {
                            in.swiggy.android.nux.loginsignup.g gVarA7 = giftRevealFragment.A1();
                            if (gVarA7 != null) {
                                gVarA7.r4();
                            }
                        } else if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.e) {
                            in.swiggy.android.composer.feature.onboarding.data.c cVar2 = ((in.swiggy.android.nux.loginsignup.giftreveal.navigation.e) fVar).f60677a;
                            in.swiggy.android.widget.grid.rxcards.view.di.b.i0(giftRevealFragment.requireActivity(), true);
                            in.swiggy.android.widget.grid.rxcards.view.di.b.g0(giftRevealFragment.requireActivity(), false);
                            ComposeView composeView = ((m) giftRevealFragment.t1()).z;
                            composeView.setViewCompositionStrategy(n2.f8101a);
                            composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.instamartcommons.fragments.b(3, cVar2, giftRevealFragment), true, 2067079285));
                        }
                        return Unit.f87273a;
                    case 1:
                        String str2 = (String) obj;
                        int i10 = GiftRevealFragment.y1;
                        if (com.google.android.play.core.appupdate.b.v0(str2) && (giftRevealFragment.getActivity() instanceof AppCompatActivity)) {
                            c cVar3 = giftRevealFragment.A0;
                            if (cVar3 == null) {
                                Intrinsics.l("deepLinkHandler");
                                throw null;
                            }
                            Intent intent = new Intent();
                            intent.setData(Uri.parse(str2));
                            FragmentActivity activity = giftRevealFragment.getActivity();
                            activity.getClass();
                            cVar3.a(intent, (AppCompatActivity) activity, true);
                        }
                        return Unit.f87273a;
                    case 2:
                        j jVar = (j) obj;
                        int i11 = GiftRevealFragment.y1;
                        if ((jVar instanceof i) || (jVar instanceof in.swiggy.android.permission.h)) {
                            ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).f60699g.b();
                            ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).K.setValue(new l(new n(24, false, false)));
                        } else {
                            in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                            jVar.getClass();
                            eVar.getClass();
                            in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.a aVar2 = (in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.a) eVar.w.getF87262a();
                            aVar2.getClass();
                            boolean z = jVar instanceof in.swiggy.android.permission.g;
                            if (z) {
                                aVar2.f60839i.setValue(Boolean.TRUE);
                            } else if ((jVar instanceof in.swiggy.android.permission.h) || (jVar instanceof i)) {
                                aVar2.d();
                            }
                            if (z) {
                                eVar.f60699g.a();
                            }
                        }
                        return Unit.f87273a;
                    case 3:
                        int i12 = GiftRevealFragment.y1;
                        if (((Boolean) obj).booleanValue()) {
                            d dVar = giftRevealFragment.c1;
                            if (dVar == null) {
                                Intrinsics.l("gpsRequest");
                                throw null;
                            }
                            dVar.c();
                        }
                        return Unit.f87273a;
                    case 4:
                        in.swiggy.android.tejas.f fVar2 = (in.swiggy.android.tejas.f) obj;
                        int i13 = GiftRevealFragment.y1;
                        in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar2 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                        fVar2.getClass();
                        eVar2.getClass();
                        if (fVar2 instanceof in.swiggy.android.tejas.h) {
                            in.swiggy.android.tejas.commons.api.models.a aVar3 = (in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar2).c();
                            Integer statusCode = aVar3.getStatusCode();
                            if (statusCode != null && statusCode.intValue() == 0) {
                                z zVar = (z) aVar3.getData();
                                in.swiggy.android.tejas.oldapi.network.responses.l giftRevealData = zVar != null ? zVar.getGiftRevealData() : null;
                                if (giftRevealData != null) {
                                    String type = giftRevealData.getType();
                                    if (type != null) {
                                        int iHashCode = type.hashCode();
                                        if (iHashCode != -722568291) {
                                            if (iHashCode != 340052512) {
                                                eVar2.b4((z) aVar3.getData());
                                            } else {
                                                eVar2.b4((z) aVar3.getData());
                                            }
                                        } else if (type.equals(CTAData.TYPE_REFERRAL)) {
                                            eVar2.f60702j = null;
                                            eVar2.P.postValue(cVar);
                                        }
                                    }
                                } else {
                                    eVar2.B.f(8);
                                    eVar2.b4((z) aVar3.getData());
                                }
                            } else {
                                eVar2.a4(new in.swiggy.android.tejas.commons.error.q("", null, null, null, null, 30));
                            }
                        } else {
                            if (!(fVar2 instanceof in.swiggy.android.tejas.g)) {
                                p.j();
                                return null;
                            }
                            eVar2.a4(((in.swiggy.android.tejas.g) fVar2).a());
                        }
                        return Unit.f87273a;
                    case 5:
                        in.swiggy.android.tejas.f fVar3 = (in.swiggy.android.tejas.f) obj;
                        int i14 = GiftRevealFragment.y1;
                        in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar3 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                        fVar3.getClass();
                        eVar3.getClass();
                        if ((fVar3 instanceof in.swiggy.android.tejas.h) || (fVar3 instanceof in.swiggy.android.tejas.g)) {
                            eVar3.P.postValue(cVar);
                            return Unit.f87273a;
                        }
                        p.j();
                        return null;
                    case 6:
                        in.swiggy.android.tejas.f fVar4 = (in.swiggy.android.tejas.f) obj;
                        int i15 = GiftRevealFragment.y1;
                        final in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar4 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                        fVar4.getClass();
                        eVar4.getClass();
                        eVar4.B.f(8);
                        if (fVar4 instanceof in.swiggy.android.tejas.h) {
                            if (eVar4.f60701i) {
                                io.reactivex.processors.a aVar4 = eVar4.q;
                                if (aVar4 == null) {
                                    Intrinsics.l("deeplinkProcessor");
                                    throw null;
                                }
                                aVar4.onNext(new in.swiggy.android.apputils.deeplink.a("", DeeplinkSource.NORMAL_DEEPLINK));
                            }
                            in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar4).c();
                            lVar.getClass();
                            if (lVar.i().isEmpty()) {
                                cVarS3 = eVar4.S3();
                            } else {
                                ListingCardEntity listingCardEntity = (ListingCardEntity) CollectionsKt.firstOrNull(lVar.i());
                                if (listingCardEntity instanceof GiftRevealCardEntity) {
                                    GiftRevealCard data = ((GiftRevealCardEntity) listingCardEntity).getData();
                                    k kVar = eVar4.f60703k;
                                    if (kVar == null) {
                                        Intrinsics.l("resourceService");
                                        throw null;
                                    }
                                    String string = kVar.getString(in.swiggy.android.nux_kit.c.explore_swiggy);
                                    String widgetId = data.getWidgetId();
                                    String bannerId = data.getBannerId();
                                    String title2 = data.getTitle();
                                    String subTitle = data.getSubTitle();
                                    String str3 = eVar4.f60702j;
                                    Offer offer = data.getOffer();
                                    if (offer == null || (title = offer.getTitle()) == null) {
                                        upperCase = null;
                                    } else {
                                        upperCase = title.toUpperCase(Locale.ROOT);
                                        upperCase.getClass();
                                    }
                                    Offer offer2 = data.getOffer();
                                    String subTitle2 = offer2 != null ? offer2.getSubTitle() : null;
                                    Offer offer3 = data.getOffer();
                                    if (offer3 == null || (prefixOfferText = offer3.getPrefixOfferText()) == null) {
                                        str = null;
                                        upperCase2 = null;
                                    } else {
                                        str = null;
                                        upperCase2 = prefixOfferText.toUpperCase(Locale.ROOT);
                                        upperCase2.getClass();
                                    }
                                    Offer offer4 = data.getOffer();
                                    in.swiggy.android.composer.feature.onboarding.data.d dVar2 = new in.swiggy.android.composer.feature.onboarding.data.d(upperCase, subTitle2, upperCase2, offer4 != null ? offer4.getCouponCode() : str);
                                    Timer timer = data.getTimer();
                                    boolean zBooleanValue = (timer == null || (boolIsTimerEnabled = timer.isTimerEnabled()) == null) ? true : boolIsTimerEnabled.booleanValue();
                                    Timer timer2 = data.getTimer();
                                    Long expiryInSeconds = timer2 != null ? timer2.getExpiryInSeconds() : str;
                                    Timer timer3 = data.getTimer();
                                    in.swiggy.android.composer.feature.onboarding.data.e eVar5 = new in.swiggy.android.composer.feature.onboarding.data.e(zBooleanValue, expiryInSeconds, timer3 != null ? timer3.getPrefixText() : str);
                                    AccessibilityData accessibility = data.getAccessibility();
                                    String altText = accessibility != null ? accessibility.getAltText() : str;
                                    AccessibilityData accessibility2 = data.getAccessibility();
                                    in.swiggy.android.composer.feature.onboarding.data.a aVar5 = new in.swiggy.android.composer.feature.onboarding.data.a(altText, accessibility2 != null ? accessibility2.getAltTextCta() : str);
                                    CTAInfo action = data.getAction();
                                    String link = action != null ? action.getLink() : str;
                                    CTAInfo action2 = data.getAction();
                                    String type2 = action2 != null ? action2.getType() : str;
                                    CTAInfo action3 = data.getAction();
                                    if (!com.google.android.play.core.appupdate.b.t0(action3 != null ? action3.getText() : str)) {
                                        CTAInfo action4 = data.getAction();
                                        string = action4 != null ? action4.getText() : str;
                                    }
                                    cVarS3 = new in.swiggy.android.composer.feature.onboarding.data.c(widgetId, bannerId, title2, subTitle, str3, dVar2, eVar5, aVar5, new in.swiggy.android.composer.feature.onboarding.data.b(link, type2, string), data.getLottieId(), new Function2() { // from class: in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.c
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj2, Object obj3) {
                                            in.swiggy.android.analytics.gtm.c cVarF2;
                                            in.swiggy.android.analytics.interfaces.a aVar6;
                                            String str4 = (String) obj2;
                                            String str5 = (String) obj3;
                                            if (str4 == null) {
                                                str4 = "";
                                            }
                                            if (str5 == null) {
                                                str5 = "";
                                            }
                                            e eVar6 = eVar4;
                                            eVar6.getClass();
                                            in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar7 = eVar6.f60696d;
                                            aVar7.getClass();
                                            String strH = com.google.common.util.concurrent.c.h(com.google.common.util.concurrent.c.h("{}", "banner_id", str4), "banner_details", str5);
                                            in.swiggy.android.analytics.interfaces.a aVar8 = aVar7.f39125a;
                                            if (aVar8 != null && (cVarF2 = aVar8.f(9999, "onboarding-gift-reveal", "impression-offer-banner", "-", strH)) != null && (aVar6 = aVar7.f39125a) != null) {
                                                aVar6.a(cVarF2);
                                            }
                                            return Unit.f87273a;
                                        }
                                    });
                                } else {
                                    cVarS3 = eVar4.S3();
                                }
                            }
                            in.swiggy.android.composer.feature.onboarding.data.e eVar6 = cVarS3.f38114g;
                            String strValueOf = eVar6.f38122a ? String.valueOf(eVar6.b) : "";
                            String str4 = cVarS3.f38110c;
                            String str5 = str4 != null ? str4 : "";
                            in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar6 = eVar4.f60696d;
                            aVar6.getClass();
                            String strH = com.google.common.util.concurrent.c.h(com.google.common.util.concurrent.c.h("{}", "header", str5), "timer", strValueOf);
                            in.swiggy.android.analytics.interfaces.a aVar7 = aVar6.f39125a;
                            if (aVar7 != null && (cVarF = aVar7.f(9999, "onboarding-gift-reveal", "-", "-", strH)) != null && (aVar = aVar6.f39125a) != null) {
                                aVar.p(cVarF);
                            }
                            eVar4.P.postValue(new in.swiggy.android.nux.loginsignup.giftreveal.navigation.e(cVarS3));
                        } else {
                            if (!(fVar4 instanceof in.swiggy.android.tejas.g)) {
                                p.j();
                                return null;
                            }
                            eVar4.a4(new in.swiggy.android.tejas.commons.error.q("", null, null, null, null, 30));
                        }
                        return Unit.f87273a;
                    case 7:
                        int i16 = GiftRevealFragment.y1;
                        if (((Boolean) obj).booleanValue()) {
                            giftRevealFragment.e1.f62154d.invoke();
                        }
                        return Unit.f87273a;
                    default:
                        int i17 = GiftRevealFragment.y1;
                        ((d0) obj).getClass();
                        ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).g4();
                        return Unit.f87273a;
                }
            }
        }));
        in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) u1();
        eVar.c4(eVar.X3());
        in.swiggy.android.nux.onboarding.services.c cVar = this.p0;
        if (cVar == null) {
            Intrinsics.l("loginSignupFragmentService");
            throw null;
        }
        in.swiggy.android.nux.onboarding.services.interfaces.a aVar = this.C0;
        if (aVar == null) {
            Intrinsics.l("loginSignupBindingService");
            throw null;
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        new com.facebook.applinks.c(cVar, aVar, viewLifecycleOwner, ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) u1()).V3());
        final int i8 = 1;
        ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) u1()).U3().observe(getViewLifecycleOwner(), new in.swiggy.android.mvvm.lifecycle.c(3, new Function1(this) { // from class: in.swiggy.android.nux.loginsignup.giftreveal.fragment.a
            public final /* synthetic */ GiftRevealFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                in.swiggy.android.composer.feature.onboarding.data.c cVarS3;
                in.swiggy.android.analytics.gtm.c cVarF;
                in.swiggy.android.analytics.interfaces.a aVar2;
                String upperCase;
                String str;
                String upperCase2;
                Boolean boolIsTimerEnabled;
                String prefixOfferText;
                String title;
                int i9 = i8;
                in.swiggy.android.nux.loginsignup.giftreveal.navigation.c cVar2 = in.swiggy.android.nux.loginsignup.giftreveal.navigation.c.f60675a;
                GiftRevealFragment giftRevealFragment = this.b;
                switch (i9) {
                    case 0:
                        in.swiggy.android.nux.loginsignup.giftreveal.navigation.f fVar = (in.swiggy.android.nux.loginsignup.giftreveal.navigation.f) obj;
                        int i10 = GiftRevealFragment.y1;
                        if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.b) {
                            in.swiggy.android.nux.loginsignup.g gVarA5 = giftRevealFragment.A1();
                            if (gVarA5 != null) {
                                gVarA5.q4();
                            }
                        } else if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.a) {
                            in.swiggy.android.nux.loginsignup.g gVarA6 = giftRevealFragment.A1();
                            if (gVarA6 != null) {
                                gVarA6.p4();
                            }
                        } else if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.c) {
                            in.swiggy.android.nux.loginsignup.g gVarA7 = giftRevealFragment.A1();
                            if (gVarA7 != null) {
                                gVarA7.r4();
                            }
                        } else if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.e) {
                            in.swiggy.android.composer.feature.onboarding.data.c cVar3 = ((in.swiggy.android.nux.loginsignup.giftreveal.navigation.e) fVar).f60677a;
                            in.swiggy.android.widget.grid.rxcards.view.di.b.i0(giftRevealFragment.requireActivity(), true);
                            in.swiggy.android.widget.grid.rxcards.view.di.b.g0(giftRevealFragment.requireActivity(), false);
                            ComposeView composeView = ((m) giftRevealFragment.t1()).z;
                            composeView.setViewCompositionStrategy(n2.f8101a);
                            composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.instamartcommons.fragments.b(3, cVar3, giftRevealFragment), true, 2067079285));
                        }
                        return Unit.f87273a;
                    case 1:
                        String str2 = (String) obj;
                        int i11 = GiftRevealFragment.y1;
                        if (com.google.android.play.core.appupdate.b.v0(str2) && (giftRevealFragment.getActivity() instanceof AppCompatActivity)) {
                            c cVar4 = giftRevealFragment.A0;
                            if (cVar4 == null) {
                                Intrinsics.l("deepLinkHandler");
                                throw null;
                            }
                            Intent intent = new Intent();
                            intent.setData(Uri.parse(str2));
                            FragmentActivity activity = giftRevealFragment.getActivity();
                            activity.getClass();
                            cVar4.a(intent, (AppCompatActivity) activity, true);
                        }
                        return Unit.f87273a;
                    case 2:
                        j jVar = (j) obj;
                        int i12 = GiftRevealFragment.y1;
                        if ((jVar instanceof i) || (jVar instanceof in.swiggy.android.permission.h)) {
                            ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).f60699g.b();
                            ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).K.setValue(new l(new n(24, false, false)));
                        } else {
                            in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar2 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                            jVar.getClass();
                            eVar2.getClass();
                            in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.a aVar3 = (in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.a) eVar2.w.getF87262a();
                            aVar3.getClass();
                            boolean z = jVar instanceof in.swiggy.android.permission.g;
                            if (z) {
                                aVar3.f60839i.setValue(Boolean.TRUE);
                            } else if ((jVar instanceof in.swiggy.android.permission.h) || (jVar instanceof i)) {
                                aVar3.d();
                            }
                            if (z) {
                                eVar2.f60699g.a();
                            }
                        }
                        return Unit.f87273a;
                    case 3:
                        int i13 = GiftRevealFragment.y1;
                        if (((Boolean) obj).booleanValue()) {
                            d dVar = giftRevealFragment.c1;
                            if (dVar == null) {
                                Intrinsics.l("gpsRequest");
                                throw null;
                            }
                            dVar.c();
                        }
                        return Unit.f87273a;
                    case 4:
                        in.swiggy.android.tejas.f fVar2 = (in.swiggy.android.tejas.f) obj;
                        int i14 = GiftRevealFragment.y1;
                        in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar3 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                        fVar2.getClass();
                        eVar3.getClass();
                        if (fVar2 instanceof in.swiggy.android.tejas.h) {
                            in.swiggy.android.tejas.commons.api.models.a aVar4 = (in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar2).c();
                            Integer statusCode = aVar4.getStatusCode();
                            if (statusCode != null && statusCode.intValue() == 0) {
                                z zVar = (z) aVar4.getData();
                                in.swiggy.android.tejas.oldapi.network.responses.l giftRevealData = zVar != null ? zVar.getGiftRevealData() : null;
                                if (giftRevealData != null) {
                                    String type = giftRevealData.getType();
                                    if (type != null) {
                                        int iHashCode = type.hashCode();
                                        if (iHashCode != -722568291) {
                                            if (iHashCode != 340052512) {
                                                eVar3.b4((z) aVar4.getData());
                                            } else {
                                                eVar3.b4((z) aVar4.getData());
                                            }
                                        } else if (type.equals(CTAData.TYPE_REFERRAL)) {
                                            eVar3.f60702j = null;
                                            eVar3.P.postValue(cVar2);
                                        }
                                    }
                                } else {
                                    eVar3.B.f(8);
                                    eVar3.b4((z) aVar4.getData());
                                }
                            } else {
                                eVar3.a4(new in.swiggy.android.tejas.commons.error.q("", null, null, null, null, 30));
                            }
                        } else {
                            if (!(fVar2 instanceof in.swiggy.android.tejas.g)) {
                                p.j();
                                return null;
                            }
                            eVar3.a4(((in.swiggy.android.tejas.g) fVar2).a());
                        }
                        return Unit.f87273a;
                    case 5:
                        in.swiggy.android.tejas.f fVar3 = (in.swiggy.android.tejas.f) obj;
                        int i15 = GiftRevealFragment.y1;
                        in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar4 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                        fVar3.getClass();
                        eVar4.getClass();
                        if ((fVar3 instanceof in.swiggy.android.tejas.h) || (fVar3 instanceof in.swiggy.android.tejas.g)) {
                            eVar4.P.postValue(cVar2);
                            return Unit.f87273a;
                        }
                        p.j();
                        return null;
                    case 6:
                        in.swiggy.android.tejas.f fVar4 = (in.swiggy.android.tejas.f) obj;
                        int i16 = GiftRevealFragment.y1;
                        final in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar5 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                        fVar4.getClass();
                        eVar5.getClass();
                        eVar5.B.f(8);
                        if (fVar4 instanceof in.swiggy.android.tejas.h) {
                            if (eVar5.f60701i) {
                                io.reactivex.processors.a aVar5 = eVar5.q;
                                if (aVar5 == null) {
                                    Intrinsics.l("deeplinkProcessor");
                                    throw null;
                                }
                                aVar5.onNext(new in.swiggy.android.apputils.deeplink.a("", DeeplinkSource.NORMAL_DEEPLINK));
                            }
                            in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar4).c();
                            lVar.getClass();
                            if (lVar.i().isEmpty()) {
                                cVarS3 = eVar5.S3();
                            } else {
                                ListingCardEntity listingCardEntity = (ListingCardEntity) CollectionsKt.firstOrNull(lVar.i());
                                if (listingCardEntity instanceof GiftRevealCardEntity) {
                                    GiftRevealCard data = ((GiftRevealCardEntity) listingCardEntity).getData();
                                    k kVar = eVar5.f60703k;
                                    if (kVar == null) {
                                        Intrinsics.l("resourceService");
                                        throw null;
                                    }
                                    String string = kVar.getString(in.swiggy.android.nux_kit.c.explore_swiggy);
                                    String widgetId = data.getWidgetId();
                                    String bannerId = data.getBannerId();
                                    String title2 = data.getTitle();
                                    String subTitle = data.getSubTitle();
                                    String str3 = eVar5.f60702j;
                                    Offer offer = data.getOffer();
                                    if (offer == null || (title = offer.getTitle()) == null) {
                                        upperCase = null;
                                    } else {
                                        upperCase = title.toUpperCase(Locale.ROOT);
                                        upperCase.getClass();
                                    }
                                    Offer offer2 = data.getOffer();
                                    String subTitle2 = offer2 != null ? offer2.getSubTitle() : null;
                                    Offer offer3 = data.getOffer();
                                    if (offer3 == null || (prefixOfferText = offer3.getPrefixOfferText()) == null) {
                                        str = null;
                                        upperCase2 = null;
                                    } else {
                                        str = null;
                                        upperCase2 = prefixOfferText.toUpperCase(Locale.ROOT);
                                        upperCase2.getClass();
                                    }
                                    Offer offer4 = data.getOffer();
                                    in.swiggy.android.composer.feature.onboarding.data.d dVar2 = new in.swiggy.android.composer.feature.onboarding.data.d(upperCase, subTitle2, upperCase2, offer4 != null ? offer4.getCouponCode() : str);
                                    Timer timer = data.getTimer();
                                    boolean zBooleanValue = (timer == null || (boolIsTimerEnabled = timer.isTimerEnabled()) == null) ? true : boolIsTimerEnabled.booleanValue();
                                    Timer timer2 = data.getTimer();
                                    Long expiryInSeconds = timer2 != null ? timer2.getExpiryInSeconds() : str;
                                    Timer timer3 = data.getTimer();
                                    in.swiggy.android.composer.feature.onboarding.data.e eVar6 = new in.swiggy.android.composer.feature.onboarding.data.e(zBooleanValue, expiryInSeconds, timer3 != null ? timer3.getPrefixText() : str);
                                    AccessibilityData accessibility = data.getAccessibility();
                                    String altText = accessibility != null ? accessibility.getAltText() : str;
                                    AccessibilityData accessibility2 = data.getAccessibility();
                                    in.swiggy.android.composer.feature.onboarding.data.a aVar6 = new in.swiggy.android.composer.feature.onboarding.data.a(altText, accessibility2 != null ? accessibility2.getAltTextCta() : str);
                                    CTAInfo action = data.getAction();
                                    String link = action != null ? action.getLink() : str;
                                    CTAInfo action2 = data.getAction();
                                    String type2 = action2 != null ? action2.getType() : str;
                                    CTAInfo action3 = data.getAction();
                                    if (!com.google.android.play.core.appupdate.b.t0(action3 != null ? action3.getText() : str)) {
                                        CTAInfo action4 = data.getAction();
                                        string = action4 != null ? action4.getText() : str;
                                    }
                                    cVarS3 = new in.swiggy.android.composer.feature.onboarding.data.c(widgetId, bannerId, title2, subTitle, str3, dVar2, eVar6, aVar6, new in.swiggy.android.composer.feature.onboarding.data.b(link, type2, string), data.getLottieId(), new Function2() { // from class: in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.c
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj2, Object obj3) {
                                            in.swiggy.android.analytics.gtm.c cVarF2;
                                            in.swiggy.android.analytics.interfaces.a aVar7;
                                            String str4 = (String) obj2;
                                            String str5 = (String) obj3;
                                            if (str4 == null) {
                                                str4 = "";
                                            }
                                            if (str5 == null) {
                                                str5 = "";
                                            }
                                            e eVar7 = eVar5;
                                            eVar7.getClass();
                                            in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar8 = eVar7.f60696d;
                                            aVar8.getClass();
                                            String strH = com.google.common.util.concurrent.c.h(com.google.common.util.concurrent.c.h("{}", "banner_id", str4), "banner_details", str5);
                                            in.swiggy.android.analytics.interfaces.a aVar9 = aVar8.f39125a;
                                            if (aVar9 != null && (cVarF2 = aVar9.f(9999, "onboarding-gift-reveal", "impression-offer-banner", "-", strH)) != null && (aVar7 = aVar8.f39125a) != null) {
                                                aVar7.a(cVarF2);
                                            }
                                            return Unit.f87273a;
                                        }
                                    });
                                } else {
                                    cVarS3 = eVar5.S3();
                                }
                            }
                            in.swiggy.android.composer.feature.onboarding.data.e eVar7 = cVarS3.f38114g;
                            String strValueOf = eVar7.f38122a ? String.valueOf(eVar7.b) : "";
                            String str4 = cVarS3.f38110c;
                            String str5 = str4 != null ? str4 : "";
                            in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar7 = eVar5.f60696d;
                            aVar7.getClass();
                            String strH = com.google.common.util.concurrent.c.h(com.google.common.util.concurrent.c.h("{}", "header", str5), "timer", strValueOf);
                            in.swiggy.android.analytics.interfaces.a aVar8 = aVar7.f39125a;
                            if (aVar8 != null && (cVarF = aVar8.f(9999, "onboarding-gift-reveal", "-", "-", strH)) != null && (aVar2 = aVar7.f39125a) != null) {
                                aVar2.p(cVarF);
                            }
                            eVar5.P.postValue(new in.swiggy.android.nux.loginsignup.giftreveal.navigation.e(cVarS3));
                        } else {
                            if (!(fVar4 instanceof in.swiggy.android.tejas.g)) {
                                p.j();
                                return null;
                            }
                            eVar5.a4(new in.swiggy.android.tejas.commons.error.q("", null, null, null, null, 30));
                        }
                        return Unit.f87273a;
                    case 7:
                        int i17 = GiftRevealFragment.y1;
                        if (((Boolean) obj).booleanValue()) {
                            giftRevealFragment.e1.f62154d.invoke();
                        }
                        return Unit.f87273a;
                    default:
                        int i18 = GiftRevealFragment.y1;
                        ((d0) obj).getClass();
                        ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).g4();
                        return Unit.f87273a;
                }
            }
        }));
        ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) u1()).R3();
        final int i9 = 7;
        ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) u1()).Z3().observe(getViewLifecycleOwner(), new in.swiggy.android.mvvm.lifecycle.c(3, new Function1(this) { // from class: in.swiggy.android.nux.loginsignup.giftreveal.fragment.a
            public final /* synthetic */ GiftRevealFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                in.swiggy.android.composer.feature.onboarding.data.c cVarS3;
                in.swiggy.android.analytics.gtm.c cVarF;
                in.swiggy.android.analytics.interfaces.a aVar2;
                String upperCase;
                String str;
                String upperCase2;
                Boolean boolIsTimerEnabled;
                String prefixOfferText;
                String title;
                int i10 = i9;
                in.swiggy.android.nux.loginsignup.giftreveal.navigation.c cVar2 = in.swiggy.android.nux.loginsignup.giftreveal.navigation.c.f60675a;
                GiftRevealFragment giftRevealFragment = this.b;
                switch (i10) {
                    case 0:
                        in.swiggy.android.nux.loginsignup.giftreveal.navigation.f fVar = (in.swiggy.android.nux.loginsignup.giftreveal.navigation.f) obj;
                        int i11 = GiftRevealFragment.y1;
                        if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.b) {
                            in.swiggy.android.nux.loginsignup.g gVarA5 = giftRevealFragment.A1();
                            if (gVarA5 != null) {
                                gVarA5.q4();
                            }
                        } else if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.a) {
                            in.swiggy.android.nux.loginsignup.g gVarA6 = giftRevealFragment.A1();
                            if (gVarA6 != null) {
                                gVarA6.p4();
                            }
                        } else if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.c) {
                            in.swiggy.android.nux.loginsignup.g gVarA7 = giftRevealFragment.A1();
                            if (gVarA7 != null) {
                                gVarA7.r4();
                            }
                        } else if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.e) {
                            in.swiggy.android.composer.feature.onboarding.data.c cVar3 = ((in.swiggy.android.nux.loginsignup.giftreveal.navigation.e) fVar).f60677a;
                            in.swiggy.android.widget.grid.rxcards.view.di.b.i0(giftRevealFragment.requireActivity(), true);
                            in.swiggy.android.widget.grid.rxcards.view.di.b.g0(giftRevealFragment.requireActivity(), false);
                            ComposeView composeView = ((m) giftRevealFragment.t1()).z;
                            composeView.setViewCompositionStrategy(n2.f8101a);
                            composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.instamartcommons.fragments.b(3, cVar3, giftRevealFragment), true, 2067079285));
                        }
                        return Unit.f87273a;
                    case 1:
                        String str2 = (String) obj;
                        int i12 = GiftRevealFragment.y1;
                        if (com.google.android.play.core.appupdate.b.v0(str2) && (giftRevealFragment.getActivity() instanceof AppCompatActivity)) {
                            c cVar4 = giftRevealFragment.A0;
                            if (cVar4 == null) {
                                Intrinsics.l("deepLinkHandler");
                                throw null;
                            }
                            Intent intent = new Intent();
                            intent.setData(Uri.parse(str2));
                            FragmentActivity activity = giftRevealFragment.getActivity();
                            activity.getClass();
                            cVar4.a(intent, (AppCompatActivity) activity, true);
                        }
                        return Unit.f87273a;
                    case 2:
                        j jVar = (j) obj;
                        int i13 = GiftRevealFragment.y1;
                        if ((jVar instanceof i) || (jVar instanceof in.swiggy.android.permission.h)) {
                            ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).f60699g.b();
                            ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).K.setValue(new l(new n(24, false, false)));
                        } else {
                            in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar2 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                            jVar.getClass();
                            eVar2.getClass();
                            in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.a aVar3 = (in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.a) eVar2.w.getF87262a();
                            aVar3.getClass();
                            boolean z = jVar instanceof in.swiggy.android.permission.g;
                            if (z) {
                                aVar3.f60839i.setValue(Boolean.TRUE);
                            } else if ((jVar instanceof in.swiggy.android.permission.h) || (jVar instanceof i)) {
                                aVar3.d();
                            }
                            if (z) {
                                eVar2.f60699g.a();
                            }
                        }
                        return Unit.f87273a;
                    case 3:
                        int i14 = GiftRevealFragment.y1;
                        if (((Boolean) obj).booleanValue()) {
                            d dVar = giftRevealFragment.c1;
                            if (dVar == null) {
                                Intrinsics.l("gpsRequest");
                                throw null;
                            }
                            dVar.c();
                        }
                        return Unit.f87273a;
                    case 4:
                        in.swiggy.android.tejas.f fVar2 = (in.swiggy.android.tejas.f) obj;
                        int i15 = GiftRevealFragment.y1;
                        in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar3 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                        fVar2.getClass();
                        eVar3.getClass();
                        if (fVar2 instanceof in.swiggy.android.tejas.h) {
                            in.swiggy.android.tejas.commons.api.models.a aVar4 = (in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar2).c();
                            Integer statusCode = aVar4.getStatusCode();
                            if (statusCode != null && statusCode.intValue() == 0) {
                                z zVar = (z) aVar4.getData();
                                in.swiggy.android.tejas.oldapi.network.responses.l giftRevealData = zVar != null ? zVar.getGiftRevealData() : null;
                                if (giftRevealData != null) {
                                    String type = giftRevealData.getType();
                                    if (type != null) {
                                        int iHashCode = type.hashCode();
                                        if (iHashCode != -722568291) {
                                            if (iHashCode != 340052512) {
                                                eVar3.b4((z) aVar4.getData());
                                            } else {
                                                eVar3.b4((z) aVar4.getData());
                                            }
                                        } else if (type.equals(CTAData.TYPE_REFERRAL)) {
                                            eVar3.f60702j = null;
                                            eVar3.P.postValue(cVar2);
                                        }
                                    }
                                } else {
                                    eVar3.B.f(8);
                                    eVar3.b4((z) aVar4.getData());
                                }
                            } else {
                                eVar3.a4(new in.swiggy.android.tejas.commons.error.q("", null, null, null, null, 30));
                            }
                        } else {
                            if (!(fVar2 instanceof in.swiggy.android.tejas.g)) {
                                p.j();
                                return null;
                            }
                            eVar3.a4(((in.swiggy.android.tejas.g) fVar2).a());
                        }
                        return Unit.f87273a;
                    case 5:
                        in.swiggy.android.tejas.f fVar3 = (in.swiggy.android.tejas.f) obj;
                        int i16 = GiftRevealFragment.y1;
                        in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar4 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                        fVar3.getClass();
                        eVar4.getClass();
                        if ((fVar3 instanceof in.swiggy.android.tejas.h) || (fVar3 instanceof in.swiggy.android.tejas.g)) {
                            eVar4.P.postValue(cVar2);
                            return Unit.f87273a;
                        }
                        p.j();
                        return null;
                    case 6:
                        in.swiggy.android.tejas.f fVar4 = (in.swiggy.android.tejas.f) obj;
                        int i17 = GiftRevealFragment.y1;
                        final in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar5 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                        fVar4.getClass();
                        eVar5.getClass();
                        eVar5.B.f(8);
                        if (fVar4 instanceof in.swiggy.android.tejas.h) {
                            if (eVar5.f60701i) {
                                io.reactivex.processors.a aVar5 = eVar5.q;
                                if (aVar5 == null) {
                                    Intrinsics.l("deeplinkProcessor");
                                    throw null;
                                }
                                aVar5.onNext(new in.swiggy.android.apputils.deeplink.a("", DeeplinkSource.NORMAL_DEEPLINK));
                            }
                            in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar4).c();
                            lVar.getClass();
                            if (lVar.i().isEmpty()) {
                                cVarS3 = eVar5.S3();
                            } else {
                                ListingCardEntity listingCardEntity = (ListingCardEntity) CollectionsKt.firstOrNull(lVar.i());
                                if (listingCardEntity instanceof GiftRevealCardEntity) {
                                    GiftRevealCard data = ((GiftRevealCardEntity) listingCardEntity).getData();
                                    k kVar = eVar5.f60703k;
                                    if (kVar == null) {
                                        Intrinsics.l("resourceService");
                                        throw null;
                                    }
                                    String string = kVar.getString(in.swiggy.android.nux_kit.c.explore_swiggy);
                                    String widgetId = data.getWidgetId();
                                    String bannerId = data.getBannerId();
                                    String title2 = data.getTitle();
                                    String subTitle = data.getSubTitle();
                                    String str3 = eVar5.f60702j;
                                    Offer offer = data.getOffer();
                                    if (offer == null || (title = offer.getTitle()) == null) {
                                        upperCase = null;
                                    } else {
                                        upperCase = title.toUpperCase(Locale.ROOT);
                                        upperCase.getClass();
                                    }
                                    Offer offer2 = data.getOffer();
                                    String subTitle2 = offer2 != null ? offer2.getSubTitle() : null;
                                    Offer offer3 = data.getOffer();
                                    if (offer3 == null || (prefixOfferText = offer3.getPrefixOfferText()) == null) {
                                        str = null;
                                        upperCase2 = null;
                                    } else {
                                        str = null;
                                        upperCase2 = prefixOfferText.toUpperCase(Locale.ROOT);
                                        upperCase2.getClass();
                                    }
                                    Offer offer4 = data.getOffer();
                                    in.swiggy.android.composer.feature.onboarding.data.d dVar2 = new in.swiggy.android.composer.feature.onboarding.data.d(upperCase, subTitle2, upperCase2, offer4 != null ? offer4.getCouponCode() : str);
                                    Timer timer = data.getTimer();
                                    boolean zBooleanValue = (timer == null || (boolIsTimerEnabled = timer.isTimerEnabled()) == null) ? true : boolIsTimerEnabled.booleanValue();
                                    Timer timer2 = data.getTimer();
                                    Long expiryInSeconds = timer2 != null ? timer2.getExpiryInSeconds() : str;
                                    Timer timer3 = data.getTimer();
                                    in.swiggy.android.composer.feature.onboarding.data.e eVar6 = new in.swiggy.android.composer.feature.onboarding.data.e(zBooleanValue, expiryInSeconds, timer3 != null ? timer3.getPrefixText() : str);
                                    AccessibilityData accessibility = data.getAccessibility();
                                    String altText = accessibility != null ? accessibility.getAltText() : str;
                                    AccessibilityData accessibility2 = data.getAccessibility();
                                    in.swiggy.android.composer.feature.onboarding.data.a aVar6 = new in.swiggy.android.composer.feature.onboarding.data.a(altText, accessibility2 != null ? accessibility2.getAltTextCta() : str);
                                    CTAInfo action = data.getAction();
                                    String link = action != null ? action.getLink() : str;
                                    CTAInfo action2 = data.getAction();
                                    String type2 = action2 != null ? action2.getType() : str;
                                    CTAInfo action3 = data.getAction();
                                    if (!com.google.android.play.core.appupdate.b.t0(action3 != null ? action3.getText() : str)) {
                                        CTAInfo action4 = data.getAction();
                                        string = action4 != null ? action4.getText() : str;
                                    }
                                    cVarS3 = new in.swiggy.android.composer.feature.onboarding.data.c(widgetId, bannerId, title2, subTitle, str3, dVar2, eVar6, aVar6, new in.swiggy.android.composer.feature.onboarding.data.b(link, type2, string), data.getLottieId(), new Function2() { // from class: in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.c
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj2, Object obj3) {
                                            in.swiggy.android.analytics.gtm.c cVarF2;
                                            in.swiggy.android.analytics.interfaces.a aVar7;
                                            String str4 = (String) obj2;
                                            String str5 = (String) obj3;
                                            if (str4 == null) {
                                                str4 = "";
                                            }
                                            if (str5 == null) {
                                                str5 = "";
                                            }
                                            e eVar7 = eVar5;
                                            eVar7.getClass();
                                            in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar8 = eVar7.f60696d;
                                            aVar8.getClass();
                                            String strH = com.google.common.util.concurrent.c.h(com.google.common.util.concurrent.c.h("{}", "banner_id", str4), "banner_details", str5);
                                            in.swiggy.android.analytics.interfaces.a aVar9 = aVar8.f39125a;
                                            if (aVar9 != null && (cVarF2 = aVar9.f(9999, "onboarding-gift-reveal", "impression-offer-banner", "-", strH)) != null && (aVar7 = aVar8.f39125a) != null) {
                                                aVar7.a(cVarF2);
                                            }
                                            return Unit.f87273a;
                                        }
                                    });
                                } else {
                                    cVarS3 = eVar5.S3();
                                }
                            }
                            in.swiggy.android.composer.feature.onboarding.data.e eVar7 = cVarS3.f38114g;
                            String strValueOf = eVar7.f38122a ? String.valueOf(eVar7.b) : "";
                            String str4 = cVarS3.f38110c;
                            String str5 = str4 != null ? str4 : "";
                            in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar7 = eVar5.f60696d;
                            aVar7.getClass();
                            String strH = com.google.common.util.concurrent.c.h(com.google.common.util.concurrent.c.h("{}", "header", str5), "timer", strValueOf);
                            in.swiggy.android.analytics.interfaces.a aVar8 = aVar7.f39125a;
                            if (aVar8 != null && (cVarF = aVar8.f(9999, "onboarding-gift-reveal", "-", "-", strH)) != null && (aVar2 = aVar7.f39125a) != null) {
                                aVar2.p(cVarF);
                            }
                            eVar5.P.postValue(new in.swiggy.android.nux.loginsignup.giftreveal.navigation.e(cVarS3));
                        } else {
                            if (!(fVar4 instanceof in.swiggy.android.tejas.g)) {
                                p.j();
                                return null;
                            }
                            eVar5.a4(new in.swiggy.android.tejas.commons.error.q("", null, null, null, null, 30));
                        }
                        return Unit.f87273a;
                    case 7:
                        int i18 = GiftRevealFragment.y1;
                        if (((Boolean) obj).booleanValue()) {
                            giftRevealFragment.e1.f62154d.invoke();
                        }
                        return Unit.f87273a;
                    default:
                        int i19 = GiftRevealFragment.y1;
                        ((d0) obj).getClass();
                        ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).g4();
                        return Unit.f87273a;
                }
            }
        }));
        final int i10 = 2;
        this.e1.d().observe(getViewLifecycleOwner(), new in.swiggy.android.mvvm.lifecycle.c(3, new Function1(this) { // from class: in.swiggy.android.nux.loginsignup.giftreveal.fragment.a
            public final /* synthetic */ GiftRevealFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                in.swiggy.android.composer.feature.onboarding.data.c cVarS3;
                in.swiggy.android.analytics.gtm.c cVarF;
                in.swiggy.android.analytics.interfaces.a aVar2;
                String upperCase;
                String str;
                String upperCase2;
                Boolean boolIsTimerEnabled;
                String prefixOfferText;
                String title;
                int i11 = i10;
                in.swiggy.android.nux.loginsignup.giftreveal.navigation.c cVar2 = in.swiggy.android.nux.loginsignup.giftreveal.navigation.c.f60675a;
                GiftRevealFragment giftRevealFragment = this.b;
                switch (i11) {
                    case 0:
                        in.swiggy.android.nux.loginsignup.giftreveal.navigation.f fVar = (in.swiggy.android.nux.loginsignup.giftreveal.navigation.f) obj;
                        int i12 = GiftRevealFragment.y1;
                        if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.b) {
                            in.swiggy.android.nux.loginsignup.g gVarA5 = giftRevealFragment.A1();
                            if (gVarA5 != null) {
                                gVarA5.q4();
                            }
                        } else if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.a) {
                            in.swiggy.android.nux.loginsignup.g gVarA6 = giftRevealFragment.A1();
                            if (gVarA6 != null) {
                                gVarA6.p4();
                            }
                        } else if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.c) {
                            in.swiggy.android.nux.loginsignup.g gVarA7 = giftRevealFragment.A1();
                            if (gVarA7 != null) {
                                gVarA7.r4();
                            }
                        } else if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.e) {
                            in.swiggy.android.composer.feature.onboarding.data.c cVar3 = ((in.swiggy.android.nux.loginsignup.giftreveal.navigation.e) fVar).f60677a;
                            in.swiggy.android.widget.grid.rxcards.view.di.b.i0(giftRevealFragment.requireActivity(), true);
                            in.swiggy.android.widget.grid.rxcards.view.di.b.g0(giftRevealFragment.requireActivity(), false);
                            ComposeView composeView = ((m) giftRevealFragment.t1()).z;
                            composeView.setViewCompositionStrategy(n2.f8101a);
                            composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.instamartcommons.fragments.b(3, cVar3, giftRevealFragment), true, 2067079285));
                        }
                        return Unit.f87273a;
                    case 1:
                        String str2 = (String) obj;
                        int i13 = GiftRevealFragment.y1;
                        if (com.google.android.play.core.appupdate.b.v0(str2) && (giftRevealFragment.getActivity() instanceof AppCompatActivity)) {
                            c cVar4 = giftRevealFragment.A0;
                            if (cVar4 == null) {
                                Intrinsics.l("deepLinkHandler");
                                throw null;
                            }
                            Intent intent = new Intent();
                            intent.setData(Uri.parse(str2));
                            FragmentActivity activity = giftRevealFragment.getActivity();
                            activity.getClass();
                            cVar4.a(intent, (AppCompatActivity) activity, true);
                        }
                        return Unit.f87273a;
                    case 2:
                        j jVar = (j) obj;
                        int i14 = GiftRevealFragment.y1;
                        if ((jVar instanceof i) || (jVar instanceof in.swiggy.android.permission.h)) {
                            ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).f60699g.b();
                            ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).K.setValue(new l(new n(24, false, false)));
                        } else {
                            in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar2 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                            jVar.getClass();
                            eVar2.getClass();
                            in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.a aVar3 = (in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.a) eVar2.w.getF87262a();
                            aVar3.getClass();
                            boolean z = jVar instanceof in.swiggy.android.permission.g;
                            if (z) {
                                aVar3.f60839i.setValue(Boolean.TRUE);
                            } else if ((jVar instanceof in.swiggy.android.permission.h) || (jVar instanceof i)) {
                                aVar3.d();
                            }
                            if (z) {
                                eVar2.f60699g.a();
                            }
                        }
                        return Unit.f87273a;
                    case 3:
                        int i15 = GiftRevealFragment.y1;
                        if (((Boolean) obj).booleanValue()) {
                            d dVar = giftRevealFragment.c1;
                            if (dVar == null) {
                                Intrinsics.l("gpsRequest");
                                throw null;
                            }
                            dVar.c();
                        }
                        return Unit.f87273a;
                    case 4:
                        in.swiggy.android.tejas.f fVar2 = (in.swiggy.android.tejas.f) obj;
                        int i16 = GiftRevealFragment.y1;
                        in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar3 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                        fVar2.getClass();
                        eVar3.getClass();
                        if (fVar2 instanceof in.swiggy.android.tejas.h) {
                            in.swiggy.android.tejas.commons.api.models.a aVar4 = (in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar2).c();
                            Integer statusCode = aVar4.getStatusCode();
                            if (statusCode != null && statusCode.intValue() == 0) {
                                z zVar = (z) aVar4.getData();
                                in.swiggy.android.tejas.oldapi.network.responses.l giftRevealData = zVar != null ? zVar.getGiftRevealData() : null;
                                if (giftRevealData != null) {
                                    String type = giftRevealData.getType();
                                    if (type != null) {
                                        int iHashCode = type.hashCode();
                                        if (iHashCode != -722568291) {
                                            if (iHashCode != 340052512) {
                                                eVar3.b4((z) aVar4.getData());
                                            } else {
                                                eVar3.b4((z) aVar4.getData());
                                            }
                                        } else if (type.equals(CTAData.TYPE_REFERRAL)) {
                                            eVar3.f60702j = null;
                                            eVar3.P.postValue(cVar2);
                                        }
                                    }
                                } else {
                                    eVar3.B.f(8);
                                    eVar3.b4((z) aVar4.getData());
                                }
                            } else {
                                eVar3.a4(new in.swiggy.android.tejas.commons.error.q("", null, null, null, null, 30));
                            }
                        } else {
                            if (!(fVar2 instanceof in.swiggy.android.tejas.g)) {
                                p.j();
                                return null;
                            }
                            eVar3.a4(((in.swiggy.android.tejas.g) fVar2).a());
                        }
                        return Unit.f87273a;
                    case 5:
                        in.swiggy.android.tejas.f fVar3 = (in.swiggy.android.tejas.f) obj;
                        int i17 = GiftRevealFragment.y1;
                        in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar4 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                        fVar3.getClass();
                        eVar4.getClass();
                        if ((fVar3 instanceof in.swiggy.android.tejas.h) || (fVar3 instanceof in.swiggy.android.tejas.g)) {
                            eVar4.P.postValue(cVar2);
                            return Unit.f87273a;
                        }
                        p.j();
                        return null;
                    case 6:
                        in.swiggy.android.tejas.f fVar4 = (in.swiggy.android.tejas.f) obj;
                        int i18 = GiftRevealFragment.y1;
                        final in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar5 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                        fVar4.getClass();
                        eVar5.getClass();
                        eVar5.B.f(8);
                        if (fVar4 instanceof in.swiggy.android.tejas.h) {
                            if (eVar5.f60701i) {
                                io.reactivex.processors.a aVar5 = eVar5.q;
                                if (aVar5 == null) {
                                    Intrinsics.l("deeplinkProcessor");
                                    throw null;
                                }
                                aVar5.onNext(new in.swiggy.android.apputils.deeplink.a("", DeeplinkSource.NORMAL_DEEPLINK));
                            }
                            in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar4).c();
                            lVar.getClass();
                            if (lVar.i().isEmpty()) {
                                cVarS3 = eVar5.S3();
                            } else {
                                ListingCardEntity listingCardEntity = (ListingCardEntity) CollectionsKt.firstOrNull(lVar.i());
                                if (listingCardEntity instanceof GiftRevealCardEntity) {
                                    GiftRevealCard data = ((GiftRevealCardEntity) listingCardEntity).getData();
                                    k kVar = eVar5.f60703k;
                                    if (kVar == null) {
                                        Intrinsics.l("resourceService");
                                        throw null;
                                    }
                                    String string = kVar.getString(in.swiggy.android.nux_kit.c.explore_swiggy);
                                    String widgetId = data.getWidgetId();
                                    String bannerId = data.getBannerId();
                                    String title2 = data.getTitle();
                                    String subTitle = data.getSubTitle();
                                    String str3 = eVar5.f60702j;
                                    Offer offer = data.getOffer();
                                    if (offer == null || (title = offer.getTitle()) == null) {
                                        upperCase = null;
                                    } else {
                                        upperCase = title.toUpperCase(Locale.ROOT);
                                        upperCase.getClass();
                                    }
                                    Offer offer2 = data.getOffer();
                                    String subTitle2 = offer2 != null ? offer2.getSubTitle() : null;
                                    Offer offer3 = data.getOffer();
                                    if (offer3 == null || (prefixOfferText = offer3.getPrefixOfferText()) == null) {
                                        str = null;
                                        upperCase2 = null;
                                    } else {
                                        str = null;
                                        upperCase2 = prefixOfferText.toUpperCase(Locale.ROOT);
                                        upperCase2.getClass();
                                    }
                                    Offer offer4 = data.getOffer();
                                    in.swiggy.android.composer.feature.onboarding.data.d dVar2 = new in.swiggy.android.composer.feature.onboarding.data.d(upperCase, subTitle2, upperCase2, offer4 != null ? offer4.getCouponCode() : str);
                                    Timer timer = data.getTimer();
                                    boolean zBooleanValue = (timer == null || (boolIsTimerEnabled = timer.isTimerEnabled()) == null) ? true : boolIsTimerEnabled.booleanValue();
                                    Timer timer2 = data.getTimer();
                                    Long expiryInSeconds = timer2 != null ? timer2.getExpiryInSeconds() : str;
                                    Timer timer3 = data.getTimer();
                                    in.swiggy.android.composer.feature.onboarding.data.e eVar6 = new in.swiggy.android.composer.feature.onboarding.data.e(zBooleanValue, expiryInSeconds, timer3 != null ? timer3.getPrefixText() : str);
                                    AccessibilityData accessibility = data.getAccessibility();
                                    String altText = accessibility != null ? accessibility.getAltText() : str;
                                    AccessibilityData accessibility2 = data.getAccessibility();
                                    in.swiggy.android.composer.feature.onboarding.data.a aVar6 = new in.swiggy.android.composer.feature.onboarding.data.a(altText, accessibility2 != null ? accessibility2.getAltTextCta() : str);
                                    CTAInfo action = data.getAction();
                                    String link = action != null ? action.getLink() : str;
                                    CTAInfo action2 = data.getAction();
                                    String type2 = action2 != null ? action2.getType() : str;
                                    CTAInfo action3 = data.getAction();
                                    if (!com.google.android.play.core.appupdate.b.t0(action3 != null ? action3.getText() : str)) {
                                        CTAInfo action4 = data.getAction();
                                        string = action4 != null ? action4.getText() : str;
                                    }
                                    cVarS3 = new in.swiggy.android.composer.feature.onboarding.data.c(widgetId, bannerId, title2, subTitle, str3, dVar2, eVar6, aVar6, new in.swiggy.android.composer.feature.onboarding.data.b(link, type2, string), data.getLottieId(), new Function2() { // from class: in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.c
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj2, Object obj3) {
                                            in.swiggy.android.analytics.gtm.c cVarF2;
                                            in.swiggy.android.analytics.interfaces.a aVar7;
                                            String str4 = (String) obj2;
                                            String str5 = (String) obj3;
                                            if (str4 == null) {
                                                str4 = "";
                                            }
                                            if (str5 == null) {
                                                str5 = "";
                                            }
                                            e eVar7 = eVar5;
                                            eVar7.getClass();
                                            in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar8 = eVar7.f60696d;
                                            aVar8.getClass();
                                            String strH = com.google.common.util.concurrent.c.h(com.google.common.util.concurrent.c.h("{}", "banner_id", str4), "banner_details", str5);
                                            in.swiggy.android.analytics.interfaces.a aVar9 = aVar8.f39125a;
                                            if (aVar9 != null && (cVarF2 = aVar9.f(9999, "onboarding-gift-reveal", "impression-offer-banner", "-", strH)) != null && (aVar7 = aVar8.f39125a) != null) {
                                                aVar7.a(cVarF2);
                                            }
                                            return Unit.f87273a;
                                        }
                                    });
                                } else {
                                    cVarS3 = eVar5.S3();
                                }
                            }
                            in.swiggy.android.composer.feature.onboarding.data.e eVar7 = cVarS3.f38114g;
                            String strValueOf = eVar7.f38122a ? String.valueOf(eVar7.b) : "";
                            String str4 = cVarS3.f38110c;
                            String str5 = str4 != null ? str4 : "";
                            in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar7 = eVar5.f60696d;
                            aVar7.getClass();
                            String strH = com.google.common.util.concurrent.c.h(com.google.common.util.concurrent.c.h("{}", "header", str5), "timer", strValueOf);
                            in.swiggy.android.analytics.interfaces.a aVar8 = aVar7.f39125a;
                            if (aVar8 != null && (cVarF = aVar8.f(9999, "onboarding-gift-reveal", "-", "-", strH)) != null && (aVar2 = aVar7.f39125a) != null) {
                                aVar2.p(cVarF);
                            }
                            eVar5.P.postValue(new in.swiggy.android.nux.loginsignup.giftreveal.navigation.e(cVarS3));
                        } else {
                            if (!(fVar4 instanceof in.swiggy.android.tejas.g)) {
                                p.j();
                                return null;
                            }
                            eVar5.a4(new in.swiggy.android.tejas.commons.error.q("", null, null, null, null, 30));
                        }
                        return Unit.f87273a;
                    case 7:
                        int i19 = GiftRevealFragment.y1;
                        if (((Boolean) obj).booleanValue()) {
                            giftRevealFragment.e1.f62154d.invoke();
                        }
                        return Unit.f87273a;
                    default:
                        int i110 = GiftRevealFragment.y1;
                        ((d0) obj).getClass();
                        ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).g4();
                        return Unit.f87273a;
                }
            }
        }));
        ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) u1()).Y3().observe(getViewLifecycleOwner(), new in.swiggy.android.mvvm.lifecycle.c(3, new Function1(this) { // from class: in.swiggy.android.nux.loginsignup.giftreveal.fragment.a
            public final /* synthetic */ GiftRevealFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                in.swiggy.android.composer.feature.onboarding.data.c cVarS3;
                in.swiggy.android.analytics.gtm.c cVarF;
                in.swiggy.android.analytics.interfaces.a aVar2;
                String upperCase;
                String str;
                String upperCase2;
                Boolean boolIsTimerEnabled;
                String prefixOfferText;
                String title;
                int i11 = i3;
                in.swiggy.android.nux.loginsignup.giftreveal.navigation.c cVar2 = in.swiggy.android.nux.loginsignup.giftreveal.navigation.c.f60675a;
                GiftRevealFragment giftRevealFragment = this.b;
                switch (i11) {
                    case 0:
                        in.swiggy.android.nux.loginsignup.giftreveal.navigation.f fVar = (in.swiggy.android.nux.loginsignup.giftreveal.navigation.f) obj;
                        int i12 = GiftRevealFragment.y1;
                        if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.b) {
                            in.swiggy.android.nux.loginsignup.g gVarA5 = giftRevealFragment.A1();
                            if (gVarA5 != null) {
                                gVarA5.q4();
                            }
                        } else if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.a) {
                            in.swiggy.android.nux.loginsignup.g gVarA6 = giftRevealFragment.A1();
                            if (gVarA6 != null) {
                                gVarA6.p4();
                            }
                        } else if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.c) {
                            in.swiggy.android.nux.loginsignup.g gVarA7 = giftRevealFragment.A1();
                            if (gVarA7 != null) {
                                gVarA7.r4();
                            }
                        } else if (fVar instanceof in.swiggy.android.nux.loginsignup.giftreveal.navigation.e) {
                            in.swiggy.android.composer.feature.onboarding.data.c cVar3 = ((in.swiggy.android.nux.loginsignup.giftreveal.navigation.e) fVar).f60677a;
                            in.swiggy.android.widget.grid.rxcards.view.di.b.i0(giftRevealFragment.requireActivity(), true);
                            in.swiggy.android.widget.grid.rxcards.view.di.b.g0(giftRevealFragment.requireActivity(), false);
                            ComposeView composeView = ((m) giftRevealFragment.t1()).z;
                            composeView.setViewCompositionStrategy(n2.f8101a);
                            composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.instamartcommons.fragments.b(3, cVar3, giftRevealFragment), true, 2067079285));
                        }
                        return Unit.f87273a;
                    case 1:
                        String str2 = (String) obj;
                        int i13 = GiftRevealFragment.y1;
                        if (com.google.android.play.core.appupdate.b.v0(str2) && (giftRevealFragment.getActivity() instanceof AppCompatActivity)) {
                            c cVar4 = giftRevealFragment.A0;
                            if (cVar4 == null) {
                                Intrinsics.l("deepLinkHandler");
                                throw null;
                            }
                            Intent intent = new Intent();
                            intent.setData(Uri.parse(str2));
                            FragmentActivity activity = giftRevealFragment.getActivity();
                            activity.getClass();
                            cVar4.a(intent, (AppCompatActivity) activity, true);
                        }
                        return Unit.f87273a;
                    case 2:
                        j jVar = (j) obj;
                        int i14 = GiftRevealFragment.y1;
                        if ((jVar instanceof i) || (jVar instanceof in.swiggy.android.permission.h)) {
                            ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).f60699g.b();
                            ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).K.setValue(new l(new n(24, false, false)));
                        } else {
                            in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar2 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                            jVar.getClass();
                            eVar2.getClass();
                            in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.a aVar3 = (in.swiggy.android.nux.loginsignup.ui.locationpermissionhandling.a) eVar2.w.getF87262a();
                            aVar3.getClass();
                            boolean z = jVar instanceof in.swiggy.android.permission.g;
                            if (z) {
                                aVar3.f60839i.setValue(Boolean.TRUE);
                            } else if ((jVar instanceof in.swiggy.android.permission.h) || (jVar instanceof i)) {
                                aVar3.d();
                            }
                            if (z) {
                                eVar2.f60699g.a();
                            }
                        }
                        return Unit.f87273a;
                    case 3:
                        int i15 = GiftRevealFragment.y1;
                        if (((Boolean) obj).booleanValue()) {
                            d dVar = giftRevealFragment.c1;
                            if (dVar == null) {
                                Intrinsics.l("gpsRequest");
                                throw null;
                            }
                            dVar.c();
                        }
                        return Unit.f87273a;
                    case 4:
                        in.swiggy.android.tejas.f fVar2 = (in.swiggy.android.tejas.f) obj;
                        int i16 = GiftRevealFragment.y1;
                        in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar3 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                        fVar2.getClass();
                        eVar3.getClass();
                        if (fVar2 instanceof in.swiggy.android.tejas.h) {
                            in.swiggy.android.tejas.commons.api.models.a aVar4 = (in.swiggy.android.tejas.commons.api.models.a) ((in.swiggy.android.tejas.h) fVar2).c();
                            Integer statusCode = aVar4.getStatusCode();
                            if (statusCode != null && statusCode.intValue() == 0) {
                                z zVar = (z) aVar4.getData();
                                in.swiggy.android.tejas.oldapi.network.responses.l giftRevealData = zVar != null ? zVar.getGiftRevealData() : null;
                                if (giftRevealData != null) {
                                    String type = giftRevealData.getType();
                                    if (type != null) {
                                        int iHashCode = type.hashCode();
                                        if (iHashCode != -722568291) {
                                            if (iHashCode != 340052512) {
                                                eVar3.b4((z) aVar4.getData());
                                            } else {
                                                eVar3.b4((z) aVar4.getData());
                                            }
                                        } else if (type.equals(CTAData.TYPE_REFERRAL)) {
                                            eVar3.f60702j = null;
                                            eVar3.P.postValue(cVar2);
                                        }
                                    }
                                } else {
                                    eVar3.B.f(8);
                                    eVar3.b4((z) aVar4.getData());
                                }
                            } else {
                                eVar3.a4(new in.swiggy.android.tejas.commons.error.q("", null, null, null, null, 30));
                            }
                        } else {
                            if (!(fVar2 instanceof in.swiggy.android.tejas.g)) {
                                p.j();
                                return null;
                            }
                            eVar3.a4(((in.swiggy.android.tejas.g) fVar2).a());
                        }
                        return Unit.f87273a;
                    case 5:
                        in.swiggy.android.tejas.f fVar3 = (in.swiggy.android.tejas.f) obj;
                        int i17 = GiftRevealFragment.y1;
                        in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar4 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                        fVar3.getClass();
                        eVar4.getClass();
                        if ((fVar3 instanceof in.swiggy.android.tejas.h) || (fVar3 instanceof in.swiggy.android.tejas.g)) {
                            eVar4.P.postValue(cVar2);
                            return Unit.f87273a;
                        }
                        p.j();
                        return null;
                    case 6:
                        in.swiggy.android.tejas.f fVar4 = (in.swiggy.android.tejas.f) obj;
                        int i18 = GiftRevealFragment.y1;
                        final in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e eVar5 = (in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1();
                        fVar4.getClass();
                        eVar5.getClass();
                        eVar5.B.f(8);
                        if (fVar4 instanceof in.swiggy.android.tejas.h) {
                            if (eVar5.f60701i) {
                                io.reactivex.processors.a aVar5 = eVar5.q;
                                if (aVar5 == null) {
                                    Intrinsics.l("deeplinkProcessor");
                                    throw null;
                                }
                                aVar5.onNext(new in.swiggy.android.apputils.deeplink.a("", DeeplinkSource.NORMAL_DEEPLINK));
                            }
                            in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar4).c();
                            lVar.getClass();
                            if (lVar.i().isEmpty()) {
                                cVarS3 = eVar5.S3();
                            } else {
                                ListingCardEntity listingCardEntity = (ListingCardEntity) CollectionsKt.firstOrNull(lVar.i());
                                if (listingCardEntity instanceof GiftRevealCardEntity) {
                                    GiftRevealCard data = ((GiftRevealCardEntity) listingCardEntity).getData();
                                    k kVar = eVar5.f60703k;
                                    if (kVar == null) {
                                        Intrinsics.l("resourceService");
                                        throw null;
                                    }
                                    String string = kVar.getString(in.swiggy.android.nux_kit.c.explore_swiggy);
                                    String widgetId = data.getWidgetId();
                                    String bannerId = data.getBannerId();
                                    String title2 = data.getTitle();
                                    String subTitle = data.getSubTitle();
                                    String str3 = eVar5.f60702j;
                                    Offer offer = data.getOffer();
                                    if (offer == null || (title = offer.getTitle()) == null) {
                                        upperCase = null;
                                    } else {
                                        upperCase = title.toUpperCase(Locale.ROOT);
                                        upperCase.getClass();
                                    }
                                    Offer offer2 = data.getOffer();
                                    String subTitle2 = offer2 != null ? offer2.getSubTitle() : null;
                                    Offer offer3 = data.getOffer();
                                    if (offer3 == null || (prefixOfferText = offer3.getPrefixOfferText()) == null) {
                                        str = null;
                                        upperCase2 = null;
                                    } else {
                                        str = null;
                                        upperCase2 = prefixOfferText.toUpperCase(Locale.ROOT);
                                        upperCase2.getClass();
                                    }
                                    Offer offer4 = data.getOffer();
                                    in.swiggy.android.composer.feature.onboarding.data.d dVar2 = new in.swiggy.android.composer.feature.onboarding.data.d(upperCase, subTitle2, upperCase2, offer4 != null ? offer4.getCouponCode() : str);
                                    Timer timer = data.getTimer();
                                    boolean zBooleanValue = (timer == null || (boolIsTimerEnabled = timer.isTimerEnabled()) == null) ? true : boolIsTimerEnabled.booleanValue();
                                    Timer timer2 = data.getTimer();
                                    Long expiryInSeconds = timer2 != null ? timer2.getExpiryInSeconds() : str;
                                    Timer timer3 = data.getTimer();
                                    in.swiggy.android.composer.feature.onboarding.data.e eVar6 = new in.swiggy.android.composer.feature.onboarding.data.e(zBooleanValue, expiryInSeconds, timer3 != null ? timer3.getPrefixText() : str);
                                    AccessibilityData accessibility = data.getAccessibility();
                                    String altText = accessibility != null ? accessibility.getAltText() : str;
                                    AccessibilityData accessibility2 = data.getAccessibility();
                                    in.swiggy.android.composer.feature.onboarding.data.a aVar6 = new in.swiggy.android.composer.feature.onboarding.data.a(altText, accessibility2 != null ? accessibility2.getAltTextCta() : str);
                                    CTAInfo action = data.getAction();
                                    String link = action != null ? action.getLink() : str;
                                    CTAInfo action2 = data.getAction();
                                    String type2 = action2 != null ? action2.getType() : str;
                                    CTAInfo action3 = data.getAction();
                                    if (!com.google.android.play.core.appupdate.b.t0(action3 != null ? action3.getText() : str)) {
                                        CTAInfo action4 = data.getAction();
                                        string = action4 != null ? action4.getText() : str;
                                    }
                                    cVarS3 = new in.swiggy.android.composer.feature.onboarding.data.c(widgetId, bannerId, title2, subTitle, str3, dVar2, eVar6, aVar6, new in.swiggy.android.composer.feature.onboarding.data.b(link, type2, string), data.getLottieId(), new Function2() { // from class: in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.c
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj2, Object obj3) {
                                            in.swiggy.android.analytics.gtm.c cVarF2;
                                            in.swiggy.android.analytics.interfaces.a aVar7;
                                            String str4 = (String) obj2;
                                            String str5 = (String) obj3;
                                            if (str4 == null) {
                                                str4 = "";
                                            }
                                            if (str5 == null) {
                                                str5 = "";
                                            }
                                            e eVar7 = eVar5;
                                            eVar7.getClass();
                                            in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar8 = eVar7.f60696d;
                                            aVar8.getClass();
                                            String strH = com.google.common.util.concurrent.c.h(com.google.common.util.concurrent.c.h("{}", "banner_id", str4), "banner_details", str5);
                                            in.swiggy.android.analytics.interfaces.a aVar9 = aVar8.f39125a;
                                            if (aVar9 != null && (cVarF2 = aVar9.f(9999, "onboarding-gift-reveal", "impression-offer-banner", "-", strH)) != null && (aVar7 = aVar8.f39125a) != null) {
                                                aVar7.a(cVarF2);
                                            }
                                            return Unit.f87273a;
                                        }
                                    });
                                } else {
                                    cVarS3 = eVar5.S3();
                                }
                            }
                            in.swiggy.android.composer.feature.onboarding.data.e eVar7 = cVarS3.f38114g;
                            String strValueOf = eVar7.f38122a ? String.valueOf(eVar7.b) : "";
                            String str4 = cVarS3.f38110c;
                            String str5 = str4 != null ? str4 : "";
                            in.swiggy.android.crosspollination.feature.bottommediasheet.analytics.a aVar7 = eVar5.f60696d;
                            aVar7.getClass();
                            String strH = com.google.common.util.concurrent.c.h(com.google.common.util.concurrent.c.h("{}", "header", str5), "timer", strValueOf);
                            in.swiggy.android.analytics.interfaces.a aVar8 = aVar7.f39125a;
                            if (aVar8 != null && (cVarF = aVar8.f(9999, "onboarding-gift-reveal", "-", "-", strH)) != null && (aVar2 = aVar7.f39125a) != null) {
                                aVar2.p(cVarF);
                            }
                            eVar5.P.postValue(new in.swiggy.android.nux.loginsignup.giftreveal.navigation.e(cVarS3));
                        } else {
                            if (!(fVar4 instanceof in.swiggy.android.tejas.g)) {
                                p.j();
                                return null;
                            }
                            eVar5.a4(new in.swiggy.android.tejas.commons.error.q("", null, null, null, null, 30));
                        }
                        return Unit.f87273a;
                    case 7:
                        int i19 = GiftRevealFragment.y1;
                        if (((Boolean) obj).booleanValue()) {
                            giftRevealFragment.e1.f62154d.invoke();
                        }
                        return Unit.f87273a;
                    default:
                        int i110 = GiftRevealFragment.y1;
                        ((d0) obj).getClass();
                        ((in.swiggy.android.nux.loginsignup.giftreveal.viewmodel.e) giftRevealFragment.u1()).g4();
                        return Unit.f87273a;
                }
            }
        }));
    }
}
