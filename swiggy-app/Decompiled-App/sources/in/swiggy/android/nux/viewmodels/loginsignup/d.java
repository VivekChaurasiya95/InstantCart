package in.swiggy.android.nux.viewmodels.loginsignup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61060a;
    public final /* synthetic */ n b;

    public /* synthetic */ d(n nVar, int i2) {
        this.f61060a = i2;
        this.b = nVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f61060a;
        n nVar = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                if (((in.swiggy.android.repositories.saveablecontexts.f) nVar.d4()).T() || !nVar.a2.b(str)) {
                    nVar.I.T(nVar.f4().getString(in.swiggy.android.nux_kit.c.something_went_wrong_try_again));
                } else {
                    str.getClass();
                    nVar.X1.f(str);
                    nVar.D4("Whatsapp");
                }
                break;
            case 1:
                ArrayList arrayList = (ArrayList) obj;
                arrayList.getClass();
                ((in.swiggy.android.repositories.saveablecontexts.f) nVar.d4()).b0(arrayList);
                break;
            case 2:
                List list = (List) obj;
                list.getClass();
                if (!list.isEmpty()) {
                    HashMap map = new HashMap();
                    map.put("suspicious_libs", list.toString());
                    nVar.e4().a("found_suspicious_libs_event", map);
                }
                break;
            case 3:
                String str2 = (String) obj;
                str2.getClass();
                nVar.H4(str2);
                break;
            case 4:
                String str3 = (String) obj;
                str3.getClass();
                nVar.s4();
                nVar.H4(str3);
                break;
            default:
                String str4 = (String) obj;
                str4.getClass();
                nVar.s4();
                nVar.H4(str4);
                break;
        }
        return Unit.f87273a;
    }
}
