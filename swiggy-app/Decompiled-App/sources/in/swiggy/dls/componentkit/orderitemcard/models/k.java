package in.swiggy.dls.componentkit.orderitemcard.models;

import androidx.appcompat.widget.a1;
import com.swiggy.assure.v1.x0;
import defpackage.w;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f81386a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f81387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f81388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f81389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f81390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f81391g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f81392h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f81393i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f81394j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f81395k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f81396l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Function0 f81397m;

    public k(j jVar, List list, List list2, boolean z, String str, boolean z2, String str2, boolean z3, Integer num, String str3, boolean z4, boolean z5, Function0 function0) {
        list.getClass();
        list2.getClass();
        str2.getClass();
        function0.getClass();
        this.f81386a = jVar;
        this.b = list;
        this.f81387c = list2;
        this.f81388d = z;
        this.f81389e = str;
        this.f81390f = z2;
        this.f81391g = str2;
        this.f81392h = z3;
        this.f81393i = num;
        this.f81394j = str3;
        this.f81395k = z4;
        this.f81396l = z5;
        this.f81397m = function0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f81386a.equals(kVar.f81386a) && Intrinsics.e(this.b, kVar.b) && Intrinsics.e(this.f81387c, kVar.f81387c) && this.f81388d == kVar.f81388d && this.f81389e.equals(kVar.f81389e) && this.f81390f == kVar.f81390f && Intrinsics.e(this.f81391g, kVar.f81391g) && this.f81392h == kVar.f81392h && Intrinsics.e(this.f81393i, kVar.f81393i) && this.f81394j.equals(kVar.f81394j) && this.f81395k == kVar.f81395k && this.f81396l == kVar.f81396l && Intrinsics.e(this.f81397m, kVar.f81397m);
    }

    public final int hashCode() {
        int iC = w.c(w.b(w.c(w.b(w.c(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(this.f81386a.hashCode() * 31, 31, this.b), 31, this.f81387c), 31, this.f81388d), 31, this.f81389e), 31, this.f81390f), 31, this.f81391g), 31, this.f81392h);
        Integer num = this.f81393i;
        return this.f81397m.hashCode() + w.c(w.c(w.b((iC + (num == null ? 0 : num.hashCode())) * 31, 31, this.f81394j), 31, this.f81395k), 31, this.f81396l);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OrderItemCardModel(cardHeaderModel=");
        sb.append(this.f81386a);
        sb.append(", deliveries=");
        sb.append(this.b);
        sb.append(", actions=");
        sb.append(this.f81387c);
        sb.append(", showCtaDivider=");
        sb.append(this.f81388d);
        sb.append(", totalAmount=");
        androidx.compose.ui.unit.a.A(sb, this.f81389e, ", showDividerAboveFooter=", this.f81390f, ", time=");
        androidx.compose.ui.unit.a.A(sb, this.f81391g, ", showOrderedText=", this.f81392h, ", guestCount=");
        a1.y(this.f81393i, ", discountText=", this.f81394j, ", checkItemsForNoItems=", sb);
        com.airbnb.lottie.compose.a.A(sb, this.f81395k, ", useLessPaddingForCtaDivider=", this.f81396l, ", onClick=");
        return x0.o(sb, this.f81397m, ")");
    }
}
