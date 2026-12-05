package in.swiggy.android.dodigitalmenu.manager;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends in.swiggy.android.widget.grid.rxcards.view.di.b {
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f45937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DigitalMenuAction$TablePinAction$PinState f45938d;

    public h(String str, String str2, DigitalMenuAction$TablePinAction$PinState digitalMenuAction$TablePinAction$PinState) {
        str.getClass();
        digitalMenuAction$TablePinAction$PinState.getClass();
        this.b = str;
        this.f45937c = str2;
        this.f45938d = digitalMenuAction$TablePinAction$PinState;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.b, hVar.b) && this.f45937c.equals(hVar.f45937c) && this.f45938d == hVar.f45938d;
    }

    public final int hashCode() {
        return this.f45938d.hashCode() + w.b(this.b.hashCode() * 31, 31, this.f45937c);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ShowTablePin(tablePin=", this.b, ", hostName=", this.f45937c, ", state=");
        sbW.append(this.f45938d);
        sbW.append(")");
        return sbW.toString();
    }
}
