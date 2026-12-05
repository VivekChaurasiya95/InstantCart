package androidx.compose.foundation.text;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class s2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.work.impl.model.c f5039a;
    public androidx.work.impl.model.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Long f5041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f5042e;

    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    public final void a(androidx.compose.ui.text.input.y yVar) {
        androidx.work.impl.model.c cVar;
        androidx.compose.ui.text.input.y yVar2;
        this.f5042e = false;
        androidx.work.impl.model.c cVar2 = this.f5039a;
        if (Intrinsics.e(yVar, cVar2 != null ? (androidx.compose.ui.text.input.y) cVar2.b : null)) {
            return;
        }
        String str = yVar.f8540a.b;
        androidx.work.impl.model.c cVar3 = this.f5039a;
        boolean zE = Intrinsics.e(str, (cVar3 == null || (yVar2 = (androidx.compose.ui.text.input.y) cVar3.b) == null) ? null : yVar2.f8540a.b);
        androidx.work.impl.model.c cVar4 = this.f5039a;
        if (zE) {
            if (cVar4 != null) {
                cVar4.b = yVar;
                return;
            }
            return;
        }
        this.f5039a = new androidx.work.impl.model.c(cVar4, yVar);
        this.b = null;
        int length = yVar.f8540a.b.length() + this.f5040c;
        this.f5040c = length;
        if (length > 100000) {
            androidx.work.impl.model.c cVar5 = this.f5039a;
            if ((cVar5 != null ? (androidx.work.impl.model.c) cVar5.f12620a : null) == null) {
                return;
            }
            while (true) {
                if (cVar5 == null) {
                    cVar = null;
                } else {
                    androidx.work.impl.model.c cVar6 = (androidx.work.impl.model.c) cVar5.f12620a;
                    if (cVar6 != null) {
                        cVar = (androidx.work.impl.model.c) cVar6.f12620a;
                    } else {
                        cVar = null;
                    }
                }
                if (cVar == null) {
                    break;
                } else {
                    cVar5 = (androidx.work.impl.model.c) cVar5.f12620a;
                }
            }
            if (cVar5 != null) {
                cVar5.f12620a = null;
            }
        }
    }
}
