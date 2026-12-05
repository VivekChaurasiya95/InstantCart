package org.bouncycastle.math.ec.endo;

import in.swiggy.android.mxn.feature.dineout.entityTile.ui.g;
import java.math.BigInteger;
import org.bouncycastle.math.ec.h;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f89725a;
    public final g b;

    public b(h hVar, c cVar) {
        this.f89725a = cVar;
        this.b = new g(hVar.j(cVar.f89726a), 22);
    }

    public final BigInteger[] a(BigInteger bigInteger) {
        in.swiggy.android.widget.instamart.item.component.carousel.c cVar = this.f89725a.b;
        int i2 = cVar.f73925a;
        BigInteger bigIntegerO = in.swiggy.android.instamart_widgets.di.b.o(bigInteger, (BigInteger) cVar.f73929f, i2);
        BigInteger bigIntegerO2 = in.swiggy.android.instamart_widgets.di.b.o(bigInteger, (BigInteger) cVar.f73930g, i2);
        return new BigInteger[]{bigInteger.subtract(bigIntegerO.multiply((BigInteger) cVar.b).add(bigIntegerO2.multiply((BigInteger) cVar.f73927d))), bigIntegerO.multiply((BigInteger) cVar.f73926c).add(bigIntegerO2.multiply((BigInteger) cVar.f73928e)).negate()};
    }
}
