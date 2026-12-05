package androidx.compose.runtime.internal;

import androidx.compose.runtime.h1;
import androidx.compose.ui.q;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.address.searchLocation.sources.common.ItemBackground;
import in.swiggy.android.compose.instamart.print.viewmodel.v;
import in.swiggy.android.compose.instamart.print.viewmodel.y;
import in.swiggy.android.compose.screen.host.ag;
import in.swiggy.android.compose.screen.host.e9;
import in.swiggy.android.compose.screen.host.j9;
import in.swiggy.android.compose.screen.host.w;
import in.swiggy.android.compose.search.result.f0;
import in.swiggy.android.composer.feature.referral.data.e0;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.header_widget.ui.a0;
import in.swiggy.android.instamart.discovery.landing.compose.screen.v0;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.k0;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6556a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6557c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6558d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6559e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6560f;

    public /* synthetic */ d(q qVar, String str, String str2, int i2, Function0 function0, int i3) {
        this.f6556a = 16;
        this.f6557c = qVar;
        this.f6558d = str;
        this.f6559e = str2;
        this.b = i2;
        this.f6560f = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f6556a;
        int i3 = this.b;
        Object obj3 = this.f6560f;
        Object obj4 = this.f6559e;
        Object obj5 = this.f6558d;
        Object obj6 = this.f6557c;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(i3) | 1;
                ((f) obj6).i(this.f6558d, this.f6559e, this.f6560f, (androidx.compose.runtime.m) obj, iT);
                break;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.android.swiggylynx.utils.f.b((ArrayList) obj6, (List) obj5, (Set) obj4, (Set) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.address.formV2.ui.j.c((q) obj6, (in.swiggy.address.formV2.statemanagers.buildingPhoto.d) obj5, (in.swiggy.address.formV2.actionHandler.b) obj4, (in.swiggy.address.formV2.statemanagers.c) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                com.payu.otpparser.d.s((in.swiggy.address.formV2.statemanagers.buildingPhoto.b) obj6, (Function0) obj5, (Function0) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                in.swiggy.android.nux.fragments.b.k((q) obj6, (in.swiggy.address.searchLocation.sources.data.k) obj5, (ItemBackground) obj4, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(28081);
                in.swiggy.address.v5.ui.common.c.a((List) obj6, (q) obj5, this.b, (TextStyleV2) obj4, (TextColor) obj3, (androidx.compose.runtime.m) obj, iT2);
                break;
            case 6:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.instamart.print.composable.common.l.a((v) obj6, (String) obj5, (String) obj4, (y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                ((w) obj6).a((c2) obj5, (k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                ((w) obj6).a((c2) obj5, (k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                ((w) obj6).a((c2) obj5, (k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 10:
                ((Integer) obj2).intValue();
                e9.m((j9) obj6, (Function0) obj5, (Function0) obj4, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                ag.h((String) obj5, (Function0) obj4, (String) obj3, (f) obj6, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.commonapp.search.compose.result.c) obj6).a((c2) obj5, (k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.compose.search.result.filters.e) obj6).a((c2) obj5, (k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.search.result.veg.d.b((in.swiggy.android.compose.search.result.veg.f) obj6, (Function0) obj5, (Function0) obj4, (q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 15:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.search.screen.v.a((f0) obj6, (in.swiggy.android.compose.search.screen.w) obj5, (in.swiggy.android.compose.search.result.overlays.f) obj4, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                int iT3 = androidx.compose.runtime.j.t(221569);
                in.swiggy.android.composer.common.g.i((q) obj6, (String) obj5, (String) obj4, this.b, (Function0) obj3, (androidx.compose.runtime.m) obj, iT3);
                break;
            case 17:
                ((Integer) obj2).intValue();
                in.swiggy.android.composer.feature.referral.ui.e.b((q) obj6, (in.swiggy.android.composer.feature.referral.data.b) obj5, (Function2) obj4, (String) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 18:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.e.k((ArrayList) obj6, (in.swiggy.android.composer.feature.referral.data.p) obj5, (h1) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.e.o((e0) obj6, (Function2) obj5, (Function1) obj4, (String) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 20:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.feature.referral.ui.pop.m.m((Function1) obj6, (String) obj5, (Function2) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                in.swiggy.android.swiggylynx.utils.f.c((in.swiggy.android.composer.feature.remindNudge.data.a) obj6, (Function0) obj5, (Function1) obj4, (ThemeColorMode) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 22:
                ((Integer) obj2).getClass();
                int iT4 = androidx.compose.runtime.j.t(1);
                in.swiggy.android.dls.compose.addbutton.n.e((in.swiggy.android.dls.addbutton.g) obj6, this.b, (q) obj5, (Haptic) obj4, (String) obj3, (androidx.compose.runtime.m) obj, iT4);
                break;
            case 23:
                ((Integer) obj2).getClass();
                in.swiggy.android.dodigitalmenu.ui.compose.b.f((String) obj6, (DoTextInfoV2) obj5, (String) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 24:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.rxcards.viewmodels.rig.h.f((in.swiggy.android.feature.userConsent.ui.c) obj6, (Function1) obj5, (Function0) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 25:
                ((Integer) obj2).getClass();
                a0.a((in.swiggy.android.header_widget.data.b) obj6, (Function1) obj5, (Function0) obj4, (q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 26:
                ((Integer) obj2).intValue();
                v0.g((in.swiggy.android.instamart.discovery.landing.compose.screen.pageconfig.a) obj6, (Function0) obj5, (Function1) obj4, (Function1) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                ((Integer) obj2).getClass();
                org.slf4j.helpers.g.d((kotlinx.coroutines.flow.e0) obj6, (kotlinx.coroutines.flow.e0) obj5, (in.swiggy.android.track.editreceiverdetails.handlers.a) obj4, (q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 28:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.commonapp.search.compose.result.c) obj6).a((c2) obj5, (k0) obj4, (in.swiggy.android.widget.compose.kit.y) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.c.c((in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.kit.c) obj6, (Function0) obj5, (Function0) obj4, (q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ d(int i2, int i3, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f6556a = i3;
        this.f6557c = obj;
        this.f6558d = obj2;
        this.f6559e = obj3;
        this.f6560f = obj4;
        this.b = i2;
    }

    public /* synthetic */ d(in.swiggy.android.dls.addbutton.g gVar, int i2, q qVar, Haptic haptic, String str, int i3) {
        this.f6556a = 22;
        this.f6557c = gVar;
        this.b = i2;
        this.f6558d = qVar;
        this.f6559e = haptic;
        this.f6560f = str;
    }

    public /* synthetic */ d(String str, Function0 function0, String str2, f fVar, int i2) {
        this.f6556a = 11;
        this.f6558d = str;
        this.f6559e = function0;
        this.f6560f = str2;
        this.f6557c = fVar;
        this.b = i2;
    }

    public /* synthetic */ d(List list, q qVar, int i2, TextStyleV2 textStyleV2, TextColor textColor, int i3) {
        this.f6556a = 5;
        this.f6557c = list;
        this.f6558d = qVar;
        this.b = i2;
        this.f6559e = textStyleV2;
        this.f6560f = textColor;
    }
}
