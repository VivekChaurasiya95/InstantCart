package com.caverock.androidsvg;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15768a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.caverock.androidsvg.d
    public final boolean a(x0 x0Var) {
        switch (this.f15768a) {
            case 0:
                return !(x0Var instanceof v0) || ((v0) x0Var).d().size() == 0;
            case 1:
                return x0Var.b == null;
            default:
                return false;
        }
    }

    public final String toString() {
        switch (this.f15768a) {
            case 0:
                return "empty";
            case 1:
                return "root";
            default:
                return "target";
        }
    }
}
