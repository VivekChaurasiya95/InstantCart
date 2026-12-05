package com.facebook.internal.gatekeeper;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f16279a;

    public b(int i2) {
        switch (i2) {
            case 1:
                this.f16279a = new ConcurrentHashMap(16);
                break;
            default:
                this.f16279a = new ConcurrentHashMap();
                break;
        }
    }
}
