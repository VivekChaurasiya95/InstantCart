package in.swiggy.android.dodigitalmenu.viewmodel;

import androidx.lifecycle.MutableLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46376a;
    public final /* synthetic */ c b;

    public /* synthetic */ a(c cVar, int i2) {
        this.f46376a = i2;
        this.b = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str;
        String str2;
        Integer num;
        String str3;
        String str4;
        Integer num2;
        int i2 = this.f46376a;
        String str5 = "";
        c cVar = this.b;
        int iIntValue = ((Integer) obj).intValue();
        switch (i2) {
            case 0:
                String str6 = (String) obj2;
                str6.getClass();
                MutableLiveData mutableLiveData = cVar.n;
                in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a aVar = (in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a) mutableLiveData.getValue();
                if (aVar != null) {
                    in.swiggy.android.dodigitalmenu.manager.i iVar = in.swiggy.android.dodigitalmenu.manager.j.f45941a;
                    in.swiggy.android.dodigitalmenu.manager.j.b(new in.swiggy.android.dodigitalmenu.manager.a(str6));
                    mutableLiveData.setValue(in.swiggy.dls.do_component_kit.bottomNavigationWidget.ui.state.a.a(aVar, null, iIntValue, 29));
                }
                break;
            case 1:
                in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f fVar = (in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f) obj2;
                fVar.getClass();
                try {
                    in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.e eVar = fVar.t;
                    String str7 = fVar.b;
                    if (str7 != null) {
                        str5 = str7;
                    }
                    String strS3 = cVar.S3(str5, eVar != null ? eVar.f82397c : null);
                    in.swiggy.android.analytics.interfaces.a aVar2 = cVar.f46380e;
                    if (eVar == null || (str = eVar.f82396a) == null) {
                        str = cVar.f46381f;
                    }
                    String str8 = str;
                    String str9 = eVar != null ? eVar.f82399e : null;
                    if (eVar == null || (str2 = eVar.b) == null) {
                        str2 = fVar.f82402a;
                    }
                    cVar.f46380e.d(aVar2.f((eVar == null || (num = eVar.f82400f) == null) ? iIntValue + 1 : num.intValue(), str8, str9, str2, strS3));
                    break;
                } catch (Exception unused) {
                }
                break;
            default:
                in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f fVar2 = (in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.f) obj2;
                fVar2.getClass();
                try {
                    in.swiggy.dls.do_component_kit.bottomNavigationWidget.model.e eVar2 = fVar2.t;
                    String str10 = fVar2.b;
                    if (str10 != null) {
                        str5 = str10;
                    }
                    String strS4 = cVar.S3(str5, eVar2 != null ? eVar2.f82397c : null);
                    in.swiggy.android.analytics.interfaces.a aVar3 = cVar.f46380e;
                    if (eVar2 == null || (str3 = eVar2.f82396a) == null) {
                        str3 = cVar.f46381f;
                    }
                    String str11 = str3;
                    String str12 = eVar2 != null ? eVar2.f82398d : null;
                    if (eVar2 == null || (str4 = eVar2.b) == null) {
                        str4 = fVar2.f82402a;
                    }
                    cVar.f46380e.a(aVar3.f((eVar2 == null || (num2 = eVar2.f82400f) == null) ? iIntValue + 1 : num2.intValue(), str11, str12, str4, strS4));
                    break;
                } catch (Exception unused2) {
                }
                break;
        }
        return Unit.f87273a;
    }
}
