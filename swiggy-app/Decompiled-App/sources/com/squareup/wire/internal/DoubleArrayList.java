package com.squareup.wire.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0003H\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/squareup/wire/internal/DoubleArrayList;", "", "initialCapacity", "", "<init>", "(I)V", "data", "", "size", "toArray", "add", "", "double", "", "isNotEmpty", "", "ensureCapacity", "minCapacity", "toString", "", "Companion", "wire-runtime"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DoubleArrayList {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private double[] data;
    private int size;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/squareup/wire/internal/DoubleArrayList$Companion;", "", "<init>", "()V", "forDecoding", "Lcom/squareup/wire/internal/DoubleArrayList;", "minLengthInBytes", "", "minimumElementByteSize", "", "wire-runtime"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DoubleArrayList forDecoding(long minLengthInBytes, long minimumElementByteSize) {
            long j2 = minLengthInBytes / minimumElementByteSize;
            if (j2 > 2147483647L) {
                j2 = 2147483647L;
            }
            return new DoubleArrayList((int) j2);
        }

        private Companion() {
        }

        @NotNull
        public final DoubleArrayList forDecoding(int minLengthInBytes, int minimumElementByteSize) {
            return new DoubleArrayList(minLengthInBytes / minimumElementByteSize);
        }
    }

    public DoubleArrayList(int i2) {
        this.data = new double[i2];
    }

    private final void ensureCapacity(int minCapacity) {
        double[] dArr = this.data;
        if (minCapacity > dArr.length) {
            this.data = Arrays.copyOf(dArr, Math.max(((dArr.length * 3) / 2) + 1, minCapacity));
        }
    }

    public final void add(double d2) {
        ensureCapacity(this.size + 1);
        double[] dArr = this.data;
        int i2 = this.size;
        this.size = i2 + 1;
        dArr[i2] = d2;
    }

    public final boolean isNotEmpty() {
        return this.size > 0;
    }

    @NotNull
    public final double[] toArray() {
        int i2 = this.size;
        double[] dArr = this.data;
        if (i2 < dArr.length) {
            this.data = Arrays.copyOf(dArr, i2);
        }
        return this.data;
    }

    @NotNull
    public String toString() {
        String string = Arrays.toString(Arrays.copyOf(this.data, this.size));
        string.getClass();
        return string;
    }
}
