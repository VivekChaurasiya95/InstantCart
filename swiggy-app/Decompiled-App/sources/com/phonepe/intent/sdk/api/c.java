package com.phonepe.intent.sdk.api;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.h2;
import androidx.core.view.k2;
import androidx.core.view.x;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.h;
import androidx.databinding.z;
import androidx.fragment.app.l1;
import com.google.android.gms.maps.f;
import com.google.android.gms.tasks.e;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import in.juspay.hyperupi.UPIBridge;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.imagecard.ImageCard;
import in.swiggy.android.dls.utils.AsyncViewStub;
import in.swiggy.android.feature.featureFlags.v2.model.ConfigSource;
import in.swiggy.android.imCart.crouton.p002enum.Transition;
import in.swiggy.android.imPdp.views.IMPdpFragment;
import in.swiggy.android.nux.databinding.n;
import in.swiggy.android.nux.services.LoginSignupServices;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import in.swiggy.android.tejas.oldapi.network.responses.g0;
import in.swiggy.android.utils.k;
import in.swiggy.android.widget.rig.compose.q0;
import j$.time.chrono.ChronoZonedDateTime;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.u;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.filefilter.AgeFileFilter;
import org.apache.commons.io.filefilter.EmptyFileFilter;
import org.apache.commons.io.filefilter.HiddenFileFilter;
import org.apache.commons.io.filefilter.SizeFileFilter;
import org.apache.commons.io.function.IOBiConsumer;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOQuadFunction;
import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.io.function.IOTriConsumer;
import org.apache.commons.io.function.IOTriFunction;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements CheckPhonePeAvailabilityCallback, ShowPhonePeCallback, e, l1, androidx.asynclayoutinflater.view.e, f, in.swiggy.android.tejas.oldapi.d, x, in.swiggy.android.widget.instamart.item.kit.interfaces.b, IOSupplier, IOBiConsumer, IOQuadFunction, IOTriConsumer, IOTriFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25351a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25352c;

    public /* synthetic */ c(int i2, Object obj, Object obj2) {
        this.f25351a = i2;
        this.b = obj;
        this.f25352c = obj2;
    }

    @Override // org.apache.commons.io.function.IOBiConsumer
    public void accept(Object obj, Object obj2) throws IOException {
        ((IOBiConsumer) this.b).lambda$andThen$0((IOBiConsumer) this.f25352c, obj, obj2);
    }

    @Override // org.apache.commons.io.function.IOQuadFunction
    public Object apply(Object obj, Object obj2, Object obj3, Object obj4) {
        return ((IOQuadFunction) this.b).lambda$andThen$0((IOFunction) this.f25352c, obj, obj2, obj3, obj4);
    }

    @Override // androidx.asynclayoutinflater.view.e
    public void b(int i2, View view, ViewGroup viewGroup) {
        int i3 = this.f25351a;
        Integer numValueOf = null;
        Object obj = this.f25352c;
        Object obj2 = this.b;
        switch (i3) {
            case 5:
                view.getClass();
                ((in.swiggy.android.discovery.dynamicbottombar.a) obj2).c(view, null, (in.swiggy.android.feature.bottombar.a) obj);
                break;
            case 6:
                int i4 = ImageCard.f45167e;
                view.getClass();
                ((q0) obj2).invoke(view);
                ((ImageCard) obj).f45168a.f45000e.setVisibility(0);
                break;
            case 7:
                AsyncViewStub asyncViewStub = (AsyncViewStub) obj2;
                androidx.asynclayoutinflater.view.e eVar = (androidx.asynclayoutinflater.view.e) obj;
                int i5 = AsyncViewStub.f45328e;
                view.getClass();
                int i6 = asyncViewStub.b;
                if (i6 != -1) {
                    view.setId(i6);
                }
                if (viewGroup != null) {
                    int iIndexOfChild = viewGroup.indexOfChild(asyncViewStub);
                    viewGroup.removeViewInLayout(asyncViewStub);
                    numValueOf = Integer.valueOf(iIndexOfChild);
                }
                if (numValueOf != null) {
                    viewGroup.addView(view, numValueOf.intValue());
                    if ((view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) && (asyncViewStub.getLayoutParams() instanceof LinearLayout.LayoutParams)) {
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        layoutParams.getClass();
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        ViewGroup.LayoutParams layoutParams2 = asyncViewStub.getLayoutParams();
                        layoutParams2.getClass();
                        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
                        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(marginLayoutParams);
                        layoutParams4.setMargins(marginLayoutParams.leftMargin + layoutParams3.leftMargin, marginLayoutParams.topMargin + layoutParams3.topMargin, marginLayoutParams.rightMargin + layoutParams3.rightMargin, marginLayoutParams.bottomMargin + layoutParams3.bottomMargin);
                        view.setLayoutParams(layoutParams4);
                    }
                }
                asyncViewStub.f45331d = new WeakReference(view);
                if (eVar != null) {
                    eVar.b(i2, view, viewGroup);
                }
                break;
            default:
                IMPdpFragment iMPdpFragment = (IMPdpFragment) obj2;
                ViewGroup.LayoutParams layoutParams5 = (ViewGroup.LayoutParams) obj;
                in.swiggy.android.commonapp.navigator.a aVar = IMPdpFragment.g2;
                view.getClass();
                if (iMPdpFragment.getView() != null) {
                    view.setLayoutParams(layoutParams5);
                    int i7 = in.swiggy.android.commonapp_kit.databinding.b.D;
                    DataBinderMapperImpl dataBinderMapperImpl = h.f10124a;
                    in.swiggy.android.commonapp_kit.databinding.b bVar = (in.swiggy.android.commonapp_kit.databinding.b) z.e(in.swiggy.android.commonapp_kit.d.instamart_native_cart_crouton_layout, view, null);
                    bVar.Z(((in.swiggy.android.imPdp.viewmodels.h) iMPdpFragment.u1()).Y3());
                    bVar.a0(Boolean.TRUE);
                    bVar.J(iMPdpFragment.getViewLifecycleOwner());
                    iMPdpFragment.V1 = bVar;
                    View view2 = bVar.f10142e;
                    view2.getClass();
                    in.swiggy.android.feature.logout.a.c(view2);
                    in.swiggy.android.imPdp.viewmodels.h hVar = (in.swiggy.android.imPdp.viewmodels.h) iMPdpFragment.u1();
                    if (hVar.T) {
                        hVar.Y3().n.f(Transition.UP.ordinal());
                        hVar.Y3().n.b();
                        break;
                    }
                }
                break;
        }
    }

    @Override // androidx.fragment.app.l1
    public void c(Bundle bundle, String str) {
        String string;
        in.swiggy.android.commonapp.search.compose.result.veg.d dVar = (in.swiggy.android.commonapp.search.compose.result.veg.d) this.b;
        in.swiggy.android.commonapp.search.compose.result.veg.c cVar = (in.swiggy.android.commonapp.search.compose.result.veg.c) this.f25352c;
        str.getClass();
        bundle.getClass();
        if (dVar.f31717e == cVar && dVar.a() && (string = bundle.getString("veg_selection_deeplink")) != null) {
            cVar.f31712a.invoke(string);
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.interfaces.b
    public void cancel() {
        in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar = (in.swiggy.android.widget.instamart.item.kit.interfaces.c) this.b;
        Function0 function0 = (Function0) this.f25352c;
        synchronized (cVar) {
            if (cVar.f74431c == function0) {
                cVar.f74431c = null;
            }
        }
    }

    @Override // com.google.android.gms.maps.f
    public boolean f(com.google.android.gms.maps.model.e eVar) {
        in.swiggy.android.accounts.fragmentservices.impl.e eVar2 = (in.swiggy.android.accounts.fragmentservices.impl.e) this.b;
        in.swiggy.android.feature.address.smartNudges.latLngCorrection.h hVar = (in.swiggy.android.feature.address.smartNudges.latLngCorrection.h) this.f25352c;
        if (!eVar.equals((com.google.android.gms.maps.model.e) eVar2.f29599d)) {
            return false;
        }
        hVar.invoke();
        return true;
    }

    @Override // in.swiggy.android.tejas.oldapi.d
    public void g(Object obj) {
        SharedPreferences sharedPreferences = (SharedPreferences) this.b;
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = (in.swiggy.android.accounts.fragmentservices.impl.e) this.f25352c;
        in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) obj;
        if ((aVar != null ? (g0) aVar.getData() : null) != null) {
            g0 g0Var = (g0) aVar.getData();
            Map<String, String> map = g0Var != null ? g0Var.options : null;
            k.b(sharedPreferences, map);
            g0 g0Var2 = (g0) aVar.getData();
            k.a(sharedPreferences, g0Var2 != null ? g0Var2.messages : null);
            LinkedHashMap linkedHashMapC = ((in.swiggy.android.feature.featureFlags.v2.usecase.a) eVar.f29600e).c(aVar.getAppConfigList(), ConfigSource.SETTINGS);
            k.b(sharedPreferences, linkedHashMapC);
            sharedPreferences.edit().putLong("settings_api_call_time", System.currentTimeMillis()).apply();
        }
    }

    @Override // org.apache.commons.io.function.IOSupplier
    public Object get() {
        int i2 = this.f25351a;
        Object obj = this.f25352c;
        Object obj2 = this.b;
        switch (i2) {
            case 17:
                return FileUtils.lambda$isFileNewer$0((File) obj2, (ChronoZonedDateTime) obj);
            case 18:
                return ((AgeFileFilter) obj2).lambda$accept$0((Path) obj);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return ((EmptyFileFilter) obj2).lambda$accept$0((Path) obj);
            case 20:
                return ((HiddenFileFilter) obj2).lambda$accept$0((Path) obj);
            case 21:
                return ((SizeFileFilter) obj2).lambda$accept$0((Path) obj);
            case 22:
            default:
                return ((IOFunction) obj2).lambda$compose$8((Supplier) obj);
            case 23:
                return ((IOFunction) obj2).lambda$compose$7((IOSupplier) obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:83:0x018b  */
    @Override // androidx.core.view.x
    public k2 h(View view, k2 k2Var) {
        SwiggyLynxWebView swiggyLynxWebViewV1;
        int iA;
        Resources resources;
        DisplayMetrics displayMetrics;
        int i2 = this.f25351a;
        Object obj = this.f25352c;
        Object obj2 = this.b;
        switch (i2) {
            case 12:
                LoginSignupServices loginSignupServices = (LoginSignupServices) obj2;
                n nVar = (n) obj;
                view.getClass();
                h2 h2Var = k2Var.f9964a;
                loginSignupServices.u = h2Var.q(8);
                loginSignupServices.v = h2Var.g(8).f9753d;
                BottomSheetBehavior bottomSheetBehavior = loginSignupServices.q;
                int iA2 = bottomSheetBehavior != null ? bottomSheetBehavior.A() : 0;
                BottomSheetBehavior bottomSheetBehavior2 = loginSignupServices.q;
                Integer numValueOf = bottomSheetBehavior2 != null ? Integer.valueOf(bottomSheetBehavior2.F) : null;
                if (!loginSignupServices.u && loginSignupServices.M() == 1.8d) {
                    int iN = (int) (((double) loginSignupServices.N()) / loginSignupServices.M());
                    BottomSheetBehavior bottomSheetBehavior3 = loginSignupServices.q;
                    if (bottomSheetBehavior3 != null) {
                        bottomSheetBehavior3.I(iN);
                    }
                }
                BottomSheetBehavior bottomSheetBehavior4 = loginSignupServices.q;
                if (bottomSheetBehavior4 != null) {
                    bottomSheetBehavior4.E = !loginSignupServices.u;
                }
                if (!loginSignupServices.u) {
                    nVar.I.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                } else {
                    float f2 = iA2;
                    if (loginSignupServices.v <= f2 / 2.0f || numValueOf == null || numValueOf.intValue() != 4) {
                        nVar.I.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    } else if (loginSignupServices.M() != 1.8d) {
                        nVar.I.setTranslationY((-f2) / 2.0f);
                    } else {
                        int iN2 = (int) (((double) loginSignupServices.N()) / 1.35d);
                        BottomSheetBehavior bottomSheetBehavior5 = loginSignupServices.q;
                        if (bottomSheetBehavior5 != null) {
                            bottomSheetBehavior5.I(iN2);
                        }
                        nVar.I.setTranslationY((-iN2) / 2.0f);
                    }
                }
                break;
            case 13:
                LynxFragment lynxFragment = (LynxFragment) obj2;
                SwiggyLynxWebView swiggyLynxWebView = (SwiggyLynxWebView) obj;
                in.swiggy.android.swiggylynx.ui.fragment.h hVar = LynxFragment.Companion;
                view.getClass();
                h2 h2Var2 = k2Var.f9964a;
                if (lynxFragment.isVisible() && lynxFragment.isResumed() && (swiggyLynxWebViewV1 = lynxFragment.v1()) != null) {
                    Context context = swiggyLynxWebView.getContext();
                    float f3 = (context == null || (resources = context.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? 1.0f : displayMetrics.density;
                    androidx.core.graphics.c cVarG = h2Var2.g(8);
                    androidx.core.graphics.c cVarD = com.airbnb.lottie.compose.a.d(cVarG, h2Var2, 519);
                    if (Build.VERSION.SDK_INT <= 29) {
                        Context context2 = view.getContext();
                        context2.getClass();
                        iA = u.A(context2);
                    } else {
                        iA = (int) (cVarD.f9753d / f3);
                    }
                    float f4 = (cVarG.f9753d / f3) - iA;
                    String name = "LynxFragment";
                    if (f4 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        try {
                            swiggyLynxWebViewV1.evaluateJavascript("javascript: keyboardStateChanged(false, 0)", null);
                        } catch (Exception e2) {
                            if (LynxFragment.class.isAnonymousClass()) {
                                name = LynxFragment.class.getName();
                                if (name.length() > 23) {
                                    name = name.substring(name.length() - 23, name.length());
                                }
                            }
                            w.l(name, e2);
                        }
                    } else {
                        try {
                            swiggyLynxWebViewV1.evaluateJavascript("javascript: keyboardStateChanged(true, " + f4 + ")", null);
                        } catch (Exception e3) {
                            if (LynxFragment.class.isAnonymousClass()) {
                                name = LynxFragment.class.getName();
                                if (name.length() > 23) {
                                    name = name.substring(name.length() - 23, name.length());
                                }
                            }
                            w.l(name, e3);
                        }
                    }
                }
                break;
            case 14:
            default:
                view.getClass();
                ((in.swiggy.dls.common_component_kit.util.bindingadapters.b) obj2).invoke(view, k2Var, (in.swiggy.dls.common_component_kit.util.bindingadapters.a) obj);
                break;
            case 15:
                view.getClass();
                ((in.swiggy.dls.common_component_kit.util.bindingadapters.b) obj2).invoke(view, k2Var, (in.swiggy.dls.common_component_kit.util.bindingadapters.a) obj);
                break;
        }
        return k2Var;
        return k2Var;
    }

    @Override // com.google.android.gms.tasks.e
    public void onFailure(Exception exc) {
        String name;
        int i2 = this.f25351a;
        Object obj = this.f25352c;
        Object obj2 = this.b;
        switch (i2) {
            case 2:
                UPIBridge.getPhoneNumber$lambda$9((UPIBridge) obj2, (UPIBridge.PhoneNumberRetrievedCallback) obj, exc);
                break;
            default:
                in.swiggy.android.nux.onboarding.services.c cVar = (in.swiggy.android.nux.onboarding.services.c) obj;
                ((Function0) obj2).invoke();
                if (cVar.getClass().isAnonymousClass()) {
                    name = cVar.getClass().getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = cVar.getClass().getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                w.h(name, "SmsRetrieverClient startRetriever failed");
                break;
        }
    }

    @Override // com.phonepe.intent.sdk.api.ShowPhonePeCallback
    public void onResponse(boolean z) {
        PhonePe.irjuc((String) this.b, (UserValidityCallback) this.f25352c, z);
    }

    @Override // org.apache.commons.io.function.IOTriConsumer
    public void accept(Object obj, Object obj2, Object obj3) throws IOException {
        ((IOTriConsumer) this.b).lambda$andThen$0((IOTriConsumer) this.f25352c, obj, obj2, obj3);
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public Object apply(Object obj, Object obj2, Object obj3) {
        return ((IOTriFunction) this.b).lambda$andThen$0((IOFunction) this.f25352c, obj, obj2, obj3);
    }

    @Override // com.phonepe.intent.sdk.api.CheckPhonePeAvailabilityCallback
    public void onResponse(boolean z, String str) {
        PhonePe.irjuc((AvailabilityCheckRequest) this.b, (CheckPhonePeAvailabilityCallback) this.f25352c, z, str);
    }
}
