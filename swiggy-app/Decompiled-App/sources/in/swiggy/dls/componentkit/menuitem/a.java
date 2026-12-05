package in.swiggy.dls.componentkit.menuitem;

import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends in.swiggy.android.widget.rxcards.viewmodels.rig.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f81007a;
    public final Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function0 f81008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f81009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ThemeType f81010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f81011f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AddItemButtonV2Variant f81012g;

    public /* synthetic */ a(Function0 function0, Function0 function1, Function0 function2, String str, ThemeType themeType, AddItemButtonV2Variant addItemButtonV2Variant, int i2) {
        this(function0, function1, function2, str, (i2 & 16) != 0 ? ThemeType.DEFAULT : themeType, (Integer) null, (i2 & 64) != 0 ? AddItemButtonV2Variant.DEFAULT : addItemButtonV2Variant);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f81007a, aVar.f81007a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f81008c, aVar.f81008c) && Intrinsics.e(this.f81009d, aVar.f81009d) && this.f81010e == aVar.f81010e && Intrinsics.e(this.f81011f, aVar.f81011f) && this.f81012g == aVar.f81012g;
    }

    public final int hashCode() {
        int iE = androidx.activity.a.e(this.b, this.f81007a.hashCode() * 31, 31);
        Function0 function0 = this.f81008c;
        int iHashCode = (iE + (function0 == null ? 0 : function0.hashCode())) * 31;
        String str = this.f81009d;
        int iHashCode2 = (this.f81010e.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        Integer num = this.f81011f;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        AddItemButtonV2Variant addItemButtonV2Variant = this.f81012g;
        return iHashCode3 + (addItemButtonV2Variant != null ? addItemButtonV2Variant.hashCode() : 0);
    }

    public final String toString() {
        return "AddItem(onIncrementClick=" + this.f81007a + ", onDecrementClick=" + this.b + ", onCartClick=" + this.f81008c + ", helperText=" + this.f81009d + ", buttonTheme=" + this.f81010e + ", buttonIcon=" + this.f81011f + ", buttonVariant=" + this.f81012g + ")";
    }

    public a(Function0 function0, Function0 function1, Function0 function2, String str, ThemeType themeType, Integer num, AddItemButtonV2Variant addItemButtonV2Variant) {
        themeType.getClass();
        this.f81007a = function0;
        this.b = function1;
        this.f81008c = function2;
        this.f81009d = str;
        this.f81010e = themeType;
        this.f81011f = num;
        this.f81012g = addItemButtonV2Variant;
    }
}
