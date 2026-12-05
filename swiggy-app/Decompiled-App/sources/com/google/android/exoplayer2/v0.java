package com.google.android.exoplayer2;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f19772a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f19773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19774d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImmutableList f19775e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f19776f;

    /* JADX WARN: Multi-variable type inference failed */
    public v0(Uri uri, String str, t1 t1Var, List list, String str2, ImmutableList immutableList, Object obj) {
        this.f19772a = uri;
        this.b = str;
        this.f19773c = list;
        this.f19774d = str2;
        this.f19775e = immutableList;
        int i2 = ImmutableList.b;
        Object[] objArrCopyOf = new Object[4];
        int i3 = 0;
        int i4 = 0;
        while (i3 < immutableList.size()) {
            ((w0) immutableList.get(i3)).getClass();
            w0 w0Var = new w0();
            int i5 = i4 + 1;
            if (objArrCopyOf.length < i5) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, in.swiggy.android.network.interceptors.v.l(objArrCopyOf.length, i5));
            }
            objArrCopyOf[i4] = w0Var;
            i3++;
            i4 = i5;
        }
        ImmutableList.i(i4, objArrCopyOf);
        this.f19776f = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return this.f19772a.equals(v0Var.f19772a) && com.google.android.exoplayer2.util.x.a(this.b, v0Var.b) && com.google.android.exoplayer2.util.x.a(null, null) && this.f19773c.equals(v0Var.f19773c) && com.google.android.exoplayer2.util.x.a(this.f19774d, v0Var.f19774d) && this.f19775e.equals(v0Var.f19775e) && com.google.android.exoplayer2.util.x.a(this.f19776f, v0Var.f19776f);
    }

    public final int hashCode() {
        int iHashCode = this.f19772a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (this.f19773c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 29791)) * 31;
        String str2 = this.f19774d;
        int iHashCode3 = (this.f19775e.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        Object obj = this.f19776f;
        return iHashCode3 + (obj != null ? obj.hashCode() : 0);
    }
}
