package androidx.compose.material;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class f1 implements com.android.volley.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5573a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5574c;

    public /* synthetic */ f1(int i2, int i3, int i4) {
        this.f5573a = i4;
        this.b = i2;
        this.f5574c = i3;
    }

    public int a() {
        int i2 = this.f5574c;
        if (i2 == 2) {
            return 10;
        }
        if (i2 == 5) {
            return 11;
        }
        if (i2 == 29) {
            return 12;
        }
        if (i2 == 42) {
            return 16;
        }
        if (i2 != 22) {
            return i2 != 23 ? 0 : 15;
        }
        return 1073741824;
    }

    public void b(androidx.recyclerview.widget.w1 w1Var) {
        View view = w1Var.f11577a;
        this.b = view.getLeft();
        this.f5574c = view.getTop();
        view.getRight();
        view.getBottom();
    }

    public String toString() {
        switch (this.f5573a) {
            case 7:
                StringBuilder sb = new StringBuilder("MutableRange(start=");
                sb.append(this.b);
                sb.append(", end=");
                return defpackage.w.o(sb, this.f5574c, ')');
            default:
                return super.toString();
        }
    }

    public /* synthetic */ f1(int i2) {
        this.f5573a = i2;
    }
}
