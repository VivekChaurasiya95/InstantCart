package com.bumptech.glide;

import com.bumptech.glide.manager.q;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class n implements com.bumptech.glide.manager.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f15520a;
    public final /* synthetic */ o b;

    public n(o oVar, q qVar) {
        this.b = oVar;
        this.f15520a = qVar;
    }

    @Override // com.bumptech.glide.manager.b
    public final void a(boolean z) {
        if (z) {
            synchronized (this.b) {
                q qVar = this.f15520a;
                for (com.bumptech.glide.request.c cVar : com.bumptech.glide.util.n.e((Set) qVar.f15517c)) {
                    if (!cVar.b() && !cVar.c()) {
                        cVar.clear();
                        if (qVar.b) {
                            ((HashSet) qVar.f15518d).add(cVar);
                        } else {
                            cVar.h();
                        }
                    }
                }
            }
        }
    }
}
