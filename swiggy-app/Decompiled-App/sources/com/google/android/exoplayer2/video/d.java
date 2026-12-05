package com.google.android.exoplayer2.video;

import com.newrelic.agent.android.util.Constants;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f19796a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f19797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f19798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f19799e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f19800f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean[] f19801g = new boolean[15];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19802h;

    public final boolean a() {
        return this.f19798d > 15 && this.f19802h == 0;
    }

    public final void b(long j2) {
        long j3 = this.f19798d;
        if (j3 == 0) {
            this.f19796a = j2;
        } else if (j3 == 1) {
            long j4 = j2 - this.f19796a;
            this.b = j4;
            this.f19800f = j4;
            this.f19799e = 1L;
        } else {
            long j5 = j2 - this.f19797c;
            int i2 = (int) (j3 % 15);
            long jAbs = Math.abs(j5 - this.b);
            boolean[] zArr = this.f19801g;
            if (jAbs <= Constants.Network.MAX_PAYLOAD_SIZE) {
                this.f19799e++;
                this.f19800f += j5;
                if (zArr[i2]) {
                    zArr[i2] = false;
                    this.f19802h--;
                }
            } else if (!zArr[i2]) {
                zArr[i2] = true;
                this.f19802h++;
            }
        }
        this.f19798d++;
        this.f19797c = j2;
    }

    public final void c() {
        this.f19798d = 0L;
        this.f19799e = 0L;
        this.f19800f = 0L;
        this.f19802h = 0;
        Arrays.fill(this.f19801g, false);
    }
}
