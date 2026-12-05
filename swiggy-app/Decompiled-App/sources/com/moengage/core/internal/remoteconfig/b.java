package com.moengage.core.internal.remoteconfig;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f24493a;

    public b(boolean z) {
        this.f24493a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && this.f24493a == ((b) obj).f24493a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f24493a);
    }

    public final String toString() {
        return l.x(new StringBuilder("KmmModuleStatus(isConditionEvaluatorEnabled="), this.f24493a, ')');
    }
}
