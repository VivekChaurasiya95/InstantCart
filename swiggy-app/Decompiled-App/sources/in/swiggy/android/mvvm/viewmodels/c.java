package in.swiggy.android.mvvm.viewmodels;

import android.content.SharedPreferences;
import androidx.databinding.ObservableField;
import in.swiggy.android.mvvm.home.d1;
import in.swiggy.android.overlay.data.OverlayRemovalState;
import in.swiggy.android.overlay.data.OverlayType;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commoninterfaces.h f58074a;
    public final d1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public dagger.a f58075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public dagger.a f58076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f58077e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SharedPreferences f58078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public dagger.a f58079g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public dagger.a f58080h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.a f58081i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public dagger.a f58082j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.notificationkit.models.a f58083k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f58084l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q0 f58085m;
    public final q0 n;
    public final ObservableField o;

    public c(in.swiggy.android.commoninterfaces.h hVar, d1 d1Var) {
        d1Var.getClass();
        this.f58074a = hVar;
        this.b = d1Var;
        this.f58084l = new ObservableField();
        q0 q0VarA = kotlinx.coroutines.flow.i.a(new in.swiggy.dls.componentkit.basecrouton.ui.a(false));
        this.f58085m = q0VarA;
        this.n = q0VarA;
        this.o = new ObservableField(Boolean.FALSE);
    }

    public final void a() {
        String strC;
        c();
        in.swiggy.android.notificationkit.models.a aVar = this.f58083k;
        if (aVar == null || (strC = aVar.c()) == null) {
            strC = "";
        }
        String strU = androidx.transition.o.u(strC);
        SharedPreferences sharedPreferences = this.f58078f;
        if (sharedPreferences == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        Set<String> stringSet = sharedPreferences.getStringSet("bad_food_order_data_list", EmptySet.f87282a);
        if (stringSet != null) {
            LinkedHashSet linkedHashSetH0 = CollectionsKt.H0(stringSet);
            linkedHashSetH0.remove(strU);
            SharedPreferences sharedPreferences2 = this.f58078f;
            if (sharedPreferences2 == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
            editorEdit.getClass();
            editorEdit.putStringSet("bad_food_order_data_list", linkedHashSetH0);
            editorEdit.remove(strU);
            editorEdit.apply();
        }
        this.f58083k = null;
    }

    public final dagger.a b() {
        dagger.a aVar = this.f58080h;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("overlayUseCase");
        throw null;
    }

    public final void c() {
        this.f58084l.f(null);
        in.swiggy.dls.componentkit.basecrouton.ui.a aVar = new in.swiggy.dls.componentkit.basecrouton.ui.a(false);
        q0 q0Var = this.f58085m;
        q0Var.getClass();
        q0Var.l(null, aVar);
    }

    public final void d(in.swiggy.android.notificationkit.models.a aVar) {
        in.swiggy.android.notificationkit.models.a aVar2;
        in.swiggy.android.dls.imageloading.e eVar;
        q0 q0Var = this.f58085m;
        in.swiggy.dls.componentkit.basecrouton.ui.c cVar = (in.swiggy.dls.componentkit.basecrouton.ui.c) q0Var.getValue();
        cVar.getClass();
        if ((cVar instanceof in.swiggy.dls.componentkit.basecrouton.ui.b) || !((in.swiggy.android.mvvm.home.viewmodel.w) this.f58074a).c6()) {
            return;
        }
        this.f58083k = aVar;
        in.swiggy.dls.componentkit.basecrouton.ui.c cVar2 = (in.swiggy.dls.componentkit.basecrouton.ui.c) q0Var.getValue();
        cVar2.getClass();
        if ((!(cVar2 instanceof in.swiggy.dls.componentkit.basecrouton.ui.b) || this.f58083k != null) && (aVar2 = this.f58083k) != null) {
            String strD = aVar2.d();
            if (strD == null || StringsKt.T(strD)) {
                eVar = null;
            } else {
                dagger.a aVar3 = this.f58075c;
                if (aVar3 == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw null;
                }
                Object obj = aVar3.get();
                obj.getClass();
                in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b((in.swiggy.android.commonsui.utils.dls.j) obj, false, null, null, false, false, 511);
                dagger.a aVar4 = this.f58076d;
                if (aVar4 == null) {
                    Intrinsics.l("dlsImageLoader");
                    throw null;
                }
                Object obj2 = aVar4.get();
                obj2.getClass();
                eVar = new in.swiggy.android.dls.imageloading.e(strD, aVarB, in.swiggy.android.commonsui.utils.dls.i.c((in.swiggy.android.commonsui.utils.dls.i) obj2, 0, false, null, false, 31));
            }
            in.swiggy.android.notificationkit.models.a aVar5 = this.f58083k;
            String strA = aVar5 != null ? aVar5.a() : null;
            String str = strA == null ? "" : strA;
            in.swiggy.android.mvvm.services.k kVar = this.f58077e;
            if (kVar == null) {
                Intrinsics.l("resourceService");
                throw null;
            }
            String string = kVar.getString(in.swiggy.dls.componentkit.l.dls_ck_bad_food_reply_subtitle);
            String str2 = string == null ? "" : string;
            dagger.a aVar6 = this.f58082j;
            if (aVar6 == null) {
                Intrinsics.l("croutonProvider");
                throw null;
            }
            in.swiggy.dls.componentkit.basecrouton.models.i iVarA = ((in.swiggy.android.croutonFramework.a) aVar6.get()).a(new in.swiggy.dls.componentkit.basecrouton.models.k(str, str2, eVar, Integer.valueOf(com.bumptech.glide.d.Q()), in.swiggy.dls.componentkit.basecrouton.models.t.f80151c, new b(this, 1)));
            this.f58084l.f(iVarA);
            if (iVarA != null) {
                q0Var.l(null, in.swiggy.dls.componentkit.basecrouton.ui.b.f80207a);
            } else {
                q0Var.l(null, new in.swiggy.dls.componentkit.basecrouton.ui.a(false));
            }
        }
        in.swiggy.dls.componentkit.basecrouton.ui.c cVar3 = (in.swiggy.dls.componentkit.basecrouton.ui.c) this.n.getValue();
        cVar3.getClass();
        if (cVar3 instanceof in.swiggy.dls.componentkit.basecrouton.ui.b) {
            dagger.a aVar7 = this.f58079g;
            if (aVar7 == null) {
                Intrinsics.l("swiggyEventHandler");
                throw null;
            }
            in.swiggy.android.analytics.interfaces.a aVar8 = (in.swiggy.android.analytics.interfaces.a) aVar7.get();
            dagger.a aVar9 = this.f58079g;
            if (aVar9 == null) {
                Intrinsics.l("swiggyEventHandler");
                throw null;
            }
            in.swiggy.android.analytics.interfaces.a aVar10 = (in.swiggy.android.analytics.interfaces.a) aVar9.get();
            String strC = aVar.c();
            String str3 = strC == null ? "" : strC;
            String strB = aVar.b();
            if (strB == null) {
                strB = "-";
            }
            aVar8.a(aVar10.f(9999, "ux4-home-page", "restaurant_rating_note", str3, strB));
        }
    }

    public final void e() {
        if (!((in.swiggy.android.overlay.handler.b) b().get()).e()) {
            c();
            return;
        }
        Object obj = b().get();
        obj.getClass();
        ((in.swiggy.android.overlay.handler.b) obj).a(new in.swiggy.android.overlay.data.g(OverlayType.BAD_FOOD_OVERLAY, OverlayRemovalState.ALL_SCREENS), false);
    }
}
