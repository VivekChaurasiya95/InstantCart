package in.swiggy.android.menupage.viewmodel;

import androidx.databinding.ObservableBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements androidx.swiperefreshlayout.widget.l, io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56919a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h(Object obj, int i2) {
        this.f56919a = i2;
        this.b = obj;
    }

    @Override // androidx.swiperefreshlayout.widget.l
    public void a() {
        s sVar = (s) this.b;
        String str = sVar.l4;
        String subSource = sVar.f5().getSubSource();
        sVar.l4 = str;
        sVar.s4(str);
        sVar.R.f56710g = str;
        sVar.w4(str, subSource, true, false);
        ObservableBoolean observableBoolean = sVar.E2;
        observableBoolean.f(false);
        observableBoolean.b();
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        int i2 = this.f56919a;
        Object obj2 = this.b;
        switch (i2) {
            case 1:
                ((f) obj2).invoke(obj);
                break;
            case 2:
                ((f) obj2).invoke(obj);
                break;
            case 3:
                ((q) obj2).invoke(obj);
                break;
            case 4:
                ((u) obj2).invoke(obj);
                break;
            case 5:
                ((q) obj2).invoke(obj);
                break;
            case 6:
                ((w) obj2).invoke(obj);
                break;
            default:
                ((q) obj2).invoke(obj);
                break;
        }
    }
}
