package org.bouncycastle.util;

import java.security.PrivilegedAction;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements PrivilegedAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f90050a;

    @Override // java.security.PrivilegedAction
    public final Object run() {
        switch (this.f90050a) {
            case 0:
                return System.getProperty("line.separator");
            default:
                return ClassLoader.getSystemClassLoader();
        }
    }
}
