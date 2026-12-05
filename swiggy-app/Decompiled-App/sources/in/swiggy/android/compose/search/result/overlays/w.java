package in.swiggy.android.compose.search.result.overlays;

import androidx.compose.runtime.h1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class w implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37157a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f37158c;

    public /* synthetic */ w(h1 h1Var, h1 h1Var2, int i2) {
        this.f37157a = i2;
        this.b = h1Var;
        this.f37158c = h1Var2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f37157a;
        boolean z = false;
        h1 h1Var = this.f37158c;
        h1 h1Var2 = this.b;
        switch (i2) {
            case 0:
                e0 e0Var = (e0) h1Var2.getValue();
                if (e0Var.b && e0Var.f37029e && e0Var.f37030f && ((Boolean) ((Function0) h1Var.getValue()).invoke()).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                if (((Boolean) ((Function0) h1Var2.getValue()).invoke()).booleanValue()) {
                    ((Function0) h1Var.getValue()).invoke();
                }
                return Unit.f87273a;
            case 2:
                if (((Boolean) ((Function0) h1Var.getValue()).invoke()).booleanValue()) {
                    ((Function0) h1Var2.getValue()).invoke();
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                if (((Boolean) ((Function0) h1Var2.getValue()).invoke()).booleanValue()) {
                    ((Function0) h1Var.getValue()).invoke();
                }
                return Unit.f87273a;
        }
    }
}
