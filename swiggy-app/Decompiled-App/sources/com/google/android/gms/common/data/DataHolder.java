package com.google.android.gms.common.data;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.exoplayer2.offline.b;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
@KeepName
@Instrumented
public final class DataHolder extends AbstractSafeParcelable implements Closeable {

    @NonNull
    public static final Parcelable.Creator<DataHolder> CREATOR = new b(24);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20698a;
    public final String[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f20699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CursorWindow[] f20700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f20701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Bundle f20702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f20703g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f20704h = false;

    static {
        new ArrayList();
        new HashMap();
    }

    public DataHolder(int i2, String[] strArr, CursorWindow[] cursorWindowArr, int i3, Bundle bundle) {
        this.f20698a = i2;
        this.b = strArr;
        this.f20700d = cursorWindowArr;
        this.f20701e = i3;
        this.f20702f = bundle;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            try {
                if (!this.f20704h) {
                    this.f20704h = true;
                    int i2 = 0;
                    while (true) {
                        CursorWindow[] cursorWindowArr = this.f20700d;
                        if (i2 >= cursorWindowArr.length) {
                            break;
                        }
                        cursorWindowArr[i2].close();
                        i2++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void finalize() throws Throwable {
        boolean z;
        try {
            if (this.f20700d.length > 0) {
                synchronized (this) {
                    z = this.f20704h;
                }
                if (!z) {
                    close();
                    String string = toString();
                    StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 178);
                    sb.append("Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: ");
                    sb.append(string);
                    sb.append(")");
                    LogInstrumentation.e("DataBuffer", sb.toString());
                }
            }
            super.finalize();
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.Z0(parcel, 1, this.b, false);
        x.b1(parcel, 2, this.f20700d, i2);
        x.d1(parcel, 3, 4);
        parcel.writeInt(this.f20701e);
        x.O0(parcel, 4, this.f20702f, false);
        x.d1(parcel, 1000, 4);
        parcel.writeInt(this.f20698a);
        x.f1(iE1, parcel);
        if ((i2 & 1) != 0) {
            close();
        }
    }
}
