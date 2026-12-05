package androidx.camera.core;

import android.os.Bundle;
import com.google.android.gms.measurement.internal.zzbc;
import com.google.android.gms.measurement.internal.zzbh;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes3.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1953a = 0;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f1954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f1955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f1956e;

    public y(y yVar) {
        this.f1954c = Collections.unmodifiableList((ArrayList) yVar.f1954c);
        this.f1955d = Collections.unmodifiableList((ArrayList) yVar.f1955d);
        this.f1956e = Collections.unmodifiableList((ArrayList) yVar.f1956e);
        this.b = yVar.b;
    }

    public static y a(zzbh zzbhVar) {
        return new y(zzbhVar.f21747a, zzbhVar.f21748c, zzbhVar.b.x1(), zzbhVar.f21749d);
    }

    public zzbh b() {
        return new zzbh((String) this.f1954c, new zzbc(new Bundle((Bundle) this.f1956e)), (String) this.f1955d, this.b);
    }

    public String toString() {
        switch (this.f1953a) {
            case 2:
                String str = (String) this.f1955d;
                String str2 = (String) this.f1954c;
                String strValueOf = String.valueOf((Bundle) this.f1956e);
                StringBuilder sbW = defpackage.w.w("origin=", str, ",name=", str2, ",params=");
                sbW.append(strValueOf);
                return sbW.toString();
            default:
                return super.toString();
        }
    }

    public y(String str, String str2, Bundle bundle, long j2) {
        this.f1954c = str;
        this.f1955d = str2;
        this.f1956e = bundle;
        this.b = j2;
    }

    public y(c1 c1Var) {
        ArrayList arrayList = new ArrayList();
        this.f1954c = arrayList;
        this.f1955d = new ArrayList();
        this.f1956e = new ArrayList();
        this.b = 5000L;
        arrayList.add(c1Var);
    }
}
