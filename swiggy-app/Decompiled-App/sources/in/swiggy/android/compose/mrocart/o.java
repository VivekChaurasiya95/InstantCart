package in.swiggy.android.compose.mrocart;

import androidx.compose.runtime.h1;
import in.swiggy.dls.componentkit.basecrouton.models.z;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class o implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33801a;
    public final /* synthetic */ z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f33802c;

    public /* synthetic */ o(z zVar, h1 h1Var, int i2) {
        this.f33801a = i2;
        this.b = zVar;
        this.f33802c = h1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f33801a;
        h1 h1Var = this.f33802c;
        final z zVar = this.b;
        switch (i2) {
            case 0:
                final int i3 = 1;
                h1Var.setValue(new Function0() { // from class: in.swiggy.android.compose.mrocart.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i4 = i3;
                        z zVar2 = zVar;
                        switch (i4) {
                            case 0:
                                zVar2.f80178e.invoke();
                                break;
                            default:
                                zVar2.f80177d.invoke();
                                break;
                        }
                        return Unit.f87273a;
                    }
                });
                break;
            default:
                final int i4 = 0;
                h1Var.setValue(new Function0() { // from class: in.swiggy.android.compose.mrocart.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i5 = i4;
                        z zVar2 = zVar;
                        switch (i5) {
                            case 0:
                                zVar2.f80178e.invoke();
                                break;
                            default:
                                zVar2.f80177d.invoke();
                                break;
                        }
                        return Unit.f87273a;
                    }
                });
                break;
        }
        return Unit.f87273a;
    }
}
