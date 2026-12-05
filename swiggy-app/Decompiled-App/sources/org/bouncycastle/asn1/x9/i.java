package org.bouncycastle.asn1.x9;

/* JADX INFO: loaded from: classes8.dex */
public abstract class i {
    private h params;

    public abstract h createParameters();

    public synchronized h getParameters() {
        try {
            if (this.params == null) {
                this.params = createParameters();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.params;
    }
}
