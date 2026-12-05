package com.airbnb.lottie.compose;

import androidx.compose.ui.node.y0;
import defpackage.w;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/airbnb/lottie/compose/g;", "Landroidx/compose/ui/node/y0;", "Lcom/airbnb/lottie/compose/h;", "lottie-compose_release"}, k = 1, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class g extends y0 {
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14250c;

    public g(int i2, int i3) {
        this.b = i2;
        this.f14250c = i3;
    }

    @Override // androidx.compose.ui.node.y0
    public final androidx.compose.ui.p a() {
        h hVar = new h();
        hVar.o = this.b;
        hVar.p = this.f14250c;
        return hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.b == gVar.b && this.f14250c == gVar.f14250c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f14250c) + (Integer.hashCode(this.b) * 31);
    }

    @Override // androidx.compose.ui.node.y0
    public final void q(androidx.compose.ui.p pVar) {
        h hVar = (h) pVar;
        hVar.getClass();
        hVar.o = this.b;
        hVar.p = this.f14250c;
    }

    public final String toString() {
        return w.l("LottieAnimationSizeElement(width=", ", height=", this.b, this.f14250c, ")");
    }
}
