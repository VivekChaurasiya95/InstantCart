package in.swiggy.android.nux.onboarding.viewmodel;

import androidx.databinding.ObservableField;
import androidx.databinding.m;
import androidx.databinding.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60986a;
    public final /* synthetic */ j b;

    public /* synthetic */ i(j jVar, int i2) {
        this.f60986a = i2;
        this.b = jVar;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, n nVar) {
        int i3 = this.f60986a;
        j jVar = this.b;
        nVar.getClass();
        switch (i3) {
            case 0:
                String str = (String) jVar.M.b;
                if (str != null) {
                    String string = jVar.d4().getString(in.swiggy.android.nux_kit.c.otp_content_description);
                    if (string == null) {
                        string = "";
                    }
                    String string2 = jVar.d4().getString(in.swiggy.android.nux_kit.c.otp_capital);
                    jVar.N.f(x.t(str, string2 != null ? string2 : "", string, false));
                    break;
                }
                break;
            case 1:
                if (!Intrinsics.e(jVar.R.b, Boolean.TRUE)) {
                    jVar.V = true;
                }
                break;
            default:
                ObservableField observableField = jVar.M;
                ObservableField observableField2 = jVar.E;
                in.swiggy.android.commons.validation.d dVar = jVar.O;
                if (!dVar.b(jVar.L.b)) {
                    jVar.U = false;
                    observableField2.f(Boolean.FALSE);
                    observableField.f(dVar.f32045a);
                } else {
                    if (!jVar.U) {
                        observableField2.f(Boolean.TRUE);
                    }
                    observableField.f(null);
                }
                break;
        }
    }
}
