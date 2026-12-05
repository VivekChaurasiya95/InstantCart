package in.swiggy.android.compose.instamart.print.composable.common;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.q;
import com.facebook.internal.x;
import com.google.android.play.core.splitinstall.o;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.feature.calendar.model.CalendarData;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33532a = 2;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f33533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f33534d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f33535e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f33536f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f33537g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f33538h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f33539i;

    public /* synthetic */ b(y yVar, q qVar, Haptic haptic, Haptic haptic2, Haptic haptic3, Haptic haptic4, int i2, int i3) {
        this.f33536f = yVar;
        this.f33537g = qVar;
        this.f33538h = haptic;
        this.f33539i = haptic2;
        this.f33534d = haptic3;
        this.f33535e = haptic4;
        this.b = i2;
        this.f33533c = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f33532a;
        int i3 = this.b;
        Object obj3 = this.f33535e;
        Object obj4 = this.f33534d;
        Object obj5 = this.f33539i;
        Object obj6 = this.f33538h;
        Object obj7 = this.f33537g;
        Object obj8 = this.f33536f;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(i3 | 1);
                int i4 = this.f33533c;
                o.l(iT, i4, (m) obj, (String) obj8, (String) obj7, (String) obj6, (String) obj5, (Function0) obj4, (Function0) obj3);
                break;
            case 1:
                ((Integer) obj2).getClass();
                androidx.camera.core.impl.utils.executor.i.d((CalendarData) obj8, this.b, (List) obj7, this.f33533c, (Function2) obj6, (Function0) obj4, (Function0) obj3, (q) obj5, (m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.instamart_widgets.di.b.i((y) obj8, (q) obj7, (Haptic) obj6, (Haptic) obj5, (Haptic) obj4, (Haptic) obj3, (m) obj, androidx.compose.runtime.j.t(i3 | 1), this.f33533c);
                break;
            default:
                String str = (String) obj8;
                TextStyleV2 textStyleV2 = (TextStyleV2) obj7;
                TextColor textColor = (TextColor) obj6;
                q qVar = (q) obj5;
                a0 a0Var = (a0) obj4;
                androidx.compose.ui.text.style.k kVar = (androidx.compose.ui.text.style.k) obj3;
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    x.g(str, textStyleV2, textColor, qVar, this.b, null, this.f33533c, false, null, false, null, a0Var, kVar, i0Var, 0, 0, 1952);
                } else {
                    i0Var.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(CalendarData calendarData, int i2, List list, int i3, Function2 function2, Function0 function0, Function0 function1, q qVar, int i4) {
        this.f33536f = calendarData;
        this.b = i2;
        this.f33537g = list;
        this.f33533c = i3;
        this.f33538h = function2;
        this.f33534d = function0;
        this.f33535e = function1;
        this.f33539i = qVar;
    }

    public /* synthetic */ b(String str, TextStyleV2 textStyleV2, TextColor textColor, q qVar, int i2, int i3, a0 a0Var, androidx.compose.ui.text.style.k kVar) {
        this.f33536f = str;
        this.f33537g = textStyleV2;
        this.f33538h = textColor;
        this.f33539i = qVar;
        this.b = i2;
        this.f33533c = i3;
        this.f33534d = a0Var;
        this.f33535e = kVar;
    }

    public /* synthetic */ b(String str, String str2, String str3, Function0 function0, String str4, Function0 function1, int i2, int i3) {
        this.f33536f = str;
        this.f33537g = str2;
        this.f33538h = str3;
        this.f33534d = function0;
        this.f33539i = str4;
        this.f33535e = function1;
        this.b = i2;
        this.f33533c = i3;
    }
}
