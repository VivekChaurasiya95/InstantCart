package in.swiggy.address.requestAddress.ui;

import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.widget.stacked.widget.compose.v;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28420a = 1;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f28421c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f28422d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f28423e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f28424f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f28425g;

    public /* synthetic */ e(in.swiggy.android.widget.stacked.widget.compose.kit.g gVar, boolean z, Function0 function0, q qVar, boolean z2, int i2, int i3) {
        this.f28423e = gVar;
        this.b = z;
        this.f28424f = function0;
        this.f28425g = qVar;
        this.f28421c = z2;
        this.f28422d = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f28420a;
        Object obj3 = this.f28425g;
        Object obj4 = this.f28424f;
        Object obj5 = this.f28423e;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                h0.i((List) obj5, (String) obj4, this.b, (in.swiggy.address.requestAddress.actionHandler.a) obj3, this.f28421c, (m) obj, androidx.compose.runtime.j.t(this.f28422d | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(1);
                v.h((in.swiggy.android.widget.stacked.widget.compose.kit.g) obj5, this.b, (Function0) obj4, (q) obj3, this.f28421c, (m) obj, iT, this.f28422d);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ e(List list, String str, boolean z, in.swiggy.address.requestAddress.actionHandler.a aVar, boolean z2, int i2) {
        this.f28423e = list;
        this.f28424f = str;
        this.b = z;
        this.f28425g = aVar;
        this.f28421c = z2;
        this.f28422d = i2;
    }
}
