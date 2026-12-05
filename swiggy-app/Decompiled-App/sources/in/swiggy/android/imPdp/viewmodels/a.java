package in.swiggy.android.imPdp.viewmodels;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f52828d;

    public final boolean R3(String str) {
        return Intrinsics.e(str, this.f52828d) && this.f52828d != null;
    }

    public final void S3(String str) {
        this.f52828d = str;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.f52828d = null;
    }
}
