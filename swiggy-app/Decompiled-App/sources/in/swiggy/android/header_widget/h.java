package in.swiggy.android.header_widget;

import androidx.activity.compose.l;
import androidx.compose.runtime.d0;
import androidx.compose.runtime.h1;
import androidx.databinding.ObservableField;
import in.swiggy.android.composer.common.o;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51817a;
    public final /* synthetic */ ObservableField b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f51818c;

    public /* synthetic */ h(ObservableField observableField, h1 h1Var, int i2) {
        this.f51817a = i2;
        this.b = observableField;
        this.f51818c = h1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f51817a;
        h1 h1Var = this.f51818c;
        ObservableField observableField = this.b;
        d0 d0Var = (d0) obj;
        switch (i2) {
            case 0:
                d0Var.getClass();
                o oVar = new o(1, h1Var);
                observableField.z(oVar);
                return new l(14, observableField, oVar);
            default:
                d0Var.getClass();
                o oVar2 = new o(2, h1Var);
                observableField.z(oVar2);
                return new l(15, observableField, oVar2);
        }
    }
}
