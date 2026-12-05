package in.swiggy.android.nux.loginsignup.phonenumber;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.ViewModelKt;
import com.facebook.internal.x;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class h extends androidx.databinding.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60784a;
    public final /* synthetic */ i b;

    public /* synthetic */ h(i iVar, int i2) {
        this.f60784a = i2;
        this.b = iVar;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, androidx.databinding.n nVar) throws JSONException {
        Object next;
        int i3 = this.f60784a;
        boolean z = false;
        i iVar = this.b;
        switch (i3) {
            case 0:
                nVar.getClass();
                ObservableField observableField = iVar.I;
                ObservableBoolean observableBoolean = iVar.H;
                ObservableField observableField2 = iVar.C;
                String str = (String) observableField2.b;
                if (Intrinsics.e(str, iVar.F)) {
                    return;
                }
                iVar.F = str;
                if (iVar.G.b(str)) {
                    iVar.D.f("");
                    observableBoolean.f(true);
                    if (iVar.T3()) {
                        in.swiggy.android.analytics.interfaces.a aVarS3 = iVar.S3();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.putOpt("mobile_number", observableField2.b);
                        in.swiggy.android.analytics.gtm.c cVarF = aVarS3.f(9999, "login", "impression-whatsapp-otp", "-", x.W(jSONObject));
                        cVarF.getClass();
                        iVar.S3().a(cVarF);
                    }
                    observableField.f(null);
                    in.swiggy.android.repositories.interfaces.b bVar = iVar.o;
                    if (bVar == null) {
                        Intrinsics.l("xpExperimentContext");
                        throw null;
                    }
                    if (((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("auto_submit_mobile_no", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true") && !iVar.X) {
                        z = true;
                    }
                    k kVar = (k) iVar;
                    Iterator it = kVar.n2.values().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            int i4 = ((in.swiggy.android.nux.onboarding.d) next).f60874a;
                            Integer num = kVar.r2;
                            if (num != null && i4 == num.intValue()) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    in.swiggy.android.nux.onboarding.d dVar = (in.swiggy.android.nux.onboarding.d) next;
                    if (dVar != null && dVar.f60876d == dVar.f60875c && (iVar.O || z)) {
                        iVar.X = true;
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(iVar), null, null, new PhoneNumberFragmentViewModel$autoSubmitPhoneNumberIfApplicable$1(iVar, 500L, null), 3);
                    }
                } else {
                    observableBoolean.f(false);
                    observableField.f(iVar.G.f32045a);
                }
                iVar.K.f(Boolean.TRUE);
                return;
            case 1:
                nVar.getClass();
                String str2 = (String) iVar.D.b;
                if (com.bumptech.glide.d.a0(str2)) {
                    return;
                }
                ((in.swiggy.android.commons.utils.contextservice.b) iVar.R3()).M(i.class, str2);
                return;
            case 2:
                nVar.getClass();
                String str3 = (String) iVar.J.b;
                if (com.bumptech.glide.d.a0(str3)) {
                    return;
                }
                ((in.swiggy.android.commons.utils.contextservice.b) iVar.R3()).M(i.class, str3);
                return;
            default:
                k kVar2 = (k) iVar;
                if (kVar2.H.b && kVar2.w2) {
                    z = true;
                }
                kVar2.a4(z);
                return;
        }
    }
}
