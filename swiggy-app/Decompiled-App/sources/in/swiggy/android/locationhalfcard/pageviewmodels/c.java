package in.swiggy.android.locationhalfcard.pageviewmodels;

import android.location.LocationManager;
import android.os.Bundle;
import androidx.compose.animation.core.j0;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.bumptech.glide.e;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commonapp.m;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.f;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.compass.defaulting.d;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.locationhalfcard.i;
import in.swiggy.android.locationhalfcard.viewmodels.h;
import in.swiggy.android.mndutils.enums.LocationHalfCardAction;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mvvm.viewmodels.p;
import in.swiggy.android.repositories.saveablecontexts.g;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.widget.compact.item.compose.factory.j;
import in.swiggy.koordinates.compass.core.dataModels.q;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.e0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.mvvm.aarch.a {
    public h A;
    public boolean B;
    public final long C;
    public dagger.a D;
    public final Lazy E;
    public final Lazy F;
    public final b G;
    public final b H;
    public final a I;
    public final a J;
    public final b K;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a f55528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f55529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.b f55530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.koordinates.compass.core.b f55531g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public LocationManager f55532h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.a f55533i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f55534j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public g f55535k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.commons.utils.a f55536l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public k f55537m;
    public d0 n;
    public dagger.b o;
    public dagger.b p;
    public dagger.b q;
    public IFeatureFlags r;
    public in.swiggy.android.feature.address.d s;
    public j t;
    public final MutableLiveData u;
    public final MutableLiveData v;
    public final ObservableArrayList w;
    public final ObservableInt x;
    public Address y;
    public in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b z;

    /* JADX WARN: Type inference failed for: r3v5, types: [in.swiggy.android.locationhalfcard.pageviewmodels.a] */
    /* JADX WARN: Type inference failed for: r3v6, types: [in.swiggy.android.locationhalfcard.pageviewmodels.a] */
    /* JADX WARN: Type inference failed for: r3v7, types: [in.swiggy.android.locationhalfcard.pageviewmodels.b] */
    /* JADX WARN: Type inference failed for: r4v6, types: [in.swiggy.android.locationhalfcard.pageviewmodels.b] */
    /* JADX WARN: Type inference failed for: r4v7, types: [in.swiggy.android.locationhalfcard.pageviewmodels.b] */
    public c(in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVar, d dVar) {
        dVar.getClass();
        this.f55528d = aVar;
        this.f55529e = dVar;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.u = mutableLiveData;
        this.v = mutableLiveData;
        this.w = new ObservableArrayList();
        this.x = new ObservableInt(in.swiggy.android.commonsui.ui.h.rectangle_white_rounded_corners_top_left_and_right);
        final int i2 = 1;
        this.B = true;
        this.C = 300L;
        final int i3 = 0;
        this.E = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.locationhalfcard.pageviewmodels.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.commons.utils.a aVar2;
                int i4 = i3;
                c cVar = this.b;
                switch (i4) {
                    case 0:
                        Bundle bundle = cVar.f57508a;
                        if (bundle != null) {
                            return (BusinessLine) e.x(bundle, "extra_business_line", BusinessLine.class);
                        }
                        return null;
                    case 1:
                        if (((BusinessLine) cVar.E.getF87262a()) != BusinessLine.Dineout && ((aVar2 = cVar.f55536l) == null || !com.bumptech.glide.d.Z(((in.swiggy.android.dependencyconfig.d) aVar2).a()))) {
                            return null;
                        }
                        d0 d0Var = cVar.n;
                        if (d0Var != null) {
                            return Integer.valueOf(d0Var.b());
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                    case 2:
                        if (cVar.y == null && cVar.z == null) {
                            cVar.u.setValue(new l(new in.swiggy.android.locationhalfcard.g(m.select_one_option_to_proceed)));
                        }
                        cVar.c4();
                        return Unit.f87273a;
                    default:
                        cVar.b4(LocationHalfCardAction.EnterLocationManually);
                        in.swiggy.android.analytics.interfaces.a aVarZ3 = cVar.Z3();
                        aVarZ3.d(aVarZ3.t("location-half-card", "click-change-location", "-", 9999));
                        cVar.u.setValue(new l(in.swiggy.android.locationhalfcard.b.f55494a));
                        return Unit.f87273a;
                }
            }
        });
        this.F = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.locationhalfcard.pageviewmodels.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.commons.utils.a aVar2;
                int i4 = i2;
                c cVar = this.b;
                switch (i4) {
                    case 0:
                        Bundle bundle = cVar.f57508a;
                        if (bundle != null) {
                            return (BusinessLine) e.x(bundle, "extra_business_line", BusinessLine.class);
                        }
                        return null;
                    case 1:
                        if (((BusinessLine) cVar.E.getF87262a()) != BusinessLine.Dineout && ((aVar2 = cVar.f55536l) == null || !com.bumptech.glide.d.Z(((in.swiggy.android.dependencyconfig.d) aVar2).a()))) {
                            return null;
                        }
                        d0 d0Var = cVar.n;
                        if (d0Var != null) {
                            return Integer.valueOf(d0Var.b());
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                    case 2:
                        if (cVar.y == null && cVar.z == null) {
                            cVar.u.setValue(new l(new in.swiggy.android.locationhalfcard.g(m.select_one_option_to_proceed)));
                        }
                        cVar.c4();
                        return Unit.f87273a;
                    default:
                        cVar.b4(LocationHalfCardAction.EnterLocationManually);
                        in.swiggy.android.analytics.interfaces.a aVarZ3 = cVar.Z3();
                        aVarZ3.d(aVarZ3.t("location-half-card", "click-change-location", "-", 9999));
                        cVar.u.setValue(new l(in.swiggy.android.locationhalfcard.b.f55494a));
                        return Unit.f87273a;
                }
            }
        });
        this.G = new Function1(this) { // from class: in.swiggy.android.locationhalfcard.pageviewmodels.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ObservableInt observableInt;
                ObservableInt observableInt2;
                String str;
                int i4 = i3;
                c cVar = this.b;
                switch (i4) {
                    case 0:
                        Address address = (Address) obj;
                        address.getClass();
                        if (!Intrinsics.e(cVar.y, address)) {
                            cVar.y = address;
                            ObservableArrayList observableArrayList = cVar.w;
                            ArrayList<in.swiggy.android.locationhalfcard.viewmodels.b> arrayList = new ArrayList();
                            for (Object obj2 : observableArrayList) {
                                if (obj2 instanceof in.swiggy.android.locationhalfcard.viewmodels.b) {
                                    arrayList.add(obj2);
                                }
                            }
                            for (in.swiggy.android.locationhalfcard.viewmodels.b bVar : arrayList) {
                                Address address2 = bVar.f55539d;
                                if (address2 != null && !address2.equals(address)) {
                                    bVar.f55548m.f(bVar.f55543h != null ? 17170445 : in.swiggy.android.commonsui.ui.h.rectangle_white);
                                    bVar.f55546k.f(0);
                                    bVar.R3(false);
                                }
                            }
                            if (cVar.B) {
                                n.w(ViewModelKt.getViewModelScope(cVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(f.c()), null, new LocationAddressHalfFragmentViewModel$savedAddressClickAction$lambda$0$$inlined$delayOnUiThread$1(cVar.C, null, cVar), 2);
                            } else {
                                h hVar = cVar.A;
                                if (hVar != null && (observableInt = hVar.f55571e) != null) {
                                    observableInt.f(in.swiggy.android.commonsui.ui.h.button_orange_background);
                                }
                            }
                        }
                        break;
                    case 1:
                        in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVar2 = (in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b) obj;
                        bVar2.getClass();
                        if (!Intrinsics.e(cVar.z, bVar2)) {
                            cVar.z = bVar2;
                            ObservableArrayList observableArrayList2 = cVar.w;
                            ArrayList<in.swiggy.android.locationhalfcard.viewmodels.b> arrayList2 = new ArrayList();
                            for (Object obj3 : observableArrayList2) {
                                if (obj3 instanceof in.swiggy.android.locationhalfcard.viewmodels.b) {
                                    arrayList2.add(obj3);
                                }
                            }
                            for (in.swiggy.android.locationhalfcard.viewmodels.b bVar3 : arrayList2) {
                                in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVar4 = bVar3.f55540e;
                                if (bVar4 != null && bVar4 != bVar2) {
                                    bVar3.f55548m.f(bVar3.f55543h != null ? 17170445 : in.swiggy.android.commonsui.ui.h.rectangle_white);
                                    bVar3.f55546k.f(0);
                                    bVar3.R3(false);
                                }
                            }
                            if (cVar.B) {
                                n.w(ViewModelKt.getViewModelScope(cVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(f.c()), null, new LocationAddressHalfFragmentViewModel$recentSearchClickListener$lambda$0$$inlined$delayOnUiThread$1(cVar.C, null, cVar), 2);
                            } else {
                                h hVar2 = cVar.A;
                                if (hVar2 != null && (observableInt2 = hVar2.f55571e) != null) {
                                    observableInt2.f(in.swiggy.android.commonsui.ui.h.button_orange_background);
                                }
                            }
                        }
                        break;
                    default:
                        int iIntValue = ((Integer) obj).intValue();
                        cVar.b4(LocationHalfCardAction.AskedForPermission);
                        if (iIntValue == 1) {
                            str = "click-turn-on";
                        } else if (iIntValue != 2) {
                            str = iIntValue != 3 ? "" : "click-retry";
                        } else {
                            str = "click-grant";
                        }
                        in.swiggy.android.analytics.interfaces.a aVarZ3 = cVar.Z3();
                        aVarZ3.d(aVarZ3.t("location-half-card", str, "-", 9999));
                        cVar.u.setValue(new l(in.swiggy.android.locationhalfcard.h.f55500a));
                        break;
                }
                return Unit.f87273a;
            }
        };
        this.H = new Function1(this) { // from class: in.swiggy.android.locationhalfcard.pageviewmodels.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ObservableInt observableInt;
                ObservableInt observableInt2;
                String str;
                int i4 = i2;
                c cVar = this.b;
                switch (i4) {
                    case 0:
                        Address address = (Address) obj;
                        address.getClass();
                        if (!Intrinsics.e(cVar.y, address)) {
                            cVar.y = address;
                            ObservableArrayList observableArrayList = cVar.w;
                            ArrayList<in.swiggy.android.locationhalfcard.viewmodels.b> arrayList = new ArrayList();
                            for (Object obj2 : observableArrayList) {
                                if (obj2 instanceof in.swiggy.android.locationhalfcard.viewmodels.b) {
                                    arrayList.add(obj2);
                                }
                            }
                            for (in.swiggy.android.locationhalfcard.viewmodels.b bVar : arrayList) {
                                Address address2 = bVar.f55539d;
                                if (address2 != null && !address2.equals(address)) {
                                    bVar.f55548m.f(bVar.f55543h != null ? 17170445 : in.swiggy.android.commonsui.ui.h.rectangle_white);
                                    bVar.f55546k.f(0);
                                    bVar.R3(false);
                                }
                            }
                            if (cVar.B) {
                                n.w(ViewModelKt.getViewModelScope(cVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(f.c()), null, new LocationAddressHalfFragmentViewModel$savedAddressClickAction$lambda$0$$inlined$delayOnUiThread$1(cVar.C, null, cVar), 2);
                            } else {
                                h hVar = cVar.A;
                                if (hVar != null && (observableInt = hVar.f55571e) != null) {
                                    observableInt.f(in.swiggy.android.commonsui.ui.h.button_orange_background);
                                }
                            }
                        }
                        break;
                    case 1:
                        in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVar2 = (in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b) obj;
                        bVar2.getClass();
                        if (!Intrinsics.e(cVar.z, bVar2)) {
                            cVar.z = bVar2;
                            ObservableArrayList observableArrayList2 = cVar.w;
                            ArrayList<in.swiggy.android.locationhalfcard.viewmodels.b> arrayList2 = new ArrayList();
                            for (Object obj3 : observableArrayList2) {
                                if (obj3 instanceof in.swiggy.android.locationhalfcard.viewmodels.b) {
                                    arrayList2.add(obj3);
                                }
                            }
                            for (in.swiggy.android.locationhalfcard.viewmodels.b bVar3 : arrayList2) {
                                in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVar4 = bVar3.f55540e;
                                if (bVar4 != null && bVar4 != bVar2) {
                                    bVar3.f55548m.f(bVar3.f55543h != null ? 17170445 : in.swiggy.android.commonsui.ui.h.rectangle_white);
                                    bVar3.f55546k.f(0);
                                    bVar3.R3(false);
                                }
                            }
                            if (cVar.B) {
                                n.w(ViewModelKt.getViewModelScope(cVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(f.c()), null, new LocationAddressHalfFragmentViewModel$recentSearchClickListener$lambda$0$$inlined$delayOnUiThread$1(cVar.C, null, cVar), 2);
                            } else {
                                h hVar2 = cVar.A;
                                if (hVar2 != null && (observableInt2 = hVar2.f55571e) != null) {
                                    observableInt2.f(in.swiggy.android.commonsui.ui.h.button_orange_background);
                                }
                            }
                        }
                        break;
                    default:
                        int iIntValue = ((Integer) obj).intValue();
                        cVar.b4(LocationHalfCardAction.AskedForPermission);
                        if (iIntValue == 1) {
                            str = "click-turn-on";
                        } else if (iIntValue != 2) {
                            str = iIntValue != 3 ? "" : "click-retry";
                        } else {
                            str = "click-grant";
                        }
                        in.swiggy.android.analytics.interfaces.a aVarZ3 = cVar.Z3();
                        aVarZ3.d(aVarZ3.t("location-half-card", str, "-", 9999));
                        cVar.u.setValue(new l(in.swiggy.android.locationhalfcard.h.f55500a));
                        break;
                }
                return Unit.f87273a;
            }
        };
        final int i4 = 2;
        this.I = new Function0(this) { // from class: in.swiggy.android.locationhalfcard.pageviewmodels.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.commons.utils.a aVar2;
                int i5 = i4;
                c cVar = this.b;
                switch (i5) {
                    case 0:
                        Bundle bundle = cVar.f57508a;
                        if (bundle != null) {
                            return (BusinessLine) e.x(bundle, "extra_business_line", BusinessLine.class);
                        }
                        return null;
                    case 1:
                        if (((BusinessLine) cVar.E.getF87262a()) != BusinessLine.Dineout && ((aVar2 = cVar.f55536l) == null || !com.bumptech.glide.d.Z(((in.swiggy.android.dependencyconfig.d) aVar2).a()))) {
                            return null;
                        }
                        d0 d0Var = cVar.n;
                        if (d0Var != null) {
                            return Integer.valueOf(d0Var.b());
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                    case 2:
                        if (cVar.y == null && cVar.z == null) {
                            cVar.u.setValue(new l(new in.swiggy.android.locationhalfcard.g(m.select_one_option_to_proceed)));
                        }
                        cVar.c4();
                        return Unit.f87273a;
                    default:
                        cVar.b4(LocationHalfCardAction.EnterLocationManually);
                        in.swiggy.android.analytics.interfaces.a aVarZ3 = cVar.Z3();
                        aVarZ3.d(aVarZ3.t("location-half-card", "click-change-location", "-", 9999));
                        cVar.u.setValue(new l(in.swiggy.android.locationhalfcard.b.f55494a));
                        return Unit.f87273a;
                }
            }
        };
        final int i5 = 3;
        this.J = new Function0(this) { // from class: in.swiggy.android.locationhalfcard.pageviewmodels.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.commons.utils.a aVar2;
                int i6 = i5;
                c cVar = this.b;
                switch (i6) {
                    case 0:
                        Bundle bundle = cVar.f57508a;
                        if (bundle != null) {
                            return (BusinessLine) e.x(bundle, "extra_business_line", BusinessLine.class);
                        }
                        return null;
                    case 1:
                        if (((BusinessLine) cVar.E.getF87262a()) != BusinessLine.Dineout && ((aVar2 = cVar.f55536l) == null || !com.bumptech.glide.d.Z(((in.swiggy.android.dependencyconfig.d) aVar2).a()))) {
                            return null;
                        }
                        d0 d0Var = cVar.n;
                        if (d0Var != null) {
                            return Integer.valueOf(d0Var.b());
                        }
                        Intrinsics.l("themeManager");
                        throw null;
                    case 2:
                        if (cVar.y == null && cVar.z == null) {
                            cVar.u.setValue(new l(new in.swiggy.android.locationhalfcard.g(m.select_one_option_to_proceed)));
                        }
                        cVar.c4();
                        return Unit.f87273a;
                    default:
                        cVar.b4(LocationHalfCardAction.EnterLocationManually);
                        in.swiggy.android.analytics.interfaces.a aVarZ3 = cVar.Z3();
                        aVarZ3.d(aVarZ3.t("location-half-card", "click-change-location", "-", 9999));
                        cVar.u.setValue(new l(in.swiggy.android.locationhalfcard.b.f55494a));
                        return Unit.f87273a;
                }
            }
        };
        this.K = new Function1(this) { // from class: in.swiggy.android.locationhalfcard.pageviewmodels.b
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ObservableInt observableInt;
                ObservableInt observableInt2;
                String str;
                int i6 = i4;
                c cVar = this.b;
                switch (i6) {
                    case 0:
                        Address address = (Address) obj;
                        address.getClass();
                        if (!Intrinsics.e(cVar.y, address)) {
                            cVar.y = address;
                            ObservableArrayList observableArrayList = cVar.w;
                            ArrayList<in.swiggy.android.locationhalfcard.viewmodels.b> arrayList = new ArrayList();
                            for (Object obj2 : observableArrayList) {
                                if (obj2 instanceof in.swiggy.android.locationhalfcard.viewmodels.b) {
                                    arrayList.add(obj2);
                                }
                            }
                            for (in.swiggy.android.locationhalfcard.viewmodels.b bVar : arrayList) {
                                Address address2 = bVar.f55539d;
                                if (address2 != null && !address2.equals(address)) {
                                    bVar.f55548m.f(bVar.f55543h != null ? 17170445 : in.swiggy.android.commonsui.ui.h.rectangle_white);
                                    bVar.f55546k.f(0);
                                    bVar.R3(false);
                                }
                            }
                            if (cVar.B) {
                                n.w(ViewModelKt.getViewModelScope(cVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(f.c()), null, new LocationAddressHalfFragmentViewModel$savedAddressClickAction$lambda$0$$inlined$delayOnUiThread$1(cVar.C, null, cVar), 2);
                            } else {
                                h hVar = cVar.A;
                                if (hVar != null && (observableInt = hVar.f55571e) != null) {
                                    observableInt.f(in.swiggy.android.commonsui.ui.h.button_orange_background);
                                }
                            }
                        }
                        break;
                    case 1:
                        in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVar2 = (in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b) obj;
                        bVar2.getClass();
                        if (!Intrinsics.e(cVar.z, bVar2)) {
                            cVar.z = bVar2;
                            ObservableArrayList observableArrayList2 = cVar.w;
                            ArrayList<in.swiggy.android.locationhalfcard.viewmodels.b> arrayList2 = new ArrayList();
                            for (Object obj3 : observableArrayList2) {
                                if (obj3 instanceof in.swiggy.android.locationhalfcard.viewmodels.b) {
                                    arrayList2.add(obj3);
                                }
                            }
                            for (in.swiggy.android.locationhalfcard.viewmodels.b bVar3 : arrayList2) {
                                in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVar4 = bVar3.f55540e;
                                if (bVar4 != null && bVar4 != bVar2) {
                                    bVar3.f55548m.f(bVar3.f55543h != null ? 17170445 : in.swiggy.android.commonsui.ui.h.rectangle_white);
                                    bVar3.f55546k.f(0);
                                    bVar3.R3(false);
                                }
                            }
                            if (cVar.B) {
                                n.w(ViewModelKt.getViewModelScope(cVar), com.google.android.gms.internal.mlkit_genai_prompt.a.q(f.c()), null, new LocationAddressHalfFragmentViewModel$recentSearchClickListener$lambda$0$$inlined$delayOnUiThread$1(cVar.C, null, cVar), 2);
                            } else {
                                h hVar2 = cVar.A;
                                if (hVar2 != null && (observableInt2 = hVar2.f55571e) != null) {
                                    observableInt2.f(in.swiggy.android.commonsui.ui.h.button_orange_background);
                                }
                            }
                        }
                        break;
                    default:
                        int iIntValue = ((Integer) obj).intValue();
                        cVar.b4(LocationHalfCardAction.AskedForPermission);
                        if (iIntValue == 1) {
                            str = "click-turn-on";
                        } else if (iIntValue != 2) {
                            str = iIntValue != 3 ? "" : "click-retry";
                        } else {
                            str = "click-grant";
                        }
                        in.swiggy.android.analytics.interfaces.a aVarZ3 = cVar.Z3();
                        aVarZ3.d(aVarZ3.t("location-half-card", str, "-", 9999));
                        cVar.u.setValue(new l(in.swiggy.android.locationhalfcard.h.f55500a));
                        break;
                }
                return Unit.f87273a;
            }
        };
    }

    public static void V3(c cVar, int i2, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i2 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
        }
        if ((i4 & 2) != 0) {
            i3 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
        }
        p pVar = new p(i2, i3);
        dagger.b bVar = cVar.p;
        if (bVar == null) {
            Intrinsics.l("dividerVmMembersInjector");
            throw null;
        }
        bVar.injectMembers(pVar);
        cVar.w.add(pVar);
    }

    public final void R3(List list, List list2) {
        Object next;
        in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVar;
        Address addressN;
        if (list != null) {
            List listS = CollectionsKt.S(list);
            dagger.a aVar = this.D;
            if (aVar == null) {
                Intrinsics.l("addressDefaulting");
                throw null;
            }
            if (aVar.get() instanceof in.swiggy.koordinates.addressDefaulting.impl.d) {
                in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) Y3()).f85010f.getValue()).f84864a;
                LinkedList linkedListE = ((in.swiggy.android.repositories.saveablecontexts.f) a4()).E();
                linkedListE.getClass();
                Iterator it = linkedListE.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVar2 = (in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b) next;
                    if (bVar2.g() == eVar.f85061a && bVar2.h() == eVar.b) {
                        break;
                    }
                }
                bVar = (in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b) next;
            } else {
                bVar = null;
            }
            if (bVar != null) {
                S3(null, bVar);
                listS = z.c(CollectionsKt.U(listS));
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(listS);
                q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) Y3()).f85010f.getValue()).b;
                String str = qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a : null;
                if (str != null && (addressN = ((in.swiggy.android.repositories.saveablecontexts.f) a4()).n(str)) != null) {
                    arrayList.removeIf(new com.newrelic.agent.android.aei.a(new in.swiggy.address.searchLocation.service.deleteAddress.a(addressN, 1), 1));
                    arrayList.add(0, addressN);
                    listS = com.facebook.appevents.j.Z(arrayList);
                }
            }
            Iterator it2 = listS.iterator();
            while (it2.hasNext()) {
                S3((Address) it2.next(), null);
            }
        }
        if (list2 != null) {
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                S3(null, (in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b) it3.next());
            }
        }
    }

    public final void S3(Address address, in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVar) {
        Bundle bundle = this.f57508a;
        Serializable serializable = bundle != null ? bundle.getSerializable("extra_business_line") : null;
        if ((serializable instanceof BusinessLine ? (BusinessLine) serializable : null) == null) {
            BusinessLine businessLine = BusinessLine.HOME;
        }
        in.swiggy.android.locationhalfcard.viewmodels.b bVar2 = new in.swiggy.android.locationhalfcard.viewmodels.b(address, bVar, this.G, this.H, W3());
        dagger.b bVar3 = this.q;
        if (bVar3 == null) {
            Intrinsics.l("locationAddressItemViewModelMembersInjector");
            throw null;
        }
        bVar3.injectMembers(bVar2);
        this.w.add(bVar2);
    }

    public final void T3(boolean z) {
        Integer numValueOf;
        Integer numW3 = W3();
        Integer numValueOf2 = null;
        if (numW3 != null) {
            int iIntValue = numW3.intValue();
            k kVar = this.f55537m;
            if (kVar == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            numValueOf = Integer.valueOf(kVar.t(in.swiggy.android.dls.f.colorPrimary, iIntValue));
        } else {
            numValueOf = null;
        }
        Integer numW4 = W3();
        if (numW4 != null) {
            int iIntValue2 = numW4.intValue();
            k kVar2 = this.f55537m;
            if (kVar2 == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            numValueOf2 = Integer.valueOf(kVar2.t(in.swiggy.android.dls.f.textColorLowEmphasis, iIntValue2));
        }
        this.w.add(new in.swiggy.android.locationhalfcard.viewmodels.c(this.J, z, numValueOf, numValueOf2));
    }

    public final void U3(int i2) {
        Integer numValueOf;
        Integer numW3 = W3();
        Integer numValueOf2 = null;
        if (numW3 != null) {
            int iIntValue = numW3.intValue();
            k kVar = this.f55537m;
            if (kVar == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            numValueOf = Integer.valueOf(kVar.t(in.swiggy.android.dls.f.colorPrimary, iIntValue));
        } else {
            numValueOf = null;
        }
        Integer numW4 = W3();
        if (numW4 != null) {
            int iIntValue2 = numW4.intValue();
            k kVar2 = this.f55537m;
            if (kVar2 == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            numValueOf2 = Integer.valueOf(kVar2.t(in.swiggy.android.dls.f.textColorHighestEmphasis, iIntValue2));
        }
        this.w.add(new in.swiggy.android.locationhalfcard.viewmodels.g(i2, this.J, numValueOf, numValueOf2));
    }

    public final Integer W3() {
        return (Integer) this.F.getF87262a();
    }

    public final MutableLiveData X3() {
        return this.v;
    }

    public final in.swiggy.koordinates.compass.core.b Y3() {
        in.swiggy.koordinates.compass.core.b bVar = this.f55531g;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("mLocationContext");
        throw null;
    }

    public final in.swiggy.android.analytics.interfaces.a Z3() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f55534j;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final in.swiggy.android.repositories.interfaces.a a4() {
        in.swiggy.android.repositories.interfaces.a aVar = this.f55533i;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mUser");
        throw null;
    }

    public final void b4(LocationHalfCardAction locationHalfCardAction) {
        l lVar = new l(new i());
        MutableLiveData mutableLiveData = this.u;
        mutableLiveData.setValue(lVar);
        mutableLiveData.setValue(new l(new in.swiggy.android.locationhalfcard.d(locationHalfCardAction)));
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00df  */
    /* JADX WARN: Code duplicated, block: B:40:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fd  */
    public final void c4() {
        String id;
        Address address;
        Object next;
        Address address2 = this.y;
        in.swiggy.android.locationhalfcard.c cVar = in.swiggy.android.locationhalfcard.c.f55495a;
        MutableLiveData mutableLiveData = this.u;
        in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVar = this.f55528d;
        if (address2 != null && (id = address2.getId()) != null) {
            ((in.swiggy.android.repositories.saveablecontexts.f) a4()).g0(address2);
            in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) Y3()).f85010f.getValue()).f84864a;
            q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) Y3()).f85010f.getValue()).b;
            String str = qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a : null;
            if (str != null) {
                List listP = ((in.swiggy.android.repositories.saveablecontexts.f) a4()).p();
                listP.getClass();
                Iterator it = listP.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.e(((Address) next).getId(), str));
                address = (Address) next;
            } else {
                address = null;
            }
            ((in.swiggy.koordinates.compass.impl.c) Y3()).g(new in.swiggy.koordinates.core.e(address2.getLatitude(), address2.getLongitude()), id);
            eVar.getClass();
            if (aVar != null) {
                g gVar = this.f55535k;
                if (gVar == null) {
                    Intrinsics.l("userLocationManager");
                    throw null;
                }
                in.swiggy.android.apputils.n.c("ux4-home-page", address, address2, eVar, gVar, aVar, Z3(), "half-card");
            }
            d4(address2, null);
            b4(LocationHalfCardAction.SelectedSavedAddress);
            mutableLiveData.setValue(new l(cVar));
        }
        in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVar = this.z;
        if (bVar != null) {
            in.swiggy.koordinates.core.e eVar2 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) Y3()).f85010f.getValue()).f84864a;
            String strD = bVar.d();
            if (strD == null) {
                strD = bVar.k();
                if (strD != null || StringsKt.T(strD)) {
                    strD = null;
                }
                if (strD == null) {
                    strD = bVar.l();
                    if (strD != null || StringsKt.T(strD)) {
                        strD = null;
                    }
                    if (strD == null) {
                        strD = "";
                    }
                }
            } else {
                if (StringsKt.T(strD)) {
                    strD = null;
                }
                if (strD == null) {
                    strD = bVar.k();
                    if (strD != null) {
                        strD = null;
                    } else {
                        strD = null;
                    }
                    if (strD == null) {
                        strD = bVar.l();
                        if (strD != null) {
                            strD = null;
                        } else {
                            strD = null;
                        }
                        if (strD == null) {
                            strD = "";
                        }
                    }
                }
            }
            String strE = bVar.e();
            if (strE == null) {
                strE = "";
            }
            String strC = bVar.c();
            if (strC == null) {
                strC = "";
            }
            String area = bVar.getArea();
            in.swiggy.koordinates.compass.core.dataModels.k kVar = new in.swiggy.koordinates.compass.core.dataModels.k(strD, strE, strC, area != null ? area : "");
            in.swiggy.koordinates.core.e eVar3 = new in.swiggy.koordinates.core.e(bVar.g(), bVar.h());
            ((in.swiggy.koordinates.compass.impl.c) Y3()).h(eVar3, kVar);
            eVar2.getClass();
            if (aVar != null) {
                in.swiggy.android.analytics.interfaces.a aVarZ3 = Z3();
                r rVar = in.swiggy.android.apputils.n.f30370a;
                com.bumptech.glide.f.O(new j0(eVar3, aVar, eVar2, aVarZ3, 6));
            }
            d4(null, bVar);
            b4(LocationHalfCardAction.SelectedSavedAddress);
            mutableLiveData.setValue(new l(cVar));
        }
    }

    public final void d4(Address address, in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b bVar) {
        String formattedAddress;
        if (address == null || (formattedAddress = address.getId()) == null) {
            formattedAddress = bVar != null ? bVar.getFormattedAddress() : null;
        }
        in.swiggy.android.analytics.interfaces.a aVarZ3 = Z3();
        aVarZ3.d(aVarZ3.g("location-half-card", "click-select-address", formattedAddress, "-"));
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        List list;
        Address address;
        ArrayList arrayListB;
        Object next;
        List list2;
        Object next2;
        ObservableArrayList observableArrayList = this.w;
        observableArrayList.clear();
        in.swiggy.android.repositories.interfaces.b bVar = this.f55530f;
        if (bVar == null) {
            Intrinsics.l("xpExperimentContext");
            throw null;
        }
        boolean z = true;
        this.B = com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("enable_half_card_single_click_to_proceed", "true"), true);
        in.swiggy.koordinates.addressDefaulting.models.i iVar = this.f55529e.f33063g;
        if (iVar != null) {
            LocationManager locationManager = this.f55532h;
            if (locationManager == null) {
                Intrinsics.l("locationManager");
                throw null;
            }
            boolean z2 = locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
            if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.f) {
                List listP = ((in.swiggy.android.repositories.saveablecontexts.f) a4()).p();
                List<in.swiggy.koordinates.core.a> list3 = ((in.swiggy.koordinates.addressDefaulting.models.f) iVar).b;
                if (listP == null) {
                    list = EmptyList.f87280a;
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (in.swiggy.koordinates.core.a aVar : list3) {
                        Iterator it = listP.iterator();
                        do {
                            if (!it.hasNext()) {
                                next2 = null;
                                break;
                            }
                            next2 = it.next();
                        } while (!Intrinsics.e(((Address) next2).getId(), aVar.f85041a));
                        Address address2 = (Address) next2;
                        if (address2 != null) {
                            arrayList.add(address2);
                        }
                    }
                    list = arrayList;
                }
            } else {
                list = null;
            }
            a aVar2 = this.I;
            int i2 = 8;
            if (!z2 || (list2 = list) == null || list2.isEmpty()) {
                LinkedList linkedListE = ((in.swiggy.android.repositories.saveablecontexts.f) a4()).E();
                in.swiggy.koordinates.compass.core.dataModels.j jVar = (in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) Y3()).f85010f.getValue();
                q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) Y3()).f85010f.getValue()).b;
                String str = qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a : null;
                if (str != null) {
                    List listP2 = ((in.swiggy.android.repositories.saveablecontexts.f) a4()).p();
                    listP2.getClass();
                    Iterator it2 = listP2.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!Intrinsics.e(((Address) next).getId(), str));
                    address = (Address) next;
                } else {
                    address = null;
                }
                in.swiggy.android.discovery.b.l("hc currentPickedUpAddressLocation : " + jVar);
                in.swiggy.android.discovery.b.l("hc default address tag : " + (address != null ? address.w() : null));
                dagger.a aVar3 = this.D;
                if (aVar3 == null) {
                    Intrinsics.l("addressDefaulting");
                    throw null;
                }
                if (aVar3.get() instanceof in.swiggy.koordinates.addressDefaulting.impl.d) {
                    j jVar2 = this.t;
                    if (jVar2 == null) {
                        Intrinsics.l("arsAddressSortingMapper");
                        throw null;
                    }
                    in.swiggy.android.dosplitbill.presentation.ui.b bVar2 = (in.swiggy.android.dosplitbill.presentation.ui.b) jVar2.f69688c;
                    in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) jVar2.b);
                    List listP3 = fVar.p();
                    listP3.getClass();
                    List list4 = (List) bVar2.invoke(s.n(listP3));
                    List listP4 = fVar.p();
                    listP4.getClass();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : listP4) {
                        if (CollectionsKt.N(list4, ((Address) obj).getId())) {
                            arrayList2.add(obj);
                        }
                    }
                    arrayListB = new ArrayList(arrayList2);
                    if (arrayListB.size() > 1) {
                        e0.t(arrayListB, new androidx.camera.core.streamsharing.a(list4, i2));
                    }
                } else {
                    IFeatureFlags iFeatureFlags = this.r;
                    if (iFeatureFlags == null) {
                        Intrinsics.l("featureFlags");
                        throw null;
                    }
                    if (com.facebook.appevents.j.O(iFeatureFlags.getValue("unified_customer_address_sorting_logic"), false)) {
                        in.swiggy.android.feature.address.d dVar = this.s;
                        if (dVar == null) {
                            Intrinsics.l("addressSortingMapper");
                            throw null;
                        }
                        in.swiggy.android.analytics.interfaces.a aVar4 = (in.swiggy.android.analytics.interfaces.a) dVar.f47630d;
                        aVar4.getClass();
                        aVar4.a(aVar4.f(9999, "address_sorting", "address_sorting_xp", "enabled", "gps_off_halfcard"));
                        in.swiggy.android.mxn.feature.dineout.entityTile.ui.g gVar = (in.swiggy.android.mxn.feature.dineout.entityTile.ui.g) dVar.f47628a;
                        q0 q0Var = ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) dVar.f47629c)).f85010f;
                        in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).f84864a;
                        in.swiggy.android.repositories.saveablecontexts.f fVar2 = (in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) dVar.b);
                        List listP5 = fVar2.p();
                        listP5.getClass();
                        ArrayList<String> arrayListP = gVar.p(eVar, s.n(listP5));
                        ArrayList arrayList3 = new ArrayList();
                        for (String str2 : arrayListP) {
                            List<Address> listP6 = fVar2.p();
                            listP6.getClass();
                            for (Address address3 : listP6) {
                                String id = address3.getId();
                                if (id != null && id.equals(str2)) {
                                    if (!(((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).b instanceof in.swiggy.koordinates.compass.core.dataModels.l)) {
                                        arrayList3.add(address3);
                                    } else if (Intrinsics.e(((in.swiggy.koordinates.compass.core.dataModels.l) ((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).b).f84868a, id)) {
                                        arrayList3.add(0, address3);
                                    } else {
                                        arrayList3.add(address3);
                                    }
                                }
                            }
                        }
                        arrayListB = arrayList3;
                    } else {
                        g gVar2 = this.f55535k;
                        if (gVar2 == null) {
                            Intrinsics.l("userLocationManager");
                            throw null;
                        }
                        arrayListB = gVar2.b(jVar.f84864a, null, null);
                    }
                }
                if (!arrayListB.isEmpty()) {
                    in.swiggy.android.discovery.b.l("hc sorted list first address location : " + ((Address) arrayListB.get(0)).Y());
                }
                in.swiggy.android.discovery.b.l("hc sorted list : " + arrayListB.toString());
                Bundle bundle = this.f57508a;
                Serializable serializable = bundle != null ? bundle.getSerializable("extra_business_line") : null;
                in.swiggy.android.locationhalfcard.viewmodels.f fVar3 = new in.swiggy.android.locationhalfcard.viewmodels.f(this.u, this.K, serializable instanceof BusinessLine ? (BusinessLine) serializable : null, W3());
                dagger.b bVar3 = this.o;
                if (bVar3 == null) {
                    Intrinsics.l("locationGPSOffViewModelMembersInjector");
                    throw null;
                }
                bVar3.injectMembers(fVar3);
                observableArrayList.add(fVar3);
                if (arrayListB.isEmpty()) {
                    linkedListE.getClass();
                    if (!linkedListE.isEmpty()) {
                        U3(linkedListE.size() > 2 ? 0 : 8);
                        V3(this, 0, in.swiggy.android.commonsui.ui.g.dimen_12dp, 1);
                        R3(null, com.facebook.appevents.j.Z(linkedListE));
                        V3(this, in.swiggy.android.commonsui.ui.g.dimen_12dp, 0, 2);
                        z = this.B;
                    }
                } else {
                    U3(arrayListB.size() > 2 ? 0 : 8);
                    V3(this, 0, in.swiggy.android.commonsui.ui.g.dimen_12dp, 1);
                    R3(com.facebook.appevents.j.Z(arrayListB), null);
                    V3(this, in.swiggy.android.commonsui.ui.g.dimen_12dp, 0, 2);
                    z = this.B;
                }
                T3(z);
                if (!z && !this.B) {
                    h hVar = new h(aVar2);
                    this.A = hVar;
                    observableArrayList.add(hVar);
                }
            } else {
                list.getClass();
                List listZ = com.facebook.appevents.j.Z(list);
                U3(list.size() > 2 ? 0 : 8);
                V3(this, 0, in.swiggy.android.commonsui.ui.g.dimen_12dp, 1);
                R3(listZ, null);
                V3(this, 0, 0, 3);
                T3(true);
                if (!this.B) {
                    h hVar2 = new h(aVar2);
                    this.A = hVar2;
                    observableArrayList.add(hVar2);
                }
            }
            Z3().a(Z3().q("location-half-card", "impression-location-half-card", "-", "", "-"));
        }
    }
}
