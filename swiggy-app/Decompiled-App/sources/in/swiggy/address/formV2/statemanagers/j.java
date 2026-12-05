package in.swiggy.address.formV2.statemanagers;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.address.formV2.statemanagers.common.UpdateSource;
import in.swiggy.address.formV2.statemanagers.common.x;
import in.swiggy.address.formV2.statemanagers.common.y;
import in.swiggy.android.addresskit.models.AddressFormConfig;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.s;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes.dex */
public final class j extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Address f28037a;
    public final p0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f28038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.dataencryption.userdetails.g f28039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f28040e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s f28041f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.address.formV2.analytics.b f28042g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final IFeatureFlags f28043h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f28044i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final q0 f28045j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q0 f28046k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final q0 f28047l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q0 f28048m;
    public final q0 n;
    public final i o;
    public u1 p;

    public j(Address address, p0 p0Var, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.dataencryption.userdetails.g gVar, in.swiggy.android.repositories.interfaces.a aVar, s sVar, in.swiggy.address.formV2.analytics.b bVar2, IFeatureFlags iFeatureFlags) {
        address.getClass();
        this.f28037a = address;
        this.b = p0Var;
        this.f28038c = bVar;
        this.f28039d = gVar;
        this.f28040e = aVar;
        this.f28041f = sVar;
        this.f28042g = bVar2;
        this.f28043h = iFeatureFlags;
        this.f28044i = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(this, 18));
        q0 q0VarA = kotlinx.coroutines.flow.i.a("");
        this.f28045j = q0VarA;
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(new in.swiggy.address.formV2.statemanagers.common.a(40, 477, null, "Receiver name *"));
        this.f28046k = q0VarA2;
        q0 q0VarA3 = kotlinx.coroutines.flow.i.a(new in.swiggy.address.formV2.statemanagers.common.a(10, 221, null, "Receiver’s number *"));
        this.f28047l = q0VarA3;
        Boolean bool = Boolean.FALSE;
        q0 q0VarA4 = kotlinx.coroutines.flow.i.a(bool);
        this.f28048m = q0VarA4;
        q0 q0VarA5 = kotlinx.coroutines.flow.i.a(bool);
        q0 q0VarA6 = kotlinx.coroutines.flow.i.a(bool);
        this.n = q0VarA6;
        this.o = new i(q0VarA, kotlinx.coroutines.flow.i.d(q0VarA2), kotlinx.coroutines.flow.i.d(q0VarA3), kotlinx.coroutines.flow.i.d(q0VarA4), kotlinx.coroutines.flow.i.d(q0VarA5), kotlinx.coroutines.flow.i.d(q0VarA6), kotlinx.coroutines.flow.m.c(q0VarA2, q0VarA3, new ReceiverDetailsStateManager$_isValidState$1()));
    }

    public static com.facebook.appevents.ml.g M3(String str) {
        String str2;
        if (str.length() != 0 && str.length() <= 40 && com.google.android.play.core.splitinstall.l.B(str) && in.swiggy.address.formV2.utils.a.a(str)) {
            return y.f27998a;
        }
        if (str.length() == 0) {
            str2 = "This field is mandatory";
        } else if (str.length() > 40) {
            str2 = "Receiver name cannot exceed 40 characters";
        } else {
            str2 = (com.google.android.play.core.splitinstall.l.B(str) && in.swiggy.address.formV2.utils.a.a(str)) ? "Invalid name" : "Only alphabets and - ' are allowed";
        }
        return new x(str2);
    }

    public static com.facebook.appevents.ml.g N3(String str) {
        String str2;
        if (str.length() != 0 && com.facebook.appevents.ml.g.F(str)) {
            return y.f27998a;
        }
        if (str.length() == 0) {
            str2 = "This field is mandatory";
        } else {
            com.facebook.appevents.ml.g.F(str);
            str2 = "Please enter a valid 10 digit phone number.";
        }
        return new x(str2);
    }

    public final String J3() {
        return ((in.swiggy.address.formV2.statemanagers.common.a) this.f28047l.getValue()).b();
    }

    public final void K3() {
        boolean zD0;
        if (((AddressFormConfig) this.b.getValue()).isMovieBeamFlow()) {
            zD0 = false;
        } else {
            zD0 = b0.d0(this.f28038c, this.f28037a, ((Number) this.f28044i.getF87262a()).intValue());
        }
        Boolean boolValueOf = Boolean.valueOf(zD0);
        q0 q0Var = this.f28048m;
        q0Var.getClass();
        q0Var.l(null, boolValueOf);
        in.swiggy.android.dataencryption.userdetails.g gVar = this.f28039d;
        String strE = gVar.e();
        String strF = gVar.f();
        q0 q0Var2 = this.f28047l;
        q0 q0Var3 = this.f28046k;
        if (zD0) {
            in.swiggy.address.formV2.statemanagers.common.a aVar = (in.swiggy.address.formV2.statemanagers.common.a) q0Var3.getValue();
            UpdateSource updateSource = UpdateSource.AUTO_POPULATION;
            in.swiggy.address.formV2.statemanagers.common.a aVarA = in.swiggy.address.formV2.statemanagers.common.a.a(aVar, "", null, false, false, updateSource, null, null, 446);
            q0Var3.getClass();
            q0Var3.l(null, aVarA);
            in.swiggy.address.formV2.statemanagers.common.a aVarA2 = in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue(), "", null, false, false, updateSource, null, null, 446);
            q0Var2.getClass();
            q0Var2.l(null, aVarA2);
            return;
        }
        in.swiggy.address.formV2.statemanagers.common.a aVar2 = (in.swiggy.address.formV2.statemanagers.common.a) q0Var3.getValue();
        UpdateSource updateSource2 = UpdateSource.AUTO_POPULATION;
        in.swiggy.address.formV2.statemanagers.common.a aVarA3 = in.swiggy.address.formV2.statemanagers.common.a.a(aVar2, strE, null, false, false, updateSource2, null, null, 446);
        q0Var3.getClass();
        q0Var3.l(null, aVarA3);
        in.swiggy.address.formV2.statemanagers.common.a aVarA4 = in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue(), strF, null, false, false, updateSource2, null, null, 446);
        q0Var2.getClass();
        q0Var2.l(null, aVarA4);
    }

    public final void L3() {
        q0 q0Var = this.f28048m;
        boolean zBooleanValue = ((Boolean) q0Var.getValue()).booleanValue();
        in.swiggy.address.formV2.analytics.b.h(this.f28042g);
        com.airbnb.lottie.compose.a.B(!((Boolean) q0Var.getValue()).booleanValue(), q0Var, null);
        in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) this.f28040e;
        boolean zS = fVar.S();
        in.swiggy.android.dataencryption.userdetails.g gVar = this.f28039d;
        String strE = gVar.e();
        String strF = gVar.f();
        String strZ = fVar.z();
        if (strZ == null) {
            strZ = "";
        }
        if (zS) {
            strF = strZ;
        }
        q0 q0Var2 = this.f28045j;
        q0Var2.getClass();
        q0Var2.l(null, strE + ", " + strF);
        u1 u1Var = this.p;
        if (u1Var != null) {
            u1Var.e(null);
        }
        if (zBooleanValue) {
            this.p = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new ReceiverDetailsStateManager$onCheckBoxClick$1(this, null), 3);
            return;
        }
        q0 q0Var3 = this.f28046k;
        in.swiggy.address.formV2.statemanagers.common.a aVar = (in.swiggy.address.formV2.statemanagers.common.a) q0Var3.getValue();
        UpdateSource updateSource = UpdateSource.AUTO_POPULATION;
        y yVar = y.f27998a;
        q0Var3.l(null, in.swiggy.address.formV2.statemanagers.common.a.a(aVar, "", null, false, false, updateSource, yVar, null, 318));
        q0 q0Var4 = this.f28047l;
        q0Var4.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var4.getValue(), "", null, false, false, updateSource, yVar, null, 318));
    }
}
