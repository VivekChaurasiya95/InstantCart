package in.swiggy.android.swiggylynx.ui;

import android.widget.FrameLayout;
import androidx.databinding.ObservableField;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f65942a;
    public final /* synthetic */ LynxActivity b;

    public /* synthetic */ e(LynxActivity lynxActivity, int i2) {
        this.f65942a = i2;
        this.b = lynxActivity;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0076  */
    /* JADX WARN: Code duplicated, block: B:41:0x0089  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.koordinates.core.e eVar;
        in.swiggy.koordinates.compass.core.dataModels.j jVar;
        Double dValueOf;
        in.swiggy.koordinates.compass.core.dataModels.j jVar2;
        in.swiggy.koordinates.core.e eVar2;
        in.swiggy.koordinates.core.e eVar3;
        in.swiggy.koordinates.core.e eVar4;
        int i2 = this.f65942a;
        LynxActivity lynxActivity = this.b;
        switch (i2) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                FrameLayout frameLayout = lynxActivity.c1;
                if (frameLayout != null) {
                    in.swiggy.android.feature.logout.a.H(frameLayout, zBooleanValue);
                }
                break;
            case 1:
                ObservableField observableField = (ObservableField) obj;
                h hVar = LynxActivity.Companion;
                observableField.getClass();
                in.swiggy.koordinates.compass.core.dataModels.j jVar3 = (in.swiggy.koordinates.compass.core.dataModels.j) observableField.e();
                Double dValueOf2 = null;
                Double dValueOf3 = (jVar3 == null || (eVar4 = jVar3.f84864a) == null) ? null : Double.valueOf(eVar4.f85061a);
                Double d2 = lynxActivity.Z2;
                if (dValueOf3 != null ? d2 == null || dValueOf3.doubleValue() != d2.doubleValue() : d2 != null) {
                    jVar = (in.swiggy.koordinates.compass.core.dataModels.j) observableField.e();
                    if (jVar != null || (eVar3 = jVar.f84864a) == null) {
                        dValueOf = null;
                    } else {
                        dValueOf = Double.valueOf(eVar3.f85061a);
                    }
                    lynxActivity.Z2 = dValueOf;
                    jVar2 = (in.swiggy.koordinates.compass.core.dataModels.j) observableField.e();
                    if (jVar2 != null && (eVar2 = jVar2.f84864a) != null) {
                        dValueOf2 = Double.valueOf(eVar2.b);
                    }
                    lynxActivity.a3 = dValueOf2;
                    if (LynxActivity.r3 && lynxActivity.b3) {
                        Map mapL = p0.l(lynxActivity.I2, new Pair("lat", String.valueOf(lynxActivity.Z2)));
                        lynxActivity.I2 = mapL;
                        Map mapL2 = p0.l(mapL, new Pair("lng", String.valueOf(lynxActivity.a3)));
                        lynxActivity.I2 = mapL2;
                        lynxActivity.I2 = p0.l(mapL2, new Pair("currentLocation", lynxActivity.Z2 + "," + lynxActivity.a3));
                        com.swiggy.lynx.webinterface.b.a(lynxActivity, lynxActivity.r1(), lynxActivity.I2, 252);
                    }
                } else {
                    in.swiggy.koordinates.compass.core.dataModels.j jVar4 = (in.swiggy.koordinates.compass.core.dataModels.j) observableField.e();
                    Double dValueOf4 = (jVar4 == null || (eVar = jVar4.f84864a) == null) ? null : Double.valueOf(eVar.b);
                    Double d3 = lynxActivity.a3;
                    if (dValueOf4 != null ? d3 == null || dValueOf4.doubleValue() != d3.doubleValue() : d3 != null) {
                        jVar = (in.swiggy.koordinates.compass.core.dataModels.j) observableField.e();
                        if (jVar != null) {
                            dValueOf = null;
                        } else {
                            dValueOf = null;
                        }
                        lynxActivity.Z2 = dValueOf;
                        jVar2 = (in.swiggy.koordinates.compass.core.dataModels.j) observableField.e();
                        if (jVar2 != null) {
                            dValueOf2 = Double.valueOf(eVar2.b);
                        }
                        lynxActivity.a3 = dValueOf2;
                        if (LynxActivity.r3) {
                            Map mapL3 = p0.l(lynxActivity.I2, new Pair("lat", String.valueOf(lynxActivity.Z2)));
                            lynxActivity.I2 = mapL3;
                            Map mapL4 = p0.l(mapL3, new Pair("lng", String.valueOf(lynxActivity.a3)));
                            lynxActivity.I2 = mapL4;
                            lynxActivity.I2 = p0.l(mapL4, new Pair("currentLocation", lynxActivity.Z2 + "," + lynxActivity.a3));
                            com.swiggy.lynx.webinterface.b.a(lynxActivity, lynxActivity.r1(), lynxActivity.I2, 252);
                        }
                    }
                }
                break;
            default:
                String str = (String) obj;
                Function1 function1B = lynxActivity.c1().b();
                if (function1B != null) {
                    function1B.invoke(str);
                }
                break;
        }
        return Unit.f87273a;
    }
}
