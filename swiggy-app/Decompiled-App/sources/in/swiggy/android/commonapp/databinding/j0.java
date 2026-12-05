package in.swiggy.android.commonapp.databinding;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class j0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31323a;
    public in.swiggy.android.mvvm.home.viewmodel.w b;

    public /* synthetic */ j0(int i2) {
        this.f31323a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f31323a) {
            case 0:
                in.swiggy.android.mvvm.home.viewmodel.w wVar = this.b;
                if (((in.swiggy.android.commons.utils.contextservice.b) wVar.D4()).H()) {
                    wVar.F3.postValue(Boolean.valueOf(wVar.E3.b));
                }
                break;
            case 1:
                in.swiggy.android.mndutils.model.i iVar = (in.swiggy.android.mndutils.model.i) this.b.G5.b;
                if (iVar != null) {
                    iVar.f57215h.invoke();
                }
                break;
            default:
                this.b.P5();
                break;
        }
        return null;
    }
}
