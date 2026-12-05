package in.swiggy.android.nux.loginsignup.phonenumber;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y2;
import androidx.compose.ui.text.input.y;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.nux.onboarding.e0;
import in.swiggy.android.nux.onboarding.x;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.b0;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends i {
    public final ObservableBoolean A1;
    public final q0 A2;
    public final q0 B2;
    public final in.swiggy.android.tejas.feature.otprequest.usecase.c C0;
    public final ObservableBoolean C1;
    public final ObservableField T1;
    public final ObservableBoolean U1;
    public final ObservableBoolean V1;
    public final ObservableFloat W1;
    public boolean X1;
    public int Y1;
    public float Z1;
    public final ObservableField a2;
    public final ObservableField b2;
    public final in.swiggy.android.tejas.feature.otprequest.usecase.d c1;
    public final ObservableField c2;
    public final ObservableField d2;
    public final in.swiggy.android.differentialapps.b e1;
    public final ObservableField e2;
    public final ObservableField f2;
    public final ObservableBoolean g1;
    public final ObservableField g2;
    public final Lazy h2;
    public final ObservableField i2;
    public final ObservableField j2;
    public final ObservableInt k2;
    public final ObservableField l2;
    public final Lazy m2;
    public Map n2;
    public List o2;
    public final int p1;
    public final ObservableArrayList p2;
    public String q2;
    public Integer r2;
    public final h1 s2;
    public final y2 t2;
    public boolean u2;
    public boolean v2;
    public boolean w2;
    public final ObservableBoolean x1;
    public final h1 x2;
    public final ObservableBoolean y1;
    public final y2 y2;
    public final ObservableBoolean z2;

    public k(in.swiggy.android.tejas.apiServices.f fVar, in.swiggy.android.nux.loginsignup.analytics.loginsingup.a aVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.tejas.feature.otprequest.usecase.c cVar, in.swiggy.android.tejas.feature.otprequest.usecase.d dVar, in.swiggy.android.differentialapps.b bVar, in.swiggy.android.commons.utils.a aVar2, dagger.a aVar3) {
        super(fVar, aVar, kVar, aVar2, bVar, aVar3);
        this.C0 = cVar;
        this.c1 = dVar;
        this.e1 = bVar;
        this.g1 = new ObservableBoolean(false);
        this.p1 = ((in.swiggy.android.differentialapps.c) bVar).a().f41488a;
        this.x1 = new ObservableBoolean(false);
        this.y1 = new ObservableBoolean(false);
        this.A1 = new ObservableBoolean(false);
        this.C1 = new ObservableBoolean(false);
        this.T1 = new ObservableField();
        this.U1 = new ObservableBoolean(false);
        this.V1 = new ObservableBoolean(false);
        this.W1 = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.a2 = new ObservableField(0);
        this.b2 = new ObservableField(0);
        Boolean bool = Boolean.FALSE;
        this.c2 = new ObservableField(bool);
        this.d2 = new ObservableField(0);
        this.e2 = new ObservableField(bool);
        this.f2 = new ObservableField(new b(2, ((in.swiggy.android.differentialapps.c) bVar).a().f41489c, ((in.swiggy.android.differentialapps.c) bVar).a().b, false));
        this.g2 = new ObservableField(Float.valueOf(1.0f));
        this.h2 = LazyKt.lazy(new androidx.compose.animation.core.d(17, kVar, this));
        this.i2 = new ObservableField(Integer.valueOf(X3()));
        this.j2 = new ObservableField();
        this.k2 = new ObservableInt(0);
        this.l2 = new ObservableField(in.swiggy.android.apputils.c.k(13, ((in.swiggy.android.dependencyconfig.d) aVar2).a(), null));
        this.m2 = LazyKt.lazy(new e(aVar3, 2));
        this.n2 = p0.c();
        this.o2 = EmptyList.f87280a;
        this.p2 = new ObservableArrayList();
        this.q2 = "India";
        this.r2 = 91;
        h1 h1VarP = t.p(new y(4, "+91", com.facebook.appevents.j.e(3, 3)));
        this.s2 = h1VarP;
        this.t2 = h1VarP;
        this.v2 = true;
        this.w2 = true;
        h1 h1VarP2 = t.p("🇮🇳");
        this.x2 = h1VarP2;
        this.y2 = h1VarP2;
        this.z2 = new ObservableBoolean(false);
        q0 q0VarA = kotlinx.coroutines.flow.i.a(bool);
        this.A2 = q0VarA;
        this.B2 = q0VarA;
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void K3(int i2, int i3, Intent intent) {
        if (i2 == 151 && i3 == -1) {
            boolean zK = ((in.swiggy.android.commons.utils.contextservice.b) R3()).K();
            MutableLiveData mutableLiveData = this.R;
            if (zK) {
                this.e1.getClass();
                mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(x.f60997a));
            } else {
                this.f60785d.getClass();
                mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.nux.onboarding.o(false, in.swiggy.android.nux.f.phoneNumberFragmentV3, in.swiggy.android.nux.f.action_phoneNumberFragmentV3_to_notificationPermission)));
            }
        }
    }

    public ImageView.ScaleType V3() {
        return ImageView.ScaleType.FIT_XY;
    }

    public final void W3(String str) {
        ObservableArrayList observableArrayList = this.p2;
        observableArrayList.clear();
        Integer intOrNull = StringsKt.toIntOrNull(str);
        ObservableBoolean observableBoolean = this.H;
        boolean z = false;
        if (intOrNull != null) {
            ArrayList arrayList = new ArrayList();
            boolean z2 = false;
            for (in.swiggy.android.nux.onboarding.a aVar : this.o2) {
                String strValueOf = String.valueOf(aVar.f60867a.f60874a);
                z2 = z2 || Intrinsics.e(strValueOf, str);
                if (kotlin.text.x.x(strValueOf, str, false)) {
                    arrayList.add(aVar);
                }
            }
            this.w2 = z2;
            if (observableBoolean.b && z2) {
                z = true;
            }
            a4(z);
            observableArrayList.addAll(arrayList);
        } else if (StringsKt.T(str)) {
            this.w2 = false;
            boolean z3 = observableBoolean.b;
            a4(false);
            observableArrayList.addAll(this.o2);
        }
        this.z2.f(!observableArrayList.isEmpty());
    }

    public int X3() {
        int i2 = in.swiggy.android.dls.f.colorPrimary;
        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) this.f60788g;
        int iD = in.swiggy.android.apputils.c.d(dVar.a(), 5);
        in.swiggy.android.mvvm.services.k kVar = this.f60787f;
        int iT = kVar.t(i2, iD);
        int iA = com.bumptech.glide.d.Z(dVar.a()) ? kVar.a(in.swiggy.dls.componentkit.d.dls_ck_dineout_default) : kVar.a(in.swiggy.dls.componentkit.d.dls_ck_primary);
        AppType appTypeA = dVar.a();
        appTypeA.getClass();
        return (com.bumptech.glide.d.c0(appTypeA) || com.bumptech.glide.d.g0(appTypeA) || com.bumptech.glide.d.h0(appTypeA)) ? iT : iA;
    }

    public final int Y3() {
        Object next;
        Iterator it = this.n2.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            int i2 = ((in.swiggy.android.nux.onboarding.d) next).f60874a;
            Integer num = this.r2;
            if (num != null && i2 == num.intValue()) {
                break;
            }
        }
        in.swiggy.android.nux.onboarding.d dVar = (in.swiggy.android.nux.onboarding.d) next;
        if (dVar != null) {
            return dVar.f60875c;
        }
        return 10;
    }

    public Drawable Z3() {
        return this.f60787f.f(in.swiggy.android.nux.e.skip_btn_bg);
    }

    public final void a4(boolean z) {
        this.U1.f(z);
        this.j2.f(new in.swiggy.android.dls.button.a(!z ? in.swiggy.android.commonsui.ui.g.dimen_0dp : in.swiggy.android.commonsui.ui.g.dimen_1_5dp, TextColor.TEXT_COLOR_BUTTON_PRIMARY));
        this.T1.f(new in.swiggy.android.dls.button.c(ButtonType.Primary, "Continue", null, null, z, null, 224));
    }

    public final void b4(y yVar, String str) {
        String str2;
        String str3;
        yVar.getClass();
        String str4 = yVar.f8540a.b;
        w2 w2Var = (w2) this.t2;
        String str5 = ((y) w2Var.getValue()).f8540a.b;
        String strConcat = StringsKt.T(str4) ? "+" : str4.charAt(0) != '+' ? "+".concat(str4) : str4;
        if (strConcat.length() > 4) {
            strConcat = strConcat.substring(0, 4);
        }
        String strI0 = StringsKt.i0('+', strConcat, strConcat);
        Integer intOrNull = StringsKt.toIntOrNull(strI0);
        this.r2 = intOrNull;
        in.swiggy.android.logincommon.viewmodels.d dVar = this.T;
        if (dVar != null) {
            dVar.f55598d = intOrNull;
        }
        if (!str4.equals(str5) && str == null) {
            this.u2 = true;
        }
        if (this.v2 && str4.equals(str5)) {
            this.v2 = false;
        } else {
            y yVar2 = (y) w2Var.getValue();
            int length = strConcat.length();
            ((w2) this.s2).setValue(y.b(yVar2, strConcat, com.facebook.appevents.j.e(length, length), 4));
            W3(strI0);
        }
        h1 h1Var = this.x2;
        if (str != null) {
            ((w2) h1Var).setValue(com.facebook.appevents.j.u(str));
            in.swiggy.android.nux.onboarding.d dVar2 = (in.swiggy.android.nux.onboarding.d) this.n2.get(str);
            if (dVar2 == null || (str3 = dVar2.b) == null) {
                return;
            }
            this.q2 = str3;
            return;
        }
        if (!StringsKt.T(strI0)) {
            Map map = this.n2;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (Intrinsics.e(String.valueOf(((in.swiggy.android.nux.onboarding.d) entry.getValue()).f60874a), strI0)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            strI0 = (String) CollectionsKt.V(linkedHashMap.keySet());
            if (strI0 == null) {
                strI0 = "XX";
            }
        }
        ((w2) h1Var).setValue(com.facebook.appevents.j.u(strI0));
        in.swiggy.android.nux.onboarding.d dVar3 = (in.swiggy.android.nux.onboarding.d) this.n2.get(strI0);
        if (dVar3 == null || (str2 = dVar3.b) == null) {
            return;
        }
        this.q2 = str2;
    }

    public final boolean c4(String str) {
        str.getClass();
        String strC = e0.c(Y3(), str);
        if (strC.length() != 0 && (!Character.isDigit(b0.G(strC)) || strC.length() > Y3())) {
            return false;
        }
        this.C.f(strC);
        this.D.f("");
        return true;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        boolean zEquals;
        Bundle bundle;
        char c2 = 1;
        l lVar = new l(this, 1 == true ? 1 : 0);
        d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        z zVar = in.swiggy.android.commons.utils.f.b().getDefault();
        PhoneNumberFragmentViewModelV3$loadAllCountryCodes$1 phoneNumberFragmentViewModelV3$loadAllCountryCodes$1 = new PhoneNumberFragmentViewModelV3$loadAllCountryCodes$1(this, lVar, null);
        int i2 = 2;
        kotlinx.coroutines.n.w(viewModelScope, zVar, null, phoneNumberFragmentViewModelV3$loadAllCountryCodes$1, 2);
        int i3 = 0;
        a4(false);
        this.H.z(new h(this, 3));
        in.swiggy.android.mvvm.services.k kVar = this.f60787f;
        kVar.getClass();
        in.swiggy.android.commons.utils.a aVar = this.f60788g;
        aVar.getClass();
        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) aVar;
        com.bumptech.glide.d.h0(dVar.a());
        this.k2.f(com.bumptech.glide.d.h0(dVar.a()) ? kVar.a(in.swiggy.android.dls.g.chalkAlpha92) : IconColor.TEXT_COLOR_HIGHEST_EMPHASIS.getColorAttr());
        in.swiggy.android.differentialapps.b bVar = this.e1;
        bVar.getClass();
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new PhoneNumberFragmentViewModelV3$setupViewModel$$inlined$delayOnUiThread$default$1(null, this), 2);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new PhoneNumberFragmentViewModelV3$setupViewModel$$inlined$delayOnUiThread$default$2(null, this), 2);
        in.swiggy.android.commons.utils.l lVar2 = new in.swiggy.android.commons.utils.l(in.swiggy.android.nux.onboarding.f.f60878a);
        MutableLiveData mutableLiveData = this.R;
        mutableLiveData.setValue(lVar2);
        this.O = true;
        SharedPreferences sharedPreferences = this.n;
        if (sharedPreferences == null) {
            Intrinsics.l("mSharedPreferences");
            throw null;
        }
        if (sharedPreferences.getBoolean("nuxLocationSetupInProgress", false)) {
            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.nux.onboarding.n(4, false, false)));
            return;
        }
        Bundle bundle2 = this.f57508a;
        if (bundle2 == null || !bundle2.containsKey("skip_login_visibility") || (bundle = this.f57508a) == null || bundle.getBoolean("skip_login_visibility")) {
            in.swiggy.android.repositories.interfaces.b bVar2 = this.o;
            if (bVar2 == null) {
                Intrinsics.l("xpExperimentContext");
                throw null;
            }
            zEquals = ((in.swiggy.android.repositories.saveablecontexts.h) bVar2).b("skip_button_visibility", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true");
        } else {
            zEquals = false;
        }
        ObservableBoolean observableBoolean = this.N;
        observableBoolean.f(zEquals);
        if (zEquals) {
            in.swiggy.android.analytics.gtm.c cVarT = S3().t("onboarding-screen", "impression-skip", "-", 9999);
            cVarT.getClass();
            S3().a(cVarT);
        }
        boolean zT3 = T3();
        this.M.f(zT3);
        if (!zT3) {
            in.swiggy.android.nux.loginsignup.analytics.loginsingup.a aVar2 = this.f60786e;
            in.swiggy.android.analytics.interfaces.a aVar3 = aVar2.b;
            aVar3.a(aVar3.q(aVar2.f60645a, "impression-login", "-", "-", "-"));
            w.e("LoginSignupAnalyticsHan", "sendLoginButtonImpression: screenName: " + aVar2.f60645a + ", objectName: impression-login, objectValue: -, pos: -, context: -");
        }
        in.swiggy.android.repositories.interfaces.b bVar3 = this.o;
        if (bVar3 == null) {
            Intrinsics.l("xpExperimentContext");
            throw null;
        }
        this.p0.f(!com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) bVar3).b("land_on_phone_number_screen", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false));
        in.swiggy.android.commoninterfaces.l lVar3 = this.Y;
        if (lVar3 == null) {
            Intrinsics.l("webConstants");
            throw null;
        }
        this.T = new in.swiggy.android.logincommon.viewmodels.d(lVar3, this.O ? this.Q : this.P, this.f60787f, this.f60788g, ((Boolean) this.c0.getF87262a()).booleanValue(), new d(this, 2), 16);
        this.G.c(new in.swiggy.android.commons.validation.c(kVar.getString(in.swiggy.android.nux_kit.c.get_otp)));
        this.I.f(kVar.getString(in.swiggy.android.nux_kit.c.get_otp));
        this.C.z(new h(this, i3));
        h hVar = new h(this, c2 == true ? 1 : 0);
        ObservableField observableField = this.D;
        observableField.z(hVar);
        this.J.z(new h(this, i2));
        if (com.facebook.appevents.j.C(Boolean.valueOf(this.V)) && this.O) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new PhoneNumberFragmentViewModel$setUpViewModel$$inlined$delayOnUiThread$default$1(null, this), 2);
        } else if (!com.facebook.appevents.j.C(Boolean.valueOf(this.V)) || this.O) {
            this.L.f(Boolean.TRUE);
        } else {
            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.nux.onboarding.z.f60998a));
            this.V = true;
        }
        in.swiggy.android.commons.validation.d dVar2 = new in.swiggy.android.commons.validation.d();
        dVar2.c(new j(this));
        this.G = dVar2;
        observableField.f("");
        this.E.f(false);
        this.x1.f(false);
        ObservableBoolean observableBoolean2 = this.V1;
        observableBoolean2.f(false);
        this.e2.f(Boolean.FALSE);
        this.Y1 = ((in.swiggy.android.commons.utils.contextservice.b) R3()).b.c();
        this.Z1 = ((in.swiggy.android.commons.utils.contextservice.b) R3()).b.c() / ((in.swiggy.android.commons.utils.contextservice.b) R3()).t();
        if (this.X1) {
            this.W1.f(observableBoolean.b ? 1.0f : 0.0f);
            this.g2.f(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
            this.f2.f(new b(0, ((in.swiggy.android.differentialapps.c) bVar).a().f41489c, ((in.swiggy.android.differentialapps.c) bVar).a().b, this.Z1 < 805.0f));
        }
        int i4 = this.Y1;
        float f2 = this.Z1;
        Object obj = this.f60790i.get();
        obj.getClass();
        com.facebook.appevents.internal.e.H(i4, this.a2, this.b2, null, this.d2, this.f60787f, f2, this.f60788g, (IFeatureFlags) obj, this.e1);
        observableBoolean2.f(observableBoolean.b);
    }
}
