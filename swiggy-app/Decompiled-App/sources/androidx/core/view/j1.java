package androidx.core.view;

import com.google.common.collect.ImmutableSet;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class j1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9954a;
    public Object b;

    public j1(int i2, int i3) {
        switch (i3) {
            case 1:
                this.b = new Object[i2];
                this.f9954a = 0;
                break;
            default:
                this.f9954a = i2;
                break;
        }
    }

    public abstract j1 a(Object obj);

    public void b(Object obj) {
        int i2 = this.f9954a + 1;
        Object[] objArr = (Object[]) this.b;
        if (i2 > objArr.length) {
            this.b = Arrays.copyOf((Object[]) this.b, in.swiggy.android.network.interceptors.v.l(objArr.length, i2));
        }
        Object[] objArr2 = (Object[]) this.b;
        int i3 = this.f9954a;
        this.f9954a = i3 + 1;
        objArr2[i3] = obj;
    }

    public abstract ImmutableSet c();

    public abstract j1 d();

    public void e(s1 s1Var) {
    }

    public void f(s1 s1Var) {
    }

    public abstract k2 g(k2 k2Var, List list);

    public abstract androidx.compose.foundation.text.input.internal.n i(s1 s1Var, androidx.compose.foundation.text.input.internal.n nVar);

    public j1(j1 j1Var) {
        Object[] objArr = (Object[]) j1Var.b;
        this.b = Arrays.copyOf(objArr, objArr.length);
        this.f9954a = j1Var.f9954a;
    }

    public j1 j() {
        return this;
    }
}
