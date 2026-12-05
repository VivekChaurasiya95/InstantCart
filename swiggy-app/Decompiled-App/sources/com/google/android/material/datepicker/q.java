package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22095a;
    public final /* synthetic */ Fragment b;

    public /* synthetic */ q(Fragment fragment, int i2) {
        this.f22095a = i2;
        this.b = fragment;
    }

    public final void a() {
        int i2 = this.f22095a;
        Fragment fragment = this.b;
        switch (i2) {
            case 0:
                ((MaterialDatePicker) fragment).C0.setEnabled(false);
                break;
            default:
                Iterator it = ((MaterialTextInputPicker) fragment).N.iterator();
                while (it.hasNext()) {
                    ((q) it.next()).a();
                }
                break;
        }
    }

    public final void b(Object obj) {
        int i2 = this.f22095a;
        Fragment fragment = this.b;
        switch (i2) {
            case 0:
                MaterialDatePicker materialDatePicker = (MaterialDatePicker) fragment;
                materialDatePicker.x1();
                materialDatePicker.C0.setEnabled(materialDatePicker.S.W0());
                break;
            default:
                Iterator it = ((MaterialTextInputPicker) fragment).N.iterator();
                while (it.hasNext()) {
                    ((q) it.next()).b(obj);
                }
                break;
        }
    }
}
