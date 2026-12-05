package org.bouncycastle.crypto.params;

import in.swiggy.android.widget.multisizemxn.item.n;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public class DSAValidationParameters {
    private int counter;
    private byte[] seed;
    private int usageIndex;

    public DSAValidationParameters(byte[] bArr, int i2, int i3) {
        this.seed = n.g(bArr);
        this.counter = i2;
        this.usageIndex = i3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DSAValidationParameters)) {
            return false;
        }
        DSAValidationParameters dSAValidationParameters = (DSAValidationParameters) obj;
        if (dSAValidationParameters.counter != this.counter) {
            return false;
        }
        return Arrays.equals(this.seed, dSAValidationParameters.seed);
    }

    public int getCounter() {
        return this.counter;
    }

    public byte[] getSeed() {
        return n.g(this.seed);
    }

    public int getUsageIndex() {
        return this.usageIndex;
    }

    public int hashCode() {
        return n.x(this.seed) ^ this.counter;
    }

    public DSAValidationParameters(byte[] bArr, int i2) {
        this(bArr, i2, -1);
    }
}
