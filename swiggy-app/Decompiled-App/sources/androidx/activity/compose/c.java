package androidx.activity.compose;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import android.view.View;
import android.widget.PopupWindow;
import androidx.camera.core.i0;
import androidx.camera.core.k0;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.d0;
import androidx.compose.foundation.gestures.j1;
import androidx.compose.foundation.gestures.q0;
import androidx.compose.foundation.gestures.r0;
import androidx.compose.foundation.gestures.v;
import androidx.compose.foundation.lazy.grid.s;
import androidx.compose.foundation.lazy.layout.q1;
import androidx.compose.runtime.g1;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.s2;
import androidx.compose.runtime.y2;
import androidx.compose.ui.layout.z1;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.semantics.b0;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import app.rive.runtime.kotlin.RiveAnimationView;
import app.rive.runtime.kotlin.controllers.RiveFileController;
import com.appsflyer.AppsFlyerLib;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.analytics.utils.EventType;
import in.swiggy.android.composer.feature.referral.data.w;
import in.swiggy.android.composer.feature.referral.data.z0;
import in.swiggy.android.dls.compose.tooltip.DismissType;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.docamerapaybill.fragments.CameraFragment;
import in.swiggy.android.swiggylynx.plugin.cart.login.LoginResponsePayload;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.login.LoginRequestPayload;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.widget.dish.compose.kit.j0;
import in.swiggy.android.widget.grid.open.item.v4.compose.factory.g0;
import in.swiggy.android.widget.grid.open.item.v4.compose.factory.y;
import in.swiggy.dls.im.componentkit.items.MediaPlaybackIntent;
import in.swiggy.dls.im.componentkit.items.Priority;
import in.swiggy.dls.im.componentkit.items.e0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.c0;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f126a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f130f;

    public /* synthetic */ c(y yVar, Context context, h1 h1Var, g1 g1Var, g1 g1Var2) {
        this.f126a = 20;
        this.b = yVar;
        this.f127c = context;
        this.f130f = h1Var;
        this.f128d = g1Var;
        this.f129e = g1Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v21, types: [in.swiggy.android.feature.print.viewmodels.g] */
    /* JADX WARN: Type inference failed for: r4v17, types: [in.swiggy.android.feature.print.viewmodels.g] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List listSubList;
        Object next;
        String rawValue;
        in.swiggy.android.rive.n nVarJ;
        in.swiggy.android.rive.j jVar;
        com.google.android.exoplayer2.r rVar;
        int i2 = 5;
        int i3 = 2;
        in.swiggy.android.rive.n nVar = null;
        char c2 = 1;
        final int i4 = 0;
        switch (this.f126a) {
            case 0:
                a aVar = (a) this.b;
                aVar.f124a = ((androidx.activity.result.g) this.f127c).c((String) this.f128d, (androidx.activity.result.contract.a) this.f129e, new d((h1) this.f130f, i4));
                return new e(aVar, 0);
            case 1:
                r0 r0Var = (r0) this.b;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.f127c;
                Ref$FloatRef ref$FloatRef = (Ref$FloatRef) this.f128d;
                j1 j1Var = (j1) this.f129e;
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.f130f;
                float fFloatValue = ((Float) obj).floatValue();
                q0 q0VarJ = r0.j(r0Var.f3419g);
                if (q0VarJ != null) {
                    in.swiggy.android.widget.compact.item.v2.compose.factory.j jVar2 = r0Var.f3430e;
                    long j2 = q0VarJ.b;
                    long j3 = q0VarJ.f3412a;
                    ((androidx.compose.ui.input.pointer.util.d) jVar2.b).a(j2, Float.intBitsToFloat((int) (j3 >> 32)));
                    ((androidx.compose.ui.input.pointer.util.d) jVar2.f69783c).a(j2, Float.intBitsToFloat((int) (j3 & 4294967295L)));
                    q0 q0VarA = ((q0) ref$ObjectRef.f87429a).a(q0VarJ);
                    ref$ObjectRef.f87429a = q0VarA;
                    float fI = j1Var.i(j1Var.e(q0VarA.f3412a));
                    ref$FloatRef.f87426a = fI;
                    ref$BooleanRef.f87424a = !d0.c(fI - fFloatValue);
                }
                return Boolean.valueOf(q0VarJ != null);
            case 2:
                List list = (List) this.b;
                Ref$IntRef ref$IntRef = (Ref$IntRef) this.f127c;
                List list2 = (List) this.f128d;
                Function1 function1 = (Function1) this.f129e;
                androidx.compose.foundation.lazy.grid.p pVar = (androidx.compose.foundation.lazy.grid.p) this.f130f;
                q1 q1Var = (q1) obj;
                z1 z1Var = q1Var.f4056e;
                int iA = z1Var != null ? z1Var.a() : 0;
                int iB = 0;
                while (i4 < iA) {
                    Orientation orientation = pVar.q;
                    Orientation orientation2 = Orientation.Vertical;
                    z1 z1Var2 = q1Var.f4056e;
                    iB += (int) (orientation == orientation2 ? (z1Var2 != null ? z1Var2.b(i4) : 0L) & 4294967295L : (z1Var2 != null ? z1Var2.b(i4) : 0L) >> 32);
                    i4++;
                }
                if (list != null) {
                    list.add(Integer.valueOf(iB));
                }
                if (ref$IntRef.f87427a != list2.size()) {
                    ref$IntRef.f87427a++;
                } else if (function1 != null && list != null) {
                    function1.invoke(new s(list));
                }
                return Unit.f87273a;
            case 3:
                Ref$BooleanRef ref$BooleanRef2 = (Ref$BooleanRef) this.b;
                ArrayList arrayList = (ArrayList) this.f127c;
                Ref$IntRef ref$IntRef2 = (Ref$IntRef) this.f128d;
                androidx.navigation.internal.h hVar = (androidx.navigation.internal.h) this.f129e;
                Bundle bundle = (Bundle) this.f130f;
                androidx.navigation.l lVar = (androidx.navigation.l) obj;
                lVar.getClass();
                ref$BooleanRef2.f87424a = true;
                int iIndexOf = arrayList.indexOf(lVar);
                if (iIndexOf != -1) {
                    int i5 = iIndexOf + 1;
                    listSubList = arrayList.subList(ref$IntRef2.f87427a, i5);
                    ref$IntRef2.f87427a = i5;
                } else {
                    listSubList = EmptyList.f87280a;
                }
                hVar.a(lVar.b, bundle, lVar, listSubList);
                return Unit.f87273a;
            case 4:
                return new androidx.navigation3.runtime.b(this.b, (Set) this.f127c, (Set) this.f128d, (h1) this.f130f, (h1) this.f129e, 0);
            case 5:
                final h1 h1Var = (h1) this.f130f;
                final z0 z0Var = (z0) this.b;
                final Function2 function2 = (Function2) this.f127c;
                final Function1 function3 = (Function1) this.f128d;
                w wVar = (w) this.f129e;
                androidx.compose.foundation.lazy.l lVar2 = (androidx.compose.foundation.lazy.l) obj;
                lVar2.getClass();
                androidx.compose.foundation.lazy.l.m(lVar2, null, new androidx.compose.runtime.internal.f(new kotlin.jvm.functions.c() { // from class: in.swiggy.android.composer.feature.referral.ui.h0
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        ((androidx.compose.foundation.lazy.d) obj2).getClass();
                        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                        if (i0Var.Z(iIntValue & 1, (iIntValue & 17) != 16)) {
                            e.F(h1Var, z0Var, function2, function3, i0Var, 0);
                        } else {
                            i0Var.c0();
                        }
                        return Unit.f87273a;
                    }
                }, true, -501657975), 3);
                androidx.compose.foundation.lazy.l.m(lVar2, null, new androidx.compose.runtime.internal.f(new v(wVar, 21), true, 1057236274), 3);
                return Unit.f87273a;
            case 6:
                in.swiggy.android.dls.compose.filterchip.dropdown.h hVar2 = (in.swiggy.android.dls.compose.filterchip.dropdown.h) this.b;
                h1 h1Var2 = (h1) this.f130f;
                h1 h1Var3 = (h1) this.f127c;
                View view = (View) this.f128d;
                Haptic haptic = (Haptic) this.f129e;
                b0 b0Var = (b0) obj;
                b0Var.getClass();
                in.swiggy.android.dls.compose.filterchip.dropdown.c cVar = hVar2.b;
                androidx.compose.ui.semantics.y.h(b0Var, cVar.f44223c.f43904a);
                androidx.compose.ui.semantics.y.e(b0Var, cVar.f44223c.b, new in.swiggy.android.dls.compose.filterchip.dropdown.j(h1Var2, h1Var3, view, haptic, hVar2, 1));
                return Unit.f87273a;
            case 7:
                i0 i0Var = (i0) this.b;
                CameraFragment cameraFragment = (CameraFragment) this.f127c;
                Handler handler = (Handler) this.f128d;
                ExecutorService executorService = (ExecutorService) this.f129e;
                androidx.camera.core.imagecapture.k kVar = (androidx.camera.core.imagecapture.k) this.f130f;
                List list3 = (List) obj;
                list3.getClass();
                Iterator it = list3.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        String rawValue2 = ((Barcode) next).getRawValue();
                        if (rawValue2 == null || StringsKt.T(rawValue2)) {
                        }
                    } else {
                        next = null;
                    }
                }
                Barcode barcode = (Barcode) next;
                if (barcode != null && (rawValue = barcode.getRawValue()) != null) {
                    synchronized (i0Var.p) {
                        try {
                            k0 k0Var = i0Var.o;
                            k0Var.c();
                            synchronized (k0Var.r) {
                                k0Var.f1706a = null;
                                k0Var.f1711g = null;
                                break;
                            }
                            if (i0Var.q != null) {
                                i0Var.o();
                            }
                            i0Var.q = null;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    ((in.swiggy.android.docamerapaybill.viewmodels.e) cameraFragment.u1()).k4(rawValue);
                    handler.postDelayed(new com.moengage.pushbase.activities.d(17, i0Var, executorService, kVar), cameraFragment.e1);
                }
                return Unit.f87273a;
            case 8:
                in.swiggy.android.feature.print.b bVar = (in.swiggy.android.feature.print.b) this.b;
                String str = (String) this.f128d;
                String str2 = (String) this.f127c;
                ArrayList arrayList2 = (ArrayList) this.f129e;
                final in.swiggy.android.feature.print.viewmodels.h hVar3 = (in.swiggy.android.feature.print.viewmodels.h) this.f130f;
                ((DialogFragment) obj).getClass();
                in.swiggy.android.feature.print.b.d(bVar, EventType.CLICK, "store-menu-print-customize-instamart", "click-reconfirm-cta", p0.g(new Pair(ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, str), new Pair(EntityTileTextContainer.TITLE, str2)), 8);
                if (arrayList2.size() > 0) {
                    kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(hVar3);
                    ?? r3 = new Function0() { // from class: in.swiggy.android.feature.print.viewmodels.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i6 = i4;
                            h hVar4 = hVar3;
                            switch (i6) {
                                case 0:
                                    in.swiggy.android.feature.print.c cVar2 = hVar4.f49807j;
                                    if (cVar2 == null) {
                                        Intrinsics.l("previewAndControllerDataManager");
                                        throw null;
                                    }
                                    Collection collectionValues = cVar2.f49719f.values();
                                    collectionValues.getClass();
                                    hVar4.R3(true, collectionValues);
                                    return Unit.f87273a;
                                default:
                                    in.swiggy.android.feature.print.c cVar3 = hVar4.f49807j;
                                    if (cVar3 == null) {
                                        Intrinsics.l("previewAndControllerDataManager");
                                        throw null;
                                    }
                                    Collection collectionValues2 = cVar3.f49719f.values();
                                    collectionValues2.getClass();
                                    hVar4.R3(false, collectionValues2);
                                    return Unit.f87273a;
                            }
                        }
                    };
                    final char c3 = c2 == true ? 1 : 0;
                    bVar.g(arrayList2, viewModelScope, r3, new Function0() { // from class: in.swiggy.android.feature.print.viewmodels.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i6 = c3;
                            h hVar4 = hVar3;
                            switch (i6) {
                                case 0:
                                    in.swiggy.android.feature.print.c cVar2 = hVar4.f49807j;
                                    if (cVar2 == null) {
                                        Intrinsics.l("previewAndControllerDataManager");
                                        throw null;
                                    }
                                    Collection collectionValues = cVar2.f49719f.values();
                                    collectionValues.getClass();
                                    hVar4.R3(true, collectionValues);
                                    return Unit.f87273a;
                                default:
                                    in.swiggy.android.feature.print.c cVar3 = hVar4.f49807j;
                                    if (cVar3 == null) {
                                        Intrinsics.l("previewAndControllerDataManager");
                                        throw null;
                                    }
                                    Collection collectionValues2 = cVar3.f49719f.values();
                                    collectionValues2.getClass();
                                    hVar4.R3(false, collectionValues2);
                                    return Unit.f87273a;
                            }
                        }
                    });
                } else {
                    hVar3.R3(true, arrayList2);
                }
                return Unit.f87273a;
            case 9:
                in.swiggy.dls.componentkit.overflow.datamodels.a aVar2 = (in.swiggy.dls.componentkit.overflow.datamodels.a) this.b;
                Function0 function0 = (Function0) this.f127c;
                in.swiggy.dls.componentkit.overflow.datamodels.a aVar3 = (in.swiggy.dls.componentkit.overflow.datamodels.a) this.f128d;
                Function0 function4 = (Function0) this.f129e;
                in.swiggy.android.menupage.service.b bVar2 = (in.swiggy.android.menupage.service.b) this.f130f;
                in.swiggy.dls.componentkit.overflow.datamodels.a aVar4 = (in.swiggy.dls.componentkit.overflow.datamodels.a) obj;
                aVar4.getClass();
                if (aVar4.equals(aVar2)) {
                    function0.invoke();
                } else if (aVar4.equals(aVar3)) {
                    function4.invoke();
                }
                com.google.android.material.datepicker.c cVar2 = bVar2.p;
                if (cVar2 != null) {
                    PopupWindow popupWindow = (PopupWindow) cVar2.f22073d;
                    if (popupWindow != null) {
                        popupWindow.dismiss();
                    }
                    cVar2.f22073d = null;
                }
                return Unit.f87273a;
            case 10:
                in.swiggy.android.swiggylynx.plugin.loginplugin.d dVar = (in.swiggy.android.swiggylynx.plugin.loginplugin.d) this.b;
                SwiggyLynxWebView swiggyLynxWebView = (SwiggyLynxWebView) this.f127c;
                String str3 = (String) this.f128d;
                LoginRequestPayload loginRequestPayload = (LoginRequestPayload) this.f129e;
                com.swiggy.lynx.webinterface.c cVar3 = (com.swiggy.lynx.webinterface.c) this.f130f;
                if (((in.swiggy.android.repositories.saveablecontexts.f) dVar.f65411d).T()) {
                    LoginResponsePayload loginResponsePayload = new LoginResponsePayload();
                    loginResponsePayload.f65089a = true;
                    String appsFlyerUID = AppsFlyerLib.getInstance().getAppsFlyerUID(dVar.b);
                    com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, str3, null, loginResponsePayload, LoginResponsePayload.INSTANCE.serializer(), 6);
                    String str4 = loginRequestPayload.f65773a;
                    if (str4 != null) {
                        com.swiggy.lynx.webinterface.b.a(cVar3, str4, in.swiggy.android.swiggylynx.headers.b.a(dVar.f65412e, appsFlyerUID, null, null, 6), 252);
                    }
                }
                return Unit.f87273a;
            case 11:
                in.swiggy.android.swiggylynx.ui.fragment.viewmodel.e eVar = (in.swiggy.android.swiggylynx.ui.fragment.viewmodel.e) this.b;
                LynxData lynxData = (LynxData) this.f127c;
                String str5 = (String) this.f128d;
                String str6 = (String) this.f129e;
                String str7 = (String) this.f130f;
                try {
                    if (eVar.n4(lynxData, ((Boolean) obj).booleanValue(), str5, str6)) {
                        eVar.f66003l.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.swiggylynx.ui.fragment.eventhandler.f(new in.swiggy.android.referral.y(eVar, lynxData, str7, 8))));
                    }
                    break;
                } catch (NullPointerException e2) {
                    String message = e2.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    LogInstrumentation.e("NullPointerException", message);
                }
                return Unit.f87273a;
            case 12:
                View view2 = (View) this.b;
                String str8 = (String) this.f128d;
                String str9 = (String) this.f127c;
                in.swiggy.android.analytics.interfaces.a aVar5 = (in.swiggy.android.analytics.interfaces.a) this.f129e;
                in.swiggy.android.payment.utility.placeorder.e eVar2 = (in.swiggy.android.payment.utility.placeorder.e) this.f130f;
                DismissType dismissType = (DismissType) obj;
                dismissType.getClass();
                ComposeView composeView = in.swiggy.android.commons.utils.c.f31944c;
                if (composeView != null) {
                    view2.post(new in.swiggy.android.splashrevamped.helper.e(i2, composeView, view2));
                }
                if (dismissType == DismissType.CTA_DISMISS) {
                    aVar5.d(aVar5.f(9999, str8, "click-chat-tooltip", str9, in.swiggy.android.feature.egregiouscart.d.f("{}", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.ACTION_TYPE, "close")));
                    eVar2.invoke();
                }
                return Unit.f87273a;
            case 13:
                com.google.android.exoplayer2.r rVar2 = (com.google.android.exoplayer2.r) this.b;
                h1 h1Var4 = (h1) this.f130f;
                h1 h1Var5 = (h1) this.f127c;
                h1 h1Var6 = (h1) this.f128d;
                h1 h1Var7 = (h1) this.f129e;
                ((androidx.compose.runtime.d0) obj).getClass();
                in.swiggy.android.widget.animated.carousel.compose.n nVar2 = new in.swiggy.android.widget.animated.carousel.compose.n(h1Var4, rVar2, h1Var5, h1Var6, h1Var7);
                in.swiggy.android.mxn.feature.home.video.d dVar2 = new in.swiggy.android.mxn.feature.home.video.d(h1Var5, i3);
                rVar2.W(nVar2);
                rVar2.k0(dVar2);
                return new androidx.compose.animation.e(4, rVar2, nVar2, dVar2);
            case 14:
                in.swiggy.android.widget.background.layout.compose.kit.e eVar3 = (in.swiggy.android.widget.background.layout.compose.kit.e) this.b;
                RiveAnimationView riveAnimationView = (RiveAnimationView) this.f127c;
                kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.f128d;
                Context context = (Context) this.f129e;
                RiveFileController.RiveEventListener riveEventListener = (RiveFileController.RiveEventListener) this.f130f;
                ((androidx.compose.runtime.d0) obj).getClass();
                boolean z = eVar3.f69027m;
                String str10 = eVar3.f69019e;
                if (z && (jVar = eVar3.f69026l) != null) {
                    in.swiggy.android.rive.o.a(riveAnimationView, eVar3.f69024j, jVar, d0Var);
                }
                boolean z2 = eVar3.f69020f;
                riveAnimationView.getClass();
                if ((z2 ? in.swiggy.android.swiggylynx.utils.f.v(riveAnimationView, str10) : false) && (nVarJ = in.swiggy.android.swiggylynx.utils.f.j(context, riveAnimationView, str10, null)) != null) {
                    nVarJ.b();
                    nVar = nVarJ;
                }
                Function1 function5 = eVar3.n;
                if (function5 != null) {
                    function5.invoke(Boolean.valueOf(in.swiggy.android.swiggylynx.utils.f.v(riveAnimationView, str10)));
                }
                return new androidx.navigation3.runtime.c(nVar, eVar3, riveAnimationView, riveEventListener);
            case 15:
                LifecycleOwner lifecycleOwner = (LifecycleOwner) this.b;
                final h1 h1Var8 = (h1) this.f130f;
                final kotlinx.coroutines.d0 d0Var2 = (kotlinx.coroutines.d0) this.f127c;
                final androidx.compose.animation.core.b bVar3 = (androidx.compose.animation.core.b) this.f128d;
                final h1 h1Var9 = (h1) this.f129e;
                ((androidx.compose.runtime.d0) obj).getClass();
                LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: in.swiggy.android.widget.cart.crouton.compose.q
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                        lifecycleOwner2.getClass();
                        event.getClass();
                        int i6 = t.f69226a[event.ordinal()];
                        h1 h1Var10 = h1Var8;
                        kotlinx.coroutines.d0 d0Var3 = d0Var2;
                        androidx.compose.animation.core.b bVar4 = bVar3;
                        h1 h1Var11 = h1Var9;
                        if (i6 == 1) {
                            h1Var10.setValue(Boolean.FALSE);
                            kotlinx.coroutines.g1 g1Var = (kotlinx.coroutines.g1) h1Var11.getValue();
                            if (g1Var != null) {
                                g1Var.e(null);
                            }
                            h1Var11.setValue(kotlinx.coroutines.n.w(d0Var3, null, null, new InstamartCartCroutonKt$InstamartCartCrouton$3$1$observer$1$1(bVar4, null), 3));
                            return;
                        }
                        if (i6 != 2) {
                            return;
                        }
                        h1Var10.setValue(Boolean.TRUE);
                        kotlinx.coroutines.g1 g1Var2 = (kotlinx.coroutines.g1) h1Var11.getValue();
                        if (g1Var2 != null) {
                            g1Var2.e(null);
                        }
                        h1Var11.setValue(null);
                        if (((Number) bVar4.d()).floatValue() == in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            return;
                        }
                        kotlinx.coroutines.n.w(d0Var3, null, null, new InstamartCartCroutonKt$InstamartCartCrouton$3$1$observer$1$2(bVar4, null), 3);
                    }
                };
                lifecycleOwner.getLifecycle().addObserver(lifecycleEventObserver);
                return new androidx.compose.animation.e(5, lifecycleOwner, lifecycleEventObserver, h1Var9);
            case 16:
                String strValueOf = (String) this.f128d;
                Context context2 = (Context) this.b;
                y2 y2Var = (y2) this.f127c;
                View view3 = (View) this.f129e;
                Function1 function6 = (Function1) this.f130f;
                b0 b0Var2 = (b0) obj;
                b0Var2.getClass();
                if (((Number) y2Var.getValue()).intValue() != 0) {
                    strValueOf = String.valueOf(((Number) y2Var.getValue()).intValue());
                }
                androidx.compose.ui.semantics.y.h(b0Var2, strValueOf);
                if (((Number) y2Var.getValue()).intValue() > 0) {
                    androidx.compose.ui.semantics.y.e(b0Var2, context2.getString(in.swiggy.android.dls.p.cart_button_cta), new in.swiggy.android.widget.compact.item.compose.e(i4, view3, function6));
                }
                return Unit.f87273a;
            case 17:
                h1 h1Var10 = (h1) this.f130f;
                h1 h1Var11 = (h1) this.b;
                y2 y2Var2 = (y2) this.f127c;
                h1 h1Var12 = (h1) this.f128d;
                h1 h1Var13 = (h1) this.f129e;
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                h1Var10.setValue(bool);
                ((Function1) h1Var11.getValue()).invoke(bool);
                if (zBooleanValue) {
                    in.swiggy.android.widget.compose.kit.d0.d(y2Var2, h1Var10, h1Var12, h1Var13);
                } else {
                    h1Var12.setValue(Boolean.FALSE);
                }
                return Unit.f87273a;
            case 18:
                String str11 = (String) this.f128d;
                j0 j0Var = (j0) this.b;
                String str12 = (String) this.f127c;
                String str13 = (String) this.f129e;
                Function0 function7 = (Function0) this.f130f;
                b0 b0Var3 = (b0) obj;
                b0Var3.getClass();
                androidx.compose.ui.semantics.y.h(b0Var3, str11);
                if (j0Var.f70915m) {
                    androidx.compose.ui.semantics.y.l(b0Var3, 0);
                    androidx.compose.ui.semantics.y.o(b0Var3, str12);
                    androidx.compose.ui.semantics.y.k(b0Var3, 0);
                    androidx.compose.ui.semantics.y.e(b0Var3, str13, new in.swiggy.android.track.v4.ui.orderinfo.widgets.i(2, function7));
                }
                return Unit.f87273a;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                c0 c0Var = (c0) this.b;
                in.swiggy.android.accounts.fragmentservices.impl.e eVar4 = (in.swiggy.android.accounts.fragmentservices.impl.e) this.f127c;
                in.swiggy.android.tejas.commons.feature.dishfirst.a aVar6 = (in.swiggy.android.tejas.commons.feature.dishfirst.a) this.f128d;
                Function2 function8 = (Function2) this.f129e;
                Function0 function9 = (Function0) this.f130f;
                kotlinx.coroutines.flow.q0 q0Var = (kotlinx.coroutines.flow.q0) c0Var;
                int iIntValue = ((Number) q0Var.getValue()).intValue();
                int iN = eVar4.N(aVar6);
                q0Var.l(null, Integer.valueOf(iN));
                function8.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iN));
                function9.invoke();
                return Unit.f87273a;
            default:
                y yVar = (y) this.b;
                Context context3 = (Context) this.f127c;
                h1 h1Var14 = (h1) this.f130f;
                g1 g1Var = (g1) this.f128d;
                g1 g1Var2 = (g1) this.f129e;
                ((androidx.compose.runtime.d0) obj).getClass();
                Surface surface = (Surface) h1Var14.getValue();
                if (surface != null) {
                    int i6 = ((s2) g1Var).i();
                    int i7 = ((s2) g1Var2).i();
                    yVar.getClass();
                    context3.getClass();
                    if (!yVar.f72575j) {
                        in.swiggy.android.widget.grid.open.item.v4.compose.factory.j0 j0Var2 = yVar.f72578m;
                        j0Var2.getClass();
                        e0 e0Var = j0Var2.f72536a;
                        if (!j0Var2.s) {
                            Object[] objArr = j0Var2.f72539e != surface ? 1 : 0;
                            j0Var2.f72538d = context3;
                            j0Var2.f72539e = surface;
                            if (i6 > 0) {
                                j0Var2.f72540f = i6;
                            }
                            if (i7 > 0) {
                                j0Var2.f72541g = i7;
                            }
                            if (objArr != 0 && (rVar = j0Var2.f72542h) != null) {
                                rVar.d(surface);
                            }
                            if (j0Var2.f72545k && j0Var2.f72542h == null && !j0Var2.n.equals(g0.f72521a) && !j0Var2.n.equals(in.swiggy.android.widget.grid.open.item.v4.compose.factory.e0.f72517a)) {
                                if (((Boolean) e0Var.f83822h.invoke(MediaPlaybackIntent.AUTOMATIC)).booleanValue()) {
                                    j0Var2.f72543i = true;
                                    in.swiggy.dls.im.componentkit.items.r0 r0Var2 = e0Var.f83819e;
                                    if (r0Var2 != null) {
                                        r0Var2.m(j0Var2, Priority.Default);
                                    }
                                } else {
                                    j0Var2.b.invoke(Boolean.TRUE);
                                }
                            }
                        }
                    }
                }
                return new l(25, surface, yVar);
        }
    }

    public /* synthetic */ c(h1 h1Var, Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f126a = i2;
        this.f130f = h1Var;
        this.b = obj;
        this.f127c = obj2;
        this.f128d = obj3;
        this.f129e = obj4;
    }

    public /* synthetic */ c(Object obj, h1 h1Var, Object obj2, Object obj3, Object obj4, int i2) {
        this.f126a = i2;
        this.b = obj;
        this.f130f = h1Var;
        this.f127c = obj2;
        this.f128d = obj3;
        this.f129e = obj4;
    }

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i2) {
        this.f126a = i2;
        this.b = obj;
        this.f127c = obj2;
        this.f128d = obj3;
        this.f129e = obj4;
        this.f130f = obj5;
    }

    public /* synthetic */ c(Object obj, String str, String str2, Object obj2, Object obj3, int i2) {
        this.f126a = i2;
        this.b = obj;
        this.f128d = str;
        this.f127c = str2;
        this.f129e = obj2;
        this.f130f = obj3;
    }

    public /* synthetic */ c(Object obj, Set set, Set set2, h1 h1Var, h1 h1Var2) {
        this.f126a = 4;
        this.b = obj;
        this.f127c = set;
        this.f128d = set2;
        this.f130f = h1Var;
        this.f129e = h1Var2;
    }

    public /* synthetic */ c(String str, Object obj, Object obj2, Object obj3, kotlin.f fVar, int i2) {
        this.f126a = i2;
        this.f128d = str;
        this.b = obj;
        this.f127c = obj2;
        this.f129e = obj3;
        this.f130f = fVar;
    }

    public /* synthetic */ c(ArrayList arrayList, Ref$IntRef ref$IntRef, List list, Function1 function1, int i2, androidx.compose.foundation.lazy.grid.p pVar) {
        this.f126a = 2;
        this.b = arrayList;
        this.f127c = ref$IntRef;
        this.f128d = list;
        this.f129e = function1;
        this.f130f = pVar;
    }
}
