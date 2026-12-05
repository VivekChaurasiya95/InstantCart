package in.swiggy.android.referral;

import android.R;
import android.content.ActivityNotFoundException;
import android.content.SharedPreferences;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.runtime.y2;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.lifecycle.ViewModelKt;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62612a;
    public final /* synthetic */ ReferralActivity b;

    public /* synthetic */ j(ReferralActivity referralActivity, int i2) {
        this.f62612a = i2;
        this.b = referralActivity;
    }

    /* JADX WARN: Code duplicated, block: B:81:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:83:0x01fd  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        in.swiggy.android.composer.feature.referral.data.b bVar;
        String str;
        com.facebook.appevents.cloudbridge.c m2Var;
        int i2 = this.f62612a;
        Object obj3 = null;
        ReferralActivity referralActivity = this.b;
        switch (i2) {
            case 0:
                String str2 = (String) obj;
                h1 h1Var = (h1) obj2;
                int i3 = ReferralActivity.I;
                str2.getClass();
                h1Var.getClass();
                a0 a0VarC0 = referralActivity.C0();
                String string = referralActivity.getResources().getString(g.renew_api_error_msg);
                string.getClass();
                h1Var.setValue(Boolean.TRUE);
                kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.q(new kotlinx.coroutines.flow.n(a0VarC0.f62571e.b(str2), new ReferralViewModel$makeRenewCall$1(h1Var, null), 1), new ReferralViewModel$makeRenewCall$2(h1Var, a0VarC0, str2, string, null), 3), ViewModelKt.getViewModelScope(a0VarC0));
                return Unit.f87273a;
            case 1:
                String str3 = (String) obj;
                String str4 = (String) obj2;
                int i4 = ReferralActivity.I;
                str3.getClass();
                str4.getClass();
                SharedPreferences sharedPreferences = referralActivity.p;
                if (sharedPreferences == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                androidx.camera.core.c.E(sharedPreferences, str3);
                try {
                    referralActivity.startActivity(androidx.camera.core.c.t(str4, str3));
                    break;
                } catch (ActivityNotFoundException unused) {
                    referralActivity.D0(str4);
                }
                a0 a0VarC1 = referralActivity.C0();
                for (Object obj4 : a0VarC1.b.f62637d) {
                    if (((in.swiggy.android.composer.feature.referral.data.b) obj4).b.equals(str3)) {
                        obj3 = obj4;
                        bVar = (in.swiggy.android.composer.feature.referral.data.b) obj3;
                        if (bVar != null) {
                            str = bVar.f38147d;
                            if (str == null) {
                                str = "";
                            }
                            a0VarC1.f62568a.d(str, bVar.f38145a, a0VarC1.T3());
                        }
                        return Unit.f87273a;
                    }
                }
                bVar = (in.swiggy.android.composer.feature.referral.data.b) obj3;
                if (bVar != null) {
                    str = bVar.f38147d;
                    if (str == null) {
                        str = "";
                    }
                    a0VarC1.f62568a.d(str, bVar.f38145a, a0VarC1.T3());
                }
                return Unit.f87273a;
            case 2:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i5 = ReferralActivity.I;
                int i6 = 2;
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    View viewFindViewById = referralActivity.findViewById(R.id.content);
                    viewFindViewById.getClass();
                    ViewGroup viewGroup = (ViewGroup) ((ViewGroup) viewFindViewById).getChildAt(0);
                    if (viewGroup != null) {
                        viewGroup.setFilterTouchesWhenObscured(true);
                    }
                    y2 y2VarN = coil3.network.g.N(referralActivity.C0().t, i0Var);
                    in.swiggy.android.referral.landing.b bVar2 = referralActivity.t;
                    if (bVar2 == null) {
                        Intrinsics.l("referralLandingScreenProvider");
                        throw null;
                    }
                    Integer num = (Integer) referralActivity.u.getF87262a();
                    num.getClass();
                    int iIntValue2 = num.intValue();
                    h1 h1Var2 = referralActivity.C0().u;
                    Function1 function1 = referralActivity.z;
                    Function1 function2 = referralActivity.C;
                    Function1 function3 = referralActivity.D;
                    Function2 function4 = referralActivity.E;
                    Function0 function0 = referralActivity.F;
                    boolean zI = i0Var.i(referralActivity);
                    Object objU = i0Var.U();
                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (zI || objU == w0Var) {
                        objU = new h(referralActivity, i6);
                        i0Var.t0(objU);
                    }
                    Function0 function5 = (Function0) objU;
                    Function1 function6 = referralActivity.B;
                    Function0 function7 = referralActivity.G;
                    Function2 function8 = referralActivity.H;
                    h hVar = referralActivity.A;
                    Function2 function9 = referralActivity.y;
                    boolean zI2 = i0Var.i(referralActivity);
                    Object objU2 = i0Var.U();
                    if (zI2 || objU2 == w0Var) {
                        objU2 = new i(referralActivity, 1);
                        i0Var.t0(objU2);
                    }
                    Function1 function10 = (Function1) objU2;
                    boolean zI3 = i0Var.i(referralActivity);
                    Object objU3 = i0Var.U();
                    if (zI3 || objU3 == w0Var) {
                        objU3 = new h(referralActivity, 3);
                        i0Var.t0(objU3);
                    }
                    Function0 function11 = (Function0) objU3;
                    boolean zI4 = i0Var.i(referralActivity);
                    Object objU4 = i0Var.U();
                    if (zI4 || objU4 == w0Var) {
                        objU4 = new h(referralActivity, 4);
                        i0Var.t0(objU4);
                    }
                    bVar2.a(y2VarN, iIntValue2, h1Var2, function1, function2, function3, function4, function0, function5, function6, function7, function8, hVar, function9, function10, function11, (Function0) objU4, i0Var, 0);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 3:
                ContactPermissionState contactPermissionState = (ContactPermissionState) obj;
                List list = (List) obj2;
                int i7 = ReferralActivity.I;
                contactPermissionState.getClass();
                int size = list != null ? list.size() / 50 : 0;
                referralActivity.C0().v = contactPermissionState;
                d.l1(referralActivity.C0(), list, size, EmptyList.f87280a);
                a0.v4(referralActivity.C0(), true ^ referralActivity.x, 3);
                if (referralActivity.x) {
                    ((w2) referralActivity.C0().u).setValue(Boolean.TRUE);
                    referralActivity.C0().t4(contactPermissionState.getType());
                }
                return Unit.f87273a;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                int i8 = ReferralActivity.I;
                Window window = referralActivity.getWindow();
                View decorView = window != null ? window.getDecorView() : null;
                if (window != null && decorView != null) {
                    androidx.appcompat.app.v vVar = new androidx.appcompat.app.v(decorView);
                    int i9 = Build.VERSION.SDK_INT;
                    if (i9 >= 35) {
                        m2Var = new o2(window, vVar);
                    } else if (i9 >= 30) {
                        m2Var = new n2(window, vVar);
                    } else {
                        m2Var = i9 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
                    }
                    m2Var.B();
                    m2Var.Z(zBooleanValue);
                }
                if (zBooleanValue2) {
                    referralActivity.C0().q = zBooleanValue;
                }
                return Unit.f87273a;
        }
    }
}
