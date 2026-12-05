package in.swiggy.android.dinersone.viewmodel.scenes;

import androidx.swiperefreshlayout.widget.l;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements l, io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41613a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d(Object obj, int i2) {
        this.f41613a = i2;
        this.b = obj;
    }

    @Override // androidx.swiperefreshlayout.widget.l
    public void a() {
        ((i) this.b).A4();
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        int i2 = this.f41613a;
        Object obj2 = this.b;
        switch (i2) {
            case 1:
                ((f) obj2).invoke(obj);
                break;
            case 2:
                ((in.swiggy.android.dagger.generated.c) obj2).invoke(obj);
                break;
            case 3:
                ((f) obj2).invoke(obj);
                break;
            default:
                ((f) obj2).invoke(obj);
                break;
        }
    }
}
