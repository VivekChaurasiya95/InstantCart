package androidx.transition;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f12109a;
    public final /* synthetic */ ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f12110c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f12111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f12112e;

    public j(l lVar, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2) {
        this.f12112e = lVar;
        this.f12109a = obj;
        this.b = arrayList;
        this.f12110c = obj2;
        this.f12111d = arrayList2;
    }

    @Override // androidx.transition.w, androidx.transition.t
    public final void e(v vVar) {
        l lVar = this.f12112e;
        Object obj = this.f12109a;
        if (obj != null) {
            lVar.u(obj, this.b, null);
        }
        Object obj2 = this.f12110c;
        if (obj2 != null) {
            lVar.u(obj2, this.f12111d, null);
        }
    }

    @Override // androidx.transition.t
    public final void f(v vVar) {
        vVar.x(this);
    }
}
