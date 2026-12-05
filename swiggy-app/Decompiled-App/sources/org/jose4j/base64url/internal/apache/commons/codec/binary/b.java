package org.jose4j.base64url.internal.apache.commons.codec.binary;

import android.util.Log;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.e;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f90158a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f90159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f90160d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f90161e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f90162f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f90163g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f90164h;

    public /* synthetic */ b(int i2) {
        this.f90158a = i2;
    }

    public void a(RecyclerView recyclerView) {
        int i2 = this.f90161e;
        if (i2 >= 0) {
            this.f90161e = -1;
            recyclerView.Z(i2);
            this.f90162f = false;
            return;
        }
        if (!this.f90162f) {
            this.f90163g = 0;
            return;
        }
        Interpolator interpolator = (Interpolator) this.f90164h;
        if (interpolator != null && this.f90160d < 1) {
            e.f("If you provide an interpolator, you must set a positive duration");
            return;
        }
        int i3 = this.f90160d;
        if (i3 < 1) {
            e.f("Scroll duration must be a positive number");
            return;
        }
        recyclerView.c1.c(this.b, this.f90159c, i3, interpolator);
        int i4 = this.f90163g + 1;
        this.f90163g = i4;
        if (i4 > 10) {
            Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
        }
        this.f90162f = false;
    }

    public void b(int i2, int i3, int i4, Interpolator interpolator) {
        this.b = i2;
        this.f90159c = i3;
        this.f90160d = i4;
        this.f90164h = interpolator;
        this.f90162f = true;
    }

    public String toString() {
        switch (this.f90158a) {
            case 0:
                String simpleName = b.class.getSimpleName();
                String string = Arrays.toString((byte[]) this.f90164h);
                int i2 = this.f90161e;
                boolean z = this.f90162f;
                int i3 = this.b;
                int i4 = this.f90163g;
                int i5 = this.f90159c;
                int i6 = this.f90160d;
                StringBuilder sb = new StringBuilder();
                sb.append(simpleName);
                sb.append("[buffer=");
                sb.append(string);
                sb.append(", currentLinePos=");
                sb.append(i2);
                sb.append(", eof=");
                sb.append(z);
                sb.append(", ibitWorkArea=");
                sb.append(i3);
                androidx.compose.ui.unit.a.r(i4, i5, ", lbitWorkArea=0, modulus=", ", pos=", sb);
                sb.append(", readPos=");
                sb.append(i6);
                sb.append("]");
                return sb.toString();
            default:
                return super.toString();
        }
    }
}
