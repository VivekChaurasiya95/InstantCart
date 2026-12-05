package in.swiggy.android.accounts.dineoutShell;

import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.accounts.fragmentservices.impl.f;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29580a;
    public final /* synthetic */ b b;

    public /* synthetic */ a(b bVar, int i2) {
        this.f29580a = i2;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f29580a;
        b bVar = this.b;
        switch (i2) {
            case 0:
                bVar.G3.a().B();
                ((f) bVar.D3).U(ViewModelKt.getViewModelScope(bVar), new a(bVar, 1));
                break;
            default:
                bVar.S4();
                break;
        }
        return Unit.f87273a;
    }
}
