package com.nimbusds.jose;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class JOSEObjectType implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24958a;

    public JOSEObjectType(String str) {
        this.f24958a = str;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof JOSEObjectType) && this.f24958a.toLowerCase().equals(((JOSEObjectType) obj).f24958a.toLowerCase());
    }

    public final int hashCode() {
        return this.f24958a.toLowerCase().hashCode();
    }

    public final String toString() {
        return this.f24958a;
    }
}
