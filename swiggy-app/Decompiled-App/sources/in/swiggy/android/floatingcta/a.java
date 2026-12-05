package in.swiggy.android.floatingcta;

import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f50706a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f50707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f50708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f50709e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q0 f50710f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f50711g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e f50712h;

    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    public a(String str, Integer num, int i2, Function1 function1) {
        int iIntValue;
        this.f50706a = str;
        this.b = i2;
        this.f50707c = function1;
        if (num == null) {
            iIntValue = 0;
        } else {
            num = num.intValue() <= 0 ? null : num;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
        }
        this.f50708d = iIntValue;
        Integer numValueOf = iIntValue <= 0 ? null : Integer.valueOf(iIntValue);
        String strValueOf = numValueOf != null ? String.valueOf(numValueOf.intValue()) : null;
        this.f50709e = strValueOf == null ? "" : strValueOf;
        this.f50710f = kotlinx.coroutines.flow.i.a(Boolean.FALSE);
        this.f50711g = kotlinx.coroutines.flow.i.a(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        this.f50712h = new e(this, 2);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
