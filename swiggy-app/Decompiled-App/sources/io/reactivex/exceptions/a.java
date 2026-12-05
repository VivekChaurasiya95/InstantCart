package io.reactivex.exceptions;

import in.swiggy.android.widget.instamart.item.kit.marker.c;
import java.io.PrintStream;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends c {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f86436c;

    public /* synthetic */ a(Object obj, int i2) {
        this.b = i2;
        this.f86436c = obj;
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.marker.c
    public final void y(String str) {
        int i2 = this.b;
        Object obj = this.f86436c;
        switch (i2) {
            case 0:
                ((PrintStream) obj).println((Object) str);
                break;
            default:
                ((PrintWriter) obj).println((Object) str);
                break;
        }
    }
}
