package com.google.android.datatransport.runtime;

import android.util.Base64;
import androidx.work.impl.model.z;
import com.google.android.datatransport.Priority;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16750a;
    public final byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Priority f16751c;

    public j(String str, byte[] bArr, Priority priority) {
        this.f16750a = str;
        this.b = bArr;
        this.f16751c = priority;
    }

    public static z a() {
        z zVar = new z((char) 0, 13);
        zVar.S(Priority.DEFAULT);
        return zVar;
    }

    public final j b(Priority priority) {
        z zVarA = a();
        zVarA.N(this.f16750a);
        zVarA.S(priority);
        zVarA.f12685c = this.b;
        return zVarA.e();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (this.f16750a.equals(jVar.f16750a)) {
                if (Arrays.equals(this.b, jVar instanceof j ? jVar.b : jVar.b) && this.f16751c.equals(jVar.f16751c)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f16751c.hashCode() ^ ((((this.f16750a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.b)) * 1000003);
    }

    public final String toString() {
        byte[] bArr = this.b;
        String strEncodeToString = bArr == null ? "" : Base64.encodeToString(bArr, 2);
        StringBuilder sb = new StringBuilder("TransportContext(");
        sb.append(this.f16750a);
        sb.append(", ");
        sb.append(this.f16751c);
        sb.append(", ");
        return androidx.camera.camera2.internal.l.v(sb, strEncodeToString, ")");
    }
}
