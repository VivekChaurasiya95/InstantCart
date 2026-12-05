package in.swiggy.android.dochatbot.viewmodels;

import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class w extends androidx.databinding.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45681a;
    public final /* synthetic */ x b;

    public /* synthetic */ w(x xVar, int i2) {
        this.f45681a = i2;
        this.b = xVar;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, androidx.databinding.n nVar) {
        CharSequence charSequence;
        int i3 = this.f45681a;
        x xVar = this.b;
        switch (i3) {
            case 0:
                if (!xVar.H.b && (((charSequence = (CharSequence) xVar.W.b) == null || charSequence.length() == 0) && !xVar.A0)) {
                    xVar.b4();
                }
                xVar.e4();
                break;
            default:
                String str = (String) xVar.W.b;
                if (str == null) {
                    str = "";
                }
                if (!com.google.android.play.core.appupdate.b.t0(StringsKt.u0(str).toString()) || xVar.H.b || xVar.A0) {
                    xVar.X.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.dochatbot.events.d(false)));
                    if (!xVar.A0) {
                        xVar.c0.setValue(new in.swiggy.android.commons.utils.l(ChatBotScreenFragmentViewModel$LogoState.FINAL_WITH_ANIM));
                    }
                } else {
                    xVar.b4();
                }
                xVar.d4();
                xVar.e4();
                break;
        }
    }
}
