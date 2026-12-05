package in.swiggy.android.dodineoutwidgets.viewmodels;

import androidx.databinding.ObservableField;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46717a;
    public final /* synthetic */ e b;

    public /* synthetic */ d(e eVar, int i2) {
        this.f46717a = i2;
        this.b = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f46717a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                return Float.valueOf(-(eVar.V3().n(in.swiggy.android.commonsui.ui.g.dimen_56dp) * 2.0f));
            case 1:
                return new ObservableField(Float.valueOf(((Number) eVar.u.getF87262a()).floatValue()));
            default:
                eVar.S3().S3();
                return Unit.f87273a;
        }
    }
}
