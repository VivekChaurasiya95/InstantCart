package in.swiggy.android.dagger;

import in.swiggy.android.feature.print.fragment.PrintPreviewFragment;
import in.swiggy.android.print.DocumentUploadStatusBottomSheetFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class u4 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40377a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s0 f40378c;

    public /* synthetic */ u4(w1 w1Var, s0 s0Var, int i2) {
        this.f40377a = i2;
        this.b = w1Var;
        this.f40378c = s0Var;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f40377a;
        s0 s0Var = this.f40378c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                DocumentUploadStatusBottomSheetFragment documentUploadStatusBottomSheetFragment = (DocumentUploadStatusBottomSheetFragment) obj;
                documentUploadStatusBottomSheetFragment.getClass();
                return new w(w1Var, s0Var, documentUploadStatusBottomSheetFragment);
            default:
                PrintPreviewFragment printPreviewFragment = (PrintPreviewFragment) obj;
                printPreviewFragment.getClass();
                return new e1(w1Var, s0Var, printPreviewFragment);
        }
    }
}
