package com.google.android.material.chip;

import android.graphics.Typeface;
import com.google.android.material.internal.h;
import com.google.android.material.internal.i;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends in.swiggy.android.widget.instamart.grid.di.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22044a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f22044a = i2;
        this.b = obj;
    }

    @Override // in.swiggy.android.widget.instamart.grid.di.a
    public final void u(int i2) {
        switch (this.f22044a) {
            case 0:
                break;
            default:
                i iVar = (i) this.b;
                iVar.f22193d = true;
                h hVar = (h) iVar.f22194e.get();
                if (hVar != null) {
                    hVar.a();
                }
                break;
        }
    }

    @Override // in.swiggy.android.widget.instamart.grid.di.a
    public final void v(Typeface typeface, boolean z) {
        int i2 = this.f22044a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                Chip chip = (Chip) obj;
                d dVar = chip.f22026e;
                chip.setText(dVar.j2 ? dVar.E : chip.getText());
                chip.requestLayout();
                chip.invalidate();
                break;
            default:
                if (!z) {
                    i iVar = (i) obj;
                    iVar.f22193d = true;
                    h hVar = (h) iVar.f22194e.get();
                    if (hVar != null) {
                        hVar.a();
                    }
                    break;
                }
                break;
        }
    }

    private final void D(int i2) {
    }
}
