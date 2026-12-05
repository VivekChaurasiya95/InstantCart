package androidx.emoji.text;

import android.util.SparseArray;
import androidx.emoji2.text.t;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10538a;
    public int b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f10541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f10542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f10543g;

    public /* synthetic */ g(Object obj, int i2) {
        this.f10538a = i2;
        this.f10541e = obj;
        this.f10542f = obj;
    }

    public int a(int i2) {
        SparseArray sparseArray = ((k) this.f10542f).f10555a;
        k kVar = sparseArray == null ? null : (k) sparseArray.get(i2);
        int i3 = 1;
        int i4 = 2;
        if (this.b == 2) {
            if (kVar != null) {
                this.f10542f = kVar;
                this.f10540d++;
            } else if (i2 == 65038) {
                e();
            } else if (i2 != 65039) {
                k kVar2 = (k) this.f10542f;
                if (kVar2.b != null) {
                    i4 = 3;
                    if (this.f10540d != 1) {
                        this.f10543g = kVar2;
                        e();
                    } else if (f()) {
                        this.f10543g = (k) this.f10542f;
                        e();
                    } else {
                        e();
                    }
                } else {
                    e();
                }
            }
            i3 = i4;
        } else if (kVar == null) {
            e();
        } else {
            this.b = 2;
            this.f10542f = kVar;
            this.f10540d = 1;
            i3 = i4;
        }
        this.f10539c = i2;
        return i3;
    }

    public e b() {
        return ((k) this.f10542f).b;
    }

    public e c() {
        return ((k) this.f10543g).b;
    }

    public boolean d() {
        if (this.b != 2 || ((k) this.f10542f).b == null) {
            return false;
        }
        return this.f10540d > 1 || f();
    }

    public final void e() {
        switch (this.f10538a) {
            case 0:
                this.b = 1;
                this.f10542f = (k) this.f10541e;
                this.f10540d = 0;
                break;
            default:
                this.b = 1;
                this.f10542f = (t) this.f10541e;
                this.f10540d = 0;
                break;
        }
    }

    public final boolean f() {
        switch (this.f10538a) {
            case 0:
                androidx.text.emoji.flatbuffer.a aVarB = ((k) this.f10542f).b.b();
                int iA = aVarB.a(6);
                return !(iA == 0 || aVarB.b.get(iA + aVarB.f12075a) == 0) || this.f10539c == 65039;
            default:
                androidx.emoji2.text.flatbuffer.a aVarB2 = ((t) this.f10542f).b.b();
                int iA2 = aVarB2.a(6);
                return !(iA2 == 0 || aVarB2.b.get(iA2 + aVarB2.f10567a) == 0) || this.f10539c == 65039;
        }
    }
}
