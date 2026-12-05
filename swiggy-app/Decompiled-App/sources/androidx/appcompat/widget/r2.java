package androidx.appcompat.widget;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class r2 extends androidx.emoji2.text.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f798a;

    public r2(SwitchCompat switchCompat) {
        this.f798a = new WeakReference(switchCompat);
    }

    @Override // androidx.emoji2.text.g
    public final void a() {
        SwitchCompat switchCompat = (SwitchCompat) this.f798a.get();
        if (switchCompat != null) {
            switchCompat.c();
        }
    }

    @Override // androidx.emoji2.text.g
    public final void b() {
        SwitchCompat switchCompat = (SwitchCompat) this.f798a.get();
        if (switchCompat != null) {
            switchCompat.c();
        }
    }
}
