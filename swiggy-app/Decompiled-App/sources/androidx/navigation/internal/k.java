package androidx.navigation.internal;

import androidx.collection.a1;
import androidx.collection.b1;
import androidx.navigation.a0;
import com.google.android.gms.cloudmessaging.l;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Iterator, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11044a = -1;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f11045c;

    public k(l lVar) {
        this.f11045c = lVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f11044a + 1 < ((a1) this.f11045c.f20559d).e();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            retrofit2.b.a();
            return null;
        }
        this.b = true;
        a1 a1Var = (a1) this.f11045c.f20559d;
        int i2 = this.f11044a + 1;
        this.f11044a = i2;
        return (a0) a1Var.f(i2);
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.b) {
            defpackage.e.f("You must call next() before you can remove an element");
            return;
        }
        a1 a1Var = (a1) this.f11045c.f20559d;
        ((a0) a1Var.f(this.f11044a)).f10944c = null;
        int i2 = this.f11044a;
        Object[] objArr = a1Var.f2100c;
        Object obj = objArr[i2];
        Object obj2 = b1.f2104a;
        if (obj != obj2) {
            objArr[i2] = obj2;
            a1Var.f2099a = true;
        }
        this.f11044a = i2 - 1;
        this.b = false;
    }
}
