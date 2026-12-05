package in.swiggy.android.mxn.feature.stackedwidget.tabs;

import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class o implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59291a;
    public final /* synthetic */ r b;

    public /* synthetic */ o(r rVar, int i2) {
        this.f59291a = 10;
        this.b = rVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        t tVar;
        int i2 = this.f59291a;
        r rVar = this.b;
        switch (i2) {
            case 0:
                String str = (String) obj;
                str.getClass();
                rVar.T3(str);
                break;
            case 1:
                String str2 = (String) obj;
                str2.getClass();
                rVar.T3(str2);
                break;
            case 2:
                Object objW = CollectionsKt.W(((Integer) obj).intValue(), rVar.P);
                tVar = objW instanceof t ? (t) objW : null;
                if (tVar != null) {
                    if (!tVar.f59308e.b) {
                        tVar.onClick();
                    }
                    tVar.f59307d.invoke(tVar.f59305a.getId());
                }
                break;
            case 3:
                Object objW2 = CollectionsKt.W(((Integer) obj).intValue(), rVar.P);
                tVar = objW2 instanceof t ? (t) objW2 : null;
                if (tVar != null) {
                    tVar.n();
                }
                break;
            case 4:
                String str3 = (String) obj;
                str3.getClass();
                rVar.T3(str3);
                break;
            case 5:
                String str4 = (String) obj;
                str4.getClass();
                rVar.T3(str4);
                break;
            case 6:
                String str5 = (String) obj;
                str5.getClass();
                rVar.T3(str5);
                break;
            case 7:
                String str6 = (String) obj;
                str6.getClass();
                rVar.T3(str6);
                break;
            case 8:
                String str7 = (String) obj;
                str7.getClass();
                rVar.T3(str7);
                break;
            case 9:
                String str8 = (String) obj;
                str8.getClass();
                rVar.T3(str8);
                break;
            default:
                ((String) obj).getClass();
                for (s sVar : rVar.P) {
                    n nVar = sVar instanceof n ? (n) sVar : null;
                    if (nVar != null) {
                        nVar.f59286g = true;
                        nVar.f59289j.f(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                    }
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ o(r rVar, int i2, byte b) {
        this.f59291a = i2;
        this.b = rVar;
    }
}
