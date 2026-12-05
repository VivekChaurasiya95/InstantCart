package org.bouncycastle.crypto.params;

import in.swiggy.android.widget.multisizemxn.item.n;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public class DHValidationParameters {
    private int counter;
    private byte[] seed;

    public DHValidationParameters(byte[] bArr, int i2) {
        this.seed = n.g(bArr);
        this.counter = i2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DHValidationParameters)) {
            return false;
        }
        DHValidationParameters dHValidationParameters = (DHValidationParameters) obj;
        if (dHValidationParameters.counter != this.counter) {
            return false;
        }
        return Arrays.equals(this.seed, dHValidationParameters.seed);
    }

    public int getCounter() {
        return this.counter;
    }

    public byte[] getSeed() {
        return n.g(this.seed);
    }

    public int hashCode() {
        return n.x(this.seed) ^ this.counter;
    }
}
