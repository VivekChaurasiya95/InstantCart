package in.swiggy.android.dls.filterchip.active;

import android.view.View;
import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableField;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f45032a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dls.filterchip.b f45033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f45034d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.a f45035e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f45036f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f45037g;

    public c(String str, boolean z, in.swiggy.android.dls.filterchip.b bVar, View view, in.swiggy.android.dls.a aVar, ObservableField observableField, String str2) {
        str.getClass();
        aVar.getClass();
        observableField.getClass();
        this.f45032a = str;
        this.b = z;
        this.f45033c = bVar;
        this.f45034d = view;
        this.f45035e = aVar;
        this.f45036f = observableField;
        this.f45037g = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f45032a, cVar.f45032a) && this.b == cVar.b && Intrinsics.e(this.f45033c, cVar.f45033c) && Intrinsics.e(this.f45034d, cVar.f45034d) && Intrinsics.e(this.f45035e, cVar.f45035e) && Intrinsics.e(this.f45036f, cVar.f45036f) && Intrinsics.e(this.f45037g, cVar.f45037g);
    }

    public final int hashCode() {
        int iC = w.c(this.f45032a.hashCode() * 31, 31, this.b);
        in.swiggy.android.dls.filterchip.b bVar = this.f45033c;
        int iHashCode = (iC + (bVar == null ? 0 : bVar.hashCode())) * 31;
        View view = this.f45034d;
        int iHashCode2 = (this.f45036f.hashCode() + ((this.f45035e.hashCode() + ((iHashCode + (view == null ? 0 : view.hashCode())) * 31)) * 31)) * 31;
        String str = this.f45037g;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("ActiveChipDataModel(label=", this.f45032a, ", isSelected=", this.b, ", rightIcon=");
        sbR.append(this.f45033c);
        sbR.append(", leftView=");
        sbR.append(this.f45034d);
        sbR.append(", componentAccessibilityInfo=");
        sbR.append(this.f45035e);
        sbR.append(", labelAnimationType=");
        sbR.append(this.f45036f);
        sbR.append(", id=");
        return l.v(sbR, this.f45037g, ")");
    }
}
