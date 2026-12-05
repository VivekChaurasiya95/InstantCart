package in.swiggy.dls.im.componentkit.items.selectButton;

import androidx.camera.camera2.internal.l;
import com.swiggy.assure.v1.x0;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SelectableButtonState f83997a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f83998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f83999d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextStyleV2 f84000e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SelectableButtonSize f84001f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f84002g;

    public c(SelectableButtonState selectableButtonState, String str, Function0 function0, Function0 function1, TextStyleV2 textStyleV2, SelectableButtonSize selectableButtonSize, int i2) {
        selectableButtonState.getClass();
        str.getClass();
        textStyleV2.getClass();
        selectableButtonSize.getClass();
        this.f83997a = selectableButtonState;
        this.b = str;
        this.f83998c = function0;
        this.f83999d = function1;
        this.f84000e = textStyleV2;
        this.f84001f = selectableButtonSize;
        this.f84002g = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f83997a == cVar.f83997a && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f83998c, cVar.f83998c) && Intrinsics.e(this.f83999d, cVar.f83999d) && this.f84000e == cVar.f84000e && this.f84001f == cVar.f84001f && this.f84002g == cVar.f84002g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f84002g) + ((this.f84001f.hashCode() + h.b(this.f84000e, androidx.activity.a.e(this.f83999d, androidx.activity.a.e(this.f83998c, w.b(this.f83997a.hashCode() * 31, 31, this.b), 31), 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectableButtonDataModel(state=");
        sb.append(this.f83997a);
        sb.append(", text=");
        sb.append(this.b);
        sb.append(", onClick=");
        x0.C(sb, this.f83998c, ", onDisabledClick=", this.f83999d, ", textStyle=");
        sb.append(this.f84000e);
        sb.append(", size=");
        sb.append(this.f84001f);
        sb.append(", iconEnabledBgColor=");
        return l.r(sb, this.f84002g, ")");
    }

    public /* synthetic */ c(SelectableButtonState selectableButtonState, String str, Function0 function0, Function0 function1) {
        this(selectableButtonState, str, function0, function1, TextStyleV2.OVERLINE_NEUTRAL_BOLD, SelectableButtonSize.DEFAULT, in.swiggy.dls.im.componentkit.c.im_ck_selectable_button_icon_enabled_bg);
    }
}
