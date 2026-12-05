package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.a2;
import com.google.android.exoplayer2.b2;
import com.google.android.exoplayer2.c2;

/* JADX INFO: loaded from: classes3.dex */
public final class v extends s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f18933c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v(c2 c2Var, int i2) {
        super(c2Var);
        this.f18933c = i2;
    }

    @Override // com.google.android.exoplayer2.source.s, com.google.android.exoplayer2.c2
    public int e(int i2, int i3, boolean z) {
        switch (this.f18933c) {
            case 0:
                c2 c2Var = this.b;
                int iE = c2Var.e(i2, i3, z);
                return iE == -1 ? c2Var.a(z) : iE;
            default:
                return super.e(i2, i3, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.s, com.google.android.exoplayer2.c2
    public a2 f(int i2, a2 a2Var, boolean z) {
        switch (this.f18933c) {
            case 1:
                super.f(i2, a2Var, z);
                a2Var.f16862f = true;
                return a2Var;
            case 2:
                super.f(i2, a2Var, z);
                a2Var.f16862f = true;
                return a2Var;
            default:
                return super.f(i2, a2Var, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.s, com.google.android.exoplayer2.c2
    public int k(int i2, int i3, boolean z) {
        switch (this.f18933c) {
            case 0:
                c2 c2Var = this.b;
                int iK = c2Var.k(i2, i3, z);
                return iK == -1 ? c2Var.c(z) : iK;
            default:
                return super.k(i2, i3, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.s, com.google.android.exoplayer2.c2
    public b2 m(int i2, b2 b2Var, long j2) {
        switch (this.f18933c) {
            case 1:
                super.m(i2, b2Var, j2);
                b2Var.f17103l = true;
                return b2Var;
            case 2:
                super.m(i2, b2Var, j2);
                b2Var.f17103l = true;
                return b2Var;
            default:
                return super.m(i2, b2Var, j2);
        }
    }
}
