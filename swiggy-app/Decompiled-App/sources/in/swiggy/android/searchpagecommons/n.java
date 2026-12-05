package in.swiggy.android.searchpagecommons;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;

/* JADX INFO: loaded from: classes7.dex */
public final class n extends androidx.databinding.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f63855a;
    public final /* synthetic */ o b;

    public /* synthetic */ n(o oVar, int i2) {
        this.f63855a = i2;
        this.b = oVar;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, androidx.databinding.n nVar) {
        int i3 = this.f63855a;
        o oVar = this.b;
        switch (i3) {
            case 0:
                oVar.B();
                break;
            default:
                ObservableField observableField = oVar.V;
                String str = (String) observableField.b;
                if (str == null) {
                    str = "";
                }
                in.swiggy.dls.componentkit.searchbar.hint.b bVar = oVar.s0;
                boolean z = true;
                bVar.b.f82010a = str.length() == 0;
                oVar.s0 = bVar;
                oVar.b.q(bVar);
                if (str.length() <= 200) {
                    CharSequence charSequence = (CharSequence) observableField.b;
                    if (charSequence != null && charSequence.length() != 0) {
                        z = false;
                    }
                    oVar.a(com.facebook.appevents.j.C(Boolean.valueOf(z)));
                } else {
                    observableField.f(str.substring(0, 200));
                    ObservableBoolean observableBoolean = oVar.W;
                    observableBoolean.f(true);
                    observableBoolean.b();
                }
                break;
        }
    }
}
