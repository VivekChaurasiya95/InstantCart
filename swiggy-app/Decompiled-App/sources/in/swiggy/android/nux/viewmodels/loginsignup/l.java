package in.swiggy.android.nux.viewmodels.loginsignup;

import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends androidx.databinding.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61069a;
    public final /* synthetic */ n b;

    public /* synthetic */ l(n nVar, int i2) {
        this.f61069a = i2;
        this.b = nVar;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, androidx.databinding.n nVar) {
        int i3 = this.f61069a;
        n nVar2 = this.b;
        nVar.getClass();
        switch (i3) {
            case 0:
                String str = (String) nVar2.Y1.b;
                if (str != null) {
                    String string = nVar2.f4().getString(in.swiggy.android.nux_kit.c.otp_content_description);
                    if (string == null) {
                        string = "";
                    }
                    String string2 = nVar2.f4().getString(in.swiggy.android.nux_kit.c.otp_capital);
                    nVar2.Z1.f(x.t(str, string2 != null ? string2 : "", string, false));
                    break;
                }
                break;
            case 1:
                if (!Intrinsics.e(nVar2.c2.b, Boolean.TRUE)) {
                    nVar2.m2 = true;
                }
                break;
            default:
                ObservableField observableField = nVar2.Y1;
                ObservableField observableField2 = nVar2.x1;
                ObservableField observableField3 = nVar2.X;
                in.swiggy.android.commons.validation.d dVar = nVar2.a2;
                if (!dVar.b(nVar2.X1.b)) {
                    nVar2.i2 = false;
                    observableField2.f(Boolean.FALSE);
                    observableField.f(dVar.f32045a);
                    observableField3.f(new in.swiggy.android.dls.button.a(in.swiggy.android.commonsui.ui.g.dimen_0dp, TextColor.TEXT_COLOR_BUTTON_PRIMARY));
                } else {
                    if (!nVar2.i2) {
                        observableField3.f(new in.swiggy.android.dls.button.a(in.swiggy.android.commonsui.ui.g.dimen_1_5dp, TextColor.TEXT_COLOR_BUTTON_PRIMARY));
                        observableField2.f(Boolean.TRUE);
                    }
                    if (!Intrinsics.e(nVar2.P, "account_deletion")) {
                        observableField.f(null);
                    } else {
                        observableField.f(nVar2.f4().getString(in.swiggy.android.nux_kit.c.verify_and_delete));
                    }
                }
                break;
        }
    }
}
