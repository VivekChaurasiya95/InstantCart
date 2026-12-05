package org.bouncycastle.math.field;

import in.swiggy.android.widget.multisizemxn.item.n;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f89788a;

    public c(int[] iArr) {
        this.f89788a = (int[]) iArr.clone();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            return Arrays.equals(this.f89788a, ((c) obj).f89788a);
        }
        return false;
    }

    public final int hashCode() {
        return n.y(this.f89788a);
    }
}
