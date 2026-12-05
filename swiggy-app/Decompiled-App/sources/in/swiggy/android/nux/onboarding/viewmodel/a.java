package in.swiggy.android.nux.onboarding.viewmodel;

import androidx.databinding.ObservableField;
import com.facebook.internal.x;
import in.swiggy.android.dls.button.ButtonType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60968a;
    public final /* synthetic */ f b;

    public /* synthetic */ a(f fVar, int i2) {
        this.f60968a = i2;
        this.b = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        int i2 = this.f60968a;
        f fVar = this.b;
        switch (i2) {
            case 0:
                ObservableField observableField = fVar.H;
                ObservableField observableField2 = fVar.C;
                if (Intrinsics.e((Boolean) observableField.b, Boolean.TRUE)) {
                    int i3 = c.f60970a[fVar.I.ordinal()];
                    if (i3 == 1) {
                        String str = (String) fVar.B.b;
                        String str2 = (String) observableField2.b;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.putOpt("mobile-number", fVar.r);
                        jSONObject.putOpt("name", str);
                        jSONObject.putOpt("email", str2);
                        String strW = x.W(jSONObject);
                        in.swiggy.android.analytics.interfaces.a aVarV3 = fVar.V3();
                        in.swiggy.android.repositories.interfaces.b bVar = fVar.f60982m;
                        if (bVar == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        fVar.V3().d(aVarV3.f(9999, com.facebook.appevents.internal.e.W(bVar) ? "signup-name" : "signup", "click-signup-verify", "-", strW));
                        if (fVar.z) {
                            fVar.b4();
                        }
                        fVar.S3();
                    } else if (i3 == 3) {
                        String str3 = (String) observableField2.b;
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.putOpt("mobile-number", fVar.r);
                        jSONObject2.putOpt("name", null);
                        jSONObject2.putOpt("email", str3);
                        String strW2 = x.W(jSONObject2);
                        in.swiggy.android.analytics.interfaces.a aVarV4 = fVar.V3();
                        in.swiggy.android.repositories.interfaces.b bVar2 = fVar.f60982m;
                        if (bVar2 == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        fVar.V3().d(aVarV4.f(9999, com.facebook.appevents.internal.e.W(bVar2) ? "signup-name" : "signup", "click-signup-email-verify", "-", strW2));
                        if (fVar.z) {
                            fVar.b4();
                        }
                        fVar.S3();
                    }
                }
                return Unit.f87273a;
            default:
                String str4 = (String) fVar.F.b;
                if (str4 != null) {
                    return new in.swiggy.android.dls.button.c(ButtonType.Primary, str4, null, null, true, null, 224);
                }
                return null;
        }
    }
}
