package com.moengage.richnotification.internal.observers;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24850a;
    public final /* synthetic */ e b;

    public /* synthetic */ d(e eVar, int i2) {
        this.f24850a = i2;
        this.b = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f24850a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.D(eVar.f24851a, eVar.b);
                break;
            case 1:
                in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.D(eVar.f24851a, eVar.b);
                break;
            case 2:
                e.b(eVar);
                break;
            default:
                e.b(eVar);
                break;
        }
    }
}
