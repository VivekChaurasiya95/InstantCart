package in.swiggy.android.customisationsheets.sheets.viewmodels;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.SoundPool;
import android.view.View;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.v;
import androidx.compose.material.b2;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.platform.i1;
import androidx.compose.ui.q;
import androidx.compose.ui.unit.k;
import androidx.core.view.z;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.work.impl.model.p;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.ui.StyledPlayerView;
import com.google.android.gms.measurement.internal.o2;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import in.juspay.hyper.constants.Labels;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.video.VideoPlayerUtil;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.dls.compose.theme.w;
import in.swiggy.android.dls.compose.tooltip.ArrowDirection;
import in.swiggy.android.dls.compose.tooltip.ArrowPosition;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dodigitalmenu.view.ParentCategoryView;
import in.swiggy.android.dosplitbill.presentation.mvi.f;
import in.swiggy.android.dosplitbill.presentation.mvi.j;
import in.swiggy.android.dosplitbill.ui.ContactPickerActivity;
import in.swiggy.android.feature.userConsent.UserPhoneNumberConsentActivity;
import in.swiggy.android.feature.userConsent.ui.EventType;
import in.swiggy.android.feature.userConsent.ui.PopUpType;
import in.swiggy.android.fragments.AddressFragment;
import in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment;
import in.swiggy.android.fragments.locationgps.LocationPermissionSettingPopupFragment;
import in.swiggy.android.imPdp.viewmodels.u;
import in.swiggy.android.instamart_base.product.Cta;
import in.swiggy.android.instamart_base.product.MediaItem;
import in.swiggy.android.instamart_base.product.OfferCallout;
import in.swiggy.android.instamart_base.product.OfferPanel;
import in.swiggy.android.mvvm.home.o;
import in.swiggy.android.overlay.data.OverlayType;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.ActionScrollToWidgetType;
import in.swiggy.android.tejas.feature.listing.facets.model.UIType;
import in.swiggy.android.tejas.feature.listing.marketplace.model.MarketPlace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39248a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f39249c;

    public /* synthetic */ h(int i2, Object obj, Object obj2) {
        this.f39248a = i2;
        this.b = obj;
        this.f39249c = obj2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SoundPool soundPool;
        View viewF;
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar;
        in.swiggy.android.tejas.feature.listing.facets.model.a aVarA;
        TextColor textColorC;
        int i2;
        int iR;
        int i3;
        int iR2;
        int i4 = this.f39248a;
        Object obj3 = l.f6605a;
        ArrayList arrayList = null;
        uITypeO = null;
        uITypeO = null;
        UIType uITypeO = null;
        final int i5 = 2;
        final int i6 = 0;
        int i7 = 1;
        Object obj4 = this.f39249c;
        Object obj5 = this.b;
        switch (i4) {
            case 0:
                in.swiggy.android.composer.feature.customisationsheets.data.a aVar = (in.swiggy.android.composer.feature.customisationsheets.data.a) obj4;
                String str = (String) obj;
                MenuItem menuItem = (MenuItem) obj2;
                str.getClass();
                menuItem.getClass();
                in.swiggy.android.customisationsheets.analytics.interfaces.a aVar2 = ((k) obj5).f39254a;
                String str2 = menuItem.mId;
                str2.getClass();
                int iIntValue = ((Number) ((w2) aVar.f37849c).getValue()).intValue();
                List listA = aVar.a();
                aVar2.getClass();
                listA.getClass();
                JSONArray jSONArray = new JSONArray();
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
                aVar2.f39206a.d(aVar2.f39206a.f(iIntValue, str, "click-customize-item-change", str2, JSONArrayInstrumentation.toString(jSONArray)));
                return Unit.f87273a;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.griddishfirst.view.di.a.d((in.swiggy.android.dls.compose.filterchip.model.e) obj5, (in.swiggy.android.dls.compose.filterchip.model.b) obj4, (m) obj, androidx.compose.runtime.j.t(7));
                return Unit.f87273a;
            case 2:
                ((Integer) obj2).getClass();
                com.payu.otpparser.d.f((in.swiggy.android.dls.compose.filterchip.dropdown.h) obj5, (in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a) obj4, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 3:
                ((Integer) obj2).getClass();
                b0.f((q) obj5, (in.swiggy.android.dls.compose.minorActionButton.a) obj4, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 4:
                ((Integer) obj2).getClass();
                k.a.i((in.swiggy.android.dls.onelabel.f) obj5, (q) obj4, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 5:
                in.swiggy.android.dls.filterchip.dropdown.q qVar = (in.swiggy.android.dls.filterchip.dropdown.q) obj5;
                View view = (View) obj4;
                int iIntValue2 = ((Integer) obj).intValue();
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                in.swiggy.android.dls.filterchip.dropdown.g gVar = (in.swiggy.android.dls.filterchip.dropdown.g) qVar.f45075g;
                if (gVar == null) {
                    return Unit.f87273a;
                }
                ArrayList arrayList2 = new ArrayList(gVar.f45058c);
                arrayList2.set(iIntValue2, in.swiggy.android.dls.filterchip.dropdown.e.a((in.swiggy.android.dls.filterchip.dropdown.e) arrayList2.get(iIntValue2), zBooleanValue));
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                qVar.f45075g = in.swiggy.android.dls.filterchip.dropdown.g.M(gVar, null, arrayList2, 5);
                qVar.e();
                return Unit.f87273a;
            case 6:
                in.swiggy.android.dodigitalmenu.viewmodel.a aVar3 = (in.swiggy.android.dodigitalmenu.viewmodel.a) obj5;
                in.swiggy.android.dodigitalmenu.viewmodel.a aVar4 = (in.swiggy.android.dodigitalmenu.viewmodel.a) obj4;
                Integer num = (Integer) obj;
                num.getClass();
                in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f fVar = (in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f) obj2;
                fVar.getClass();
                String str3 = fVar.f82411k;
                aVar3.invoke(num, str3 != null ? str3 : "");
                aVar4.invoke(num, fVar);
                return Unit.f87273a;
            case 7:
                androidx.compose.runtime.internal.f fVar2 = (androidx.compose.runtime.internal.f) obj5;
                h1 h1Var = (h1) obj4;
                m mVar = (m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    fVar2.invoke(h1Var.getValue(), i0Var, 0);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 8:
                ParentCategoryView parentCategoryView = (ParentCategoryView) obj5;
                List list = (List) obj4;
                String str4 = (String) obj;
                String str5 = (String) obj2;
                int i8 = ParentCategoryView.f46268j;
                str5.getClass();
                int i9 = parentCategoryView.f46275h;
                if (i9 != 0 && (soundPool = parentCategoryView.f46274g) != null) {
                    soundPool.play(i9, 1.0f, 1.0f, 1, 0, 1.0f);
                }
                if (parentCategoryView.f46270c) {
                    return Unit.f87273a;
                }
                Iterator it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        i6 = -1;
                    } else if (!Intrinsics.e(((in.swiggy.android.dodigitalmenu.model.m) it2.next()).f45985d, str4)) {
                        i6++;
                    }
                }
                if (i6 != -1) {
                    parentCategoryView.l(i6, str5, new in.swiggy.android.dochatbot.viewmodels.f(12));
                }
                return Unit.f87273a;
            case 9:
                ((Integer) obj2).getClass();
                in.swiggy.android.dosplitbill.presentation.ui.e.a((in.swiggy.android.dosplitbill.presentation.mvi.j) obj5, (Function1) obj4, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 10:
                ThemeColorMode themeColorMode = (ThemeColorMode) obj5;
                final ContactPickerActivity contactPickerActivity = (ContactPickerActivity) obj4;
                m mVar2 = (m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                int i10 = ContactPickerActivity.f47342m;
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(-586127971, new Function2() { // from class: in.swiggy.android.dosplitbill.ui.a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj6, Object obj7) {
                            m mVar3 = (m) obj6;
                            int iIntValue5 = ((Integer) obj7).intValue();
                            int i11 = ContactPickerActivity.f47342m;
                            i0 i0Var3 = (i0) mVar3;
                            if (i0Var3.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                                final ContactPickerActivity contactPickerActivity2 = contactPickerActivity;
                                j jVar = (j) t.d(contactPickerActivity2.C0().f47338g, i0Var3, 0).getValue();
                                boolean zI = i0Var3.i(contactPickerActivity2);
                                Object objU = i0Var3.U();
                                w0 w0Var = l.f6605a;
                                if (zI || objU == w0Var) {
                                    objU = new Function1() { // from class: in.swiggy.android.dosplitbill.ui.b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj8) {
                                            f fVar3 = (f) obj8;
                                            int i12 = ContactPickerActivity.f47342m;
                                            fVar3.getClass();
                                            contactPickerActivity2.C0().T3(fVar3);
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var3.t0(objU);
                                }
                                Function1 function1 = (Function1) objU;
                                boolean zI2 = i0Var3.i(contactPickerActivity2);
                                Object objU2 = i0Var3.U();
                                if (zI2 || objU2 == w0Var) {
                                    objU2 = new Function0() { // from class: in.swiggy.android.dosplitbill.ui.c
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            int i12 = ContactPickerActivity.f47342m;
                                            ContactPickerActivity contactPickerActivity3 = contactPickerActivity2;
                                            List listR3 = contactPickerActivity3.C0().R3();
                                            if (listR3.isEmpty()) {
                                                contactPickerActivity3.finish();
                                            } else {
                                                n.w(LifecycleOwnerKt.getLifecycleScope(contactPickerActivity3), null, null, new ContactPickerActivity$returnResult$1(contactPickerActivity3, listR3, null), 3);
                                            }
                                            return Unit.f87273a;
                                        }
                                    };
                                    i0Var3.t0(objU2);
                                }
                                in.swiggy.android.dosplitbill.presentation.ui.e.b(jVar, function1, (Function0) objU2, i0Var3, 0);
                            } else {
                                i0Var3.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var2), i0Var2, 48);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 11:
                ((Integer) obj2).getClass();
                in.swiggy.android.feature.chatbubble.v2.ui.c.a((in.swiggy.android.commonsFeature.floatingbubble.b) obj5, (Function0) obj4, (m) obj, androidx.compose.runtime.j.t(49));
                return Unit.f87273a;
            case 12:
                in.swiggy.android.feature.dbbpopup.provider.f fVar3 = (in.swiggy.android.feature.dbbpopup.provider.f) obj5;
                in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a aVar5 = (in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.a) obj4;
                String str6 = (String) obj;
                ActionScrollToWidgetType actionScrollToWidgetType = (ActionScrollToWidgetType) obj2;
                str6.getClass();
                actionScrollToWidgetType.getClass();
                fVar3.getClass();
                in.swiggy.android.discovery.utils.f.f43186a = true;
                in.swiggy.android.discovery.utils.f.b = actionScrollToWidgetType;
                fVar3.b.a(o.f57599a);
                in.swiggy.android.overlay.handler.b bVar2 = fVar3.f48365j;
                in.swiggy.android.overlay.data.g gVar2 = new in.swiggy.android.overlay.data.g(OverlayType.BOTTOM_BAR_OVERLAY);
                String str7 = in.swiggy.android.overlay.handler.b.f61314k;
                bVar2.a(gVar2, false);
                Object obj6 = fVar3.f48360e.get();
                obj6.getClass();
                in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) obj6;
                aVar5.getClass();
                if (aVar5.h() == BusinessLine.Instamart) {
                    arrayList = new ArrayList();
                    String strG = aVar5.g();
                    arrayList.add(p0.e(new Pair("screenName", strG != null ? strG : ""), new Pair("banner_id", aVar5.getId()), new Pair("Source", "cp_popup")));
                }
                in.swiggy.android.listingkit.interfaces.k.q(kVar, "deeplink", str6, null, arrayList, 4);
                return Unit.f87273a;
            case 13:
                String str8 = (String) obj;
                String str9 = (String) obj2;
                str8.getClass();
                str9.getClass();
                return VideoPlayerUtil.INSTANCE.providesMediaSource((Context) obj5, (SharedPreferences) obj4, str8, str9);
            case 14:
                Function0 function0 = (Function0) obj4;
                m mVar3 = (m) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                i0 i0Var3 = (i0) mVar3;
                if (!i0Var3.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    i0Var3.c0();
                } else if (obj5 instanceof in.swiggy.android.tejas.feature.restaurant.model.k) {
                    i0Var3.j0(683803871);
                    in.swiggy.android.composer.feature.landing.plan.benefittracker.d.b((in.swiggy.android.tejas.feature.restaurant.model.k) obj5, i0Var3, 0);
                    i0Var3.s(false);
                } else {
                    boolean z = obj5 instanceof in.swiggy.android.tejas.feature.restaurant.model.t;
                    androidx.compose.ui.n nVar = androidx.compose.ui.n.b;
                    if (z) {
                        i0Var3.j0(683806119);
                        in.swiggy.android.composer.feature.landing.plan.savings.a.a((in.swiggy.android.tejas.feature.restaurant.model.t) obj5, nVar, function0, i0Var3, 48, 0);
                        i0Var3.s(false);
                    } else if (obj5 instanceof in.swiggy.android.composer.dls.superbutton.a) {
                        i0Var3.j0(683809514);
                        in.swiggy.android.widget.list.unserviceable.restaurant.di.b.e((in.swiggy.android.composer.dls.superbutton.a) obj5, i0Var3, 0);
                        i0Var3.s(false);
                    } else if (obj5 instanceof in.swiggy.android.composer.feature.menustuboneoffer.a) {
                        i0Var3.j0(683812069);
                        in.swiggy.android.dovoucher.di.a.b((in.swiggy.android.composer.feature.menustuboneoffer.a) obj5, i0Var3, 0);
                        i0Var3.s(false);
                    } else {
                        if (obj5 instanceof in.swiggy.android.composer.dls.a) {
                            i0Var3.j0(-276565433);
                            in.swiggy.android.composer.dls.a aVar6 = (in.swiggy.android.composer.dls.a) obj5;
                            in.swiggy.android.dls.compose.utils.c.a(aVar6.f37769a, aVar6.b, 24576, 0, aVar6.f37770c, aVar6.f37771d, i0Var3, nVar);
                        } else {
                            i0Var3.j0(-278432966);
                        }
                        i0Var3.s(false);
                    }
                }
                return Unit.f87273a;
            case 15:
                in.swiggy.android.feature.search.facets.f fVar4 = (in.swiggy.android.feature.search.facets.f) obj5;
                in.swiggy.android.tejas.feature.listing.facets.model.e eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) obj4;
                View view2 = (View) obj;
                Function1 function1 = (Function1) obj2;
                view2.getClass();
                function1.getClass();
                boolean z2 = fVar4.X;
                HashMap map = fVar4.c0;
                if (!z2) {
                    for (in.swiggy.android.tejas.feature.listing.facets.model.d dVar : eVar.e()) {
                        if (dVar.a().getId().equals(eVar.c())) {
                            fVar4.I0(eVar, dVar.a());
                        }
                    }
                    in.swiggy.android.facets.a aVar7 = fVar4.d2;
                    if (aVar7 != null) {
                        aVar7.A(eVar, view2, map, fVar4.e1);
                    }
                } else if (map.containsKey(eVar.j())) {
                    function1.invoke(Boolean.TRUE);
                    fVar4.D = eVar.j();
                    fVar4.F = false;
                    in.swiggy.android.facets.a aVar8 = fVar4.d2;
                    if (aVar8 != null) {
                        aVar8.Q2(eVar, view2, map, fVar4.e1, function1);
                    }
                } else {
                    for (in.swiggy.android.tejas.feature.listing.facets.model.d dVar2 : eVar.e()) {
                        if (dVar2.a().getId().equals(eVar.c())) {
                            fVar4.I0(eVar, dVar2.a());
                        }
                    }
                    fVar4.F = false;
                    fVar4.D = eVar.j();
                    boolean z3 = fVar4.Y;
                    in.swiggy.android.facets.a aVar9 = fVar4.d2;
                    if (z3) {
                        if (aVar9 != null) {
                            aVar9.R(map, fVar4.e1, null, false);
                        }
                    } else if (aVar9 != null) {
                        aVar9.V0(map, fVar4.e1, null, false, fVar4.c2);
                    }
                }
                return Unit.f87273a;
            case 16:
                y2 y2Var = (y2) obj5;
                final UserPhoneNumberConsentActivity userPhoneNumberConsentActivity = (UserPhoneNumberConsentActivity) obj4;
                m mVar4 = (m) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                int i11 = UserPhoneNumberConsentActivity.A;
                i0 i0Var4 = (i0) mVar4;
                if (i0Var4.Z(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    in.swiggy.android.feature.userConsent.ui.c cVar = (in.swiggy.android.feature.userConsent.ui.c) y2Var.getValue();
                    boolean zI = i0Var4.i(userPhoneNumberConsentActivity);
                    Object objU = i0Var4.U();
                    if (zI || objU == obj3) {
                        objU = new in.swiggy.android.feature.userConsent.a(userPhoneNumberConsentActivity, i5);
                        i0Var4.t0(objU);
                    }
                    Function0 function2 = (Function0) objU;
                    boolean zI2 = i0Var4.i(userPhoneNumberConsentActivity);
                    Object objU2 = i0Var4.U();
                    if (zI2 || objU2 == obj3) {
                        final int i12 = 1;
                        objU2 = new Function1() { // from class: in.swiggy.android.feature.userConsent.b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj7) {
                                Object value;
                                in.swiggy.android.feature.userConsent.ui.c cVar2;
                                int i13 = i12;
                                UserPhoneNumberConsentActivity userPhoneNumberConsentActivity2 = userPhoneNumberConsentActivity;
                                switch (i13) {
                                    case 0:
                                        in.swiggy.android.feature.userConsent.ui.b bVar3 = (in.swiggy.android.feature.userConsent.ui.b) obj7;
                                        int i14 = UserPhoneNumberConsentActivity.A;
                                        bVar3.getClass();
                                        in.swiggy.android.feature.userConsent.viewModel.c cVar3 = (in.swiggy.android.feature.userConsent.viewModel.c) userPhoneNumberConsentActivity2.D0();
                                        cVar3.getClass();
                                        PopUpType popUpType = bVar3.f50544a;
                                        EventType eventType = bVar3.b;
                                        if (popUpType == PopUpType.START_SHARING) {
                                            int i15 = in.swiggy.android.feature.userConsent.viewModel.a.f50561a[eventType.ordinal()];
                                            if (i15 == 1) {
                                                cVar3.S3().a(cVar3.S3().g("cx_phone_consent_Screen", "impression_Pop-up_screen", "-", "-"));
                                            } else if (i15 == 2) {
                                                cVar3.S3().d(cVar3.S3().g("cx_phone_consent_Screen", "click_Pop-up_screen_yes", "-", "-"));
                                            } else if (i15 == 3) {
                                                cVar3.S3().d(cVar3.S3().g("cx_phone_consent_Screen", "click_Pop-up_screen_no", "-", "-"));
                                            } else {
                                                if (i15 != 4) {
                                                    p.j();
                                                    return null;
                                                }
                                                cVar3.S3().d(cVar3.S3().g("cx_phone_consent_Screen", "close_Pop-up_screen", "-", "-"));
                                            }
                                        } else if (popUpType == PopUpType.STOP_SHARING) {
                                            int i16 = in.swiggy.android.feature.userConsent.viewModel.a.f50561a[eventType.ordinal()];
                                            if (i16 == 1) {
                                                cVar3.S3().a(cVar3.S3().g("cx_phone_consent_Screen", "impression_shared_screen", "-", "-"));
                                            } else if (i16 == 2) {
                                                cVar3.S3().d(cVar3.S3().g("cx_phone_consent_Screen", "click_Pop-up_shared_screen_yes", "-", "-"));
                                            } else if (i16 == 3) {
                                                cVar3.S3().d(cVar3.S3().g("cx_phone_consent_Screen", "click_Pop-up_shared_screen_no", "-", "-"));
                                            } else {
                                                if (i16 != 4) {
                                                    p.j();
                                                    return null;
                                                }
                                                cVar3.S3().d(cVar3.S3().g("cx_phone_consent_Screen", "close_Pop-up-shared_screen", "-", "-"));
                                            }
                                        }
                                        return Unit.f87273a;
                                    case 1:
                                        boolean zBooleanValue2 = ((Boolean) obj7).booleanValue();
                                        int i17 = UserPhoneNumberConsentActivity.A;
                                        in.swiggy.android.feature.userConsent.viewModel.c cVar4 = (in.swiggy.android.feature.userConsent.viewModel.c) userPhoneNumberConsentActivity2.D0();
                                        q0 q0Var = cVar4.f50571l;
                                        do {
                                            value = q0Var.getValue();
                                            cVar2 = (in.swiggy.android.feature.userConsent.ui.c) value;
                                        } while (!q0Var.j(value, in.swiggy.android.feature.userConsent.ui.c.a(cVar2, false, cVar2.f50547d != null ? new in.swiggy.android.feature.userConsent.ui.a(true, zBooleanValue2) : null, false, 23)));
                                        cVar4.S3().d(cVar4.S3().g("cx_phone_consent_Screen", "click_toggle", zBooleanValue2 ? "disabled" : "shared", "-"));
                                        return Unit.f87273a;
                                    default:
                                        boolean zBooleanValue3 = ((Boolean) obj7).booleanValue();
                                        int i18 = UserPhoneNumberConsentActivity.A;
                                        ((in.swiggy.android.feature.userConsent.viewModel.c) userPhoneNumberConsentActivity2.D0()).Y3(zBooleanValue3);
                                        return Unit.f87273a;
                                }
                            }
                        };
                        i0Var4.t0(objU2);
                    }
                    Function1 function3 = (Function1) objU2;
                    boolean zI3 = i0Var4.i(userPhoneNumberConsentActivity);
                    Object objU3 = i0Var4.U();
                    if (zI3 || objU3 == obj3) {
                        objU3 = new Function1() { // from class: in.swiggy.android.feature.userConsent.b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj7) {
                                Object value;
                                in.swiggy.android.feature.userConsent.ui.c cVar2;
                                int i13 = i5;
                                UserPhoneNumberConsentActivity userPhoneNumberConsentActivity2 = userPhoneNumberConsentActivity;
                                switch (i13) {
                                    case 0:
                                        in.swiggy.android.feature.userConsent.ui.b bVar3 = (in.swiggy.android.feature.userConsent.ui.b) obj7;
                                        int i14 = UserPhoneNumberConsentActivity.A;
                                        bVar3.getClass();
                                        in.swiggy.android.feature.userConsent.viewModel.c cVar3 = (in.swiggy.android.feature.userConsent.viewModel.c) userPhoneNumberConsentActivity2.D0();
                                        cVar3.getClass();
                                        PopUpType popUpType = bVar3.f50544a;
                                        EventType eventType = bVar3.b;
                                        if (popUpType == PopUpType.START_SHARING) {
                                            int i15 = in.swiggy.android.feature.userConsent.viewModel.a.f50561a[eventType.ordinal()];
                                            if (i15 == 1) {
                                                cVar3.S3().a(cVar3.S3().g("cx_phone_consent_Screen", "impression_Pop-up_screen", "-", "-"));
                                            } else if (i15 == 2) {
                                                cVar3.S3().d(cVar3.S3().g("cx_phone_consent_Screen", "click_Pop-up_screen_yes", "-", "-"));
                                            } else if (i15 == 3) {
                                                cVar3.S3().d(cVar3.S3().g("cx_phone_consent_Screen", "click_Pop-up_screen_no", "-", "-"));
                                            } else {
                                                if (i15 != 4) {
                                                    p.j();
                                                    return null;
                                                }
                                                cVar3.S3().d(cVar3.S3().g("cx_phone_consent_Screen", "close_Pop-up_screen", "-", "-"));
                                            }
                                        } else if (popUpType == PopUpType.STOP_SHARING) {
                                            int i16 = in.swiggy.android.feature.userConsent.viewModel.a.f50561a[eventType.ordinal()];
                                            if (i16 == 1) {
                                                cVar3.S3().a(cVar3.S3().g("cx_phone_consent_Screen", "impression_shared_screen", "-", "-"));
                                            } else if (i16 == 2) {
                                                cVar3.S3().d(cVar3.S3().g("cx_phone_consent_Screen", "click_Pop-up_shared_screen_yes", "-", "-"));
                                            } else if (i16 == 3) {
                                                cVar3.S3().d(cVar3.S3().g("cx_phone_consent_Screen", "click_Pop-up_shared_screen_no", "-", "-"));
                                            } else {
                                                if (i16 != 4) {
                                                    p.j();
                                                    return null;
                                                }
                                                cVar3.S3().d(cVar3.S3().g("cx_phone_consent_Screen", "close_Pop-up-shared_screen", "-", "-"));
                                            }
                                        }
                                        return Unit.f87273a;
                                    case 1:
                                        boolean zBooleanValue2 = ((Boolean) obj7).booleanValue();
                                        int i17 = UserPhoneNumberConsentActivity.A;
                                        in.swiggy.android.feature.userConsent.viewModel.c cVar4 = (in.swiggy.android.feature.userConsent.viewModel.c) userPhoneNumberConsentActivity2.D0();
                                        q0 q0Var = cVar4.f50571l;
                                        do {
                                            value = q0Var.getValue();
                                            cVar2 = (in.swiggy.android.feature.userConsent.ui.c) value;
                                        } while (!q0Var.j(value, in.swiggy.android.feature.userConsent.ui.c.a(cVar2, false, cVar2.f50547d != null ? new in.swiggy.android.feature.userConsent.ui.a(true, zBooleanValue2) : null, false, 23)));
                                        cVar4.S3().d(cVar4.S3().g("cx_phone_consent_Screen", "click_toggle", zBooleanValue2 ? "disabled" : "shared", "-"));
                                        return Unit.f87273a;
                                    default:
                                        boolean zBooleanValue3 = ((Boolean) obj7).booleanValue();
                                        int i18 = UserPhoneNumberConsentActivity.A;
                                        ((in.swiggy.android.feature.userConsent.viewModel.c) userPhoneNumberConsentActivity2.D0()).Y3(zBooleanValue3);
                                        return Unit.f87273a;
                                }
                            }
                        };
                        i0Var4.t0(objU3);
                    }
                    Function1 function4 = (Function1) objU3;
                    boolean zI4 = i0Var4.i(userPhoneNumberConsentActivity);
                    Object objU4 = i0Var4.U();
                    if (zI4 || objU4 == obj3) {
                        objU4 = new in.swiggy.android.feature.userConsent.a(userPhoneNumberConsentActivity, 3);
                        i0Var4.t0(objU4);
                    }
                    Function0 function5 = (Function0) objU4;
                    boolean zI5 = i0Var4.i(userPhoneNumberConsentActivity);
                    Object objU5 = i0Var4.U();
                    if (zI5 || objU5 == obj3) {
                        objU5 = new in.swiggy.android.feature.userConsent.a(userPhoneNumberConsentActivity, i6);
                        i0Var4.t0(objU5);
                    }
                    Function0 function6 = (Function0) objU5;
                    boolean zI6 = i0Var4.i(userPhoneNumberConsentActivity);
                    Object objU6 = i0Var4.U();
                    if (zI6 || objU6 == obj3) {
                        objU6 = new Function1() { // from class: in.swiggy.android.feature.userConsent.b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj7) {
                                Object value;
                                in.swiggy.android.feature.userConsent.ui.c cVar2;
                                int i13 = i6;
                                UserPhoneNumberConsentActivity userPhoneNumberConsentActivity2 = userPhoneNumberConsentActivity;
                                switch (i13) {
                                    case 0:
                                        in.swiggy.android.feature.userConsent.ui.b bVar3 = (in.swiggy.android.feature.userConsent.ui.b) obj7;
                                        int i14 = UserPhoneNumberConsentActivity.A;
                                        bVar3.getClass();
                                        in.swiggy.android.feature.userConsent.viewModel.c cVar3 = (in.swiggy.android.feature.userConsent.viewModel.c) userPhoneNumberConsentActivity2.D0();
                                        cVar3.getClass();
                                        PopUpType popUpType = bVar3.f50544a;
                                        EventType eventType = bVar3.b;
                                        if (popUpType == PopUpType.START_SHARING) {
                                            int i15 = in.swiggy.android.feature.userConsent.viewModel.a.f50561a[eventType.ordinal()];
                                            if (i15 == 1) {
                                                cVar3.S3().a(cVar3.S3().g("cx_phone_consent_Screen", "impression_Pop-up_screen", "-", "-"));
                                            } else if (i15 == 2) {
                                                cVar3.S3().d(cVar3.S3().g("cx_phone_consent_Screen", "click_Pop-up_screen_yes", "-", "-"));
                                            } else if (i15 == 3) {
                                                cVar3.S3().d(cVar3.S3().g("cx_phone_consent_Screen", "click_Pop-up_screen_no", "-", "-"));
                                            } else {
                                                if (i15 != 4) {
                                                    p.j();
                                                    return null;
                                                }
                                                cVar3.S3().d(cVar3.S3().g("cx_phone_consent_Screen", "close_Pop-up_screen", "-", "-"));
                                            }
                                        } else if (popUpType == PopUpType.STOP_SHARING) {
                                            int i16 = in.swiggy.android.feature.userConsent.viewModel.a.f50561a[eventType.ordinal()];
                                            if (i16 == 1) {
                                                cVar3.S3().a(cVar3.S3().g("cx_phone_consent_Screen", "impression_shared_screen", "-", "-"));
                                            } else if (i16 == 2) {
                                                cVar3.S3().d(cVar3.S3().g("cx_phone_consent_Screen", "click_Pop-up_shared_screen_yes", "-", "-"));
                                            } else if (i16 == 3) {
                                                cVar3.S3().d(cVar3.S3().g("cx_phone_consent_Screen", "click_Pop-up_shared_screen_no", "-", "-"));
                                            } else {
                                                if (i16 != 4) {
                                                    p.j();
                                                    return null;
                                                }
                                                cVar3.S3().d(cVar3.S3().g("cx_phone_consent_Screen", "close_Pop-up-shared_screen", "-", "-"));
                                            }
                                        }
                                        return Unit.f87273a;
                                    case 1:
                                        boolean zBooleanValue2 = ((Boolean) obj7).booleanValue();
                                        int i17 = UserPhoneNumberConsentActivity.A;
                                        in.swiggy.android.feature.userConsent.viewModel.c cVar4 = (in.swiggy.android.feature.userConsent.viewModel.c) userPhoneNumberConsentActivity2.D0();
                                        q0 q0Var = cVar4.f50571l;
                                        do {
                                            value = q0Var.getValue();
                                            cVar2 = (in.swiggy.android.feature.userConsent.ui.c) value;
                                        } while (!q0Var.j(value, in.swiggy.android.feature.userConsent.ui.c.a(cVar2, false, cVar2.f50547d != null ? new in.swiggy.android.feature.userConsent.ui.a(true, zBooleanValue2) : null, false, 23)));
                                        cVar4.S3().d(cVar4.S3().g("cx_phone_consent_Screen", "click_toggle", zBooleanValue2 ? "disabled" : "shared", "-"));
                                        return Unit.f87273a;
                                    default:
                                        boolean zBooleanValue3 = ((Boolean) obj7).booleanValue();
                                        int i18 = UserPhoneNumberConsentActivity.A;
                                        ((in.swiggy.android.feature.userConsent.viewModel.c) userPhoneNumberConsentActivity2.D0()).Y3(zBooleanValue3);
                                        return Unit.f87273a;
                                }
                            }
                        };
                        i0Var4.t0(objU6);
                    }
                    in.swiggy.android.widget.rxcards.viewmodels.rig.h.k(cVar, function2, function3, function4, function5, function6, (Function1) objU6, i0Var4, 0);
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
            case 17:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget_item_large_dinersone_restaurant.di.a.a((in.swiggy.android.feature.vegmode.k) obj5, (View) obj4, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 18:
                in.swiggy.android.food.pathways.e eVar2 = (in.swiggy.android.food.pathways.e) obj5;
                ThemeColorMode themeColorMode2 = (ThemeColorMode) obj4;
                m mVar5 = (m) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                i0 i0Var5 = (i0) mVar5;
                if (i0Var5.Z(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    final androidx.compose.ui.unit.d dVar3 = (androidx.compose.ui.unit.d) i0Var5.k(i1.f8066h);
                    h1 h1Var2 = eVar2.f50990j;
                    long j2 = h1Var2 != null ? ((androidx.compose.ui.unit.k) ((w2) h1Var2).getValue()).f8732a : 0L;
                    h1 h1Var3 = eVar2.f50991k;
                    final long j3 = h1Var3 != null ? ((androidx.compose.ui.unit.m) ((w2) h1Var3).getValue()).f8737a : 0L;
                    i0Var5.j0(468356887);
                    w wVar = (w) i0Var5.k(in.swiggy.android.dls.compose.theme.i0.b);
                    i0Var5.s(false);
                    long jD1 = wVar.d1();
                    final int iS = dVar3.S(20.0f);
                    final int iS2 = dVar3.S(4.0f);
                    k0 k0Var = n2.f3607c;
                    z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                    int iHashCode = Long.hashCode(i0Var5.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var5.m();
                    q qVarD = androidx.compose.ui.j.d(i0Var5, k0Var);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function7 = androidx.compose.ui.node.f.b;
                    i0Var5.n0();
                    if (i0Var5.S) {
                        i0Var5.l(function7);
                    } else {
                        i0Var5.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var5, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var5, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var5, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var5, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var5, qVarD, androidx.compose.ui.node.f.f7794d);
                    androidx.compose.ui.n nVar2 = androidx.compose.ui.n.b;
                    q qVarO = androidx.compose.foundation.layout.k.o(androidx.compose.foundation.layout.k.m(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 2, n2.u(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 272.0f, 1, nVar2)), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 13);
                    boolean zI7 = i0Var5.i(eVar2);
                    Object objU7 = i0Var5.U();
                    Object obj7 = objU7;
                    if (zI7 || objU7 == obj3) {
                        Object aVar10 = new in.swiggy.android.feature.landing.service.a(eVar2, 20);
                        i0Var5.t0(aVar10);
                        obj7 = aVar10;
                    }
                    Function0 function8 = (Function0) obj7;
                    final long j4 = j2;
                    ArrowPosition arrowPosition = ArrowPosition.CENTER;
                    ArrowDirection arrowDirection = ArrowDirection.NORTH;
                    in.swiggy.android.dls.compose.tooltip.k kVar2 = new in.swiggy.android.dls.compose.tooltip.k(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE, TextStyleV2.BODY3_NEUTRAL_MEDIUM, eVar2.f50985e);
                    long j5 = eVar2.f50986f;
                    in.swiggy.android.dls.icon.compose.b bVar3 = com.google.android.play.core.splitinstall.l.f22822c;
                    if (bVar3 == null) {
                        bVar3 = new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_generic_clear_dark_16dp);
                        com.google.android.play.core.splitinstall.l.f22822c = bVar3;
                    }
                    in.swiggy.android.dls.icon.compose.b bVar4 = bVar3;
                    IconColor iconColor = IconColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE;
                    String str10 = eVar2.f50985e;
                    boolean zG = i0Var5.g(function8);
                    Object objU8 = i0Var5.U();
                    Object obj8 = objU8;
                    if (zG || objU8 == obj3) {
                        Object b2Var = new b2(13, function8);
                        i0Var5.t0(b2Var);
                        obj8 = b2Var;
                    }
                    in.swiggy.android.dls.compose.tooltip.j jVar = new in.swiggy.android.dls.compose.tooltip.j(bVar4, iconColor, true, str10, (Function1) obj8);
                    boolean zG2 = i0Var5.g(function8);
                    Object objU9 = i0Var5.U();
                    Object obj9 = objU9;
                    if (zG2 || objU9 == obj3) {
                        Object b2Var2 = new b2(14, function8);
                        i0Var5.t0(b2Var2);
                        obj9 = b2Var2;
                    }
                    in.swiggy.android.notificationkit.processors.b.a(null, null, qVarO, new in.swiggy.android.dls.compose.tooltip.i(arrowPosition, arrowDirection, false, null, kVar2, jD1, j4, j5, jVar, (Function1) obj9), true, themeColorMode2, androidx.compose.runtime.internal.g.d(397046271, new kotlin.jvm.functions.d() { // from class: in.swiggy.android.food.pathways.a
                        @Override // kotlin.jvm.functions.d
                        public final Object invoke(Object obj10, Object obj11, Object obj12, Object obj13) {
                            q qVar2 = (q) obj11;
                            m mVar6 = (m) obj12;
                            int iIntValue8 = ((Integer) obj13).intValue();
                            ((v) obj10).getClass();
                            qVar2.getClass();
                            if ((iIntValue8 & 48) == 0) {
                                iIntValue8 |= ((i0) mVar6).g(qVar2) ? 32 : 16;
                            }
                            i0 i0Var6 = (i0) mVar6;
                            if (i0Var6.Z(iIntValue8 & 1, (iIntValue8 & 145) != 144)) {
                                long j6 = j3;
                                androidx.compose.ui.unit.d dVar4 = dVar3;
                                r.a(n2.p(qVar2, dVar4.n0((int) (j6 >> 32)), dVar4.n0((int) (4294967295L & j6))), i0Var6, 0);
                            } else {
                                i0Var6.c0();
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var5), i0Var5, 1597824, 3);
                    boolean zF = i0Var5.f(j4) | i0Var5.f(j3) | i0Var5.e(iS) | i0Var5.e(iS2);
                    Object objU10 = i0Var5.U();
                    if (zF || objU10 == obj3) {
                        final long j6 = j3;
                        objU10 = new Function1() { // from class: in.swiggy.android.food.pathways.b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj10) {
                                ((androidx.compose.ui.unit.d) obj10).getClass();
                                long j7 = j4;
                                long j8 = j6;
                                return new k((((long) (((((int) (j8 >> 32)) / 2) + ((int) (j7 >> 32))) - (iS / 2))) << 32) | (((long) (((int) (j7 & 4294967295L)) + ((int) (j8 & 4294967295L)) + iS2)) & 4294967295L));
                            }
                        };
                        i0Var5.t0(objU10);
                    }
                    eVar2.a(jD1, n2.p(n1.f(nVar2, (Function1) objU10), 20.0f, 10.0f), i0Var5, 0);
                    i0Var5.s(true);
                } else {
                    i0Var5.c0();
                }
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                in.swiggy.android.food.utils.k kVar3 = (in.swiggy.android.food.utils.k) obj5;
                RecyclerView recyclerView = (RecyclerView) obj4;
                in.swiggy.android.mvvm.base.a aVar11 = (in.swiggy.android.mvvm.base.a) obj;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                aVar11.getClass();
                if (aVar11 instanceof in.swiggy.android.widget.primaryfilters.b) {
                    in.swiggy.android.food.utils.m mVarO5 = kVar3.f51094a.o5();
                    if (zBooleanValue2) {
                        mVarO5.g();
                    } else if (mVarO5.j()) {
                        mVarO5.i();
                    }
                }
                in.swiggy.android.discovery.viewmodels.e eVar3 = aVar11 instanceof in.swiggy.android.discovery.viewmodels.e ? (in.swiggy.android.discovery.viewmodels.e) aVar11 : null;
                if (eVar3 != null && (bVar = eVar3.l2) != null && (aVarA = bVar.a()) != null) {
                    uITypeO = aVarA.o();
                }
                boolean z4 = uITypeO == UIType.SWIGGY_AI;
                if (z4) {
                    ((in.swiggy.android.smart_filters.localsearch.c) kVar3.f51094a.C4().get()).f64494m.f(zBooleanValue2);
                }
                if (z4 && zBooleanValue2) {
                    if (kVar3.f51099g != eVar3) {
                        kVar3.c();
                        in.swiggy.android.controllerservices.impl.a aVar12 = new in.swiggy.android.controllerservices.impl.a(i7, kVar3, recyclerView, eVar3);
                        eVar3.e2.z(aVar12);
                        kVar3.f51099g = eVar3;
                        kVar3.f51098f = aVar12;
                    }
                    int i13 = kVar3.f51100h;
                    if (i13 != -1 && (viewF = kVar3.f(recyclerView)) != null) {
                        z.a(viewF, new o2(viewF, kVar3, viewF, i13, 2));
                    }
                }
                return Unit.f87273a;
            case 20:
                in.swiggy.android.foodcart.activityservices.impl.b bVar5 = (in.swiggy.android.foodcart.activityservices.impl.b) obj4;
                ((Integer) obj).intValue();
                int iIntValue8 = ((Integer) obj2).intValue();
                float f2 = ((in.swiggy.android.foodcart.databinding.a) obj5).f10142e.getContext().getResources().getDisplayMetrics().density;
                BottomSheetBehavior bottomSheetBehavior = bVar5.f51128i;
                bottomSheetBehavior.getClass();
                bottomSheetBehavior.I(bVar5.f51131l.getDimensionPixelSize(in.swiggy.android.commonsui.ui.g.dimen_100dp) + ((int) (iIntValue8 * f2)));
                return Unit.f87273a;
            case 21:
                ((Integer) obj2).getClass();
                int i14 = AddressFragment.C0;
                ((AddressFragment) obj5).C1((List) obj4, (m) obj, androidx.compose.runtime.j.t(1));
                return Unit.f87273a;
            case 22:
                String str11 = (String) obj;
                String str12 = (String) obj2;
                in.swiggy.android.commonapp.navigator.d dVar4 = DynamicWidgetFragment.L2;
                str11.getClass();
                str12.getClass();
                VideoPlayerUtil videoPlayerUtil = VideoPlayerUtil.INSTANCE;
                Context context = ((StyledPlayerView) obj5).getContext();
                context.getClass();
                return videoPlayerUtil.providesMediaSource(context, ((DynamicWidgetFragment) obj4).M1(), str11, str12);
            case 23:
                AppType appType = (AppType) obj5;
                LocationPermissionSettingPopupFragment locationPermissionSettingPopupFragment = (LocationPermissionSettingPopupFragment) obj4;
                m mVar6 = (m) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                i0 i0Var6 = (i0) mVar6;
                if (i0Var6.Z(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    com.facebook.appevents.internal.e.e(in.swiggy.android.apputils.c.h(null, appType, null, 29), androidx.compose.runtime.internal.g.d(-2074021243, new in.swiggy.android.dls.compose.filterchip.c(locationPermissionSettingPopupFragment, 21), i0Var6), i0Var6, 48);
                } else {
                    i0Var6.c0();
                }
                return Unit.f87273a;
            case 24:
                MediaItem mediaItem = (MediaItem) obj4;
                PlaybackException playbackException = (PlaybackException) obj;
                String str13 = (String) obj2;
                playbackException.getClass();
                str13.getClass();
                dagger.a aVar13 = ((in.swiggy.android.fragments.quickoverlay.v) obj5).f51511m;
                if (aVar13 != null) {
                    ((in.swiggy.android.exoplayer.b) aVar13.get()).a(mediaItem.getId(), playbackException, str13);
                    return Unit.f87273a;
                }
                Intrinsics.l("exoplayerErrorLogger");
                throw null;
            case 25:
                Function2 function9 = (Function2) obj5;
                in.swiggy.android.fragmentservices.impl.l lVar = (in.swiggy.android.fragmentservices.impl.l) obj4;
                in.swiggy.android.tejas.feature.listing.navigation.model.a aVar14 = (in.swiggy.android.tejas.feature.listing.navigation.model.a) obj;
                in.swiggy.android.tejas.feature.listing.navigation.model.a aVar15 = (in.swiggy.android.tejas.feature.listing.navigation.model.a) obj2;
                aVar14.getClass();
                aVar15.getClass();
                MarketPlace marketPlaceD = aVar14.d();
                if (marketPlaceD == null || !marketPlaceD.equals(aVar15.d())) {
                    function9.invoke(aVar14, aVar15);
                }
                lVar.D.invoke();
                return Unit.f87273a;
            case 26:
                MediaItem mediaItem2 = (MediaItem) obj4;
                PlaybackException playbackException2 = (PlaybackException) obj;
                String str14 = (String) obj2;
                playbackException2.getClass();
                str14.getClass();
                dagger.a aVar16 = ((in.swiggy.android.imOverlay.viewmodels.g) obj5).f52726m;
                if (aVar16 != null) {
                    ((in.swiggy.android.exoplayer.b) aVar16.get()).a(mediaItem2.getId(), playbackException2, str14);
                    return Unit.f87273a;
                }
                Intrinsics.l("exoplayerErrorLogger");
                throw null;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                u uVar = (u) obj5;
                OfferCallout offerCallout = (OfferCallout) obj;
                String str15 = (String) obj2;
                offerCallout.getClass();
                str15.getClass();
                in.swiggy.android.listingkit.interfaces.k kVarI = uVar.I();
                new in.swiggy.android.feature.collection.compose.b(18, uVar, offerCallout, (String) obj4).invoke();
                kVarI.c(p0.e(new Pair("IS_DYNAMIC_HEIGHT", Boolean.TRUE), new Pair("CROSS_BUTTON_POSITION", PopUpWidgetCrossButtonPosition.TOP_RIGHT), new Pair("SEND_GENERIC_DYNAMIC_WIDGET_EVENTS", Boolean.FALSE)), StringsKt.K(str15, Labels.Android.WEBVIEW, false) ? "OPEN_WEB_VIEW_HALF_CARD" : "deeplink", str15);
                return Unit.f87273a;
            case 28:
                MediaItem mediaItem3 = (MediaItem) obj4;
                PlaybackException playbackException3 = (PlaybackException) obj;
                String str16 = (String) obj2;
                playbackException3.getClass();
                str16.getClass();
                dagger.a aVar17 = ((u) obj5).T;
                if (aVar17 != null) {
                    ((in.swiggy.android.exoplayer.b) aVar17.get()).a(mediaItem3.getId(), playbackException3, str16);
                    return Unit.f87273a;
                }
                Intrinsics.l("exoPlayerErrorLogger");
                throw null;
            default:
                in.swiggy.android.instamart_widgets.pdp.offerpanel.j jVar2 = (in.swiggy.android.instamart_widgets.pdp.offerpanel.j) obj5;
                OfferPanel offerPanel = (OfferPanel) obj4;
                String str17 = (String) obj;
                String str18 = (String) obj2;
                str17.getClass();
                str18.getClass();
                jVar2.n.f(true);
                ObservableField observableField = jVar2.f54817e;
                in.swiggy.android.dls.span.e eVar4 = new in.swiggy.android.dls.span.e();
                String lowerCase = str17.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                try {
                    textColorC = in.swiggy.android.dlsutils.e.c(str18, "positive");
                    break;
                } catch (Throwable unused) {
                    textColorC = TextColor.COLOR_POSITIVE;
                }
                int i15 = 0;
                while (i15 < str17.length()) {
                    int i16 = i15 + 1;
                    if (i16 < str17.length() && str17.charAt(i15) == '{' && str17.charAt(i16) == '{' && (iR2 = StringsKt.R(str17, "}}", (i3 = i15 + 2), false, 4)) != -1) {
                        eVar4.i(str17.substring(i3, iR2));
                        eVar4.h(TextStyleV2.CAPTION_NEUTRAL_BOLD);
                        eVar4.b(textColorC);
                        i15 = iR2 + 2;
                    } else if (!x.w(i15, lowerCase, "<b>", false) || (iR = StringsKt.R(lowerCase, "</b>", (i2 = i15 + 3), false, 4)) == -1) {
                        eVar4.i(String.valueOf(str17.charAt(i15)));
                        eVar4.h(TextStyleV2.CAPTION_NEUTRAL_MEDIUM);
                        eVar4.b(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                        i15 = i16;
                    } else {
                        eVar4.i(str17.substring(i2, iR));
                        eVar4.h(TextStyleV2.CAPTION_NEUTRAL_BOLD);
                        eVar4.b(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                        i15 = iR + 4;
                    }
                }
                observableField.f(eVar4);
                ObservableBoolean observableBoolean = jVar2.f54823k;
                Cta cta = offerPanel.getCta();
                String link = cta != null ? cta.getLink() : null;
                observableBoolean.f(!(link == null || link.length() == 0));
                String str19 = (String) CollectionsKt.firstOrNull(offerPanel.getIcons());
                if (str19 != null) {
                    jVar2.o.f(str19);
                }
                if (jVar2.p) {
                    jVar2.b(in.swiggy.android.listingkit.model.im.EventType.IMPRESSION);
                    jVar2.p = false;
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ h(Object obj, Object obj2, int i2, int i3) {
        this.f39248a = i3;
        this.b = obj;
        this.f39249c = obj2;
    }
}
