package androidx.compose.ui;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends i {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f7735l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f7736m;

    public m(String str, Object obj, Function1 function1, kotlin.jvm.functions.c cVar) {
        super(function1, cVar);
        this.f7735l = str;
        this.f7736m = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f7735l.equals(mVar.f7735l) && Intrinsics.e(this.f7736m, mVar.f7736m);
    }

    public final int hashCode() {
        int iHashCode = this.f7735l.hashCode() * 31;
        Object obj = this.f7736m;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }
}
