package com.nimbusds.jose;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class Algorithm implements Serializable {
    public static final Algorithm b;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24934a;

    static {
        Requirement requirement = Requirement.REQUIRED;
        b = new Algorithm("none");
    }

    public Algorithm(String str) {
        this.f24934a = str;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof Algorithm) && this.f24934a.equals(obj.toString());
    }

    public final int hashCode() {
        return this.f24934a.hashCode();
    }

    public final String toString() {
        return this.f24934a;
    }
}
