package in.swiggy.android.nux.onboarding.viewmodel;

import androidx.databinding.ObservableField;
import androidx.databinding.m;
import androidx.databinding.n;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f60972a;
    public final /* synthetic */ f b;

    public /* synthetic */ e(f fVar, int i2) {
        this.f60972a = i2;
        this.b = fVar;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, n nVar) {
        int i3 = this.f60972a;
        f fVar = this.b;
        switch (i3) {
            case 0:
                String str = (String) fVar.B.b;
                if (!Intrinsics.e(fVar.P, str)) {
                    fVar.P = str;
                    f.R3(fVar);
                    fVar.H.f(Boolean.valueOf(fVar.a4()));
                }
                break;
            default:
                ObservableField observableField = fVar.B;
                String str2 = (String) observableField.b;
                if (!Intrinsics.e(fVar.P, str2)) {
                    fVar.P = str2;
                    f.R3(fVar);
                    fVar.G.f(Boolean.valueOf(fVar.Z3((String) observableField.b)));
                }
                break;
        }
    }
}
