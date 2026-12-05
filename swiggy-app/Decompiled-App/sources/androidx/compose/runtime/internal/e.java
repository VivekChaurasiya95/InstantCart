package androidx.compose.runtime.internal;

import android.text.SpannableString;
import androidx.compose.ui.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6561a = 0;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6565f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f6566g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f6567h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f6568i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f6569j;

    public /* synthetic */ e(f fVar, SpannableString spannableString, Integer num, Integer num2, Float f2, Boolean bool, Object obj, Boolean bool2, int i2) {
        this.f6562c = fVar;
        this.f6563d = spannableString;
        this.f6564e = num;
        this.f6565f = num2;
        this.f6566g = f2;
        this.f6567h = bool;
        this.f6569j = obj;
        this.f6568i = bool2;
        this.b = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f6561a;
        int i3 = this.b;
        Object obj3 = this.f6568i;
        Object obj4 = this.f6567h;
        Object obj5 = this.f6566g;
        Object obj6 = this.f6565f;
        Object obj7 = this.f6564e;
        Object obj8 = this.f6563d;
        Object obj9 = this.f6562c;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(i3) | 1;
                ((f) obj9).a((SpannableString) obj8, (Integer) obj7, (Integer) obj6, (Float) obj5, (Boolean) obj4, this.f6569j, (Boolean) obj3, (androidx.compose.runtime.m) obj, iT);
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.track.editreceiverdetails.ui.d.a((in.swiggy.android.track.editreceiverdetails.handlers.a) obj9, (e0) obj8, (e0) obj7, (e0) obj6, (e0) obj5, (e0) obj4, (String) obj3, (q) this.f6569j, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ e(in.swiggy.android.track.editreceiverdetails.handlers.a aVar, e0 e0Var, e0 e0Var2, e0 e0Var3, e0 e0Var4, e0 e0Var5, String str, q qVar, int i2) {
        this.f6562c = aVar;
        this.f6563d = e0Var;
        this.f6564e = e0Var2;
        this.f6565f = e0Var3;
        this.f6566g = e0Var4;
        this.f6567h = e0Var5;
        this.f6568i = str;
        this.f6569j = qVar;
        this.b = i2;
    }
}
