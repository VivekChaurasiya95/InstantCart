package in.swiggy.android.menupage.service;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.compose.runtime.q2;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.h;
import androidx.databinding.z;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.facebook.appevents.j;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.mlkit.genai.common.GenAiException;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import defpackage.w;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.activities.SearchLocationActivityV3;
import in.swiggy.android.addresskit.models.SearchLocationV3MetaData;
import in.swiggy.android.apputils.AddressTwoStepScreen1Configuration;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.storyView.model.BrandPagesState;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dish.dishviewmodels.c0;
import in.swiggy.android.dish.pdp.fragment.MenuComboPdpFragment;
import in.swiggy.android.dish.pdp.fragment.MenuItemDetailsBottomSheetV4Fragment;
import in.swiggy.android.foodcart.ViewCartLynxActivity;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.menucommons.datamodel.a1;
import in.swiggy.android.menucommons.datamodel.b0;
import in.swiggy.android.menucommons.datamodel.b1;
import in.swiggy.android.menucommons.datamodel.c;
import in.swiggy.android.menucommons.datamodel.c1;
import in.swiggy.android.menucommons.datamodel.d;
import in.swiggy.android.menucommons.datamodel.d0;
import in.swiggy.android.menucommons.datamodel.d1;
import in.swiggy.android.menucommons.datamodel.e0;
import in.swiggy.android.menucommons.datamodel.e1;
import in.swiggy.android.menucommons.datamodel.f;
import in.swiggy.android.menucommons.datamodel.f0;
import in.swiggy.android.menucommons.datamodel.f1;
import in.swiggy.android.menucommons.datamodel.g;
import in.swiggy.android.menucommons.datamodel.g0;
import in.swiggy.android.menucommons.datamodel.g1;
import in.swiggy.android.menucommons.datamodel.i;
import in.swiggy.android.menucommons.datamodel.i0;
import in.swiggy.android.menucommons.datamodel.j0;
import in.swiggy.android.menucommons.datamodel.k0;
import in.swiggy.android.menucommons.datamodel.l;
import in.swiggy.android.menucommons.datamodel.l0;
import in.swiggy.android.menucommons.datamodel.m;
import in.swiggy.android.menucommons.datamodel.m0;
import in.swiggy.android.menucommons.datamodel.n0;
import in.swiggy.android.menucommons.datamodel.o;
import in.swiggy.android.menucommons.datamodel.o0;
import in.swiggy.android.menucommons.datamodel.p0;
import in.swiggy.android.menucommons.datamodel.q;
import in.swiggy.android.menucommons.datamodel.r;
import in.swiggy.android.menucommons.datamodel.r0;
import in.swiggy.android.menucommons.datamodel.s0;
import in.swiggy.android.menucommons.datamodel.t;
import in.swiggy.android.menucommons.datamodel.t0;
import in.swiggy.android.menucommons.datamodel.u;
import in.swiggy.android.menucommons.datamodel.u0;
import in.swiggy.android.menucommons.datamodel.v;
import in.swiggy.android.menucommons.datamodel.v0;
import in.swiggy.android.menucommons.datamodel.w0;
import in.swiggy.android.menucommons.datamodel.x;
import in.swiggy.android.menucommons.datamodel.x0;
import in.swiggy.android.menucommons.datamodel.y;
import in.swiggy.android.menucommons.datamodel.y0;
import in.swiggy.android.menucommons.datamodel.z0;
import in.swiggy.android.menupage.MenuV2Activity;
import in.swiggy.android.menupage.databinding.h0;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.menupage.k;
import in.swiggy.android.menupage.receiver.MenuSharedReceiver;
import in.swiggy.android.menupage.subpages.couponcard.fragment.MenuV4CouponCardBottomSheetFragment;
import in.swiggy.android.menupage.subpages.egrigiouscart.EgregiousCartHalfCardFragment;
import in.swiggy.android.menupage.subpages.exclusivitycomms.fragment.ExclusivityCommsBottomSheetFragment;
import in.swiggy.android.menupage.subpages.fasteroutletnudge.fragment.MenuFasterOutletNudgeFragment;
import in.swiggy.android.menupage.subpages.outletselector.fragment.MenuOutletSelectorFragment;
import in.swiggy.android.menupage.subpages.progressiveprofiling.fragment.ProgressiveProfilingMenuBottomSheetFragment;
import in.swiggy.android.menupage.viewmodel.MenuFragmentViewModel$setShowSnackBar$$inlined$launch$1;
import in.swiggy.android.menupage.viewmodel.s;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mvvm.viewmodels.address.VoiceDirectionsUIState;
import in.swiggy.android.mxn.feature.habitforming.FoodDiscoverMilestonesViewModel$playUnlockingAnimation$$inlined$delayOnUiThread$default$1;
import in.swiggy.android.nudgeFramework.Nudge;
import in.swiggy.android.nux.activities.ForgotPasswordOTPActivityV2;
import in.swiggy.android.nux.activities.SignUpActivityV2;
import in.swiggy.android.nux.login.LoginActivity;
import in.swiggy.android.nux.login.LoginFragment;
import in.swiggy.android.payment.e;
import in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.BoltMenuItemEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.feature.reels.ReelListingEntity;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantChain;
import in.swiggy.android.tejas.feature.egregiouscart.model.EgregiousCartComms;
import in.swiggy.android.tejas.feature.home.model.pageconfig.BannerType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.CardType;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import in.swiggy.android.tejas.feature.home.model.progressivebanner.Banner;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.feature.menu.header.model.FasterOutletNudgeBundle;
import in.swiggy.android.tejas.feature.menu.outletselector.model.OutletSelectorBundle;
import in.swiggy.android.tejas.feature.offers.PostableOfferRequest;
import in.swiggy.android.view.SwiggyEditText;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56535a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f56535a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x023a  */
    /* JADX WARN: Code duplicated, block: B:112:0x0246  */
    /* JADX WARN: Code duplicated, block: B:54:0x0109  */
    private final Object a(Object obj) {
        int iIntValue;
        int iIntValue2;
        FragmentManager supportFragmentManager;
        FragmentManager supportFragmentManager2;
        Fragment fragmentFindFragmentByTag;
        FragmentManager childFragmentManager;
        FragmentManager supportFragmentManager3;
        Fragment fragmentFindFragmentByTag2;
        FragmentManager childFragmentManager2;
        FragmentManager supportFragmentManager4;
        FragmentManager supportFragmentManager5;
        Fragment fragmentFindFragmentByTag3;
        FragmentManager childFragmentManager3;
        FragmentManager supportFragmentManager6;
        FragmentManager supportFragmentManager7;
        Fragment fragmentFindFragmentByTag4;
        FragmentManager childFragmentManager4;
        FragmentManager supportFragmentManager8;
        Fragment fragmentFindFragmentByTag5;
        FragmentManager supportFragmentManager9;
        Fragment fragmentFindFragmentByTag6;
        FragmentManager supportFragmentManager10;
        Fragment fragmentFindFragmentByTag7;
        FragmentManager supportFragmentManager11;
        Fragment fragmentFindFragmentByTag8;
        FragmentManager supportFragmentManager12;
        Fragment fragmentFindFragmentByTag9;
        FragmentManager supportFragmentManager13;
        Fragment fragmentFindFragmentByTag10;
        FragmentManager supportFragmentManager14;
        Fragment fragmentFindFragmentByTag11;
        FragmentManager supportFragmentManager15;
        Fragment fragmentFindFragmentByTag12;
        FragmentManager supportFragmentManager16;
        Fragment fragmentFindFragmentByTag13;
        List<ResolveInfo> listQueryIntentActivities;
        String strConcat;
        PackageManager packageManager;
        FragmentManager supportFragmentManager17;
        FragmentManager supportFragmentManager18;
        FragmentManager supportFragmentManager19;
        FragmentManager supportFragmentManager20;
        Fragment fragmentFindFragmentByTag14;
        FragmentManager childFragmentManager5;
        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = (in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a) this.b;
        MenuFragmentV4 menuFragmentV4 = (MenuFragmentV4) aVar.b;
        b bVar = (b) aVar.f73384d;
        g1 g1Var = (g1) obj;
        g1Var.getClass();
        fragments = null;
        List<Fragment> fragments = null;
        if (g1Var instanceof x) {
            x xVar = (x) g1Var;
            String str = xVar.f56113a;
            MenuItem menuItem = xVar.b;
            Restaurant restaurant = xVar.f56114c;
            AnalyticsData analyticsData = xVar.f56115d;
            String str2 = (String) ((s) menuFragmentV4.u1()).X4.invoke();
            Function0 function0 = xVar.f56116e;
            boolean z = xVar.f56117f;
            restaurant.getClass();
            in.swiggy.android.base.services.uicomponent.a aVar2 = bVar.f56536a;
            AppCompatActivity appCompatActivityA0 = aVar2.a0();
            if (appCompatActivityA0 != null && (supportFragmentManager20 = appCompatActivityA0.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag14 = supportFragmentManager20.findFragmentByTag(str)) != null && (childFragmentManager5 = fragmentFindFragmentByTag14.getChildFragmentManager()) != null) {
                Fragment fragmentFindFragmentByTag15 = childFragmentManager5.findFragmentByTag("MenuItemDetailsBottomSheetV4Fragment");
                if ((fragmentFindFragmentByTag15 instanceof MenuItemDetailsBottomSheetV4Fragment ? (MenuItemDetailsBottomSheetV4Fragment) fragmentFindFragmentByTag15 : null) == null) {
                    Activity activity = aVar2.getActivity();
                    if (j.C(activity != null ? Boolean.valueOf(activity.isFinishing()) : null) && j.C(Boolean.valueOf(childFragmentManager5.isDestroyed()))) {
                        int i2 = MenuItemDetailsBottomSheetV4Fragment.j2;
                        MenuItemDetailsBottomSheetV4Fragment menuItemDetailsBottomSheetV4FragmentM = in.swiggy.android.commonapp.navigator.a.m(menuItem, restaurant, analyticsData, bVar.f56537c, false, null, null, null, str2, function0, null, null, z, null, null, 242672);
                        menuItemDetailsBottomSheetV4FragmentM.i2 = bVar.f56538d;
                        menuItemDetailsBottomSheetV4FragmentM.show(childFragmentManager5, "MenuItemDetailsBottomSheetV4Fragment");
                    }
                }
            }
        } else if (g1Var instanceof u0) {
            int i3 = LoginActivity.I;
            in.swiggy.android.mxn_common.helpers.b.c(bVar.f56536a, "menu");
        } else {
            boolean z2 = true;
            boolean z3 = false;
            if (g1Var instanceof c) {
                AppCompatActivity appCompatActivityA1 = bVar.f56536a.a0();
                Fragment fragmentFindFragmentByTag16 = (appCompatActivityA1 == null || (supportFragmentManager19 = appCompatActivityA1.getSupportFragmentManager()) == null) ? null : supportFragmentManager19.findFragmentByTag("MenuFragmentViewModel");
                if (fragmentFindFragmentByTag16 instanceof MenuFragmentV4) {
                    MenuFragmentV4 menuFragmentV5 = (MenuFragmentV4) fragmentFindFragmentByTag16;
                    FragmentActivity activity2 = menuFragmentV5.getActivity();
                    if (activity2 != null && (supportFragmentManager18 = activity2.getSupportFragmentManager()) != null) {
                        fragments = supportFragmentManager18.getFragments();
                    }
                    if ("similar_restaurants".equals(menuFragmentV5.W1)) {
                        if ((fragments != null ? fragments.size() : 0) > 1) {
                            z2 = false;
                        }
                    }
                    if (z2) {
                        if (appCompatActivityA1 != null) {
                            appCompatActivityA1.finish();
                        }
                    } else if (appCompatActivityA1 != null) {
                        supportFragmentManager17.popBackStack();
                    }
                } else if (appCompatActivityA1 != null && (supportFragmentManager17 = appCompatActivityA1.getSupportFragmentManager()) != null) {
                    supportFragmentManager17.popBackStack();
                }
            } else if (g1Var instanceof d) {
                Activity activity3 = bVar.f56536a.getActivity();
                if (activity3 != null) {
                    activity3.finish();
                }
            } else if (g1Var instanceof in.swiggy.android.menucommons.datamodel.s) {
                p.d(bVar.b, ((in.swiggy.android.menucommons.datamodel.s) g1Var).f56093a, null, 6);
            } else if (g1Var instanceof o0) {
                in.swiggy.android.base.services.uicomponent.a aVar3 = bVar.f56536a;
                q0 q0Var = bVar.q;
                if (((Number) q0Var.getValue()).intValue() != 103) {
                    if (aVar3 != null) {
                        aVar3.g0(PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE);
                    }
                    if (aVar3 != null) {
                        aVar3.f(101);
                    }
                    q0Var.l(null, Integer.valueOf(PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE));
                }
            } else if (g1Var instanceof p0) {
                in.swiggy.android.base.services.uicomponent.a aVar4 = bVar.f56536a;
                q0 q0Var2 = bVar.q;
                if (((Number) q0Var2.getValue()).intValue() != 104) {
                    if (aVar4 != null) {
                        aVar4.g0(PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    }
                    if (aVar4 != null) {
                        aVar4.f(101);
                    }
                    q0Var2.l(null, Integer.valueOf(PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE));
                }
            } else if (g1Var instanceof in.swiggy.android.menucommons.datamodel.q0) {
                in.swiggy.android.menucommons.datamodel.q0 q0Var3 = (in.swiggy.android.menucommons.datamodel.q0) g1Var;
                Function1 function1 = q0Var3.f56090c;
                String str3 = q0Var3.f56089a;
                String str4 = q0Var3.b;
                str3.getClass();
                str4.getClass();
                Intent intent = new Intent("android.intent.action.SEND");
                intent.putExtra("android.intent.extra.TEXT", str3);
                intent.setType("text/plain");
                in.swiggy.android.base.services.uicomponent.a aVar5 = bVar.f56536a;
                Intent intent2 = new Intent(aVar5.getActivity(), (Class<?>) MenuSharedReceiver.class);
                intent2.putExtra(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str4);
                PendingIntent broadcast = PendingIntent.getBroadcast(aVar5.getActivity(), 999, intent2, 167772160);
                Activity activity4 = aVar5.getActivity();
                if (activity4 != null) {
                    activity4.startActivity(Intent.createChooser(intent, bVar.f56540f.getString(k.menu_share_link_title), broadcast.getIntentSender()));
                }
                ArrayList arrayList = new ArrayList();
                new Intent("android.intent.action.SEND", (Uri) null).setType("text/plain");
                Activity activity5 = aVar5.getActivity();
                if (activity5 == null || (packageManager = activity5.getPackageManager()) == null || (listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0)) == null) {
                    listQueryIntentActivities = EmptyList.f87280a;
                }
                Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
                while (it.hasNext()) {
                    String str5 = it.next().activityInfo.applicationInfo.packageName;
                    if (str5 == null) {
                        strConcat = "other";
                    } else if (StringsKt.K(str5, "com.whatsapp", false)) {
                        strConcat = "whatsapp";
                    } else if (StringsKt.K(str5, "com.facebook", false)) {
                        strConcat = "facebook";
                    } else if (StringsKt.K(str5, "com.instagram", false)) {
                        strConcat = "instagram";
                    } else if (StringsKt.K(str5, "com.telegram", false)) {
                        strConcat = "facebook";
                    } else if (StringsKt.K(str5, "com.signal", false)) {
                        strConcat = "instagram";
                    } else {
                        strConcat = "other~".concat(str5);
                    }
                    arrayList.add(strConcat);
                }
                function1.invoke(CollectionsKt.b0(CollectionsKt.E0(CollectionsKt.E0(CollectionsKt.H0(arrayList))), null, "[", "]", null, 57));
            } else if (g1Var instanceof e0) {
                in.swiggy.android.base.services.uicomponent.a aVar6 = bVar.f56536a;
                aVar6.getClass();
                BusinessLine businessLine = BusinessLine.Food;
                businessLine.getClass();
                Intent intent3 = new Intent(aVar6.getActivity(), (Class<?>) SearchLocationActivityV3.class);
                intent3.putExtra("search_location_v3_meta_data", new SearchLocationV3MetaData(false, false, false, false, businessLine, null, 8, null));
                aVar6.C(intent3, 145);
            } else if (g1Var instanceof g) {
                ((g) g1Var).f56060a.invoke(Boolean.valueOf(bVar.b()));
            } else if (g1Var instanceof d0) {
                in.swiggy.android.menupage.provider.a aVar7 = ((d0) g1Var).f56050a;
                AppCompatActivity appCompatActivityA2 = bVar.f56536a.a0();
                if (appCompatActivityA2 != null && (supportFragmentManager16 = appCompatActivityA2.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag13 = supportFragmentManager16.findFragmentByTag("MenuFragmentViewModel")) != null && (fragmentFindFragmentByTag13 instanceof MenuFragmentV4)) {
                    z3 = ((s) ((MenuFragmentV4) fragmentFindFragmentByTag13).u1()).M4.r.b;
                }
                aVar7.invoke(Boolean.valueOf(z3));
            } else if (g1Var instanceof f) {
                in.swiggy.android.menupage.provider.a aVar8 = ((f) g1Var).f56055a;
                AppCompatActivity appCompatActivityA3 = bVar.f56536a.a0();
                if (appCompatActivityA3 != null && (supportFragmentManager15 = appCompatActivityA3.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag12 = supportFragmentManager15.findFragmentByTag("MenuFragmentViewModel")) != null && (fragmentFindFragmentByTag12 instanceof MenuFragmentV4)) {
                    z3 = ((s) ((MenuFragmentV4) fragmentFindFragmentByTag12).u1()).h4.b;
                }
                aVar8.invoke(Boolean.valueOf(z3));
            } else if (g1Var instanceof m) {
                Function1 function2 = ((m) g1Var).f56077a;
                AppCompatActivity appCompatActivityA4 = bVar.f56536a.a0();
                function2.invoke(Boolean.valueOf((appCompatActivityA4 == null || (supportFragmentManager14 = appCompatActivityA4.getSupportFragmentManager()) == null || (fragmentFindFragmentByTag11 = supportFragmentManager14.findFragmentByTag("MenuFragmentViewModel")) == null || !(fragmentFindFragmentByTag11 instanceof MenuFragmentV4) || BottomSheetBehavior.y(((h0) ((MenuFragmentV4) fragmentFindFragmentByTag11).t1()).K).F == 3) ? false : true));
            } else if (g1Var instanceof in.swiggy.android.menucommons.datamodel.a) {
                int i4 = ((in.swiggy.android.menucommons.datamodel.a) g1Var).f56039a;
                AppCompatActivity appCompatActivityA5 = bVar.f56536a.a0();
                if (appCompatActivityA5 != null && (supportFragmentManager13 = appCompatActivityA5.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag10 = supportFragmentManager13.findFragmentByTag("MenuFragmentViewModel")) != null && (fragmentFindFragmentByTag10 instanceof MenuFragmentV4)) {
                    MenuFragmentV4 menuFragmentV6 = (MenuFragmentV4) fragmentFindFragmentByTag10;
                    if (i4 == 4) {
                        ((s) menuFragmentV6.u1()).x4 = true;
                        ((h0) menuFragmentV6.t1()).K.y0(0);
                    }
                    BottomSheetBehavior.y(((h0) menuFragmentV6.t1()).K).L(i4);
                }
            } else if (g1Var instanceof m0) {
                m0 m0Var = (m0) g1Var;
                ArrayList arrayList2 = m0Var.f56078a;
                long j2 = m0Var.b;
                long j3 = m0Var.f56079c;
                ArrayList arrayList3 = m0Var.f56080d;
                AppCompatActivity appCompatActivityA6 = bVar.f56536a.a0();
                if (appCompatActivityA6 != null && (supportFragmentManager12 = appCompatActivityA6.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag9 = supportFragmentManager12.findFragmentByTag("MenuFragmentViewModel")) != null && (fragmentFindFragmentByTag9 instanceof MenuFragmentV4)) {
                    in.swiggy.android.menu.header.g gVarU4 = ((s) ((MenuFragmentV4) fragmentFindFragmentByTag9).u1()).U4();
                    gVarU4.getClass();
                    gVarU4.f55866f.f(true);
                    gVarU4.f55868h.f(arrayList2);
                    gVarU4.f55869i.f(arrayList3);
                    gVarU4.p.e(j2);
                    gVarU4.q.e(j3);
                }
            } else if (g1Var instanceof n0) {
                n0 n0Var = (n0) g1Var;
                boolean z4 = n0Var.f56083a;
                int i5 = n0Var.b;
                int i6 = n0Var.f56084c;
                AppCompatActivity appCompatActivityA7 = bVar.f56536a.a0();
                if (appCompatActivityA7 != null && (supportFragmentManager11 = appCompatActivityA7.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag8 = supportFragmentManager11.findFragmentByTag("MenuFragmentViewModel")) != null && (fragmentFindFragmentByTag8 instanceof MenuFragmentV4)) {
                    MenuFragmentV4 menuFragmentV7 = (MenuFragmentV4) fragmentFindFragmentByTag8;
                    s sVar = (s) menuFragmentV7.u1();
                    int iN = sVar.f4().n(e.dimen_120dp) + (i5 - i6);
                    if (i5 == 0) {
                        iN = (int) (((double) ((in.swiggy.android.commons.utils.contextservice.b) sVar.V3()).b.c()) * 0.2d);
                    }
                    BottomSheetBehavior bottomSheetBehaviorY = BottomSheetBehavior.y(((h0) menuFragmentV7.t1()).K);
                    bottomSheetBehaviorY.L(3);
                    bottomSheetBehaviorY.H(false);
                    bottomSheetBehaviorY.E = false;
                    bottomSheetBehaviorY.I(iN);
                    if (z4) {
                        FrameLayout frameLayout = ((h0) menuFragmentV7.t1()).y;
                        frameLayout.getClass();
                        LayoutInflater layoutInflaterFrom = LayoutInflater.from(frameLayout.getContext());
                        if (frameLayout.getChildCount() == 0) {
                            int i7 = in.swiggy.android.menu.databinding.d.C;
                            DataBinderMapperImpl dataBinderMapperImpl = h.f10124a;
                            in.swiggy.android.menu.databinding.d dVar = (in.swiggy.android.menu.databinding.d) z.s(layoutInflaterFrom, in.swiggy.android.menu.f.menu_brand_pages_layout, frameLayout, false, null);
                            dVar.getClass();
                            dVar.Z(((s) menuFragmentV7.u1()).U4());
                            View view = dVar.f10142e;
                            dVar.J(menuFragmentV7.getViewLifecycleOwner());
                            frameLayout.addView(view);
                            view.getClass();
                            view.setVisibility(0);
                        }
                        frameLayout.setVisibility(0);
                        BottomSheetBehavior.y(((h0) menuFragmentV7.t1()).K).s(new com.google.android.material.bottomsheet.e(menuFragmentV7, 4));
                    } else {
                        FrameLayout frameLayout2 = ((h0) menuFragmentV7.t1()).y;
                        frameLayout2.getClass();
                        frameLayout2.setVisibility(8);
                    }
                }
            } else if (g1Var instanceof a1) {
                BrandPagesState brandPagesState = ((a1) g1Var).f56041a;
                brandPagesState.getClass();
                AppCompatActivity appCompatActivityA8 = bVar.f56536a.a0();
                if (appCompatActivityA8 != null && (supportFragmentManager10 = appCompatActivityA8.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag7 = supportFragmentManager10.findFragmentByTag("MenuFragmentViewModel")) != null && (fragmentFindFragmentByTag7 instanceof MenuFragmentV4)) {
                    s sVar2 = (s) ((MenuFragmentV4) fragmentFindFragmentByTag7).u1();
                    sVar2.getClass();
                    sVar2.U4().B.invoke(brandPagesState);
                }
            } else if (g1Var instanceof b1) {
                b1 b1Var = (b1) g1Var;
                float f2 = b1Var.f56045a;
                float f3 = b1Var.b;
                boolean z5 = b1Var.f56046c;
                AppCompatActivity appCompatActivityA9 = bVar.f56536a.a0();
                if (appCompatActivityA9 != null && (supportFragmentManager9 = appCompatActivityA9.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag6 = supportFragmentManager9.findFragmentByTag("MenuFragmentViewModel")) != null && (fragmentFindFragmentByTag6 instanceof MenuFragmentV4)) {
                    in.swiggy.android.menu.header.g gVarU5 = ((s) ((MenuFragmentV4) fragmentFindFragmentByTag6).u1()).U4();
                    gVarU5.f55873m.f(Float.valueOf(f2));
                    gVarU5.n.f(Float.valueOf(f3));
                    gVarU5.o.f(z5);
                }
            } else if (g1Var instanceof z0) {
                boolean z6 = ((z0) g1Var).f56126a;
                AppCompatActivity appCompatActivityA10 = bVar.f56536a.a0();
                if (appCompatActivityA10 != null && (supportFragmentManager8 = appCompatActivityA10.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag5 = supportFragmentManager8.findFragmentByTag("MenuFragmentViewModel")) != null && (fragmentFindFragmentByTag5 instanceof MenuFragmentV4)) {
                    MenuFragmentV4 menuFragmentV8 = (MenuFragmentV4) fragmentFindFragmentByTag5;
                    s sVar3 = (s) menuFragmentV8.u1();
                    if (sVar3.c4 == 0 && sVar3.v4.b == 3) {
                        BottomSheetBehavior.y(((h0) menuFragmentV8.t1()).K).E = z6;
                    }
                }
            } else if (g1Var instanceof r0) {
                boolean z7 = ((r0) g1Var).f56092a;
                AppCompatActivity appCompatActivityA11 = bVar.f56536a.a0();
                MenuV2Activity menuV2Activity = appCompatActivityA11 instanceof MenuV2Activity ? (MenuV2Activity) appCompatActivityA11 : null;
                if (menuV2Activity != null) {
                    menuV2Activity.B = z7;
                }
            } else if (g1Var instanceof in.swiggy.android.menucommons.datamodel.j) {
                bVar.f56537c.s();
            } else if (g1Var instanceof s0) {
                s0 s0Var = (s0) g1Var;
                CardType cardType = s0Var.f56094a;
                BannerType bannerType = s0Var.b;
                String str6 = s0Var.f56095c;
                PopUpWidgetCrossButtonPosition popUpWidgetCrossButtonPosition = s0Var.f56096d;
                float f4 = s0Var.f56097e;
                in.swiggy.android.commonapp.navigator.d dVar2 = bVar.n;
                Activity activity6 = bVar.f56536a.getActivity();
                activity6.getClass();
                dVar2.Q(activity6, cardType, bannerType, str6, popUpWidgetCrossButtonPosition, f4, false);
            } else if (g1Var instanceof in.swiggy.android.menucommons.datamodel.z) {
                in.swiggy.android.menucommons.datamodel.z zVar = (in.swiggy.android.menucommons.datamodel.z) g1Var;
                Restaurant restaurant2 = zVar.f56123a;
                in.swiggy.koordinates.core.e eVar = zVar.b;
                in.swiggy.android.menucommons.intefaces.d dVar3 = zVar.f56124c;
                Map map = zVar.f56125d;
                restaurant2.getClass();
                eVar.getClass();
                dVar3.getClass();
                AppCompatActivity appCompatActivityA12 = bVar.f56536a.a0();
                if (appCompatActivityA12 != null && (supportFragmentManager7 = appCompatActivityA12.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag4 = supportFragmentManager7.findFragmentByTag("MenuFragmentViewModel")) != null && (childFragmentManager4 = fragmentFindFragmentByTag4.getChildFragmentManager()) != null) {
                    Fragment fragmentFindFragmentByTag17 = childFragmentManager4.findFragmentByTag("MenuOutletSelectorFragment");
                    if ((fragmentFindFragmentByTag17 instanceof MenuOutletSelectorFragment ? (MenuOutletSelectorFragment) fragmentFindFragmentByTag17 : null) == null) {
                        OutletSelectorBundle outletSelectorBundle = new OutletSelectorBundle(Double.valueOf(eVar.f85061a), Double.valueOf(eVar.b), restaurant2, "menu", map);
                        MenuOutletSelectorFragment.d2.getClass();
                        MenuOutletSelectorFragment menuOutletSelectorFragmentL = in.swiggy.android.commonapp.navigator.e.l(outletSelectorBundle);
                        menuOutletSelectorFragmentL.Z1 = dVar3;
                        menuOutletSelectorFragmentL.show(childFragmentManager4, "MenuOutletSelectorFragment");
                    }
                }
            } else if (g1Var instanceof u) {
                Restaurant restaurant3 = ((u) g1Var).f56101a;
                restaurant3.getClass();
                in.swiggy.android.base.services.uicomponent.a aVar9 = bVar.f56536a;
                AppCompatActivity appCompatActivityA13 = aVar9.a0();
                if (appCompatActivityA13 != null && (supportFragmentManager6 = appCompatActivityA13.getSupportFragmentManager()) != null) {
                    Fragment fragmentFindFragmentByTag18 = supportFragmentManager6.findFragmentByTag("ExclusivityCommsBottomSheetFragment");
                    if ((fragmentFindFragmentByTag18 instanceof ExclusivityCommsBottomSheetFragment ? (ExclusivityCommsBottomSheetFragment) fragmentFindFragmentByTag18 : null) == null) {
                        Activity activity7 = aVar9.getActivity();
                        if (j.C(activity7 != null ? Boolean.valueOf(activity7.isFinishing()) : null) && j.C(Boolean.valueOf(supportFragmentManager6.isDestroyed()))) {
                            ExclusivityCommsBottomSheetFragment exclusivityCommsBottomSheetFragment = new ExclusivityCommsBottomSheetFragment();
                            Bundle bundle = new Bundle();
                            bundle.putString("restaurant", restaurant3.toString());
                            exclusivityCommsBottomSheetFragment.setArguments(bundle);
                            in.swiggy.android.dodineoutwidgets.di.a.M(exclusivityCommsBottomSheetFragment, supportFragmentManager6, "ExclusivityCommsBottomSheetFragment", false);
                        }
                    }
                }
            } else if (g1Var instanceof v) {
                v vVar = (v) g1Var;
                FasterOutletNudgeBundle fasterOutletNudgeBundle = vVar.f56103a;
                in.swiggy.android.menucommons.intefaces.d dVar4 = vVar.b;
                dVar4.getClass();
                in.swiggy.android.base.services.uicomponent.a aVar10 = bVar.f56536a;
                AppCompatActivity appCompatActivityA14 = aVar10.a0();
                if (appCompatActivityA14 != null && (supportFragmentManager5 = appCompatActivityA14.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag3 = supportFragmentManager5.findFragmentByTag("MenuFragmentViewModel")) != null && (childFragmentManager3 = fragmentFindFragmentByTag3.getChildFragmentManager()) != null) {
                    Fragment fragmentFindFragmentByTag19 = childFragmentManager3.findFragmentByTag("MenuFasterOutletNudgeFragment");
                    if ((fragmentFindFragmentByTag19 instanceof MenuFasterOutletNudgeFragment ? (MenuFasterOutletNudgeFragment) fragmentFindFragmentByTag19 : null) == null) {
                        Activity activity8 = aVar10.getActivity();
                        if (j.C(activity8 != null ? Boolean.valueOf(activity8.isFinishing()) : null) && j.C(Boolean.valueOf(childFragmentManager3.isDestroyed()))) {
                            MenuFasterOutletNudgeFragment.c2.getClass();
                            MenuFasterOutletNudgeFragment menuFasterOutletNudgeFragment = new MenuFasterOutletNudgeFragment();
                            menuFasterOutletNudgeFragment.H1(true, false, true, true);
                            menuFasterOutletNudgeFragment.Z1.C(menuFasterOutletNudgeFragment, MenuFasterOutletNudgeFragment.d2[0], fasterOutletNudgeBundle);
                            menuFasterOutletNudgeFragment.a2 = dVar4;
                            menuFasterOutletNudgeFragment.show(childFragmentManager3, "MenuFasterOutletNudgeFragment");
                        }
                    }
                }
            } else if (g1Var instanceof in.swiggy.android.menucommons.datamodel.p) {
                ObservableField observableField = ViewCartLynxActivity.x1;
                in.swiggy.android.base.services.uicomponent.a aVar11 = bVar.f56536a;
                FlowContext flowContext = bVar.f56545k;
                in.swiggy.android.repositories.cart.interfaces.cart.a cart = bVar.f56542h.getCart();
                String strG0 = cart != null ? cart.g0() : null;
                aVar11.getClass();
                if (aVar11.getActivity() != null) {
                    Intent intent4 = new Intent(aVar11.getActivity(), (Class<?>) ViewCartLynxActivity.class);
                    intent4.putExtra("cartSource", "Menu");
                    intent4.putExtra("cartEntry", "Cart_Crouton_Menu");
                    intent4.putExtra("flowContext", flowContext);
                    in.swiggy.android.foodcart.h.g(intent4, strG0);
                    in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.x(intent4, aVar11.getActivity());
                    aVar11.getActivity().startActivityForResult(intent4, 998);
                }
            } else if (g1Var instanceof t) {
                EgregiousCartComms egregiousCartComms = ((t) g1Var).f56098a;
                Bundle bundle2 = new Bundle();
                EgregiousCartHalfCardFragment egregiousCartHalfCardFragment = new EgregiousCartHalfCardFragment();
                if (egregiousCartComms != null) {
                    bundle2.putParcelable("egregiousCartData", egregiousCartComms);
                }
                egregiousCartHalfCardFragment.setArguments(bundle2);
                AppCompatActivity appCompatActivityA15 = bVar.f56536a.a0();
                if (appCompatActivityA15 != null && (supportFragmentManager4 = appCompatActivityA15.getSupportFragmentManager()) != null) {
                    in.swiggy.android.dodineoutwidgets.di.a.M(egregiousCartHalfCardFragment, supportFragmentManager4, "EgregiousCartHalfCardFragment", false);
                }
            } else if (g1Var instanceof y) {
                PostableOfferRequest postableOfferRequest = ((y) g1Var).f56122a;
                in.swiggy.android.base.services.uicomponent.a aVar12 = bVar.f56536a;
                AppCompatActivity appCompatActivityA16 = aVar12.a0();
                if (appCompatActivityA16 != null && (supportFragmentManager3 = appCompatActivityA16.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag2 = supportFragmentManager3.findFragmentByTag("MenuFragmentViewModel")) != null && (childFragmentManager2 = fragmentFindFragmentByTag2.getChildFragmentManager()) != null) {
                    Fragment fragmentFindFragmentByTag20 = childFragmentManager2.findFragmentByTag("MenuV4CouponCardBottomSheetFragment");
                    if ((fragmentFindFragmentByTag20 instanceof MenuV4CouponCardBottomSheetFragment ? (MenuV4CouponCardBottomSheetFragment) fragmentFindFragmentByTag20 : null) == null) {
                        Activity activity9 = aVar12.getActivity();
                        if (j.C(activity9 != null ? Boolean.valueOf(activity9.isFinishing()) : null) && j.C(Boolean.valueOf(childFragmentManager2.isDestroyed()))) {
                            MenuV4CouponCardBottomSheetFragment.a2.getClass();
                            in.swiggy.android.commonapp.navigator.a.i(postableOfferRequest).show(childFragmentManager2, "MenuV4CouponCardBottomSheetFragment");
                        }
                    }
                }
            } else if (g1Var instanceof f0) {
                f0 f0Var = (f0) g1Var;
                bVar.k(f0Var.f56056a, f0Var.b, f0Var.f56057c, f0Var.f56058d);
            } else if (g1Var instanceof j0) {
                FragmentManager supportFragmentManager21 = menuFragmentV4.getSupportFragmentManager();
                List<Fragment> fragments2 = supportFragmentManager21 != null ? supportFragmentManager21.getFragments() : null;
                if (fragments2 != null) {
                    for (Fragment fragment : fragments2) {
                        if (fragment instanceof AppCompatDialogFragment) {
                            ((AppCompatDialogFragment) fragment).dismiss();
                        }
                    }
                }
                ((s) menuFragmentV4.u1()).L5(true);
            } else if (g1Var instanceof i) {
                Nudge nudge = ((i) g1Var).f56069a;
                nudge.getClass();
                in.swiggy.android.base.services.uicomponent.a aVar13 = bVar.f56536a;
                aVar13.getClass();
                String str7 = nudge.f60499e;
                if (str7 != null) {
                    AddressTwoStepScreen1Configuration addressTwoStepScreen1Configuration = new AddressTwoStepScreen1Configuration(false, true, false, w.k("inapp-nudge-", nudge.f60502h), null, null, 1008);
                    Activity activity10 = aVar13.getActivity();
                    activity10.getClass();
                    in.swiggy.android.utils.c.m(activity10, null, addressTwoStepScreen1Configuration, -1, str7, null, nudge, null, 130);
                }
            } else if (g1Var instanceof l0) {
                s sVar4 = (s) menuFragmentV4.u1();
                if (!sVar4.C2.b) {
                    in.swiggy.android.menupage.provider.e eVarC5 = sVar4.c5();
                    in.swiggy.android.menupage.viewmodel.d dVar5 = eVarC5.f56517a;
                    ObservableArrayList observableArrayList = eVarC5.b;
                    in.swiggy.android.menupage.viewmodel.x xVar2 = eVarC5.g1;
                    if (xVar2 != null && observableArrayList.indexOf(xVar2) > 0) {
                        dVar5.u.f(observableArrayList.indexOf(eVarC5.g1) + 1);
                        eVarC5.f56525j.f56023c.f(true);
                        dVar5.u.b();
                    }
                }
            } else if (g1Var instanceof k0) {
                in.swiggy.android.menupage.widgetviewmodel.k kVar = ((s) menuFragmentV4.u1()).c5().C0;
                if (kVar != null) {
                    ArrayList arrayList4 = kVar.M;
                    int i8 = 0;
                    for (Object obj2 : arrayList4) {
                        int i9 = i8 + 1;
                        if (i8 < 0) {
                            a0.p();
                            throw null;
                        }
                        in.swiggy.android.tejas.feature.menu.filter.model.a aVar14 = (in.swiggy.android.tejas.feature.menu.filter.model.a) obj2;
                        if (!aVar14.e().isPureVegDisplay() && aVar14.j()) {
                            arrayList4.set(i8, in.swiggy.android.tejas.feature.menu.filter.model.a.a(aVar14, false, null, 507));
                            in.swiggy.android.view.filtergroup.u uVarU3 = kVar.U3((in.swiggy.android.tejas.feature.menu.filter.model.a) arrayList4.get(i8));
                            if (uVarU3 != null) {
                                kVar.N.set(i8, uVarU3);
                                kVar.C.f57073a.set(i8, uVarU3);
                            }
                        }
                        i8 = i9;
                    }
                    kVar.K = -1;
                    kVar.m4(true);
                }
            } else if (g1Var instanceof in.swiggy.android.menucommons.datamodel.h) {
                s sVar5 = (s) menuFragmentV4.u1();
                sVar5.getClass();
                in.swiggy.android.menucommons.datamodel.h hVar = (in.swiggy.android.menucommons.datamodel.h) g1Var;
                new in.swiggy.android.menupage.viewmodel.m(sVar5).invoke(null, Boolean.TRUE, hVar.f56062a, hVar.b);
            } else if (g1Var instanceof q) {
                q qVar = (q) g1Var;
                MenuComboItem menuComboItem = qVar.f56088a;
                AnalyticsData analyticsData2 = qVar.b;
                menuComboItem.getClass();
                in.swiggy.android.base.services.uicomponent.a aVar15 = bVar.f56536a;
                AppCompatActivity appCompatActivityA17 = aVar15.a0();
                if (appCompatActivityA17 != null && (supportFragmentManager2 = appCompatActivityA17.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag = supportFragmentManager2.findFragmentByTag("MenuFragmentViewModel")) != null && (childFragmentManager = fragmentFindFragmentByTag.getChildFragmentManager()) != null) {
                    Fragment fragmentFindFragmentByTag21 = childFragmentManager.findFragmentByTag("MenuComboPdpFragment");
                    if ((fragmentFindFragmentByTag21 instanceof MenuComboPdpFragment ? (MenuComboPdpFragment) fragmentFindFragmentByTag21 : null) == null) {
                        Activity activity11 = aVar15.getActivity();
                        if (j.C(activity11 != null ? Boolean.valueOf(activity11.isFinishing()) : null) && j.C(Boolean.valueOf(childFragmentManager.isDestroyed()))) {
                            in.swiggy.android.commonapp.navigator.e.n(MenuComboPdpFragment.a2, menuComboItem, analyticsData2, 4).show(childFragmentManager, "MenuComboPdpFragment");
                        }
                    }
                }
            } else if (g1Var instanceof e1) {
                s sVar6 = (s) menuFragmentV4.u1();
                String str8 = ((e1) g1Var).f56054a;
                sVar6.getClass();
                str8.getClass();
                in.swiggy.android.menupage.viewmodel.z zVar2 = sVar6.L4;
                zVar2.getClass();
                if (Intrinsics.e(zVar2.p.b, Boolean.TRUE)) {
                    zVar2.o.f(str8);
                }
            } else if (g1Var instanceof g0) {
                ((s) menuFragmentV4.u1()).d1();
            } else if (g1Var instanceof b0) {
                b0 b0Var = (b0) g1Var;
                Banner banner = b0Var.f56043a;
                String str9 = b0Var.b;
                String str10 = b0Var.f56044c;
                banner.getClass();
                str9.getClass();
                str10.getClass();
                ProgressiveProfilingMenuBottomSheetFragment.d2.getClass();
                ProgressiveProfilingMenuBottomSheetFragment progressiveProfilingMenuBottomSheetFragmentK = in.swiggy.android.commonapp.navigator.a.k(banner, str9, str10);
                AppCompatActivity appCompatActivityA18 = bVar.f56536a.a0();
                if (appCompatActivityA18 != null && (supportFragmentManager = appCompatActivityA18.getSupportFragmentManager()) != null) {
                    in.swiggy.android.dodineoutwidgets.di.a.M(progressiveProfilingMenuBottomSheetFragmentK, supportFragmentManager, "ProgressiveProfilingMenuBottomSheetFragment", false);
                }
            } else if (g1Var instanceof in.swiggy.android.menucommons.datamodel.h0) {
                ((s) menuFragmentV4.u1()).K5();
            } else if (g1Var instanceof d1) {
                String str11 = ((d1) g1Var).f56051a;
                str11.getClass();
                bVar.f56537c.p(str11);
            } else if (g1Var instanceof c1) {
                String str12 = ((c1) g1Var).f56048a;
                str12.getClass();
                bVar.f56537c.m(str12);
            } else if (g1Var instanceof f1) {
                List list = ((f1) g1Var).f56059a;
                list.getClass();
                bVar.f56537c.b(list);
            } else if (g1Var instanceof in.swiggy.android.menucommons.datamodel.b) {
                s sVar7 = (s) menuFragmentV4.u1();
                ListingCardEntity listingCardEntity = ((in.swiggy.android.menucommons.datamodel.b) g1Var).f56042a;
                sVar7.getClass();
                listingCardEntity.getClass();
                if (sVar7.h4.b) {
                    in.swiggy.android.menupage.viewmodel.v vVar2 = sVar7.H4;
                    ObservableArrayList observableArrayList2 = vVar2.z;
                    Integer num = (Integer) vVar2.W.get(Integer.valueOf(listingCardEntity.hashCode()));
                    if (num != null && (iIntValue2 = num.intValue()) >= 0 && iIntValue2 < observableArrayList2.size()) {
                        in.swiggy.android.mvvm.base.a aVar16 = (in.swiggy.android.mvvm.base.a) observableArrayList2.get(iIntValue2);
                        if (aVar16 instanceof c0) {
                            ((c0) aVar16).l2 = true;
                        }
                    }
                } else {
                    in.swiggy.android.menupage.provider.e eVarC6 = sVar7.c5();
                    ObservableArrayList observableArrayList3 = eVarC6.b;
                    Integer num2 = (Integer) eVarC6.P.get(Integer.valueOf(listingCardEntity.hashCode()));
                    if (num2 != null && (iIntValue = num2.intValue()) >= 0 && iIntValue < observableArrayList3.size()) {
                        in.swiggy.android.mvvm.base.a aVar17 = (in.swiggy.android.mvvm.base.a) observableArrayList3.get(iIntValue);
                        if (aVar17 instanceof c0) {
                            ((c0) aVar17).l2 = true;
                        }
                    }
                }
            } else if (g1Var instanceof in.swiggy.android.menucommons.datamodel.a0) {
                bVar.j(((in.swiggy.android.menucommons.datamodel.a0) g1Var).f56040a);
            } else if (g1Var instanceof in.swiggy.android.menucommons.datamodel.k) {
                menuFragmentV4.I1(((in.swiggy.android.menucommons.datamodel.k) g1Var).f56073a);
            } else if (g1Var instanceof y0) {
                s sVar8 = (s) menuFragmentV4.u1();
                long jA = ((y0) g1Var).a();
                sVar8.M2.f(true);
                n.w(ViewModelKt.getViewModelScope(sVar8), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new MenuFragmentViewModel$setShowSnackBar$$inlined$launch$1(null, jA, sVar8), 2);
            } else if (g1Var instanceof o) {
                o oVar = (o) g1Var;
                bVar.d(oVar.f56085a, oVar.b);
            } else if (g1Var instanceof r) {
                r rVar = (r) g1Var;
                bVar.e(rVar.f56091a, rVar.b);
            } else if (g1Var instanceof w0) {
                w0 w0Var = (w0) g1Var;
                bVar.o(w0Var.f56111a, w0Var.b, w0Var.f56112c);
            } else if (g1Var instanceof l) {
                bVar.g();
            } else if (g1Var instanceof in.swiggy.android.menucommons.datamodel.w) {
                in.swiggy.android.menucommons.datamodel.w wVar = (in.swiggy.android.menucommons.datamodel.w) g1Var;
                bVar.h(wVar.f56108a, wVar.b, wVar.f56109c, wVar.f56110d);
            } else if (g1Var instanceof in.swiggy.android.menucommons.datamodel.c0) {
                in.swiggy.android.menucommons.datamodel.c0 c0Var = (in.swiggy.android.menucommons.datamodel.c0) g1Var;
                bVar.i(c0Var.f56047a, c0Var.b);
            } else if (g1Var instanceof in.swiggy.android.menucommons.datamodel.e) {
                in.swiggy.android.menucommons.datamodel.e eVar2 = (in.swiggy.android.menucommons.datamodel.e) g1Var;
                bVar.f(eVar2.f56052a, eVar2.b);
            } else if (g1Var instanceof x0) {
                x0 x0Var = (x0) g1Var;
                bVar.p(x0Var.f56118a, x0Var.b, x0Var.f56119c, null, x0Var.f56120d, x0Var.f56121e);
            } else if (g1Var instanceof i0) {
                ((s) menuFragmentV4.u1()).L5(true);
            } else if (g1Var instanceof v0) {
                v0 v0Var = (v0) g1Var;
                bVar.n(v0Var.f56105c, v0Var.f56104a, v0Var.b, v0Var.f56106d, v0Var.f56107e);
            } else if (g1Var instanceof t0) {
                t0 t0Var = (t0) g1Var;
                bVar.m(t0Var.f56099a, t0Var.b(), t0Var.a());
            } else if (g1Var instanceof in.swiggy.android.menucommons.datamodel.n) {
                in.swiggy.android.menucommons.datamodel.n nVar = (in.swiggy.android.menucommons.datamodel.n) g1Var;
                bVar.c(nVar.c(), nVar.b(), nVar.a());
            }
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008c  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.analytics.gtm.c cVarQ;
        List list;
        List list2;
        ValueAnimator valueAnimator;
        in.swiggy.android.listingkit.handlers.a aVar;
        String requestId;
        Map<String, String> metaData;
        SwiggyEditText swiggyEditText;
        int i2 = this.f56535a;
        int i3 = 3;
        int i4 = 2;
        int i5 = 0;
        boolean zIsFile = false;
        z = false;
        boolean z = false;
        i5 = 0;
        i5 = 0;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                com.google.net.cronet.okhttptransport.b bVar = (com.google.net.cronet.okhttptransport.b) obj2;
                in.swiggy.android.dishkit.b0 b0Var = (in.swiggy.android.dishkit.b0) obj;
                b0Var.getClass();
                if (b0Var instanceof in.swiggy.android.dishkit.x) {
                    in.swiggy.android.feature.menuv2.viewmodel.d dVar = (in.swiggy.android.feature.menuv2.viewmodel.d) bVar.f23455a;
                    dVar.l4();
                    ObservableBoolean observableBoolean = dVar.I;
                    observableBoolean.f(false);
                    ObservableBoolean observableBoolean2 = dVar.H;
                    observableBoolean2.f(false);
                    observableBoolean.f(true);
                    observableBoolean2.f(true);
                } else if (b0Var instanceof in.swiggy.android.dishkit.z) {
                    LambdaSubscriber lambdaSubscriber = ((in.swiggy.android.feature.menuv2.viewmodel.d) bVar.f23455a).M;
                    if (lambdaSubscriber != null) {
                        SubscriptionHelper.cancel(lambdaSubscriber);
                    }
                } else if (b0Var instanceof in.swiggy.android.dishkit.y) {
                    in.swiggy.android.feature.menuv2.viewmodel.d dVar2 = (in.swiggy.android.feature.menuv2.viewmodel.d) bVar.f23455a;
                    if (dVar2.k4()) {
                        dVar2.m4();
                        dVar2.J.onNext(Boolean.TRUE);
                    }
                } else {
                    if (!(b0Var instanceof in.swiggy.android.dishkit.a0)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    ((in.swiggy.android.feature.menuv2.viewmodel.d) bVar.f23455a).j4(((in.swiggy.android.dishkit.a0) b0Var).f43863a);
                }
                return Unit.f87273a;
            case 1:
                return a(obj);
            case 2:
                in.swiggy.android.mndutils.m mVar = (in.swiggy.android.mndutils.m) obj2;
                in.swiggy.android.menupage.subpages.outletselector.fragment.navigation.a aVar2 = (in.swiggy.android.menupage.subpages.outletselector.fragment.navigation.a) obj;
                aVar2.getClass();
                if (aVar2 instanceof in.swiggy.android.menupage.subpages.outletselector.fragment.navigation.a) {
                    ((MenuV4CouponCardBottomSheetFragment) mVar.b).dismiss();
                    return Unit.f87273a;
                }
                androidx.work.impl.model.p.j();
                return null;
            case 3:
                ((EgregiousCartHalfCardFragment) obj2).u1().f48654e = ((Boolean) obj).booleanValue();
                return Unit.f87273a;
            case 4:
                io.ktor.client.plugins.api.c cVar = (io.ktor.client.plugins.api.c) obj2;
                in.swiggy.android.menupage.subpages.fasteroutletnudge.service.a aVar3 = (in.swiggy.android.menupage.subpages.fasteroutletnudge.service.a) cVar.f85983c;
                in.swiggy.android.menupage.subpages.outletselector.fragment.navigation.f fVar = (in.swiggy.android.menupage.subpages.outletselector.fragment.navigation.f) obj;
                fVar.getClass();
                if (fVar instanceof in.swiggy.android.menupage.subpages.outletselector.fragment.navigation.b) {
                    switch (aVar3.f56598a) {
                        case 0:
                            ((MenuFasterOutletNudgeFragment) aVar3.b).dismiss();
                            break;
                        default:
                            ((MenuOutletSelectorFragment) aVar3.b).dismiss();
                            break;
                    }
                } else if (fVar instanceof in.swiggy.android.menupage.subpages.outletselector.fragment.navigation.c) {
                    in.swiggy.android.menucommons.intefaces.d dVar3 = (in.swiggy.android.menucommons.intefaces.d) cVar.b;
                    if (dVar3 != null) {
                        in.swiggy.android.menupage.subpages.outletselector.fragment.navigation.c cVar2 = (in.swiggy.android.menupage.subpages.outletselector.fragment.navigation.c) fVar;
                        dVar3.q(cVar2.b, cVar2.f56611a);
                    }
                    switch (aVar3.f56598a) {
                        case 0:
                            ((MenuFasterOutletNudgeFragment) aVar3.b).dismiss();
                            break;
                        default:
                            ((MenuOutletSelectorFragment) aVar3.b).dismiss();
                            break;
                    }
                } else if (fVar instanceof in.swiggy.android.menupage.subpages.outletselector.fragment.navigation.d) {
                    Map map = ((in.swiggy.android.menupage.subpages.outletselector.fragment.navigation.d) fVar).f56612a;
                    switch (aVar3.f56598a) {
                        case 0:
                            break;
                        default:
                            in.swiggy.android.menupage.subpages.outletselector.fragment.viewmodels.a aVar4 = (in.swiggy.android.menupage.subpages.outletselector.fragment.viewmodels.a) ((MenuOutletSelectorFragment) aVar3.b).E1();
                            ObservableArrayList observableArrayList = aVar4.f56630h;
                            if (map == null || map.isEmpty()) {
                                in.swiggy.android.analytics.interfaces.a aVarS3 = aVar4.S3();
                                String str = aVar4.f56628f;
                                Restaurant restaurant = aVar4.f56629g;
                                cVarQ = aVarS3.q(str, "click-multi-outlet-selector-showmore", restaurant != null ? restaurant.mId : null, "", aVar4.R3(0, 0, 0, false));
                            } else {
                                in.swiggy.android.analytics.interfaces.a aVarS4 = aVar4.S3();
                                String str2 = aVar4.f56628f;
                                Restaurant restaurant2 = aVar4.f56629g;
                                cVarQ = aVarS4.i(str2, "click-multi-outlet-selector-showmore", restaurant2 != null ? restaurant2.mId : null, "", aVar4.R3(0, 0, 0, false), map);
                            }
                            aVar4.S3().d(cVarQ);
                            observableArrayList.remove(aVar4.f56633k);
                            int size = observableArrayList.size();
                            in.swiggy.android.menupage.subpages.outletselector.viewmodels.a aVar5 = aVar4.f56633k;
                            if (aVar5 != null && (list = aVar5.f56637e) != null) {
                                int i6 = 0;
                                for (Object obj3 : list) {
                                    int i7 = i6 + 1;
                                    if (i6 < 0) {
                                        a0.p();
                                        throw null;
                                    }
                                    RestaurantChain restaurantChain = (RestaurantChain) obj3;
                                    int i8 = size + i6 + 1;
                                    in.swiggy.android.menupage.subpages.outletselector.viewmodels.a aVar6 = aVar4.f56633k;
                                    boolean z2 = i6 == ((aVar6 == null || (list2 = aVar6.f56637e) == null) ? 0 : list2.size()) - 1;
                                    MutableLiveData mutableLiveData = aVar4.t;
                                    in.swiggy.android.mvvm.services.k kVarU3 = aVar4.U3();
                                    Map map2 = map;
                                    boolean z3 = aVar4.f56634l;
                                    in.swiggy.android.analytics.interfaces.a aVarS5 = aVar4.S3();
                                    Restaurant restaurant3 = aVar4.f56629g;
                                    String str3 = restaurant3 != null ? restaurant3.mId : null;
                                    in.swiggy.android.apputils.configurablerating.b bVar2 = aVar4.r;
                                    if (bVar2 == null) {
                                        Intrinsics.l("configurableRatingUtil");
                                        throw null;
                                    }
                                    in.swiggy.android.commons.utils.a aVar7 = aVar4.q;
                                    if (aVar7 == null) {
                                        Intrinsics.l("appBuildDetails");
                                        throw null;
                                    }
                                    in.swiggy.android.menupage.subpages.outletselector.viewmodels.c cVar3 = new in.swiggy.android.menupage.subpages.outletselector.viewmodels.c(restaurantChain, i8, z2, mutableLiveData, kVarU3, z3, aVarS5, str3, bVar2, ((in.swiggy.android.dependencyconfig.d) aVar7).a(), map2);
                                    map = map2;
                                    observableArrayList.add(cVar3);
                                    i6 = i7;
                                }
                            }
                            break;
                    }
                } else {
                    if (!(fVar instanceof in.swiggy.android.menupage.subpages.outletselector.fragment.navigation.e)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    String str4 = ((in.swiggy.android.menupage.subpages.outletselector.fragment.navigation.e) fVar).f56613a;
                    int i9 = aVar3.f56598a;
                    str4.getClass();
                    switch (i9) {
                        case 0:
                            break;
                        default:
                            FragmentActivity activity = ((MenuOutletSelectorFragment) aVar3.b).getActivity();
                            AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
                            if (appCompatActivity != null) {
                                in.swiggy.android.orderdetails.utils.b.a0(appCompatActivity, str4, 1);
                            }
                            break;
                    }
                }
                return Unit.f87273a;
            case 5:
                in.swiggy.android.mvvm.home.services.j jVar = (in.swiggy.android.mvvm.home.services.j) obj2;
                Boolean bool = (Boolean) obj;
                bool.getClass();
                boolean zBooleanValue = bool.booleanValue();
                HomeActivity homeActivity = jVar.f57658a;
                in.swiggy.android.feature.dineout.loyalty.e eVar = homeActivity.D;
                if (eVar == null) {
                    Intrinsics.l("loyaltyManager");
                    throw null;
                }
                in.swiggy.android.mndutils.model.i iVar = eVar.f48543a;
                Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) homeActivity.K0().get())).u().z();
                if (zBooleanValue && iVar != null) {
                    int i10 = iVar.b + ((int) iVar.f57210c);
                    numZ.getClass();
                    int iIntValue = i10 - numZ.intValue();
                    if (iIntValue >= 0) {
                        i5 = iIntValue;
                    }
                }
                if (jVar.B != i5 || (valueAnimator = jVar.A) == null || !valueAnimator.isRunning()) {
                    ValueAnimator valueAnimator2 = jVar.A;
                    if (valueAnimator2 != null) {
                        valueAnimator2.cancel();
                    }
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(jVar.B, i5);
                    valueAnimatorOfInt.setDuration(valueAnimatorOfInt.getDuration());
                    valueAnimatorOfInt.addUpdateListener(new androidx.camera.view.l(jVar, 15));
                    valueAnimatorOfInt.addListener(new in.swiggy.android.clusterwidget.c(jVar, i5, i3));
                    jVar.A = valueAnimatorOfInt;
                    valueAnimatorOfInt.start();
                }
                return Unit.f87273a;
            case 6:
                ((in.swiggy.android.mvvm.home.services.o) obj2).F(((Boolean) obj).booleanValue());
                return Unit.f87273a;
            case 7:
                ((MediatorLiveData) obj2).setValue(obj);
                return Unit.f87273a;
            case 8:
                in.swiggy.android.mvvm.viewmodels.address.k kVar = (in.swiggy.android.mvvm.viewmodels.address.k) obj2;
                kVar.P = false;
                try {
                    String strS3 = kVar.S3();
                    strS3.getClass();
                    try {
                        zIsFile = new File(strS3).isFile();
                    } catch (Exception e2) {
                        in.swiggy.android.commons.utils.w.l("VoiceDirectionsUtils", e2.getCause());
                    }
                    if (zIsFile) {
                        kVar.L.f(Integer.valueOf(kVar.f58056f.a(in.swiggy.android.commonapp.e.audio_wave_unselected)));
                        byte[] bArrK = in.swiggy.android.accounts.utils.b.k(new File(kVar.S3()));
                        if (bArrK.length > 0) {
                            kVar.y.f(bArrK);
                        }
                        int iN = in.swiggy.android.accounts.utils.b.n(kVar.S3());
                        kVar.B.f(iN);
                        ObservableField observableField = kVar.x;
                        StringBuffer stringBuffer = new StringBuffer();
                        if (iN == 60) {
                            stringBuffer.append("01:00");
                        } else {
                            stringBuffer.append("00:");
                            stringBuffer.append(String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iN)}, 1)));
                        }
                        String string = stringBuffer.toString();
                        string.getClass();
                        observableField.f(string);
                    }
                    break;
                } catch (Exception e3) {
                    in.swiggy.android.commons.utils.w.e("k", e3.getMessage());
                }
                kVar.t.f(VoiceDirectionsUIState.PLAY_AUDIO);
                if (Boolean.valueOf(kVar.f58063m).equals(Boolean.TRUE)) {
                    kVar.Y3();
                }
                return Unit.f87273a;
            case 9:
                in.swiggy.android.mxn.feature.habitforming.p pVar = (in.swiggy.android.mxn.feature.habitforming.p) obj2;
                utils.b bVar3 = (utils.b) obj;
                bVar3.getClass();
                if (pVar.f58927e) {
                    pVar.f58927e = false;
                    pVar.f58932j.f(false);
                    ObservableField observableField2 = pVar.f58935m;
                    Boolean bool2 = Boolean.FALSE;
                    observableField2.f(new Pair(bool2, bool2));
                    bVar3.f91119e = new in.swiggy.android.mxn.feature.habitforming.o(pVar, i4);
                    bVar3.f91120f = new in.swiggy.android.mxn.feature.habitforming.o(pVar, i3);
                    in.swiggy.android.mxn.feature.habitforming.b bVar4 = pVar.b;
                    bVar4.D.f(1.0f);
                    n.w(ViewModelKt.getViewModelScope(bVar4), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new FoodDiscoverMilestonesViewModel$playUnlockingAnimation$$inlined$delayOnUiThread$default$1(bVar4, null), 2);
                    in.swiggy.android.track.v4.viewmodels.l lVar = bVar4.I;
                    if (lVar != null) {
                        lVar.invoke(bVar3);
                    }
                }
                return Unit.f87273a;
            case 10:
                in.swiggy.android.mxn.feature.home.video.f.W1 = !((Boolean) obj).booleanValue();
                ((in.swiggy.android.mxn.feature.home.video.f) obj2).e();
                return Unit.f87273a;
            case 11:
                in.swiggy.android.mxn.feature.reels.d dVar4 = (in.swiggy.android.mxn.feature.reels.d) obj2;
                Object f87262a = dVar4.x.getF87262a();
                f87262a.getClass();
                int iC0 = ((in.swiggy.android.repositories.cart.interfaces.cart.a) f87262a).c0(dVar4.y);
                ObservableInt observableInt = dVar4.E;
                observableInt.f(iC0);
                if (observableInt.b > 0 && (aVar = dVar4.n) != null) {
                    MapBuilder mapBuilder = new MapBuilder();
                    ReelListingEntity reelListingEntity = dVar4.f59126i;
                    RequestContextMetadata contextMetadata = reelListingEntity.getContextMetadata();
                    if (contextMetadata != null && (metaData = contextMetadata.getMetaData()) != null) {
                        mapBuilder.putAll(metaData);
                    }
                    RequestContextMetadata contextMetadata2 = reelListingEntity.getContextMetadata();
                    if (contextMetadata2 != null && (requestId = contextMetadata2.getRequestId()) != null) {
                        mapBuilder.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, requestId);
                    }
                    in.swiggy.android.analytics.attribution.b bVarB = in.swiggy.android.listingkit.providers.a.b(dVar4.z, null, dVar4.f59129l, "dish_view", Integer.valueOf(dVar4.f59127j), mapBuilder.b(), null, null, 192);
                    in.swiggy.android.mxn.feature.reels.analytics.b bVar5 = dVar4.q;
                    if (bVar5 != null) {
                        bVar5.b.k(bVarB);
                    }
                    BoltMenuItemEntity boltMenuItemEntity = dVar4.A;
                    if (boltMenuItemEntity == null) {
                        Intrinsics.l("menuItemV2Entity");
                        throw null;
                    }
                    aVar.Q0(boltMenuItemEntity);
                }
                return Unit.f87273a;
            case 12:
                in.swiggy.android.mxn.grid.basevm.f fVar2 = (in.swiggy.android.mxn.grid.basevm.f) obj2;
                in.swiggy.android.widget.instamart.item.kit.f fVar3 = (in.swiggy.android.widget.instamart.item.kit.f) obj;
                fVar3.getClass();
                if (fVar3 instanceof in.swiggy.android.widget.instamart.item.kit.e) {
                    fVar2.f59368f.D(((in.swiggy.android.widget.instamart.item.kit.e) fVar3).f74371a);
                } else {
                    if (!fVar3.equals(in.swiggy.android.widget.instamart.item.kit.d.f74369a)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    fVar2.f59368f.w();
                }
                return Unit.f87273a;
            case 13:
                in.swiggy.android.mxn.grid.helpers.a aVar8 = (in.swiggy.android.mxn.grid.helpers.a) obj2;
                Boolean bool3 = (Boolean) obj;
                bool3.getClass();
                aVar8.f59393g = bool3.booleanValue();
                if (bool3.booleanValue()) {
                    aVar8.b();
                } else if (aVar8.f59391e) {
                    aVar8.f59391e = false;
                    aVar8.f59392f = false;
                    aVar8.f59389c.removeCallbacksAndMessages(null);
                    aVar8.f59390d.removeCallbacksAndMessages(null);
                }
                return Unit.f87273a;
            case 14:
                IntRange intRange = (IntRange) obj2;
                int iIntValue2 = ((Integer) obj).intValue();
                int i11 = intRange.f87487a;
                if (iIntValue2 <= intRange.b && i11 <= iIntValue2) {
                    z = true;
                }
                return Boolean.valueOf(!z);
            case 15:
                return Boolean.valueOf(CollectionsKt.W(((Integer) obj).intValue(), ((in.swiggy.android.mxn.grid.nativemxn.q) obj2).b.I) instanceof in.swiggy.android.widget.instamart.item.kit.interfaces.a);
            case 16:
                int iIntValue3 = ((Integer) obj).intValue();
                in.swiggy.android.widget.instamart.grid.viewModel.section.g gVar = ((in.swiggy.android.mxn.grid.nativemxn.k) obj2).b;
                if (gVar != null) {
                    in.swiggy.android.widget.instamart.item.autoplay.b bVar6 = gVar.s;
                    bVar6.getClass();
                    if (iIntValue3 == 0) {
                        bVar6.f73745h = false;
                        bVar6.d();
                        bVar6.q();
                    } else if ((iIntValue3 == 1 || iIntValue3 == 2) && !bVar6.f73745h) {
                        bVar6.f73745h = true;
                        bVar6.m();
                    }
                }
                return Unit.f87273a;
            case 17:
                ((CTA) obj).getClass();
                in.swiggy.android.clusterwidget.g gVar2 = ((in.swiggy.android.mxn.grid.viewmodels.itemcollection.b) obj2).t2;
                if (gVar2 != null) {
                    gVar2.invoke();
                }
                return Unit.f87273a;
            case 18:
                in.swiggy.android.mxn.grid.viewmodels.remotelottie.f fVar4 = (in.swiggy.android.mxn.grid.viewmodels.remotelottie.f) obj2;
                Boolean bool4 = (Boolean) obj;
                if (bool4 != null) {
                    boolean zBooleanValue2 = bool4.booleanValue();
                    fVar4.w2 = zBooleanValue2;
                    fVar4.v2.f(zBooleanValue2 && ((long) fVar4.x2) > fVar4.u2);
                    in.swiggy.android.widget.multisizemxn.item.d dVarQ0 = fVar4.Q0();
                    dVarQ0.a();
                    if (zBooleanValue2) {
                        dVarQ0.c();
                    }
                }
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((in.swiggy.android.mxn.instamart.grid.viewModel.marker.b) obj2).R3(((Integer) obj).intValue());
                return Unit.f87273a;
            case 20:
                in.swiggy.android.mxn.instamart.pathways.d dVar5 = (in.swiggy.android.mxn.instamart.pathways.d) obj2;
                Boolean bool5 = (Boolean) obj;
                if (bool5 != null) {
                    boolean zBooleanValue3 = bool5.booleanValue();
                    ObservableInt observableInt2 = dVar5.f59900f;
                    ObservableBoolean observableBoolean3 = dVar5.C;
                    if (observableInt2.b == dVar5.f59899e || !zBooleanValue3) {
                        observableBoolean3.f(false);
                    } else {
                        observableBoolean3.f(dVar5.S3() == CreativeType.LOTTIE);
                    }
                }
                return Unit.f87273a;
            case 21:
                in.swiggy.android.mxn.instamart.shoppingList.listing.f fVar5 = (in.swiggy.android.mxn.instamart.shoppingList.listing.f) obj2;
                boolean zBooleanValue4 = ((Boolean) obj).booleanValue();
                Variation variationF1 = fVar5.f1();
                if (variationF1 != null) {
                    in.swiggy.android.mxn.instamart.shoppingList.state.a aVar9 = (in.swiggy.android.mxn.instamart.shoppingList.state.a) fVar5.h1().get();
                    IMProductWithAnalytics iMProductWithAnalytics = fVar5.b;
                    aVar9.c(zBooleanValue4 ? new in.swiggy.android.mxn.instamart.shoppingList.d(iMProductWithAnalytics, variationF1.getSpinId()) : new in.swiggy.android.mxn.instamart.shoppingList.g(iMProductWithAnalytics.getItem().getProductId(), variationF1.getSpinId()));
                }
                return Unit.f87273a;
            case 22:
                in.swiggy.android.mxn.relevance.a aVar10 = (in.swiggy.android.mxn.relevance.a) obj2;
                in.swiggy.android.apputils.relevance.interfaces.b bVar7 = aVar10.f60027c;
                in.swiggy.android.apputils.relevance.interfaces.b.f(bVar7, aVar10.d(), null, 5);
                bVar7.m();
                in.swiggy.android.commons.utils.w.l(in.swiggy.android.mxn.relevance.a.class.getSimpleName(), (Throwable) obj);
                return Unit.f87273a;
            case 23:
                in.swiggy.android.mxn_common.interfaces.a aVar11 = (in.swiggy.android.mxn_common.interfaces.a) obj2;
                View view = (View) obj;
                if (view != null) {
                    aVar11.f60169a = true;
                    z zVarA = h.a(view);
                    aVar11.f60170c = zVarA;
                    aVar11.addView(zVarA != null ? zVarA.f10142e : null);
                    ArrayList arrayList = aVar11.b;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((Function1) it.next()).invoke(aVar11);
                    }
                    arrayList.clear();
                }
                return Unit.f87273a;
            case 24:
                q2 q2Var = (q2) obj2;
                androidx.compose.ui.unit.m mVar2 = (androidx.compose.ui.unit.m) obj;
                if (q2Var.i() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    q2Var.j((int) (mVar2.f8737a & 4294967295L));
                }
                return Unit.f87273a;
            case 25:
                return ForgotPasswordOTPActivityV2.K0((ForgotPasswordOTPActivityV2) obj2, (androidx.activity.d0) obj);
            case 26:
                return SignUpActivityV2.K0((SignUpActivityV2) obj2, (androidx.activity.d0) obj);
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((u1) obj2).e(null);
                return Unit.f87273a;
            case 28:
                LoginActivity loginActivity = (LoginActivity) obj2;
                androidx.activity.d0 d0Var = (androidx.activity.d0) obj;
                int i12 = LoginActivity.I;
                d0Var.getClass();
                if (!loginActivity.isFinishing()) {
                    if (loginActivity.C) {
                        LoginFragment loginFragment = loginActivity.B;
                        if (loginFragment == null) {
                            Intrinsics.l("loginFragment");
                            throw null;
                        }
                        if (Boolean.valueOf(((in.swiggy.android.nux.login.f) loginFragment.u1()).c0).equals(Boolean.TRUE)) {
                            d0Var.setEnabled(false);
                            loginActivity.finish();
                        } else {
                            Context applicationContext = loginActivity.getApplicationContext();
                            if (loginActivity.E == null) {
                                Intrinsics.l("activityAndFragmentKClassProvider");
                                throw null;
                            }
                            Intent intent = new Intent(applicationContext, (Class<?>) HomeActivity.class);
                            intent.addFlags(67108864);
                            loginActivity.startActivity(intent);
                        }
                    } else {
                        d0Var.setEnabled(false);
                        loginActivity.finish();
                    }
                }
                return Unit.f87273a;
            default:
                String str5 = (String) obj;
                int i13 = LoginFragment.e1;
                str5.getClass();
                in.swiggy.android.nux.login.f fVar6 = (in.swiggy.android.nux.login.f) ((LoginFragment) obj2).u1();
                String strA = in.swiggy.android.nux.onboarding.e0.a(fVar6.u4(), fVar6.t4(), str5, false);
                in.swiggy.android.nux.databinding.n nVar = fVar6.I.t;
                if (nVar != null && (swiggyEditText = nVar.J) != null) {
                    swiggyEditText.setText(strA);
                }
                return Unit.f87273a;
        }
    }
}
