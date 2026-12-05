package in.swiggy.android.dagger;

import in.swiggy.android.print.DocumentUploadStatusBottomSheetFragment;
import in.swiggy.android.print.FileUploadBottomSheetFragment;

/* JADX INFO: loaded from: classes4.dex */
public final class n2 implements dagger.android.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40022a;
    public final w1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f40023c;

    public /* synthetic */ n2(w1 w1Var, l lVar, int i2) {
        this.f40022a = i2;
        this.b = w1Var;
        this.f40023c = lVar;
    }

    @Override // dagger.android.a
    public final dagger.android.b a(Object obj) {
        int i2 = this.f40022a;
        l lVar = this.f40023c;
        w1 w1Var = this.b;
        switch (i2) {
            case 0:
                FileUploadBottomSheetFragment fileUploadBottomSheetFragment = (FileUploadBottomSheetFragment) obj;
                fileUploadBottomSheetFragment.getClass();
                return new w(w1Var, lVar, fileUploadBottomSheetFragment);
            default:
                DocumentUploadStatusBottomSheetFragment documentUploadStatusBottomSheetFragment = (DocumentUploadStatusBottomSheetFragment) obj;
                documentUploadStatusBottomSheetFragment.getClass();
                return new w(w1Var, lVar, documentUploadStatusBottomSheetFragment);
        }
    }
}
