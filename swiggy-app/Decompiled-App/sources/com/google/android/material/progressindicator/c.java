package com.google.android.material.progressindicator;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.vectordrawable.graphics.drawable.b f22205a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22206c;

    public /* synthetic */ c(Object obj, int i2) {
        this.b = i2;
        this.f22206c = obj;
    }

    public final void a() {
        int i2 = this.b;
        Object obj = this.f22206c;
        switch (i2) {
            case 0:
                d dVar = (d) obj;
                dVar.setIndeterminate(false);
                dVar.a(0, false);
                dVar.a(dVar.b, dVar.f22209c);
                break;
            case 1:
                d dVar2 = (d) obj;
                if (!dVar2.f22213g) {
                    dVar2.setVisibility(dVar2.f22214h);
                }
                break;
            default:
                ((androidx.vectordrawable.graphics.drawable.f) obj).start();
                break;
        }
    }
}
