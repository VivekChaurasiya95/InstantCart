package in.swiggy.android.widget.rig.compose.factory;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements io.reactivex.functions.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77448a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f77448a = i2;
        this.b = obj;
    }

    @Override // io.reactivex.functions.b
    public void accept(Object obj) {
        int i2 = this.f77448a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((in.swiggy.android.widget.rig.compose.q0) obj2).invoke(obj);
                break;
            default:
                ((in.swiggy.android.widget.rig.compose.p0) obj2).invoke(obj);
                break;
        }
    }
}
