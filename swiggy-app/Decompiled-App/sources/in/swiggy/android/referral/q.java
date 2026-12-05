package in.swiggy.android.referral;

import android.R;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w0;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.composer.feature.referral.data.e1;
import in.swiggy.android.composer.feature.referral.data.y0;
import in.swiggy.android.composer.feature.referral.data.z0;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class q implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62644a;
    public final /* synthetic */ ReferralSearchActivity b;

    public /* synthetic */ q(ReferralSearchActivity referralSearchActivity, int i2) {
        this.f62644a = i2;
        this.b = referralSearchActivity;
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0198  */
    /* JADX WARN: Code duplicated, block: B:62:0x019d  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        in.swiggy.android.composer.feature.referral.data.b bVar;
        List list;
        int i2 = this.f62644a;
        ReferralSearchActivity referralSearchActivity = this.b;
        Object obj3 = null;
        switch (i2) {
            case 0:
                String str = (String) obj;
                h1 h1Var = (h1) obj2;
                int i3 = ReferralSearchActivity.A;
                str.getClass();
                h1Var.getClass();
                c0 c0VarC0 = referralSearchActivity.C0();
                String string = referralSearchActivity.getResources().getString(g.renew_api_error_msg);
                string.getClass();
                h1Var.setValue(Boolean.TRUE);
                kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.q(new kotlinx.coroutines.flow.n(c0VarC0.f62590d.b(str), new ReferralSearchViewModel$makeRenewCall$1(h1Var, null), 1), new ReferralSearchViewModel$makeRenewCall$2(c0VarC0, str, string, h1Var, null), 3), ViewModelKt.getViewModelScope(c0VarC0));
                return Unit.f87273a;
            case 1:
                String str2 = (String) obj;
                String str3 = (String) obj2;
                int i4 = ReferralSearchActivity.A;
                str2.getClass();
                str3.getClass();
                SharedPreferences sharedPreferences = referralSearchActivity.f62526l;
                if (sharedPreferences == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                androidx.camera.core.c.E(sharedPreferences, str2);
                try {
                    referralSearchActivity.startActivity(androidx.camera.core.c.t(str3, str2));
                    break;
                } catch (ActivityNotFoundException unused) {
                    Resources resources = referralSearchActivity.getResources();
                    int i5 = g.referral_email_subject;
                    dagger.a aVar = referralSearchActivity.n;
                    if (aVar == null) {
                        Intrinsics.l("userDetailsUseCase");
                        throw null;
                    }
                    String string2 = resources.getString(i5, ((in.swiggy.android.dataencryption.userdetails.g) aVar.get()).e());
                    string2.getClass();
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.SEND");
                    intent.putExtra("android.intent.extra.TEXT", str3);
                    intent.putExtra("android.intent.extra.SUBJECT", string2);
                    intent.setType("text/plain");
                    Intent intentCreateChooser = Intent.createChooser(intent, "");
                    intentCreateChooser.getClass();
                    referralSearchActivity.startActivity(intentCreateChooser);
                }
                c0 c0VarC1 = referralSearchActivity.C0();
                for (Object obj4 : c0VarC1.b.f62637d) {
                    if (((in.swiggy.android.composer.feature.referral.data.b) obj4).b.equals(str2)) {
                        obj3 = obj4;
                        bVar = (in.swiggy.android.composer.feature.referral.data.b) obj3;
                        if (bVar != null) {
                            String str4 = bVar.f38147d;
                            c0VarC1.f62588a.d(str4 != null ? str4 : "", bVar.f38145a, c0VarC1.K3().f62667j);
                        }
                        return Unit.f87273a;
                    }
                }
                bVar = (in.swiggy.android.composer.feature.referral.data.b) obj3;
                if (bVar != null) {
                    String str5 = bVar.f38147d;
                    c0VarC1.f62588a.d(str5 != null ? str5 : "", bVar.f38145a, c0VarC1.K3().f62667j);
                }
                return Unit.f87273a;
            default:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i6 = ReferralSearchActivity.A;
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    View viewFindViewById = referralSearchActivity.findViewById(R.id.content);
                    viewFindViewById.getClass();
                    ViewGroup viewGroup = (ViewGroup) ((ViewGroup) viewFindViewById).getChildAt(0);
                    if (viewGroup != null) {
                        viewGroup.setFilterTouchesWhenObscured(true);
                    }
                    in.swiggy.android.referral.search.b bVar2 = referralSearchActivity.o;
                    if (bVar2 == null) {
                        Intrinsics.l("referralSearchScreenProvider");
                        throw null;
                    }
                    c0 c0VarC2 = referralSearchActivity.C0();
                    e1 e1Var = c0VarC2.K3().f62665h;
                    if (e1Var == null || (list = e1Var.f38210m) == null) {
                        list = EmptyList.f87280a;
                    }
                    c0VarC2.f62593g = list;
                    z0 z0Var = new z0(c0VarC2.K3().f62664g, c0VarC2.K3().f62665h);
                    in.swiggy.android.composer.feature.referral.data.w wVar = referralSearchActivity.C0().K3().f62666i;
                    c0 c0VarC3 = referralSearchActivity.C0();
                    e1 e1Var2 = c0VarC3.K3().f62664g;
                    String str6 = e1Var2 != null ? e1Var2.b : null;
                    e1 e1Var3 = c0VarC3.K3().f62665h;
                    y0 y0Var = new y0(str6, e1Var3 != null ? e1Var3.b : null);
                    Integer num = (Integer) referralSearchActivity.p.getF87262a();
                    num.getClass();
                    int iIntValue2 = num.intValue();
                    boolean z = referralSearchActivity.s;
                    r rVar = referralSearchActivity.u;
                    s sVar = referralSearchActivity.x;
                    q qVar = referralSearchActivity.t;
                    q qVar2 = referralSearchActivity.v;
                    r rVar2 = referralSearchActivity.w;
                    p pVar = referralSearchActivity.z;
                    s sVar2 = referralSearchActivity.y;
                    boolean zI = i0Var.i(referralSearchActivity);
                    Object objU = i0Var.U();
                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (zI || objU == w0Var) {
                        objU = new p(referralSearchActivity, 3);
                        i0Var.t0(objU);
                    }
                    Function0 function0 = (Function0) objU;
                    boolean zI2 = i0Var.i(referralSearchActivity);
                    Object objU2 = i0Var.U();
                    if (zI2 || objU2 == w0Var) {
                        objU2 = new p(referralSearchActivity, 1);
                        i0Var.t0(objU2);
                    }
                    bVar2.a(z0Var, wVar, y0Var, iIntValue2, z, rVar, sVar, qVar, qVar2, rVar2, pVar, sVar2, function0, (Function0) objU2, i0Var, 72);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
        }
    }
}
