package in.swiggy.android.dish.customisation.viewmodels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements in.swiggy.android.commons.utils.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43423a;
    public final /* synthetic */ in.swiggy.android.mvvm.aarch.a b;

    public /* synthetic */ f(in.swiggy.android.mvvm.aarch.a aVar, int i2) {
        this.f43423a = i2;
        this.b = aVar;
    }

    @Override // in.swiggy.android.commons.utils.e0
    public final void run() {
        int i2 = this.f43423a;
        in.swiggy.android.mvvm.aarch.a aVar = this.b;
        switch (i2) {
            case 0:
                kotlin.reflect.k[] kVarArr = g.t;
                ((g) aVar).f43437i.y();
                break;
            default:
                y yVar = (y) aVar;
                ObservableBoolean observableBoolean = yVar.c0;
                ObservableBoolean observableBoolean2 = yVar.A;
                observableBoolean.f(!observableBoolean2.b);
                observableBoolean2.f(!observableBoolean2.b);
                boolean z = yVar.c0.b;
                ObservableField observableField = yVar.Z;
                in.swiggy.android.mvvm.services.k kVar = yVar.O;
                if (z) {
                    observableField.f(kVar.getString(in.swiggy.android.dish.j.customized_half_cut_hide_customized_items));
                } else {
                    observableField.f(kVar.getString(in.swiggy.android.dish.j.customized_half_cut_view_customized_items));
                }
                yVar.U3(113);
                break;
        }
    }
}
