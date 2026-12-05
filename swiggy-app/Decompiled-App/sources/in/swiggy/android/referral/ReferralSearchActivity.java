package in.swiggy.android.referral;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import dagger.android.support.DaggerAppCompatActivity;
import in.swiggy.android.commonsui.ui.utils.Transition;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/referral/ReferralSearchActivity;", "Ldagger/android/support/DaggerAppCompatActivity;", "<init>", "()V", CTAData.TYPE_REFERRAL}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ReferralSearchActivity extends DaggerAppCompatActivity {
    public static final /* synthetic */ int A = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f62525k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public SharedPreferences f62526l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f62527m;
    public dagger.a n;
    public in.swiggy.android.referral.search.b o;
    public c0 q;
    public b0 r;
    public boolean s;
    public final q t;
    public final r u;
    public final q v;
    public final r w;
    public final s x;
    public final s y;
    public final Lazy p = LazyKt.lazy(new p(this, 0));
    public final p z = new p(this, 2);

    static {
        kotlin.jvm.internal.q.a(ReferralSearchActivity.class).f();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [in.swiggy.android.referral.r] */
    /* JADX WARN: Type inference failed for: r0v5, types: [in.swiggy.android.referral.r] */
    /* JADX WARN: Type inference failed for: r0v6, types: [in.swiggy.android.referral.s] */
    /* JADX WARN: Type inference failed for: r0v7, types: [in.swiggy.android.referral.s] */
    public ReferralSearchActivity() {
        final int i2 = 0;
        this.t = new q(this, i2);
        this.u = new Function1(this) { // from class: in.swiggy.android.referral.r
            public final /* synthetic */ ReferralSearchActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = i2;
                ReferralSearchActivity referralSearchActivity = this.b;
                switch (i3) {
                    case 0:
                        String str = (String) obj;
                        int i4 = ReferralSearchActivity.A;
                        str.getClass();
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.setPackage("com.whatsapp");
                        intent.putExtra("android.intent.extra.TEXT", str);
                        referralSearchActivity.startActivity(intent);
                        break;
                    default:
                        h1 h1Var = (h1) obj;
                        int i5 = ReferralSearchActivity.A;
                        h1Var.getClass();
                        c0 c0VarC0 = referralSearchActivity.C0();
                        SnapshotStateList snapshotStateList = c0VarC0.f62591e;
                        if (snapshotStateList == null) {
                            snapshotStateList = new SnapshotStateList();
                        }
                        c0VarC0.P3(snapshotStateList, h1Var, c0VarC0.f62592f);
                        break;
                }
                return Unit.f87273a;
            }
        };
        final int i3 = 1;
        this.v = new q(this, i3);
        this.w = new Function1(this) { // from class: in.swiggy.android.referral.r
            public final /* synthetic */ ReferralSearchActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                ReferralSearchActivity referralSearchActivity = this.b;
                switch (i4) {
                    case 0:
                        String str = (String) obj;
                        int i5 = ReferralSearchActivity.A;
                        str.getClass();
                        Intent intent = new Intent("android.intent.action.SEND");
                        intent.setType("text/plain");
                        intent.setPackage("com.whatsapp");
                        intent.putExtra("android.intent.extra.TEXT", str);
                        referralSearchActivity.startActivity(intent);
                        break;
                    default:
                        h1 h1Var = (h1) obj;
                        int i6 = ReferralSearchActivity.A;
                        h1Var.getClass();
                        c0 c0VarC0 = referralSearchActivity.C0();
                        SnapshotStateList snapshotStateList = c0VarC0.f62591e;
                        if (snapshotStateList == null) {
                            snapshotStateList = new SnapshotStateList();
                        }
                        c0VarC0.P3(snapshotStateList, h1Var, c0VarC0.f62592f);
                        break;
                }
                return Unit.f87273a;
            }
        };
        final int i4 = 0;
        this.x = new kotlin.jvm.functions.c(this) { // from class: in.swiggy.android.referral.s
            public final /* synthetic */ ReferralSearchActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.c
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                int i5 = i4;
                ReferralSearchActivity referralSearchActivity = this.b;
                switch (i5) {
                    case 0:
                        SnapshotStateList snapshotStateList = (SnapshotStateList) obj;
                        SnapshotStateList snapshotStateList2 = (SnapshotStateList) obj2;
                        h1 h1Var = (h1) obj3;
                        int i6 = ReferralSearchActivity.A;
                        snapshotStateList.getClass();
                        snapshotStateList2.getClass();
                        h1Var.getClass();
                        c0 c0VarC0 = referralSearchActivity.C0();
                        ArrayList arrayList = new ArrayList(snapshotStateList);
                        u uVar = new u(h1Var, c0VarC0, snapshotStateList, snapshotStateList2, 0);
                        o oVar = c0VarC0.b;
                        oVar.getClass();
                        ArrayList arrayList2 = oVar.f62637d;
                        if (arrayList.size() == arrayList2.size() || arrayList2.isEmpty()) {
                            if (oVar.f62638e >= 0) {
                                uVar.invoke();
                            }
                        } else if (arrayList2.size() > arrayList.size()) {
                            int size = arrayList.size();
                            int size2 = size + 50;
                            if (size2 >= arrayList2.size()) {
                                size2 = arrayList2.size();
                            }
                            List listSubList = arrayList2.subList(size, size2);
                            listSubList.getClass();
                            h1Var.setValue(in.swiggy.android.composer.feature.referral.data.h.f38225a);
                            snapshotStateList.addAll(listSubList);
                            in.swiggy.android.composer.feature.referral.ui.e.M(snapshotStateList2, listSubList);
                        }
                        break;
                    default:
                        SnapshotStateList snapshotStateList3 = (SnapshotStateList) obj;
                        h1 h1Var2 = (h1) obj2;
                        String str = (String) obj3;
                        int i7 = ReferralSearchActivity.A;
                        snapshotStateList3.getClass();
                        h1Var2.getClass();
                        str.getClass();
                        referralSearchActivity.C0().P3(snapshotStateList3, h1Var2, str);
                        break;
                }
                return Unit.f87273a;
            }
        };
        final int i5 = 1;
        this.y = new kotlin.jvm.functions.c(this) { // from class: in.swiggy.android.referral.s
            public final /* synthetic */ ReferralSearchActivity b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.c
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                int i6 = i5;
                ReferralSearchActivity referralSearchActivity = this.b;
                switch (i6) {
                    case 0:
                        SnapshotStateList snapshotStateList = (SnapshotStateList) obj;
                        SnapshotStateList snapshotStateList2 = (SnapshotStateList) obj2;
                        h1 h1Var = (h1) obj3;
                        int i7 = ReferralSearchActivity.A;
                        snapshotStateList.getClass();
                        snapshotStateList2.getClass();
                        h1Var.getClass();
                        c0 c0VarC0 = referralSearchActivity.C0();
                        ArrayList arrayList = new ArrayList(snapshotStateList);
                        u uVar = new u(h1Var, c0VarC0, snapshotStateList, snapshotStateList2, 0);
                        o oVar = c0VarC0.b;
                        oVar.getClass();
                        ArrayList arrayList2 = oVar.f62637d;
                        if (arrayList.size() == arrayList2.size() || arrayList2.isEmpty()) {
                            if (oVar.f62638e >= 0) {
                                uVar.invoke();
                            }
                        } else if (arrayList2.size() > arrayList.size()) {
                            int size = arrayList.size();
                            int size2 = size + 50;
                            if (size2 >= arrayList2.size()) {
                                size2 = arrayList2.size();
                            }
                            List listSubList = arrayList2.subList(size, size2);
                            listSubList.getClass();
                            h1Var.setValue(in.swiggy.android.composer.feature.referral.data.h.f38225a);
                            snapshotStateList.addAll(listSubList);
                            in.swiggy.android.composer.feature.referral.ui.e.M(snapshotStateList2, listSubList);
                        }
                        break;
                    default:
                        SnapshotStateList snapshotStateList3 = (SnapshotStateList) obj;
                        h1 h1Var2 = (h1) obj2;
                        String str = (String) obj3;
                        int i8 = ReferralSearchActivity.A;
                        snapshotStateList3.getClass();
                        h1Var2.getClass();
                        str.getClass();
                        referralSearchActivity.C0().P3(snapshotStateList3, h1Var2, str);
                        break;
                }
                return Unit.f87273a;
            }
        };
    }

    public final c0 C0() {
        c0 c0Var = this.q;
        if (c0Var != null) {
            return c0Var;
        }
        Intrinsics.l("referralSearchViewModel");
        throw null;
    }

    @Override // dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        in.swiggy.android.accounts.utils.b.i(this, Transition.BOTTOM_IN_BOTTOM_OUT);
        if (this.r == null) {
            Intrinsics.l("referralSearchStatus");
            throw null;
        }
        in.swiggy.android.widget.grid.rxcards.view.di.b.i0(this, true);
        if (this.r == null) {
            Intrinsics.l("referralSearchStatus");
            throw null;
        }
        in.swiggy.android.widget.grid.rxcards.view.di.b.g0(this, false);
        c0 c0VarC0 = C0();
        in.swiggy.android.analytics.interfaces.a aVar = this.f62527m;
        if (aVar == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        c0VarC0.N3(aVar);
        this.s = getIntent().getBooleanExtra("focus_enabled", false);
        C0().O3();
        androidx.activity.compose.m.a(this, new androidx.compose.runtime.internal.f(new q(this, 2), true, 1062606933));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (isFinishing()) {
            in.swiggy.android.accounts.utils.b.j(this, Transition.BOTTOM_IN_BOTTOM_OUT);
        }
    }
}
