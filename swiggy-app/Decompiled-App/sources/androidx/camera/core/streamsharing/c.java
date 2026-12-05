package androidx.camera.core.streamsharing;

import androidx.camera.core.impl.SessionConfig$SessionError;
import androidx.camera.core.impl.m1;
import androidx.camera.core.impl.o1;
import androidx.camera.core.impl.w1;
import androidx.camera.core.t1;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c implements m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f1897a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f1898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f1899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.camera.core.impl.g f1900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.camera.core.impl.g f1901f;

    public /* synthetic */ c(d dVar, String str, String str2, w1 w1Var, androidx.camera.core.impl.g gVar, androidx.camera.core.impl.g gVar2) {
        this.f1897a = dVar;
        this.b = str;
        this.f1898c = str2;
        this.f1899d = w1Var;
        this.f1900e = gVar;
        this.f1901f = gVar2;
    }

    @Override // androidx.camera.core.impl.m1
    public final void a(o1 o1Var, SessionConfig$SessionError sessionConfig$SessionError) {
        d dVar = this.f1897a;
        if (dVar.c() == null) {
            return;
        }
        dVar.D();
        dVar.C(dVar.E(this.b, this.f1898c, this.f1899d, this.f1900e, this.f1901f));
        dVar.p();
        g gVar = dVar.p;
        gVar.getClass();
        in.swiggy.android.nux.fragments.b.v();
        Iterator it = gVar.f1906a.iterator();
        while (it.hasNext()) {
            gVar.j((t1) it.next());
        }
    }
}
