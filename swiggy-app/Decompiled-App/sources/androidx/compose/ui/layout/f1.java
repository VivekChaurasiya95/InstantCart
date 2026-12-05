package androidx.compose.ui.layout;

/* JADX INFO: loaded from: classes3.dex */
public final class f1 implements d2 {
    public static final f1 b = new f1(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7628a;

    public /* synthetic */ f1(int i2) {
        this.f7628a = i2;
    }

    @Override // androidx.compose.ui.layout.d2
    public void a(c2 c2Var) {
        c2Var.clear();
    }

    @Override // androidx.compose.ui.layout.d2
    public boolean b(Object obj, Object obj2) {
        return false;
    }

    public String toString() {
        switch (this.f7628a) {
            case 1:
                return "ReusedSlotId";
            default:
                return super.toString();
        }
    }
}
