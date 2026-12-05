package in.swiggy.android.composer.common.generictextfield;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import in.swiggy.android.composer.d;
import in.swiggy.android.composer.feature.referral.data.h;
import in.swiggy.android.composer.feature.referral.data.i;
import in.swiggy.android.composer.feature.referral.data.l;
import in.swiggy.android.referral.c0;
import in.swiggy.android.referral.o;
import in.swiggy.android.referral.t;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.e;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37685a = 1;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f37686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f37687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f37688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f37689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f37690g;

    public /* synthetic */ a(h1 h1Var, boolean z, SnapshotStateList snapshotStateList, c0 c0Var, boolean z2, SnapshotStateList snapshotStateList2) {
        this.b = h1Var;
        this.f37686c = z;
        this.f37688e = snapshotStateList;
        this.f37689f = c0Var;
        this.f37687d = z2;
        this.f37690g = snapshotStateList2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f37685a;
        boolean z = false;
        Object obj2 = this.f37690g;
        boolean z2 = this.f37687d;
        Object obj3 = this.f37689f;
        Object obj4 = this.f37688e;
        boolean z3 = this.f37686c;
        h1 h1Var = this.b;
        switch (i2) {
            case 0:
                Function1 function1 = (Function1) obj2;
                String str = (String) obj;
                str.getClass();
                Boolean bool = (Boolean) h1Var.getValue();
                bool.booleanValue();
                if (((Boolean) ((e) obj4).c0(str, (in.swiggy.android.composer.common.generictextfield.data.a) obj3, bool, Boolean.valueOf(z3), Boolean.valueOf(z2))).booleanValue()) {
                    function1.invoke(str);
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj4;
                c0 c0Var = (c0) obj3;
                SnapshotStateList snapshotStateList2 = (SnapshotStateList) obj2;
                List list = (List) obj;
                list.getClass();
                h1Var.setValue(h.f38225a);
                if (!z3) {
                    t tVarK3 = c0Var.K3();
                    o oVar = c0Var.b;
                    tVarK3.f62662e = oVar.f62637d;
                    c0Var.K3().f62661d = oVar.f62638e;
                    c0Var.K3().b = oVar.f62639f;
                    c0Var.K3().f62660c = oVar.f62640g;
                    snapshotStateList2.addAll(list);
                    in.swiggy.android.composer.feature.referral.ui.e.M(snapshotStateList, list);
                } else if (!list.isEmpty()) {
                    in.swiggy.android.composer.feature.referral.ui.e.M(snapshotStateList, list);
                    c0Var.M3(list.size(), c0Var.K3().f62667j, c0Var.f62592f, "success_event");
                } else if (z2) {
                    h1Var.setValue(new i(new l(c0Var.J3().getString(d.oh_no_contacts), c0Var.J3().getString(d.no_eligible_msg), "")));
                    c0Var.M3(0, c0Var.K3().f62667j, c0Var.f62592f, "user_not_eligible");
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ a(e eVar, in.swiggy.android.composer.common.generictextfield.data.a aVar, boolean z, boolean z2, Function1 function1, h1 h1Var) {
        this.f37688e = eVar;
        this.f37689f = aVar;
        this.f37686c = z;
        this.f37687d = z2;
        this.f37690g = function1;
        this.b = h1Var;
    }
}
