package com.google.firebase.components;

import com.google.firebase.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23158a;
    public final /* synthetic */ Provider b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Provider f23159c;

    public /* synthetic */ f(Provider provider, Provider provider2, int i2) {
        this.f23158a = i2;
        this.f23159c = provider;
        this.b = provider2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f23158a) {
            case 0:
                ((OptionalProvider) this.f23159c).set(this.b);
                break;
            default:
                ((LazySet) this.f23159c).add(this.b);
                break;
        }
    }
}
