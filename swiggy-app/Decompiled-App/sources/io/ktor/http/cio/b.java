package io.ktor.http.cio;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f86165a;

    public final int a(int i2) {
        return ((int[]) this.f86165a.get(i2 / 768))[i2 % 768];
    }

    public final void b(int i2, int i3) {
        ((int[]) this.f86165a.get(i2 / 768))[i2 % 768] = i3;
    }
}
