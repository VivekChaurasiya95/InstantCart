package androidx.compose.runtime.snapshots;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements Map.Entry, kotlin.jvm.internal.markers.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6693a = 0;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f6694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.markers.a f6695d;

    public a0(b0 b0Var) {
        this.f6695d = b0Var;
        Map.Entry entry = b0Var.f6707d;
        entry.getClass();
        this.b = entry.getKey();
        Map.Entry entry2 = b0Var.f6707d;
        entry2.getClass();
        this.f6694c = entry2.getValue();
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        switch (this.f6693a) {
            case 1:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (((String) this.f6694c).equals(entry.getKey()) && Intrinsics.e(this.b, entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.f6693a) {
            case 0:
                return this.b;
            default:
                return (String) this.f6694c;
        }
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        switch (this.f6693a) {
            case 0:
                return this.f6694c;
            default:
                return this.b;
        }
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        switch (this.f6693a) {
            case 1:
                return this.b.hashCode() ^ ((String) this.f6694c).hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        int i2 = this.f6693a;
        kotlin.jvm.internal.markers.a aVar = this.f6695d;
        switch (i2) {
            case 0:
                b0 b0Var = (b0) aVar;
                s sVar = b0Var.f6705a;
                if (sVar.d().f6761d != b0Var.f6706c) {
                    defpackage.e.h();
                    return null;
                }
                Object obj2 = this.f6694c;
                sVar.put(this.b, obj);
                this.f6694c = obj;
                return obj2;
            default:
                obj.getClass();
                Object obj3 = this.b;
                this.b = obj;
                io.ktor.util.d dVar = (io.ktor.util.d) aVar;
                int iA = dVar.a((String) this.f6694c);
                if (iA >= 0) {
                    dVar.b[iA] = obj;
                }
                return obj3;
        }
    }

    public String toString() {
        switch (this.f6693a) {
            case 1:
                return ((String) this.f6694c) + '=' + this.b;
            default:
                return super.toString();
        }
    }

    public a0(io.ktor.util.d dVar, String str, Object obj) {
        this.f6695d = dVar;
        this.f6694c = str;
        this.b = obj;
    }
}
