package in.swiggy.android.dls.compose.filterchip.dropdown;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.foundation.text.contextmenu.internal.z;
import androidx.compose.runtime.d0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.snapshots.s;
import androidx.compose.runtime.y2;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.y;
import androidx.compose.ui.text.u0;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.lottie.j;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.mlkit.genai.common.GenAiException;
import com.payu.threedsbase.constants.APIConstants;
import com.swiggy.gandalf.widgets.v2.CardInfo;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.commonapp_kit.feature.header.CollapseReason;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dishkit.a0;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dosplitbill.data.model.Contact;
import in.swiggy.android.header_widget.analytics.PmmHeaderAnalyticsEvent$Interaction;
import in.swiggy.android.header_widget.data.PmmVisualState;
import in.swiggy.android.instamart.discovery.landing.compose.screen.g2;
import in.swiggy.android.instamart.discovery.landing.compose.screen.r1;
import in.swiggy.android.menupage.fragment.MenuFragmentV4;
import in.swiggy.android.menupage.menuprogressbar.u;
import in.swiggy.android.print.DocumentUploadStatus;
import in.swiggy.android.print.FileUploadBottomSheetFragment;
import in.swiggy.android.print.q;
import in.swiggy.android.print.v;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.MroCartService;
import in.swiggy.android.repositories.cart.services.MroParentCartMetadata;
import in.swiggy.android.repositories.cart.services.MroRetainedState;
import in.swiggy.android.swiggylynx.plugin.payment.juspayInAppUPI.request.JuspayOnboardingAndPayRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.juspaytransaction.JuspayMakePaymentResponsePayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.widgets.model.NudgeData;
import in.swiggy.android.tejas.commons.widgets.model.NudgeListingCardEntity;
import in.swiggy.android.tejas.feature.menuprogressbar.model.NudgeOfferDetails;
import in.swiggy.android.tejas.feature.menuprogressbar.model.OfferNudgePresentationInfo;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.track.addressUpdate.LocationHalfCardAction;
import in.swiggy.android.track.editreceiverdetails.data.CheckboxUpdate;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetChipType;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44217a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f44218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f44219d;

    public /* synthetic */ a(in.swiggy.android.widget.discovery.facets.compose.kit.b bVar, in.swiggy.android.widget.discovery.facets.compose.factory.c cVar, Set set, String str) {
        this.f44217a = 29;
        this.f44218c = bVar;
        this.f44219d = set;
        this.b = str;
    }

    private final Object a(Object obj) {
        View view = (View) this.b;
        in.swiggy.android.track.editreceiverdetails.handlers.a aVar = (in.swiggy.android.track.editreceiverdetails.handlers.a) this.f44218c;
        y2 y2Var = (y2) this.f44219d;
        ((Boolean) obj).getClass();
        in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
        CheckboxUpdate.PermanentUpdate permanentUpdate = new CheckboxUpdate.PermanentUpdate(!((Boolean) y2Var.getValue()).booleanValue());
        aVar.getClass();
        in.swiggy.android.track.editreceiverdetails.viewmodel.b bVar = aVar.f66314a;
        bVar.getClass();
        q0 q0Var = bVar.s;
        Boolean boolValueOf = Boolean.valueOf(permanentUpdate.isChecked());
        q0Var.getClass();
        q0Var.l(null, boolValueOf);
        in.swiggy.android.doutils.e eVarT3 = bVar.T3();
        String str = bVar.u;
        String strV3 = bVar.V3();
        String str2 = bVar.x;
        if (str2 == null) {
            str2 = "track_v4";
        }
        in.swiggy.android.doutils.e.c(eVarT3, "click-checkbox-remember-for-future-ts", str, strV3, str2);
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x007a  */
    private final Object b(Object obj) {
        in.swiggy.android.utils.locationdefaulting.a aVar = (in.swiggy.android.utils.locationdefaulting.a) this.b;
        in.swiggy.koordinates.compass.core.dataModels.j jVar = (in.swiggy.koordinates.compass.core.dataModels.j) this.f44218c;
        Function1 function1 = (Function1) this.f44219d;
        in.swiggy.koordinates.addressDefaulting.models.i iVar = (in.swiggy.koordinates.addressDefaulting.models.i) obj;
        iVar.getClass();
        if ((iVar instanceof in.swiggy.koordinates.addressDefaulting.models.d) || (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.e) || iVar.equals(in.swiggy.koordinates.addressDefaulting.models.c.f84787a)) {
            List listP = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) aVar.i().get())).p();
            listP.getClass();
            if (listP.isEmpty()) {
                LinkedList linkedListE = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) aVar.i().get())).E();
                linkedListE.getClass();
                if (!linkedListE.isEmpty()) {
                    function1.invoke(iVar);
                }
            } else {
                function1.invoke(iVar);
            }
        } else {
            Object obj2 = aVar.h().get();
            obj2.getClass();
            in.swiggy.koordinates.compass.core.dataModels.j jVarD = in.swiggy.android.utils.locationdefaulting.a.d(iVar, (in.swiggy.koordinates.compass.core.b) obj2);
            if (jVarD == null) {
                return Unit.f87273a;
            }
            if (!Intrinsics.e(jVar.f84864a, jVarD.f84864a)) {
                aVar.f68074m = true;
            }
        }
        return Unit.f87273a;
    }

    private final Object c(Object obj) {
        Function1 function1 = (Function1) this.b;
        in.swiggy.android.widget.delivery.rating.compose.kit.d dVar = (in.swiggy.android.widget.delivery.rating.compose.kit.d) this.f44218c;
        in.swiggy.android.widget.delivery.rating.compose.kit.c cVar = (in.swiggy.android.widget.delivery.rating.compose.kit.c) this.f44219d;
        function1.invoke(new in.swiggy.android.widget.delivery.rating.compose.kit.a(dVar.f70237c, cVar.f70235a, ((Boolean) obj).booleanValue()));
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:154:0x047e  */
    /* JADX WARN: Code duplicated, block: B:156:0x0488  */
    /* JADX WARN: Code duplicated, block: B:161:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:163:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:270:0x065b  */
    /* JADX WARN: Code duplicated, block: B:272:0x0661  */
    /* JADX WARN: Code duplicated, block: B:281:0x0695  */
    /* JADX WARN: Code duplicated, block: B:284:0x069e A[Catch: Exception -> 0x06a7, TryCatch #1 {Exception -> 0x06a7, blocks: (B:282:0x0698, B:284:0x069e, B:289:0x06ad, B:291:0x06b3, B:293:0x06b9, B:295:0x06bf, B:302:0x06ce, B:304:0x06db, B:306:0x06ea, B:308:0x06f0, B:310:0x06f6, B:312:0x06fa, B:314:0x070b, B:316:0x0713, B:318:0x0719, B:320:0x071f, B:322:0x0723), top: B:457:0x0698 }] */
    /* JADX WARN: Code duplicated, block: B:287:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:298:0x06c7  */
    /* JADX WARN: Code duplicated, block: B:313:0x0709 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:314:0x070b A[Catch: Exception -> 0x06a7, TryCatch #1 {Exception -> 0x06a7, blocks: (B:282:0x0698, B:284:0x069e, B:289:0x06ad, B:291:0x06b3, B:293:0x06b9, B:295:0x06bf, B:302:0x06ce, B:304:0x06db, B:306:0x06ea, B:308:0x06f0, B:310:0x06f6, B:312:0x06fa, B:314:0x070b, B:316:0x0713, B:318:0x0719, B:320:0x071f, B:322:0x0723), top: B:457:0x0698 }] */
    /* JADX WARN: Code duplicated, block: B:482:0x068b A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v31, types: [com.airbnb.lottie.d0] */
    /* JADX WARN: Type inference failed for: r1v88, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v30, types: [com.airbnb.lottie.z, in.swiggy.android.floatingcta.ui.f] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v9, types: [kotlin.collections.EmptyList] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String name;
        String str;
        ?? arrayList;
        NudgeListingCardEntity nudgeListingCardEntity;
        boolean z;
        String name2;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart;
        Integer numValueOf;
        boolean z2;
        AppCompatActivity appCompatActivityA0;
        FragmentManager supportFragmentManager;
        Fragment fragmentFindFragmentByTag;
        FragmentManager supportFragmentManager2;
        Fragment fragmentFindFragmentByTag2;
        ICartService iCartService;
        String name3;
        NudgeOfferDetails nudgeOfferDetails;
        OfferNudgePresentationInfo offerNudgePresentationInfo;
        Integer progress;
        List offerNudgePresentationInfo2;
        OfferNudgePresentationInfo offerNudgePresentationInfo3;
        Integer progress2;
        boolean z3;
        List offerNudgePresentationInfo4;
        OfferNudgePresentationInfo offerNudgePresentationInfo5;
        List list;
        boolean z4;
        Integer progress3;
        in.swiggy.android.tejas.feature.menu.cartreject.model.b bVar;
        boolean zBooleanValue;
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.e eVar;
        Double longitude;
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.e eVar2;
        Double latitude;
        String str2;
        String str3;
        int i2 = 6;
        int i3 = 14;
        int i4 = 2;
        String str4 = "";
        int i5 = 0;
        boolean z5 = true;
        String string = null;
        switch (this.f44217a) {
            case 0:
                String str5 = (String) this.b;
                b bVar2 = (b) this.f44218c;
                Function0 function0 = (Function0) this.f44219d;
                b0 b0Var = (b0) obj;
                b0Var.getClass();
                y.h(b0Var, str5);
                if (bVar2.b) {
                    y.e(b0Var, null, new in.swiggy.android.composer.feature.voiceSearch.ui.f(i3, function0));
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.android.dls.span.e eVar3 = (in.swiggy.android.dls.span.e) this.b;
                TextColor textColor = (TextColor) this.f44218c;
                ThemeType themeType = (ThemeType) this.f44219d;
                Context context = (Context) obj;
                context.getClass();
                eVar3.e(context, textColor, themeType);
                return Unit.f87273a;
            case 2:
                in.swiggy.android.dosplitbill.presentation.mvi.j jVar = (in.swiggy.android.dosplitbill.presentation.mvi.j) this.b;
                final Set set = (Set) this.f44218c;
                final Function1 function1 = (Function1) this.f44219d;
                androidx.compose.foundation.lazy.l lVar = (androidx.compose.foundation.lazy.l) obj;
                lVar.getClass();
                final List list2 = jVar.f47295f;
                final in.swiggy.android.dosplitbill.presentation.ui.b bVar3 = new in.swiggy.android.dosplitbill.presentation.ui.b(1);
                lVar.n(list2.size(), new Function1<Integer, Object>() { // from class: in.swiggy.android.dosplitbill.presentation.ui.ContactPickerScreenKt$ContactList$lambda$2$0$$inlined$items$default$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return bVar3.invoke(list2.get(((Number) obj2).intValue()));
                    }
                }, new Function1<Integer, Object>() { // from class: in.swiggy.android.dosplitbill.presentation.ui.ContactPickerScreenKt$ContactList$lambda$2$0$$inlined$items$default$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        list2.get(((Number) obj2).intValue());
                        return null;
                    }
                }, new androidx.compose.runtime.internal.f(new kotlin.jvm.functions.d() { // from class: in.swiggy.android.dosplitbill.presentation.ui.ContactPickerScreenKt$ContactList$lambda$2$0$$inlined$items$default$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.d
                    public final Object invoke(Object obj2, Object obj3, Object obj4, Object obj5) {
                        int i6;
                        androidx.compose.foundation.lazy.d dVar = (androidx.compose.foundation.lazy.d) obj2;
                        int iIntValue = ((Number) obj3).intValue();
                        m mVar = (m) obj4;
                        int iIntValue2 = ((Number) obj5).intValue();
                        if ((iIntValue2 & 6) == 0) {
                            i6 = (((i0) mVar).g(dVar) ? 4 : 2) | iIntValue2;
                        } else {
                            i6 = iIntValue2;
                        }
                        if ((iIntValue2 & 48) == 0) {
                            i6 |= ((i0) mVar).e(iIntValue) ? 32 : 16;
                        }
                        i0 i0Var = (i0) mVar;
                        if (i0Var.Z(i6 & 1, (i6 & 147) != 146)) {
                            Contact contact = (Contact) list2.get(iIntValue);
                            i0Var.j0(-293841784);
                            boolean zContains = set.contains(contact.f47278a);
                            Function1 function2 = function1;
                            boolean zG = i0Var.g(function2) | i0Var.i(contact);
                            Object objU = i0Var.U();
                            if (zG || objU == l.f6605a) {
                                objU = new d(function2, contact, 0);
                                i0Var.t0(objU);
                            }
                            in.swiggy.android.dosplitbill.presentation.ui.components.c.b(contact, zContains, (Function0) objU, null, i0Var, 0);
                            i0Var.s(false);
                        } else {
                            i0Var.c0();
                        }
                        return Unit.f87273a;
                    }
                }, true, -632812321));
                return Unit.f87273a;
            case 3:
                u1 u1Var = (u1) this.b;
                in.swiggy.android.feature.ozone.a aVar = (in.swiggy.android.feature.ozone.a) this.f44218c;
                Application application = (Application) this.f44219d;
                Throwable th = (Throwable) obj;
                if (in.swiggy.android.feature.logout.b.t == u1Var && th == null && aVar.e()) {
                    aVar.a();
                    application.getClass();
                    dagger.a aVar2 = ((CommonAppApplication) application).E;
                    if (aVar2 == null) {
                        Intrinsics.l("ozoneTokenFetchAndRefreshManagerObj");
                        throw null;
                    }
                    Object obj2 = aVar2.get();
                    obj2.getClass();
                    in.swiggy.android.commons.ozone.a aVar3 = (in.swiggy.android.commons.ozone.a) obj2;
                    if (in.swiggy.android.feature.logout.a.class.isAnonymousClass()) {
                        name = in.swiggy.android.feature.logout.a.class.getName();
                        if (name.length() > 23) {
                            name = name.substring(name.length() - 23, name.length());
                        }
                    } else {
                        name = in.swiggy.android.feature.logout.a.class.getSimpleName();
                        if (name.length() > 23) {
                            name = name.substring(0, 23);
                        }
                    }
                    ((in.swiggy.android.feature.ozone.c) aVar3).a(name);
                }
                if (in.swiggy.android.feature.logout.b.t == u1Var) {
                    in.swiggy.android.feature.logout.b.t = null;
                }
                return Unit.f87273a;
            case 4:
                String str6 = (String) this.b;
                Order order = (Order) this.f44218c;
                in.swiggy.android.feature.payment.services.a aVar4 = (in.swiggy.android.feature.payment.services.a) this.f44219d;
                ((String) obj).getClass();
                LinkedHashMap linkedHashMapL = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.L(new JSONObject(str6));
                if (linkedHashMapL.containsKey(order != null ? order.mRestaurantId : null)) {
                    in.swiggy.android.analytics.impl.a aVar5 = aVar4.f49697g;
                    in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = aVar4.b().getCart();
                    if (order != null && (str = order.mRestaurantId) != null) {
                        str4 = str;
                    }
                    String strValueOf = String.valueOf(p0.d(linkedHashMapL, str4));
                    aVar5.getClass();
                    try {
                        if (aVar5.a().f29959f.b()) {
                            in.swiggy.android.analytics.appsflyer.b bVarA = aVar5.a();
                            bVarA.a(strValueOf, bVarA.f(cart2, order));
                        }
                    } catch (Throwable th2) {
                        in.swiggy.android.analytics.impl.a.i(th2);
                    }
                    break;
                }
                return Unit.f87273a;
            case 5:
                androidx.compose.ui.text.h hVar = (androidx.compose.ui.text.h) this.b;
                Function0 function2 = (Function0) this.f44219d;
                Function0 function3 = (Function0) this.f44218c;
                int iIntValue = ((Integer) obj).intValue();
                List list3 = hVar.f8469a;
                if (list3 != null) {
                    arrayList = new ArrayList(list3.size());
                    int size = list3.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        androidx.compose.ui.text.f fVar = (androidx.compose.ui.text.f) list3.get(i6);
                        if ((fVar.f8400a instanceof u0) && androidx.compose.ui.text.i.c(iIntValue, iIntValue, fVar.b, fVar.f8401c)) {
                            arrayList.add(in.swiggy.android.discovery.services.b0.g0(fVar));
                        }
                    }
                } else {
                    arrayList = EmptyList.f87280a;
                }
                androidx.compose.ui.text.f fVar2 = (androidx.compose.ui.text.f) CollectionsKt.firstOrNull(arrayList);
                if (fVar2 != null) {
                    String str7 = fVar2.f8402d;
                    if (Intrinsics.e(str7, "TNC")) {
                        function2.invoke();
                    } else if (Intrinsics.e(str7, "PrivacyPolicy")) {
                        function3.invoke();
                    }
                }
                return Unit.f87273a;
            case 6:
                String str8 = (String) this.b;
                Function0 function4 = (Function0) this.f44219d;
                Integer num = (Integer) this.f44218c;
                AppCompatImageView appCompatImageView = (AppCompatImageView) obj;
                appCompatImageView.getClass();
                z.E(appCompatImageView, str8, function4, function4);
                if (num != null) {
                    appCompatImageView.setImageTintList(ColorStateList.valueOf(num.intValue()));
                    appCompatImageView.setColorFilter(num.intValue());
                } else {
                    appCompatImageView.setImageTintList(null);
                    appCompatImageView.clearColorFilter();
                }
                return Unit.f87273a;
            case 7:
                String str9 = (String) this.b;
                final Function0 function5 = (Function0) this.f44219d;
                in.swiggy.android.floatingcta.ui.i iVar = (in.swiggy.android.floatingcta.ui.i) this.f44218c;
                Context context2 = (Context) obj;
                context2.getClass();
                final DLSLottieAnimationView dLSLottieAnimationView = new DLSLottieAnimationView(context2, null, 0, 6, null);
                if (str9 == null || str9.length() == 0) {
                    function5.invoke();
                } else {
                    ?? r3 = new com.airbnb.lottie.z() { // from class: in.swiggy.android.floatingcta.ui.f
                        @Override // com.airbnb.lottie.z
                        public final void onResult(Object obj3) {
                            DLSLottieAnimationView dLSLottieAnimationView2 = dLSLottieAnimationView;
                            dLSLottieAnimationView2.setComposition((j) obj3);
                            dLSLottieAnimationView2.setImageAssetsFolder("remote_lottie_images/");
                            dLSLottieAnimationView2.setRepeatCount(0);
                            dLSLottieAnimationView2.j();
                            function5.invoke();
                        }
                    };
                    com.swiggy.android.dw.renderer.view.ui.view.d dVar = new com.swiggy.android.dw.renderer.view.ui.view.d(function5, i4);
                    ?? K = com.airbnb.lottie.n.k(context2, str9);
                    K.b(r3);
                    K.a(dVar);
                    iVar.f50767a = K;
                    iVar.b = r3;
                    iVar.f50768c = dVar;
                }
                return dLSLottieAnimationView;
            case 8:
                in.swiggy.android.commonapp_kit.feature.header.g gVar = (in.swiggy.android.commonapp_kit.feature.header.g) this.b;
                h1 h1Var = (h1) this.f44218c;
                in.swiggy.android.header_widget.analytics.b bVar4 = (in.swiggy.android.header_widget.analytics.b) this.f44219d;
                PmmVisualState pmmVisualState = (PmmVisualState) obj;
                pmmVisualState.getClass();
                h1Var.setValue(pmmVisualState);
                com.google.android.gms.ads.y yVarE = in.swiggy.android.header_widget.f.e(gVar, (PmmVisualState) h1Var.getValue(), PmmHeaderAnalyticsEvent$Interaction.IMPRESSION);
                if (yVarE != null) {
                    bVar4.g(yVarE);
                }
                return Unit.f87273a;
            case 9:
                in.swiggy.android.commonapp_kit.feature.header.g gVar2 = (in.swiggy.android.commonapp_kit.feature.header.g) this.b;
                in.swiggy.android.header_widget.analytics.b bVar5 = (in.swiggy.android.header_widget.analytics.b) this.f44218c;
                Function1 function6 = (Function1) this.f44219d;
                CollapseReason collapseReason = (CollapseReason) obj;
                collapseReason.getClass();
                if (collapseReason == CollapseReason.USER_DISMISS) {
                    PmmHeaderAnalyticsEvent$Interaction pmmHeaderAnalyticsEvent$Interaction = PmmHeaderAnalyticsEvent$Interaction.CLICK;
                    in.swiggy.android.commonapp_kit.feature.header.e eVar4 = gVar2 instanceof in.swiggy.android.commonapp_kit.feature.header.e ? (in.swiggy.android.commonapp_kit.feature.header.e) gVar2 : null;
                    in.swiggy.android.tejas.feature.header.model.d dVar2 = eVar4 != null ? eVar4.f31841a : null;
                    if (dVar2 != null) {
                        bVar5.g(new in.swiggy.android.header_widget.analytics.h(dVar2, pmmHeaderAnalyticsEvent$Interaction, true));
                    }
                }
                function6.invoke(collapseReason);
                return Unit.f87273a;
            case 10:
                Float f2 = (Float) this.b;
                final y2 y2Var = (y2) this.f44218c;
                final Pair[] pairArr = (Pair[]) this.f44219d;
                androidx.compose.ui.draw.d dVar3 = (androidx.compose.ui.draw.d) obj;
                dVar3.getClass();
                final float fFloatValue = f2 != null ? f2.floatValue() : Float.intBitsToFloat((int) (dVar3.f6924a.h() >> 32));
                double radians = Math.toRadians(20.0d);
                final float fCos = (float) Math.cos(radians);
                final float fSin = (float) Math.sin(radians);
                final float fIntBitsToFloat = (Float.intBitsToFloat((int) (dVar3.f6924a.h() & 4294967295L)) * ((float) Math.tan(radians))) + Float.intBitsToFloat((int) (dVar3.f6924a.h() >> 32));
                final float fIntBitsToFloat2 = Float.intBitsToFloat((int) (dVar3.f6924a.h() >> 32)) / 2.0f;
                final float fIntBitsToFloat3 = Float.intBitsToFloat((int) (dVar3.f6924a.h() & 4294967295L)) / 2.0f;
                return dVar3.b(new Function1() { // from class: in.swiggy.android.instamart.discovery.landing.compose.screen.w0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        androidx.compose.ui.node.h0 h0Var = (androidx.compose.ui.node.h0) obj3;
                        h0Var.getClass();
                        float f3 = fIntBitsToFloat;
                        float fFloatValue2 = (((Number) y2Var.getValue()).floatValue() * f3 * 2.0f) + (-f3);
                        Pair[] pairArr2 = pairArr;
                        Pair[] pairArr3 = (Pair[]) Arrays.copyOf(pairArr2, pairArr2.length);
                        float f4 = fIntBitsToFloat2;
                        float f5 = fIntBitsToFloat3;
                        float f6 = fCos;
                        float f7 = fSin;
                        long jW = in.swiggy.android.commons.utils.c.w(f4, f5, f6, f7, fFloatValue2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        long jW2 = in.swiggy.android.commons.utils.c.w(f4, f5, f6, f7, fFloatValue2, fFloatValue);
                        ArrayList arrayList2 = new ArrayList(pairArr3.length);
                        for (Pair pair : pairArr3) {
                            arrayList2.add(new androidx.compose.ui.graphics.a0(((androidx.compose.ui.graphics.a0) pair.b).f7017a));
                        }
                        ArrayList arrayList3 = new ArrayList(pairArr3.length);
                        for (Pair pair2 : pairArr3) {
                            arrayList3.add(Float.valueOf(((Number) pair2.f87263a).floatValue()));
                        }
                        androidx.compose.ui.graphics.m0 m0Var = new androidx.compose.ui.graphics.m0(0, jW, jW2, arrayList3, arrayList2);
                        h0Var.a();
                        androidx.compose.ui.graphics.drawscope.d.A(h0Var, m0Var, 0L, 0L, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 62);
                        return Unit.f87273a;
                    }
                });
            case 11:
                LifecycleOwner lifecycleOwner = (LifecycleOwner) this.b;
                final g2 g2Var = (g2) this.f44218c;
                final in.swiggy.android.instamart.discovery.landing.compose.screen.z zVar = (in.swiggy.android.instamart.discovery.landing.compose.screen.z) this.f44219d;
                ((d0) obj).getClass();
                LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: in.swiggy.android.instamart.discovery.landing.compose.screen.z0
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                        z zVar2;
                        lifecycleOwner2.getClass();
                        event.getClass();
                        int i7 = d1.f53653a[event.ordinal()];
                        g2 g2Var2 = g2Var;
                        if (i7 == 1) {
                            g2Var2.P3();
                            return;
                        }
                        if (i7 == 2) {
                            g2Var2.O3();
                            return;
                        }
                        if (i7 == 3 && (zVar2 = zVar) != null) {
                            FrameLayout frameLayout = zVar2.f53924c;
                            if (frameLayout != null) {
                                frameLayout.setVisibility(8);
                            }
                            zVar2.b.invoke(Boolean.FALSE);
                        }
                    }
                };
                lifecycleOwner.getLifecycle().addObserver(lifecycleEventObserver);
                return new androidx.activity.compose.l(16, lifecycleOwner, lifecycleEventObserver);
            case 12:
                in.swiggy.android.mvvm.viewmodels.k kVar = (in.swiggy.android.mvvm.viewmodels.k) this.b;
                ICartService iCartService2 = (ICartService) this.f44218c;
                r1 r1Var = (r1) this.f44219d;
                in.swiggy.android.tejas.f fVar3 = (in.swiggy.android.tejas.f) obj;
                kVar.a4().edit().remove("CART_CHANGED").apply();
                SharedPreferences sharedPreferencesA4 = kVar.a4();
                in.swiggy.android.menupage.service.b bVar6 = kVar.x1;
                boolean zJ4 = kVar.J4();
                Restaurant restaurant = kVar.e1;
                String str10 = restaurant != null ? restaurant.mId : null;
                if (fVar3 instanceof in.swiggy.android.tejas.h) {
                    List<ListingCardEntity> listI = ((in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar3).c()).i();
                    Iterator it = listI.iterator();
                    try {
                        do {
                            if (it.hasNext()) {
                                ListingCardEntity listingCardEntity = (ListingCardEntity) it.next();
                                nudgeListingCardEntity = listingCardEntity instanceof NudgeListingCardEntity ? (NudgeListingCardEntity) listingCardEntity : null;
                            } else {
                                nudgeListingCardEntity = null;
                            }
                            z = false;
                            for (ListingCardEntity listingCardEntity2 : listI) {
                                if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.menu.cartreject.model.b) {
                                    bVar = (in.swiggy.android.tejas.feature.menu.cartreject.model.b) listingCardEntity2;
                                    zBooleanValue = Boolean.valueOf(sharedPreferencesA4.getBoolean("IS_CART_CHANGED_FROM_MENU", z5)).booleanValue();
                                    androidx.compose.ui.unit.a.s(sharedPreferencesA4, "IS_CART_CHANGED_FROM_MENU");
                                    if (zBooleanValue && bVar6 != null) {
                                        bVar6.f56538d.b.setValue(new in.swiggy.android.commons.utils.l(new a0(bVar)));
                                    }
                                } else {
                                    if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.menuprogressbar.model.a) {
                                        iCartService = iCartService2;
                                        if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.egregiouscart.model.b) {
                                            try {
                                                com.facebook.appevents.internal.e.P(sharedPreferencesA4, "EGREGIOUS_CART_RESPONSE", kotlin.jvm.internal.m.t().c(((in.swiggy.android.tejas.feature.egregiouscart.model.b) listingCardEntity2).a()));
                                                com.facebook.appevents.internal.e.P(sharedPreferencesA4, "EGREGIOUS_CART_RESPONSE_TIMESTAMP", Long.valueOf(System.currentTimeMillis()));
                                            } catch (Exception e2) {
                                                w.e("k", e2.toString());
                                            }
                                            z = true;
                                            break;
                                        }
                                    } else if (!zJ4 && nudgeListingCardEntity == null) {
                                        try {
                                            NudgeOfferDetails nudgeOfferDetailsA = ((in.swiggy.android.tejas.feature.menuprogressbar.model.a) listingCardEntity2).a();
                                            List offerNudgePresentationInfo6 = nudgeOfferDetailsA.getOfferNudgePresentationInfo();
                                            int size2 = offerNudgePresentationInfo6 != null ? offerNudgePresentationInfo6.size() : 0;
                                            ArrayList arrayList2 = new ArrayList();
                                            List offerNudgePresentationInfo7 = nudgeOfferDetailsA.getOfferNudgePresentationInfo();
                                            if (offerNudgePresentationInfo7 != null) {
                                                List<OfferNudgePresentationInfo> list4 = offerNudgePresentationInfo7;
                                                for (OfferNudgePresentationInfo offerNudgePresentationInfo8 : list4) {
                                                    if (nudgeOfferDetailsA.getIsForwardProgress() && offerNudgePresentationInfo8.getShowUnlockAnimation() && (progress3 = offerNudgePresentationInfo8.getProgress()) != null) {
                                                        list = list4;
                                                        int iIntValue2 = progress3.intValue();
                                                        iCartService = iCartService2;
                                                        if (iIntValue2 == 100) {
                                                            try {
                                                                if (offerNudgePresentationInfo8.getHeader() != null && offerNudgePresentationInfo8.getSubHeader() != null) {
                                                                    z4 = true;
                                                                }
                                                            } catch (Exception e3) {
                                                                e = e3;
                                                                if (in.swiggy.android.feature.egregiouscart.d.class.isAnonymousClass()) {
                                                                    name3 = in.swiggy.android.feature.egregiouscart.d.class.getName();
                                                                    if (name3.length() > 23) {
                                                                        name3 = name3.substring(name3.length() - 23, name3.length());
                                                                    }
                                                                } else {
                                                                    name3 = in.swiggy.android.feature.egregiouscart.d.class.getSimpleName();
                                                                    if (name3.length() > 23) {
                                                                        name3 = name3.substring(0, 23);
                                                                    }
                                                                }
                                                                w.e(name3, e.toString());
                                                                iCartService2 = iCartService;
                                                                z5 = true;
                                                            }
                                                        }
                                                        offerNudgePresentationInfo8.j(z4);
                                                        list4 = list;
                                                        iCartService2 = iCartService;
                                                    } else {
                                                        list = list4;
                                                        iCartService = iCartService2;
                                                    }
                                                    z4 = false;
                                                    offerNudgePresentationInfo8.j(z4);
                                                    list4 = list;
                                                    iCartService2 = iCartService;
                                                }
                                                iCartService = iCartService2;
                                            } else {
                                                iCartService = iCartService2;
                                            }
                                            if (size2 > 0 && (offerNudgePresentationInfo4 = nudgeOfferDetailsA.getOfferNudgePresentationInfo()) != null && (offerNudgePresentationInfo5 = (OfferNudgePresentationInfo) offerNudgePresentationInfo4.get(size2 - 1)) != null) {
                                                offerNudgePresentationInfo5.l((String) r1Var.invoke(nudgeOfferDetailsA));
                                                arrayList2.add(offerNudgePresentationInfo5);
                                            }
                                            in.swiggy.android.repositories.cart.interfaces.cart.a cart3 = iCartService.getCart();
                                            if (Intrinsics.e(str10, cart3 != null ? cart3.g0() : null)) {
                                                try {
                                                    nudgeOfferDetails = (NudgeOfferDetails) kotlin.jvm.internal.m.t().a(sharedPreferencesA4.getString("MenuProgressBarCacheData", ""), NudgeOfferDetails.class);
                                                } catch (Exception e4) {
                                                    w.e("k", e4.toString());
                                                    nudgeOfferDetails = null;
                                                }
                                            } else {
                                                nudgeOfferDetails = null;
                                            }
                                            if (!nudgeOfferDetailsA.getIsForwardProgress()) {
                                                int iIntValue3 = (nudgeOfferDetails == null || (offerNudgePresentationInfo2 = nudgeOfferDetails.getOfferNudgePresentationInfo()) == null || (offerNudgePresentationInfo3 = (OfferNudgePresentationInfo) CollectionsKt.d0(offerNudgePresentationInfo2)) == null || (progress2 = offerNudgePresentationInfo3.getProgress()) == null) ? 0 : progress2.intValue();
                                                List offerNudgePresentationInfo9 = nudgeOfferDetailsA.getOfferNudgePresentationInfo();
                                                z3 = ((offerNudgePresentationInfo9 == null || (offerNudgePresentationInfo = (OfferNudgePresentationInfo) CollectionsKt.firstOrNull(offerNudgePresentationInfo9)) == null || (progress = offerNudgePresentationInfo.getProgress()) == null) ? 0 : progress.intValue()) >= iIntValue3;
                                            }
                                            in.swiggy.android.feature.egregiouscart.d.m0(new NudgeOfferDetails(size2 > 0 ? arrayList2 : null, nudgeOfferDetailsA.getNudgeOffersMeta(), z3, nudgeOfferDetailsA.getTimeStamp(), 48), sharedPreferencesA4);
                                            nudgeOfferDetailsA.i(z3);
                                            in.swiggy.android.repositories.cart.interfaces.cart.a cart4 = iCartService.getCart();
                                            if (cart4 != null && cart4.d() > 0) {
                                                in.swiggy.android.repositories.cart.interfaces.cart.a cart5 = iCartService.getCart();
                                                if (Intrinsics.e(str10, cart5 != null ? cart5.g0() : null) && bVar6 != null) {
                                                    in.swiggy.android.repositories.cart.interfaces.cart.a cart6 = iCartService.getCart();
                                                    bVar6.q(nudgeOfferDetailsA, cart6 != null ? cart6.g0() : null);
                                                }
                                            }
                                        } catch (Exception e5) {
                                            e = e5;
                                            iCartService = iCartService2;
                                        }
                                    }
                                    iCartService2 = iCartService;
                                    z5 = true;
                                }
                                iCartService = iCartService2;
                                iCartService2 = iCartService;
                                z5 = true;
                            }
                            ICartService iCartService3 = iCartService2;
                            if (!z) {
                                in.swiggy.android.feature.egregiouscart.d.u(sharedPreferencesA4);
                            }
                            cart = iCartService3.getCart();
                            if (cart != null) {
                                numValueOf = Integer.valueOf(cart.d());
                            } else {
                                numValueOf = null;
                            }
                            if (numValueOf != null || numValueOf.intValue() <= 0) {
                                z2 = false;
                            } else {
                                in.swiggy.android.repositories.cart.interfaces.cart.a cart7 = iCartService3.getCart();
                                if (Intrinsics.e(str10, cart7 != null ? cart7.g0() : null)) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                            if (nudgeListingCardEntity == null && z2) {
                                sharedPreferencesA4.edit().remove("MenuProgressBarCacheData").apply();
                                if (bVar6 != null) {
                                    NudgeData data = nudgeListingCardEntity.getData();
                                    data.getClass();
                                    AppCompatActivity appCompatActivityA1 = bVar6.f56536a.a0();
                                    if (appCompatActivityA1 != null && (supportFragmentManager2 = appCompatActivityA1.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag2 = supportFragmentManager2.findFragmentByTag("MenuFragmentViewModel")) != null && (fragmentFindFragmentByTag2 instanceof MenuFragmentV4)) {
                                        MenuFragmentV4 menuFragmentV4 = (MenuFragmentV4) fragmentFindFragmentByTag2;
                                        menuFragmentV4.g2 = null;
                                        u.i(menuFragmentV4);
                                        in.swiggy.android.feature.menuprogressbar.a.b();
                                        menuFragmentV4.V1(data);
                                    }
                                }
                            } else if (bVar6 != null && (appCompatActivityA0 = bVar6.f56536a.a0()) != null && (supportFragmentManager = appCompatActivityA0.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("MenuFragmentViewModel")) != null && (fragmentFindFragmentByTag instanceof MenuFragmentV4)) {
                                ((MenuFragmentV4) fragmentFindFragmentByTag).H1();
                            }
                        } while (nudgeListingCardEntity == null);
                        cart = iCartService3.getCart();
                        if (cart != null) {
                            numValueOf = Integer.valueOf(cart.d());
                        } else {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (nudgeListingCardEntity == null) {
                            if (bVar6 != null) {
                                ((MenuFragmentV4) fragmentFindFragmentByTag).H1();
                            }
                        } else if (bVar6 != null) {
                            ((MenuFragmentV4) fragmentFindFragmentByTag).H1();
                        }
                    } catch (Exception e6) {
                        if (in.swiggy.android.feature.egregiouscart.d.class.isAnonymousClass()) {
                            name2 = in.swiggy.android.feature.egregiouscart.d.class.getName();
                            if (name2.length() > 23) {
                                name2 = name2.substring(name2.length() - 23, name2.length());
                            }
                        } else {
                            name2 = in.swiggy.android.feature.egregiouscart.d.class.getSimpleName();
                            if (name2.length() > 23) {
                                name2 = name2.substring(0, 23);
                            }
                        }
                        w.e(name2, e6.toString());
                    }
                    z = false;
                    while (r11.hasNext()) {
                        if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.menu.cartreject.model.b) {
                            bVar = (in.swiggy.android.tejas.feature.menu.cartreject.model.b) listingCardEntity2;
                            zBooleanValue = Boolean.valueOf(sharedPreferencesA4.getBoolean("IS_CART_CHANGED_FROM_MENU", z5)).booleanValue();
                            androidx.compose.ui.unit.a.s(sharedPreferencesA4, "IS_CART_CHANGED_FROM_MENU");
                            if (zBooleanValue) {
                                bVar6.f56538d.b.setValue(new in.swiggy.android.commons.utils.l(new a0(bVar)));
                            }
                        } else {
                            if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.menuprogressbar.model.a) {
                                iCartService = iCartService2;
                                if (listingCardEntity2 instanceof in.swiggy.android.tejas.feature.egregiouscart.model.b) {
                                    com.facebook.appevents.internal.e.P(sharedPreferencesA4, "EGREGIOUS_CART_RESPONSE", kotlin.jvm.internal.m.t().c(((in.swiggy.android.tejas.feature.egregiouscart.model.b) listingCardEntity2).a()));
                                    com.facebook.appevents.internal.e.P(sharedPreferencesA4, "EGREGIOUS_CART_RESPONSE_TIMESTAMP", Long.valueOf(System.currentTimeMillis()));
                                    z = true;
                                }
                            } else if (!zJ4) {
                            }
                            iCartService2 = iCartService;
                            z5 = true;
                        }
                        iCartService = iCartService2;
                        iCartService2 = iCartService;
                        z5 = true;
                    }
                    ICartService iCartService4 = iCartService2;
                    if (!z) {
                        in.swiggy.android.feature.egregiouscart.d.u(sharedPreferencesA4);
                    }
                }
                return Unit.f87273a;
            case 13:
                in.swiggy.android.mvvm.viewmodels.k kVar2 = (in.swiggy.android.mvvm.viewmodels.k) this.b;
                r1 r1Var2 = (r1) this.f44218c;
                r1 r1Var3 = (r1) this.f44219d;
                ConsumerSingleObserver consumerSingleObserver = kVar2.C1;
                if (consumerSingleObserver != null) {
                    DisposableHelper.dispose(consumerSingleObserver);
                }
                ICartService iCartServiceL4 = kVar2.l4();
                in.swiggy.android.repositories.cart.interfaces.cart.a cart8 = iCartServiceL4.getCart();
                in.swiggy.koordinates.core.e eVar5 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) kVar2.X3()).f85010f.getValue()).f84864a;
                double dDoubleValue = (kVar2.k2 == null || !kVar2.p4().b.b || (eVar2 = kVar2.p4().f84375d) == null || (latitude = eVar2.getLatitude()) == null) ? eVar5.f85061a : latitude.doubleValue();
                double dDoubleValue2 = (kVar2.k2 == null || !kVar2.p4().b.b || (eVar = kVar2.p4().f84375d) == null || (longitude = eVar.getLongitude()) == null) ? eVar5.b : longitude.doubleValue();
                double d2 = dDoubleValue2;
                in.swiggy.android.tejas.feature.relevance.b bVar7 = kVar2.l2;
                if (bVar7 != null) {
                    Restaurant restaurant2 = kVar2.e1;
                    io.reactivex.internal.operators.single.d dVarE = new io.reactivex.internal.operators.single.d(bVar7.c(restaurant2 != null ? restaurant2.relevance : null, dDoubleValue, d2, in.swiggy.android.feature.egregiouscart.d.l0(kVar2.a4(), cart8, kVar2.e1, iCartServiceL4, kVar2.h2, r1Var3, ((Boolean) kVar2.q2.getF87262a()).booleanValue())), io.reactivex.android.schedulers.b.a(), i5).e(io.reactivex.schedulers.f.f86927c);
                    ConsumerSingleObserver consumerSingleObserver2 = new ConsumerSingleObserver(new in.swiggy.android.mvvm.viewmodels.f(i4, new a(12, kVar2, iCartServiceL4, r1Var2)), new in.swiggy.android.mvvm.viewmodels.f(i2, new in.swiggy.android.mvvm.viewmodels.g(kVar2, 3)));
                    dVarE.c(consumerSingleObserver2);
                    kVar2.C1 = consumerSingleObserver2;
                }
                ConsumerSingleObserver consumerSingleObserver3 = kVar2.C1;
                if (consumerSingleObserver3 != null) {
                    kVar2.p1.b(consumerSingleObserver3);
                }
                return Unit.f87273a;
            case 14:
                in.swiggy.android.nux.loginsignup.ui.username.f fVar4 = (in.swiggy.android.nux.loginsignup.ui.username.f) this.b;
                h1 h1Var2 = (h1) this.f44218c;
                h1 h1Var3 = (h1) this.f44219d;
                String str11 = (String) obj;
                str11.getClass();
                fVar4.L.f("");
                fVar4.B.f(str11);
                if (str11.length() != 0) {
                    if (str11.length() != 0 && str11.charAt(0) == ' ') {
                        fVar4.i4(false);
                        string = "Oops! First character of the name should not be a space.";
                    } else if (str11.length() > 25) {
                        fVar4.i4(false);
                        string = "Uh-oh! Maximum character limit reached!";
                    } else if (fVar4.Y3(str11)) {
                        fVar4.i4(true);
                    } else {
                        fVar4.i4(false);
                        string = fVar4.W3().getString(in.swiggy.android.nux_kit.c.name_error_msg);
                    }
                }
                h1Var2.setValue(string);
                String str12 = (String) h1Var2.getValue();
                h1Var3.setValue(Boolean.valueOf((boolean) (((str12 == null || str12.length() == 0) ? 1 : 0) ^ 1)));
                return Boolean.TRUE;
            case 15:
                Activity activity = (Activity) this.b;
                View view = (View) this.f44218c;
                in.swiggy.android.perfkit.jankstats.d dVar4 = (in.swiggy.android.perfkit.jankstats.d) this.f44219d;
                ((d0) obj).getClass();
                return new androidx.compose.animation.e(i4, activity, view, dVar4);
            case 16:
                FileUploadBottomSheetFragment fileUploadBottomSheetFragment = (FileUploadBottomSheetFragment) this.f44218c;
                String str13 = (String) this.b;
                String str14 = (String) this.f44219d;
                DialogFragment dialogFragment = (DialogFragment) obj;
                int i7 = FileUploadBottomSheetFragment.d2;
                dialogFragment.getClass();
                in.swiggy.android.feature.print.b bVarL1 = fileUploadBottomSheetFragment.L1();
                EventType eventType = EventType.CLICK;
                String str15 = fileUploadBottomSheetFragment.c2;
                Pair pair = new Pair(EntityTileTextContainer.TITLE, str13);
                Pair pair2 = new Pair("errorType", str14);
                in.swiggy.android.mvvm.services.k kVar3 = fileUploadBottomSheetFragment.b2;
                if (kVar3 == null) {
                    Intrinsics.l("resourcesService");
                    throw null;
                }
                Pair pair3 = new Pair("action", kVar3.getString(v.ok_got_it_txt));
                Collection collectionValues = ((in.swiggy.android.print.o) fileUploadBottomSheetFragment.E1()).B.values();
                ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(collectionValues, 10));
                Iterator it2 = collectionValues.iterator();
                while (it2.hasNext()) {
                    String str16 = (String) CollectionsKt.d0(StringsKt__StringsKt.split$default(((DocumentUploadStatus) it2.next()).f62249a.getContentType(), new String[]{RemoteSettings.FORWARD_SLASH_STRING}, false, 0, 6, null));
                    if (str16 == null) {
                        str16 = "";
                    }
                    arrayList3.add(str16);
                }
                in.swiggy.android.feature.print.b.d(bVarL1, eventType, str15, "click-error-cta", p0.g(pair, pair2, pair3, new Pair("doc_type", q.d(arrayList3))), 8);
                FragmentActivity activity2 = dialogFragment.getActivity();
                if (activity2 != null) {
                    activity2.finish();
                }
                return Unit.f87273a;
            case 17:
                return MroCartService.retainParentCartMetadata$lambda$0((MroParentCartMetadata) this.f44218c, (MroCartService) this.f44219d, (String) this.b, (MroRetainedState) obj);
            case 18:
                return MroCartService.retainSelectedRestaurantIds$lambda$0((MroCartService) this.f44218c, (String) this.b, (List) this.f44219d, (MroRetainedState) obj);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return MroCartService.retainAdditionalContextMetadata$lambda$0((MroCartService) this.f44218c, (String) this.b, (Map) this.f44219d, (MroRetainedState) obj);
            case 20:
                String str17 = (String) this.b;
                String str18 = (String) this.f44218c;
                h1 h1Var4 = (h1) this.f44219d;
                b0 b0Var2 = (b0) obj;
                b0Var2.getClass();
                y.h(b0Var2, str17);
                y.e(b0Var2, str18, new androidx.compose.foundation.lazy.o(29, h1Var4));
                return Unit.f87273a;
            case 21:
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.f44218c;
                SwiggyLynxWebView swiggyLynxWebView = (SwiggyLynxWebView) this.f44219d;
                String str19 = (String) this.b;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                if (!ref$BooleanRef.f87424a) {
                    ref$BooleanRef.f87424a = true;
                    if (zBooleanValue2) {
                        com.swiggy.lynx.model.response.a aVar6 = com.swiggy.lynx.model.response.a.INSTANCE;
                        com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, str19, null, aVar6, aVar6.serializer(), 6);
                    } else {
                        com.swiggy.lynx.model.response.a aVar7 = com.swiggy.lynx.model.response.a.INSTANCE;
                        swiggyLynxWebView.a(str19, 1, "Failed to update address", aVar7, aVar7.serializer());
                    }
                }
                return Unit.f87273a;
            case 22:
                JuspayOnboardingAndPayRequestPayload juspayOnboardingAndPayRequestPayload = (JuspayOnboardingAndPayRequestPayload) this.f44218c;
                SwiggyLynxWebView swiggyLynxWebView2 = (SwiggyLynxWebView) this.f44219d;
                String str20 = (String) this.b;
                String str21 = (String) obj;
                if (Intrinsics.e(str21, "source_pay_via_lite_success")) {
                    String str22 = juspayOnboardingAndPayRequestPayload.f65483g;
                    if (str22 != null) {
                        com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView2, str20, null, new JuspayMakePaymentResponsePayload("SUCCESS", str22), JuspayMakePaymentResponsePayload.INSTANCE.serializer(), 2);
                    }
                } else if (Intrinsics.e(str21, "source_pay_stale_data_error") && (str2 = juspayOnboardingAndPayRequestPayload.f65483g) != null) {
                    swiggyLynxWebView2.b(str20, 1002, null, new JuspayMakePaymentResponsePayload(APIConstants.FAILURE, str2), JuspayMakePaymentResponsePayload.INSTANCE.serializer());
                }
                return Unit.f87273a;
            case 23:
                return in.swiggy.android.tejas.feature.listing.k.a((Ref$ObjectRef) this.b, (in.swiggy.android.tejas.feature.listing.k) this.f44218c, (in.swiggy.android.tejas.feature.listing.c) this.f44219d, (CardInfo) obj);
            case 24:
                in.swiggy.android.track.addressUpdate.l lVar2 = (in.swiggy.android.track.addressUpdate.l) this.f44218c;
                String str23 = (String) this.b;
                LocationHalfCardAction locationHalfCardAction = (LocationHalfCardAction) this.f44219d;
                q0 q0Var = lVar2.v;
                Boolean bool = Boolean.FALSE;
                q0Var.getClass();
                q0Var.l(null, bool);
                MutableLiveData mutableLiveData = lVar2.q;
                mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.track.addressUpdate.d(str23, (String) obj)));
                mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.track.addressUpdate.b(locationHalfCardAction)));
                return Unit.f87273a;
            case 25:
                return a(obj);
            case 26:
                in.swiggy.android.track.v4.data.trackactions.j jVar2 = (in.swiggy.android.track.v4.data.trackactions.j) this.b;
                s sVar = (s) this.f44218c;
                Function0 function7 = (Function0) this.f44219d;
                androidx.compose.foundation.lazy.l lVar3 = (androidx.compose.foundation.lazy.l) obj;
                lVar3.getClass();
                List list5 = jVar2.f66747e;
                lVar3.n(list5.size(), null, new in.swiggy.address.ui.editaddressV2.j(list5, i3), new androidx.compose.runtime.internal.f(new in.swiggy.android.compose.instamart.giftcard.orders.ui.j(list5, sVar, jVar2, function7, 1), true, 802480018));
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return b(obj);
            case 28:
                return c(obj);
            default:
                in.swiggy.android.widget.discovery.facets.compose.kit.b bVar8 = (in.swiggy.android.widget.discovery.facets.compose.kit.b) this.f44218c;
                Set set2 = (Set) this.f44219d;
                String str24 = (String) this.b;
                in.swiggy.android.widget.discovery.facets.compose.kit.b bVar9 = (in.swiggy.android.widget.discovery.facets.compose.kit.b) obj;
                bVar9.getClass();
                if (Intrinsics.e(bVar9.f70641a, bVar8.f70641a)) {
                    return in.swiggy.android.widget.discovery.facets.compose.factory.c.w(bVar9, set2);
                }
                return (str24 == null || !Intrinsics.e(bVar9.f70642c, str24) || bVar9.f70649j != DiscoveryFacetChipType.InlineFacet || (str3 = bVar9.f70643d) == null) ? bVar9 : in.swiggy.android.widget.discovery.facets.compose.kit.b.a(bVar9, null, null, CollectionsKt.N(set2, str3), null, null, null, null, 67108831);
        }
    }

    public /* synthetic */ a(int i2, Object obj, Object obj2, Object obj3) {
        this.f44217a = i2;
        this.b = obj;
        this.f44218c = obj2;
        this.f44219d = obj3;
    }

    public /* synthetic */ a(CharSequence charSequence, Function0 function0, Object obj, int i2) {
        this.f44217a = i2;
        this.b = charSequence;
        this.f44219d = function0;
        this.f44218c = obj;
    }

    public /* synthetic */ a(Object obj, Object obj2, String str, int i2) {
        this.f44217a = i2;
        this.f44218c = obj;
        this.f44219d = obj2;
        this.b = str;
    }

    public /* synthetic */ a(Object obj, String str, Object obj2, int i2) {
        this.f44217a = i2;
        this.f44218c = obj;
        this.b = str;
        this.f44219d = obj2;
    }
}
