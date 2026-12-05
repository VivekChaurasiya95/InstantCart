package in.swiggy.android.instamartcommons.fragments;

import androidx.compose.foundation.lazy.a0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y2;
import androidx.compose.ui.q;
import com.google.android.exoplayer2.PlaybackException;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.composer.feature.referral.data.w;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.compose.theme.d0;
import in.swiggy.android.dls.compose.theme.e0;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.instamart_widgets.userpasswidget.c;
import in.swiggy.android.menucommons.prefetch.d;
import in.swiggy.android.nux.loginsignup.giftreveal.fragment.GiftRevealFragment;
import in.swiggy.android.nux.loginsignup.ui.username.f;
import in.swiggy.android.referral.faq.FaqBottomSheetFragment;
import in.swiggy.android.repositories.saveablecontexts.g;
import in.swiggy.android.swiggylynx.plugin.cart.voicesearch.OpenVoiceSearchResponsePayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.address.model.AddressSortingWeight;
import in.swiggy.android.track.v4.viewmodels.p;
import in.swiggy.android.track.views.CriticalCommsWidgetView;
import in.swiggy.android.widget.compose.kit.k0;
import in.swiggy.android.widget.deal.and.offer.compose.kit.v;
import in.swiggy.android.widget.deal.and.offer.compose.r;
import in.swiggy.android.widget.discovery.card.compose.k;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetsRowType;
import in.swiggy.android.widget.dish.compose.kit.DishPresentation;
import in.swiggy.android.widget.dish.compose.kit.c0;
import in.swiggy.android.widget.dish.compose.t;
import in.swiggy.android.widget.entity.masthead.compose.kit.i;
import in.swiggy.android.widget.grid.compose.b0;
import in.swiggy.android.widget.grid.dish.first.compose.kit.GridDishFirstRatingBand;
import in.swiggy.android.widget.grid.dish.first.compose.kit.m0;
import in.swiggy.koordinates.core.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlinx.coroutines.j0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55063a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f55064c;

    public /* synthetic */ b(g gVar, e eVar, AddressSortingWeight addressSortingWeight) {
        this.f55063a = 6;
        this.b = eVar;
        this.f55064c = addressSortingWeight;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ThemeColorMode themeColorMode;
        int i2 = this.f55063a;
        w0 w0Var = l.f6605a;
        Object obj3 = this.f55064c;
        Object obj4 = this.b;
        switch (i2) {
            case 0:
                c cVar = (c) obj4;
                ItemPassInvalidHalfCardFragment itemPassInvalidHalfCardFragment = (ItemPassInvalidHalfCardFragment) obj3;
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    String str = cVar.f54933a;
                    String str2 = cVar.b;
                    boolean zI = i0Var.i(itemPassInvalidHalfCardFragment);
                    Object objU = i0Var.U();
                    if (zI || objU == w0Var) {
                        objU = new a(itemPassInvalidHalfCardFragment, 1);
                        i0Var.t0(objU);
                    }
                    Function0 function0 = (Function0) objU;
                    boolean zI2 = i0Var.i(itemPassInvalidHalfCardFragment);
                    Object objU2 = i0Var.U();
                    if (zI2 || objU2 == w0Var) {
                        objU2 = new a(itemPassInvalidHalfCardFragment, 2);
                        i0Var.t0(objU2);
                    }
                    in.swiggy.android.accounts.utils.b.a(str, str2, function0, (Function0) objU2, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 1:
                j0 j0Var = (j0) obj4;
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) obj3;
                d dVar = (d) obj2;
                ((String) obj).getClass();
                dVar.getClass();
                if (dVar.f56145a != j0Var) {
                    return dVar;
                }
                ref$BooleanRef.f87424a = true;
                return null;
            case 2:
                String str3 = (String) obj3;
                PlaybackException playbackException = (PlaybackException) obj;
                String str4 = (String) obj2;
                playbackException.getClass();
                str4.getClass();
                in.swiggy.android.exoplayer.b bVar = ((in.swiggy.android.mxn.gifting.grid.viewmodel.items.b) obj4).n;
                if (bVar != null) {
                    bVar.a(str3, playbackException, str4);
                    return Unit.f87273a;
                }
                Intrinsics.l("exoplayerErrorLogger");
                throw null;
            case 3:
                in.swiggy.android.composer.feature.onboarding.data.c cVar2 = (in.swiggy.android.composer.feature.onboarding.data.c) obj4;
                GiftRevealFragment giftRevealFragment = (GiftRevealFragment) obj3;
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i3 = GiftRevealFragment.y1;
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    in.swiggy.android.composer.feature.onboarding.compose.giftreveal.g.b(cVar2, giftRevealFragment.g1, giftRevealFragment.p1, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 4:
                ((Integer) obj2).getClass();
                in.swiggy.android.listingkit.e.f((f) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 5:
                y2 y2Var = (y2) obj4;
                FaqBottomSheetFragment faqBottomSheetFragment = (FaqBottomSheetFragment) obj3;
                m mVar3 = (m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                in.swiggy.android.mxn.feature.floatingwidget.view.a aVar = FaqBottomSheetFragment.c2;
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    w wVar = (w) y2Var.getValue();
                    if (wVar == null) {
                        i0Var3.j0(-45500811);
                    } else {
                        i0Var3.j0(-45500810);
                        i0Var3.j0(1043118094);
                        d0 d0Var = (d0) i0Var3.k(e0.f44707a);
                        i0Var3.s(false);
                        d0Var.getClass();
                        boolean z = !faqBottomSheetFragment.P;
                        boolean zI3 = i0Var3.i(faqBottomSheetFragment);
                        Object objU3 = i0Var3.U();
                        if (zI3 || objU3 == w0Var) {
                            objU3 = new in.swiggy.android.nux.loginsignup.ui.otp.a(faqBottomSheetFragment, 17);
                            i0Var3.t0(objU3);
                        }
                        in.swiggy.android.composer.feature.referral.ui.pop.m.q(wVar, z, (Function0) objU3, 24.0f, null, i0Var3, 8);
                    }
                    i0Var3.s(false);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            case 6:
                e eVar = (e) obj4;
                AddressSortingWeight addressSortingWeight = (AddressSortingWeight) obj3;
                Address address = (Address) obj;
                Address address2 = (Address) obj2;
                address.getClass();
                double dA = g.a(address, eVar, addressSortingWeight);
                address2.getClass();
                return Integer.valueOf(Double.compare(dA, g.a(address2, eVar, addressSortingWeight)));
            case 7:
                String str5 = (String) obj;
                String str6 = (String) obj2;
                str5.getClass();
                str6.getClass();
                OpenVoiceSearchResponsePayload openVoiceSearchResponsePayload = new OpenVoiceSearchResponsePayload();
                openVoiceSearchResponsePayload.f65128a = str5;
                openVoiceSearchResponsePayload.b = str6;
                com.swiggy.lynx.webinterface.f.b((SwiggyLynxWebView) obj4, (String) obj3, null, openVoiceSearchResponsePayload, OpenVoiceSearchResponsePayload.INSTANCE.serializer(), 6);
                return Unit.f87273a;
            case 8:
                ((Integer) obj2).getClass();
                in.swiggy.android.discovery.b.b((in.swiggy.android.track.v4.data.trackactions.b) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 9:
                ((Integer) obj2).getClass();
                in.swiggy.android.discovery.b.a((in.swiggy.android.track.v4.data.trackactions.a) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 10:
                ((Integer) obj2).getClass();
                in.swiggy.android.track.v4.ui.orderinfo.widgets.e.e((in.swiggy.android.track.v4.data.trackactions.g) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 11:
                String str7 = (String) obj2;
                ((String) obj).getClass();
                str7.getClass();
                in.swiggy.android.track.v4.navigation.a.b(((p) obj4).f67607l, p.R3(str7, ((in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b) obj3).k()), null, 6);
                return Unit.f87273a;
            case 12:
                CriticalCommsWidgetView criticalCommsWidgetView = (CriticalCommsWidgetView) obj4;
                y yVar = (y) obj3;
                m mVar4 = (m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                int i4 = CriticalCommsWidgetView.f67863k;
                i0 i0Var4 = (i0) mVar4;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    in.swiggy.android.track.v4.data.criticalcomms.model.f fVar = criticalCommsWidgetView.f67869g;
                    if (fVar == null || (themeColorMode = fVar.f66468i) == null) {
                        themeColorMode = ThemeColorMode.Light;
                    }
                    com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(-878463661, new in.swiggy.android.track.v4.utils.a(yVar, 5), i0Var4), i0Var4, 48);
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
            case 13:
                in.swiggy.android.widget.deal.and.offer.compose.kit.l lVar = (in.swiggy.android.widget.deal.and.offer.compose.kit.l) obj4;
                in.swiggy.android.widget.compose.kit.y yVar2 = (in.swiggy.android.widget.compose.kit.y) obj3;
                m mVar5 = (m) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                i0 i0Var5 = (i0) mVar5;
                if (i0Var5.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    in.swiggy.android.widget.deal.and.offer.compose.kit.m mVar6 = lVar.p;
                    v vVar = lVar.o;
                    if (mVar6 != null) {
                        i0Var5.j0(-1050972434);
                        r.j(lVar, mVar6, yVar2, null, i0Var5, 64);
                        i0Var5.s(false);
                    } else if (vVar != null) {
                        i0Var5.j0(-1050969162);
                        r.i(lVar, vVar, yVar2, null, i0Var5, 64);
                        i0Var5.s(false);
                    } else {
                        i0Var5.j0(-1050965979);
                        r.h(lVar, yVar2, null, i0Var5, 0);
                        i0Var5.s(false);
                    }
                } else {
                    i0Var5.c0();
                }
                return Unit.f87273a;
            case 14:
                in.swiggy.android.widget.deal.and.offer.compose.kit.m mVar7 = (in.swiggy.android.widget.deal.and.offer.compose.kit.m) obj4;
                in.swiggy.android.widget.compose.kit.y yVar3 = (in.swiggy.android.widget.compose.kit.y) obj3;
                m mVar8 = (m) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                i0 i0Var6 = (i0) mVar8;
                if (i0Var6.Z(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    r.g(mVar7.f70115c, mVar7.b, mVar7.f70116d, yVar3, i0Var6, 576);
                } else {
                    i0Var6.c0();
                }
                return Unit.f87273a;
            case 15:
                ((Integer) obj2).getClass();
                androidx.camera.core.impl.utils.p.b((in.swiggy.android.widget.deal.note.compose.kit.a) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 16:
                ((Integer) obj2).getClass();
                k.f((in.swiggy.android.widget.discovery.card.compose.kit.q) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 17:
                ((Integer) obj2).getClass();
                k.h((in.swiggy.android.widget.discovery.card.compose.kit.p) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 18:
                DiscoveryFacetsRowType discoveryFacetsRowType = (DiscoveryFacetsRowType) obj;
                String str8 = (String) obj2;
                discoveryFacetsRowType.getClass();
                str8.getClass();
                ((in.swiggy.android.widget.compose.kit.y) obj4).f69998a.invoke(new in.swiggy.android.widget.discovery.facets.compose.kit.f(discoveryFacetsRowType, str8, ((k0) obj3).f69919d.f69847a));
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                Ref$FloatRef ref$FloatRef = (Ref$FloatRef) obj4;
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                float f2 = ref$FloatRef.f87426a;
                ref$FloatRef.f87426a = ((a0) obj3).b.a(fFloatValue - f2) + f2;
                return Unit.f87273a;
            case 20:
                ((Integer) obj2).getClass();
                t.L((c0) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 21:
                ((Integer) obj2).getClass();
                t.n((String) obj4, (DishPresentation) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 22:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.entity.masthead.compose.m.k((i) obj4, (Function1) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 23:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.entity.masthead.compose.m.m((in.swiggy.android.widget.entity.masthead.compose.kit.m) obj4, (q) obj3, (m) obj, j.t(49));
                return Unit.f87273a;
            case 24:
                ((Integer) obj2).getClass();
                in.swiggy.android.commons.utils.c.d((b0) obj4, (Function1) obj3, (m) obj, j.t(9));
                return Unit.f87273a;
            case 25:
                ((Integer) obj2).getClass();
                in.swiggy.android.commons.utils.c.e((in.swiggy.android.widget.grid.compose.c0) obj4, (Function1) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 26:
                ((Integer) obj2).getClass();
                in.swiggy.android.commons.utils.c.f((in.swiggy.android.widget.grid.compose.a0) obj4, (Function0) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.dish.first.compose.p.c((m0) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            case 28:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.dish.first.compose.d0.g((String) obj4, (GridDishFirstRatingBand) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.dish.first.compose.d0.f((in.swiggy.android.widget.grid.dish.first.compose.kit.j0) obj4, (q) obj3, (m) obj, j.t(1));
                return Unit.f87273a;
        }
    }

    public /* synthetic */ b(int i2, Object obj, Object obj2) {
        this.f55063a = i2;
        this.b = obj;
        this.f55064c = obj2;
    }

    public /* synthetic */ b(Object obj, Object obj2, int i2, int i3) {
        this.f55063a = i3;
        this.b = obj;
        this.f55064c = obj2;
    }
}
