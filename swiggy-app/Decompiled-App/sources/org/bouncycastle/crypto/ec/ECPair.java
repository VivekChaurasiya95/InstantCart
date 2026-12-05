package org.bouncycastle.crypto.ec;

import org.bouncycastle.math.ec.q;

/* JADX INFO: loaded from: classes8.dex */
public class ECPair {
    private final q x;
    private final q y;

    public ECPair(q qVar, q qVar2) {
        this.x = qVar;
        this.y = qVar2;
    }

    public boolean equals(ECPair eCPair) {
        return eCPair.getX().c(getX()) && eCPair.getY().c(getY());
    }

    public q getX() {
        return this.x;
    }

    public q getY() {
        return this.y;
    }

    public int hashCode() {
        return (this.y.hashCode() * 37) + this.x.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj instanceof ECPair) {
            return equals((ECPair) obj);
        }
        return false;
    }
}
