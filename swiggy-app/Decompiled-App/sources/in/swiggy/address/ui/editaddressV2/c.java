package in.swiggy.address.ui.editaddressV2;

import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.q;
import in.swiggy.android.composer.feature.referral.data.e1;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.tejas.commons.feature.referral.model.MediaReferralData;
import in.swiggy.android.track.v4.data.trackactions.p;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28872a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f28873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f28874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f28875e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f28876f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f28877g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f28878h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f28879i;

    public /* synthetic */ c(q qVar, MediaReferralData mediaReferralData, int i2, int i3, boolean z, Function1 function1, Function0 function0, Function0 function2, int i4) {
        this.f28872a = 2;
        this.f28879i = qVar;
        this.b = mediaReferralData;
        this.f28874d = i2;
        this.f28875e = i3;
        this.f28873c = z;
        this.f28876f = function1;
        this.f28878h = function0;
        this.f28877g = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f28872a;
        int i3 = this.f28874d;
        Object obj3 = this.f28878h;
        Object obj4 = this.f28879i;
        Object obj5 = this.f28877g;
        Object obj6 = this.f28876f;
        Object obj7 = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(i3 | 1);
                n.b((String) obj7, (Function0) obj3, (String) obj6, (String) obj5, (q) obj4, this.f28873c, (androidx.compose.runtime.m) obj, iT, this.f28875e);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(i3 | 1);
                in.swiggy.android.composer.feature.referral.ui.e.u((e1) obj6, (Function2) obj5, (Function1) obj3, (String) obj7, this.f28873c, (List) obj4, (androidx.compose.runtime.m) obj, iT2, this.f28875e);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iT3 = androidx.compose.runtime.j.t(1);
                in.swiggy.android.composer.feature.referral.ui.toing.l.c((q) obj4, (MediaReferralData) obj7, this.f28874d, this.f28875e, this.f28873c, (Function1) obj6, (Function0) obj3, (Function0) obj5, (androidx.compose.runtime.m) obj, iT3);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iT4 = androidx.compose.runtime.j.t(i3 | 1);
                in.swiggy.android.track.v4.ui.orderinfo.c.a((p) obj7, (Function0) obj3, (Function1) obj6, (Function1) obj5, (Function0) obj4, this.f28873c, (androidx.compose.runtime.m) obj, iT4, this.f28875e);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT5 = androidx.compose.runtime.j.t(i3 | 1);
                in.swiggy.dls.im.componentkit.items.compose.c.c((String) obj7, (TextStyleV2) obj6, (TextColor) obj5, (q) obj4, (a0) obj3, this.f28873c, (androidx.compose.runtime.m) obj, iT5, this.f28875e);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ c(e1 e1Var, Function2 function2, Function1 function1, String str, boolean z, List list, int i2, int i3) {
        this.f28872a = 1;
        this.f28876f = e1Var;
        this.f28877g = function2;
        this.f28878h = function1;
        this.b = str;
        this.f28873c = z;
        this.f28879i = list;
        this.f28874d = i2;
        this.f28875e = i3;
    }

    public /* synthetic */ c(Object obj, Function0 function0, Object obj2, Object obj3, Object obj4, boolean z, int i2, int i3, int i4) {
        this.f28872a = i4;
        this.b = obj;
        this.f28878h = function0;
        this.f28876f = obj2;
        this.f28877g = obj3;
        this.f28879i = obj4;
        this.f28873c = z;
        this.f28874d = i2;
        this.f28875e = i3;
    }

    public /* synthetic */ c(String str, TextStyleV2 textStyleV2, TextColor textColor, q qVar, a0 a0Var, boolean z, int i2, int i3) {
        this.f28872a = 4;
        this.b = str;
        this.f28876f = textStyleV2;
        this.f28877g = textColor;
        this.f28879i = qVar;
        this.f28878h = a0Var;
        this.f28873c = z;
        this.f28874d = i2;
        this.f28875e = i3;
    }
}
