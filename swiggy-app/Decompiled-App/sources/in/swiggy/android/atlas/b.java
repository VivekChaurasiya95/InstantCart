package in.swiggy.android.atlas;

import androidx.compose.runtime.y2;
import in.swiggy.android.track.editreceiverdetails.data.FieldUpdateState;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30451a;
    public final /* synthetic */ y2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y2 f30452c;

    public /* synthetic */ b(y2 y2Var, y2 y2Var2, int i2) {
        this.f30451a = i2;
        this.b = y2Var;
        this.f30452c = y2Var2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f30451a;
        y2 y2Var = this.f30452c;
        y2 y2Var2 = this.b;
        switch (i2) {
            case 0:
                return Double.valueOf((((Number) y2Var2.getValue()).doubleValue() * 2.0d) / ((Number) y2Var.getValue()).doubleValue());
            case 1:
                return Float.valueOf((1.0f - ((Number) y2Var.getValue()).floatValue()) * (-((Number) y2Var2.getValue()).floatValue()));
            default:
                return Boolean.valueOf(((FieldUpdateState) y2Var2.getValue()).isFieldChanged() || ((FieldUpdateState) y2Var.getValue()).isFieldChanged());
        }
    }
}
