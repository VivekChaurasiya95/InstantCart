package in.swiggy.android.commonapp.search.compose.result;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.h1;
import androidx.compose.ui.platform.f2;
import androidx.compose.ui.platform.j1;
import androidx.lifecycle.Lifecycle;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.commonsui.view.storyView.BrandPagesView;
import in.swiggy.android.compose.search.result.overlays.s0;
import in.swiggy.android.compose.search.result.overlays.t0;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.imCart.view.LocationChangeFragment;
import in.swiggy.android.print.DocumentUploadStatus;
import in.swiggy.android.tejas.feature.egregiouscart.model.ButtonCtaType;
import in.swiggy.android.tejas.feature.egregiouscart.model.ButtonInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31688a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f31689c;

    public /* synthetic */ r(int i2, Object obj, Object obj2) {
        this.f31688a = i2;
        this.b = obj;
        this.f31689c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:92:0x022a  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        in.swiggy.android.widget.compose.kit.g0 g0Var;
        int i2;
        LocationChangeFragment locationChangeFragment;
        in.swiggy.android.widget.compose.kit.h0 h0Var;
        int i3 = 0;
        z = false;
        boolean z = false;
        z = false;
        boolean z2 = false;
        z = false;
        boolean z3 = false;
        z = false;
        boolean z4 = false;
        z = false;
        boolean z5 = false;
        i3 = 0;
        Object obj = null;
        switch (this.f31688a) {
            case 0:
                t tVar = (t) this.b;
                s sVar = (s) this.f31689c;
                synchronized (tVar.f31692a) {
                    sVar.f31691a = null;
                    kotlin.collections.f0.A(tVar.f31692a, new coil3.disk.a(sVar, 22));
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.android.commonapp.search.compose.result.overlays.f fVar = (in.swiggy.android.commonapp.search.compose.result.overlays.f) this.b;
                Object obj2 = ((Ref$ObjectRef) this.f31689c).f87429a;
                if (obj2 != null) {
                    return Boolean.valueOf(fVar.d((in.swiggy.android.compose.search.result.overlays.m) obj2));
                }
                Intrinsics.l("popup");
                throw null;
            case 2:
                in.swiggy.android.widget.compose.kit.h0 h0Var2 = (in.swiggy.android.widget.compose.kit.h0) this.b;
                ArrayList arrayList = (ArrayList) this.f31689c;
                if (h0Var2 != null && (g0Var = h0Var2.v) != null) {
                    g0Var.invoke();
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((in.swiggy.android.widget.compose.kit.h0) ((Pair) it.next()).f87263a).v.invoke();
                }
                return Unit.f87273a;
            case 3:
                return BrandPagesView.l((BrandPagesView) this.b, (ArrayList) this.f31689c);
            case 4:
                Function2 function2 = (Function2) this.b;
                in.swiggy.android.compose.instamart.giftcard.orders.data.h hVar = (in.swiggy.android.compose.instamart.giftcard.orders.data.h) this.f31689c;
                function2.invoke(hVar.f33396a, hVar.b);
                return Unit.f87273a;
            case 5:
                in.swiggy.android.compose.instamart.print.viewmodel.y yVar = (in.swiggy.android.compose.instamart.print.viewmodel.y) this.b;
                Function0 function0 = (Function0) this.f31689c;
                List listE0 = CollectionsKt.E0(yVar.v.values());
                EventType eventType = EventType.CLICK;
                Pair pair = new Pair("total_no_of_docs", String.valueOf(listE0.size()));
                List list = listE0;
                boolean z6 = list instanceof Collection;
                if (z6 && list.isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator it2 = list.iterator();
                    i2 = 0;
                    while (it2.hasNext()) {
                        if (((DocumentUploadStatus) it2.next()).b == DocumentUploadStatus.Status.SUCCESS && (i2 = i2 + 1) < 0) {
                            kotlin.collections.a0.o();
                            throw null;
                        }
                    }
                }
                Pair pair2 = new Pair("successful_docs_uploaded", String.valueOf(i2));
                if (!z6 || !list.isEmpty()) {
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        if (((DocumentUploadStatus) it3.next()).b == DocumentUploadStatus.Status.ERROR && (i3 = i3 + 1) < 0) {
                            kotlin.collections.a0.o();
                            throw null;
                        }
                    }
                }
                yVar.g4(eventType, "click-reupload", kotlin.collections.p0.g(pair, pair2, new Pair("failed_docs_upload", String.valueOf(i3)), new Pair("upload_result", in.swiggy.android.print.q.a(listE0))));
                function0.invoke();
                return Unit.f87273a;
            case 6:
                in.swiggy.android.compose.mrocart.x xVar = (in.swiggy.android.compose.mrocart.x) this.b;
                String str = (String) this.f31689c;
                xVar.getClass();
                str.getClass();
                String strF = in.swiggy.android.compose.mrocart.x.f(str, null, true);
                in.swiggy.android.analytics.interfaces.a aVar = xVar.f33822g;
                aVar.a(aVar.f(9999, xVar.f33823h.f33785a, "impression-clear-cart-crouton", "impression-popup", strF));
                return Unit.f87273a;
            case 7:
                ((in.swiggy.android.compose.screen.host.usecase.c) this.b).e((in.swiggy.android.tejas.superV2.collection.g) this.f31689c);
                return Unit.f87273a;
            case 8:
                in.swiggy.android.compose.search.navigation.a0 a0Var = (in.swiggy.android.compose.search.navigation.a0) this.b;
                in.swiggy.android.compose.search.navigation.i iVar = (in.swiggy.android.compose.search.navigation.i) this.f31689c;
                if (a0Var.a() && ((in.swiggy.android.compose.search.core.p0) iVar.f36376a.getValue()).f36131g.f37194a) {
                    z5 = true;
                }
                return Boolean.valueOf(z5);
            case 9:
                in.swiggy.android.compose.search.navigation.c0 c0Var = (in.swiggy.android.compose.search.navigation.c0) this.b;
                in.swiggy.android.compose.search.navigation.a0 a0Var2 = (in.swiggy.android.compose.search.navigation.a0) this.f31689c;
                in.swiggy.android.commonapp.search.compose.result.actions.c cVar = c0Var.f36352m;
                AppCompatActivity appCompatActivity = cVar.f31452a;
                if (!cVar.f31458h && cVar.f31457g && a0Var2.a() && in.swiggy.android.dodineoutwidgets.di.a.v(appCompatActivity) && appCompatActivity.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED) && (locationChangeFragment = cVar.f31459i) != null) {
                    cVar.f31459i = null;
                    locationChangeFragment.dismissAllowingStateLoss();
                }
                return Unit.f87273a;
            case 10:
                ((in.swiggy.android.compose.search.state.l) this.b).T3(new in.swiggy.android.compose.search.navigation.t((in.swiggy.android.compose.search.navigation.a0) this.f31689c, 5));
                return Unit.f87273a;
            case 11:
                return Boolean.valueOf(((in.swiggy.android.compose.search.result.m) this.b).D((in.swiggy.android.compose.search.result.filters.i0) this.f31689c));
            case 12:
                return Boolean.valueOf(((in.swiggy.android.compose.search.result.m) this.b).o((in.swiggy.android.compose.search.result.b0) this.f31689c));
            case 13:
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.b;
                in.swiggy.android.compose.search.result.m mVar = (in.swiggy.android.compose.search.result.m) this.f31689c;
                in.swiggy.android.compose.search.result.h hVar2 = (in.swiggy.android.compose.search.result.h) ref$ObjectRef.f87429a;
                if (hVar2 == null || !mVar.q(hVar2)) {
                    for (Object obj3 : (Iterable) mVar.Y.getValue()) {
                        if (((in.swiggy.android.widget.compose.kit.h0) obj3).f69889a.getValue() instanceof in.swiggy.android.widget.primary.filters.compose.kit.l) {
                            obj = obj3;
                            h0Var = mVar.G;
                            if (obj == h0Var && h0Var != null) {
                                z4 = true;
                            }
                        }
                    }
                    h0Var = mVar.G;
                    if (obj == h0Var) {
                        z4 = true;
                    }
                } else {
                    z4 = true;
                }
                return Boolean.valueOf(z4);
            case 14:
                in.swiggy.android.compose.search.result.n0 n0Var = (in.swiggy.android.compose.search.result.n0) this.b;
                in.swiggy.android.compose.search.navigation.e0 e0Var = (in.swiggy.android.compose.search.navigation.e0) this.f31689c;
                if (n0Var.T3() && ((Boolean) e0Var.invoke()).booleanValue()) {
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            case 15:
                in.swiggy.android.compose.search.result.n0 n0Var2 = (in.swiggy.android.compose.search.result.n0) this.b;
                Function0 function1 = (Function0) this.f31689c;
                if (n0Var2.T3() && ((Boolean) function1.invoke()).booleanValue()) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 16:
                androidx.compose.foundation.lazy.d0 d0Var = (androidx.compose.foundation.lazy.d0) this.b;
                in.swiggy.android.widget.discovery.facets.compose.kit.b bVar = (in.swiggy.android.widget.discovery.facets.compose.kit.b) this.f31689c;
                for (Object obj4 : d0Var.i().f4270k) {
                    if (((androidx.compose.foundation.lazy.v) obj4).f4282k.equals(bVar.f70641a)) {
                        obj = obj4;
                        return (androidx.compose.foundation.lazy.v) obj;
                    }
                }
                return (androidx.compose.foundation.lazy.v) obj;
            case 17:
                in.swiggy.android.compose.search.result.filters.u uVar = (in.swiggy.android.compose.search.result.filters.u) this.b;
                h1 h1Var = (h1) this.f31689c;
                androidx.navigation.p0 p0Var = uVar.f36844i;
                androidx.camera.core.imagecapture.k kVar = (androidx.camera.core.imagecapture.k) p0Var.b;
                in.swiggy.android.tejas.feature.listing.facets.model.e eVar = (in.swiggy.android.tejas.feature.listing.facets.model.e) p0Var.f11079c;
                Boolean bool = (Boolean) ((Function0) h1Var.getValue()).invoke();
                bool.booleanValue();
                if (bool.booleanValue()) {
                    in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) kVar.f1367e;
                    String strU = eVar.u();
                    if (strU == null) {
                        strU = "";
                    }
                    aVar2.a(aVar2.f(9999, "explore", "impression-one-benefit-tool-tip", "-", strU));
                }
                return Unit.f87273a;
            case 18:
                ((t0) this.b).f37145a = (s0) this.f31689c;
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Function1) this.b).invoke((in.swiggy.android.compose.search.result.overlays.q0) this.f31689c);
                return Unit.f87273a;
            case 20:
                ((Function1) ((h1) this.f31689c).getValue()).invoke(new in.swiggy.android.compose.search.core.l0(((in.swiggy.android.compose.search.result.f0) this.b).f36592c));
                return Unit.f87273a;
            case 21:
                ((Function1) ((h1) this.f31689c).getValue()).invoke(new in.swiggy.android.compose.search.core.k0((in.swiggy.android.compose.search.result.filters.q0) this.b));
                return Unit.f87273a;
            case 22:
                androidx.compose.ui.focus.j jVar = (androidx.compose.ui.focus.j) this.b;
                f2 f2Var = (f2) this.f31689c;
                ((androidx.compose.ui.focus.m) jVar).c(true);
                if (f2Var != null) {
                    ((j1) f2Var).a();
                }
                return Unit.f87273a;
            case 23:
                View view = (View) this.b;
                h1 h1Var2 = (h1) this.f31689c;
                in.swiggy.android.widget.grid.meals.view.di.a.C(view, Haptic.Weak);
                ((Function1) h1Var2.getValue()).invoke(in.swiggy.android.compose.search.core.m0.f36121a);
                return Unit.f87273a;
            case 24:
                in.swiggy.android.compose.search.state.l lVar = (in.swiggy.android.compose.search.state.l) this.b;
                in.swiggy.android.compose.search.navigation.t tVar2 = (in.swiggy.android.compose.search.navigation.t) this.f31689c;
                if (!lVar.x && ((Boolean) tVar2.invoke()).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 25:
                ((Function1) ((h1) this.f31689c).getValue()).invoke(new in.swiggy.android.composer.common.generictextfield.data.b(((in.swiggy.android.composer.common.generictextfield.data.b) ((in.swiggy.android.composer.common.generictextfield.data.a) this.b).f37696g).f37697a));
                return Unit.f87273a;
            case 26:
                ButtonInfo buttonInfo = (ButtonInfo) this.b;
                in.swiggy.android.composer.feature.egregiouscart.data.a aVar3 = (in.swiggy.android.composer.feature.egregiouscart.data.a) this.f31689c;
                if (buttonInfo.getCtaType() == ButtonCtaType.CTA_TYPE_MENU) {
                    Function0 function3 = aVar3.f37896k;
                    if (function3 != null) {
                        function3.invoke();
                    }
                } else {
                    Function0 function4 = aVar3.f37895j;
                    if (function4 != null) {
                        function4.invoke();
                    }
                }
                return Unit.f87273a;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.tejas.feature.restaurant.model.t tVar3 = (in.swiggy.android.tejas.feature.restaurant.model.t) this.b;
                Function0 function5 = (Function0) this.f31689c;
                if (tVar3.b() != null && function5 != null) {
                    function5.invoke();
                }
                return Unit.f87273a;
            case 28:
                Function0 function6 = (Function0) this.b;
                Function2 function7 = (Function2) this.f31689c;
                function6.invoke();
                function7.invoke("referral-landing", "CONTACTS_LIST");
                return Unit.f87273a;
            default:
                in.swiggy.android.composer.feature.referral.data.m mVar2 = (in.swiggy.android.composer.feature.referral.data.m) this.b;
                h1 h1Var3 = (h1) this.f31689c;
                mVar2.f38252c.invoke();
                h1Var3.setValue(Boolean.valueOf(!((Boolean) h1Var3.getValue()).booleanValue()));
                return Unit.f87273a;
        }
    }
}
