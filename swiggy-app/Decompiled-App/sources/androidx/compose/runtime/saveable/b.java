package androidx.compose.runtime.saveable;

import androidx.compose.runtime.f2;
import androidx.compose.runtime.snapshots.o;
import androidx.compose.runtime.w0;
import androidx.core.view.d2;

/* JADX INFO: loaded from: classes.dex */
public final class b implements l, f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j f6670a;
    public f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f6672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f6673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f6674f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.foundation.relocation.b f6675g = new androidx.compose.foundation.relocation.b(this, 9);

    public b(j jVar, f fVar, String str, Object obj, Object[] objArr) {
        this.f6670a = jVar;
        this.b = fVar;
        this.f6671c = str;
        this.f6672d = obj;
        this.f6673e = objArr;
    }

    public final void a() {
        String strA;
        f fVar = this.b;
        if (this.f6674f != null) {
            d2.h(this.f6674f, "entry(", ") is not null");
            return;
        }
        if (fVar != null) {
            androidx.compose.foundation.relocation.b bVar = this.f6675g;
            Object objInvoke = bVar.invoke();
            if (objInvoke == null || fVar.canBeSaved(objInvoke)) {
                this.f6674f = fVar.a(this.f6671c, bVar);
                return;
            }
            if (objInvoke instanceof o) {
                o oVar = (o) objInvoke;
                if (oVar.e() == w0.f6820c || oVar.e() == w0.f6823f || oVar.e() == w0.f6821d) {
                    strA = "MutableState containing " + oVar.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    strA = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                strA = k.a(objInvoke);
            }
            throw new IllegalArgumentException(strA);
        }
    }

    @Override // androidx.compose.runtime.f2
    public final void b() {
        a();
    }

    @Override // androidx.compose.runtime.saveable.l
    public final boolean canBeSaved(Object obj) {
        f fVar = this.b;
        return fVar == null || fVar.canBeSaved(obj);
    }

    @Override // androidx.compose.runtime.f2
    public final void f() {
        e eVar = this.f6674f;
        if (eVar != null) {
            ((com.facebook.applinks.c) eVar).m();
        }
    }

    @Override // androidx.compose.runtime.f2
    public final void g() {
        e eVar = this.f6674f;
        if (eVar != null) {
            ((com.facebook.applinks.c) eVar).m();
        }
    }
}
