package in.swiggy.android.cappingsdk.data.dao;

import androidx.appcompat.widget.a1;
import androidx.compose.ui.semantics.b0;
import androidx.compose.ui.semantics.y;
import androidx.navigation.q;
import com.facebook.appevents.internal.e;
import in.swiggy.android.track.j;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.k;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30869a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f30870c;

    public /* synthetic */ a(String str, String str2, int i2) {
        this.f30869a = i2;
        this.b = str;
        this.f30870c = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        Object failure;
        int i2 = this.f30869a;
        Object aVar = null;
        String str = this.f30870c;
        String str2 = this.b;
        switch (i2) {
            case 0:
                androidx.sqlite.a aVar2 = (androidx.sqlite.a) obj;
                aVar2.getClass();
                androidx.sqlite.c cVarU1 = aVar2.u1("SELECT * FROM capped_data WHERE widgetId = ? AND cappingMode=? AND isRealtime=1");
                try {
                    if (str2 == null) {
                        cVarU1.i(1);
                    } else {
                        cVarU1.y(1, str2);
                    }
                    cVarU1.y(2, str);
                    int iS = e.s(cVarU1, "widgetId");
                    int iS2 = e.s(cVarU1, "entityType");
                    int iS3 = e.s(cVarU1, "journeyId");
                    int iS4 = e.s(cVarU1, "currentCount");
                    int iS5 = e.s(cVarU1, "cappingMode");
                    int iS6 = e.s(cVarU1, "isRealtime");
                    int iS7 = e.s(cVarU1, "timestamp");
                    int iS8 = e.s(cVarU1, "isSynced");
                    int iS9 = e.s(cVarU1, "isDiscarded");
                    int iS10 = e.s(cVarU1, "anyData");
                    int iS11 = e.s(cVarU1, "extraCol1");
                    int iS12 = e.s(cVarU1, "extraCol2");
                    int iS13 = e.s(cVarU1, "extraCol3");
                    if (cVarU1.s1()) {
                        aVar = new in.swiggy.android.cappingsdk.data.entity.a(cVarU1.R0(iS), cVarU1.R0(iS2), cVarU1.isNull(iS3) ? null : cVarU1.R0(iS3), (int) cVarU1.getLong(iS4), cVarU1.R0(iS5), ((int) cVarU1.getLong(iS6)) != 0, cVarU1.getLong(iS7), ((int) cVarU1.getLong(iS8)) != 0, ((int) cVarU1.getLong(iS9)) != 0, cVarU1.isNull(iS10) ? null : cVarU1.R0(iS10), cVarU1.isNull(iS11) ? null : cVarU1.R0(iS11), cVarU1.isNull(iS12) ? null : cVarU1.R0(iS12), cVarU1.isNull(iS13) ? null : cVarU1.R0(iS13));
                    }
                    cVarU1.close();
                    return aVar;
                } catch (Throwable th) {
                    cVarU1.close();
                    throw th;
                }
            case 1:
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.getClass();
                jSONObject.put("prev_tab", str2);
                jSONObject.put("new_tab", str);
                return Unit.f87273a;
            case 2:
                q qVar = (q) obj;
                qVar.getClass();
                try {
                    k kVar = Result.b;
                    qVar.b.f(j.deliveryInstructionsFragment);
                    failure = Boolean.TRUE;
                    break;
                } catch (Throwable th2) {
                    k kVar2 = Result.b;
                    failure = new Result.Failure(th2);
                }
                if (Result.a(failure) != null) {
                    failure = Boolean.FALSE;
                }
                if (!((Boolean) failure).booleanValue()) {
                    str2.getClass();
                    qVar.b(j.launchDeliveryInstructions, a1.g("orderId", str2, "addressId", str), null);
                }
                return Unit.f87273a;
            default:
                b0 b0Var = (b0) obj;
                b0Var.getClass();
                y.l(b0Var, 0);
                if (!StringsKt.T(str2)) {
                    str = str2;
                }
                y.h(b0Var, str);
                return Unit.f87273a;
        }
    }
}
