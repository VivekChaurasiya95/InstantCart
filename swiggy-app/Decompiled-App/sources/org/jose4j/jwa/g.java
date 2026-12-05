package org.jose4j.jwa;

import androidx.camera.camera2.internal.l;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes8.dex */
public abstract class g implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.slf4j.b f90192a = org.slf4j.d.b(getClass());
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f90193c;

    @Override // org.jose4j.jwa.a
    public final String f() {
        return this.b;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getName());
        sb.append("(");
        sb.append(this.b);
        sb.append(CLConstants.SALT_DELIMETER);
        return l.v(sb, this.f90193c, ")");
    }
}
