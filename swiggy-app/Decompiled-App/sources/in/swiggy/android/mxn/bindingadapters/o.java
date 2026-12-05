package in.swiggy.android.mxn.bindingadapters;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f58340a;
    public final /* synthetic */ View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f58341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f58342d;

    public o(View view, View view2, long j2, long j3) {
        this.f58340a = view;
        this.b = view2;
        this.f58341c = j2;
        this.f58342d = j3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Intrinsics.e(this.b.getTag(w.b), Boolean.TRUE)) {
            int i2 = w.f58362a;
            w.D(this.b, this.f58341c, this.f58342d, 0);
        }
    }
}
