package in.swiggy.android.mvvm.viewmodels.account;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Looper;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.mvvm.viewmodels.q;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.utils.w;
import in.swiggy.koordinates.core.AddressAnnotations;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.e0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends in.swiggy.android.base.a {
    public final SnapshotStateList A0;
    public final MutableLiveData A1;
    public final MutableLiveData C0;
    public final ObservableField C1;
    public final in.swiggy.android.activityservices.impl.b D;
    public final in.swiggy.android.commons.utils.a E;
    public int F;
    public in.swiggy.android.tejas.feature.address.v2.usecase.b G;
    public in.swiggy.android.mvvm.e H;
    public in.swiggy.android.tejas.feature.address.v2.usecase.e I;
    public in.swiggy.android.tejas.shareaddress.usecase.a J;
    public IFeatureFlags K;
    public androidx.camera.core.imagecapture.k L;
    public w M;
    public in.swiggy.android.swiggylocation.base.a N;
    public final ObservableBoolean O;
    public boolean P;
    public boolean Q;
    public u1 R;
    public final MutableLiveData S;
    public final MutableLiveData T;
    public final f T1;
    public boolean U;
    public final c U1;
    public final ObservableBoolean V;
    public final ObservableField V1;
    public final in.swiggy.android.viewmodelfactoryutils.f W;
    public n W1;
    public final Lazy X;
    public Boolean X1;
    public final Lazy Y;
    public final q0 Y1;
    public final in.swiggy.android.dish.customisation.viewmodels.n Z;
    public final e Z1;
    public final in.swiggy.android.dls.titleBar.delegate.f a2;
    public dagger.a b2;
    public final ObservableArrayList c0;
    public final MutableLiveData c1;
    public final Lazy c2;
    public final Lazy d2;
    public final MutableLiveData e1;
    public final MutableLiveData g1;
    public final SnapshotStateList p0;
    public final MutableLiveData p1;
    public final MutableLiveData x1;
    public final MutableLiveData y1;

    public i(in.swiggy.android.activityservices.impl.b bVar, in.swiggy.android.commons.utils.a aVar) {
        bVar.getClass();
        aVar.getClass();
        this.D = bVar;
        this.E = aVar;
        this.F = -1;
        this.O = new ObservableBoolean(true);
        Boolean bool = Boolean.FALSE;
        MutableLiveData mutableLiveData = new MutableLiveData(bool);
        this.S = mutableLiveData;
        this.T = mutableLiveData;
        this.U = true;
        this.V = new ObservableBoolean(true);
        this.W = new in.swiggy.android.viewmodelfactoryutils.f(in.swiggy.android.commonsui.ui.h.connection_error, null);
        this.X = LazyKt.lazy(new e(this, 0));
        this.Y = LazyKt.lazy(new e(this, 4));
        this.Z = new in.swiggy.android.dish.customisation.viewmodels.n(this);
        this.c0 = new ObservableArrayList();
        SnapshotStateList snapshotStateList = new SnapshotStateList();
        this.p0 = snapshotStateList;
        this.A0 = snapshotStateList;
        MutableLiveData mutableLiveData2 = new MutableLiveData(null);
        this.C0 = mutableLiveData2;
        this.c1 = mutableLiveData2;
        MutableLiveData mutableLiveData3 = new MutableLiveData(null);
        this.e1 = mutableLiveData3;
        this.g1 = mutableLiveData3;
        MutableLiveData mutableLiveData4 = new MutableLiveData(bool);
        this.p1 = mutableLiveData4;
        this.x1 = mutableLiveData4;
        MutableLiveData mutableLiveData5 = new MutableLiveData(bool);
        this.y1 = mutableLiveData5;
        this.A1 = mutableLiveData5;
        this.C1 = new ObservableField(8);
        f fVar = new f(this, 1);
        this.T1 = fVar;
        ((in.swiggy.android.dependencyconfig.d) aVar).a();
        this.U1 = new c(fVar);
        this.V1 = new ObservableField(bool);
        this.X1 = bool;
        this.Y1 = kotlinx.coroutines.flow.i.a("");
        this.Z1 = new e(this, 5);
        this.a2 = new in.swiggy.android.dls.titleBar.delegate.f(this, 9);
        this.c2 = LazyKt.lazy(new e(this, 6));
        this.d2 = LazyKt.lazy(new e(this, 7));
    }

    @Override // in.swiggy.android.base.g, in.swiggy.android.mvvm.aarch.a
    public final void K3(int i2, int i3, Intent intent) {
        if (i2 == 146 && i3 == -1) {
            v4();
        }
    }

    @Override // in.swiggy.android.base.g
    public final List h4() {
        ArrayList arrayList = new ArrayList(0);
        if (((in.swiggy.android.repositories.saveablecontexts.f) d4()).p() != null) {
            if (((in.swiggy.android.repositories.saveablecontexts.f) d4()).p().size() == 0) {
                arrayList.add(new in.swiggy.android.mvvm.c(k.class));
                return arrayList;
            }
            int size = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).p().size() < 3 ? ((in.swiggy.android.repositories.saveablecontexts.f) d4()).p().size() : 3;
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add(new in.swiggy.android.mvvm.c(k.class));
            }
        }
        return arrayList;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        t4().e(this.W);
        t4().j(this.U1);
        SharedPreferences sharedPreferencesA4 = a4();
        String str = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        String string = sharedPreferencesA4.getString("show_address_accuracy_warning_on_manage_address", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        if (string == null) {
            string = "";
        }
        this.X1 = Boolean.valueOf(com.facebook.appevents.j.O(string, false));
        String string2 = a4().getString("show_address_in_compose_v2", "true");
        this.U = com.facebook.appevents.j.O(string2 != null ? string2 : "", true);
        boolean z = w.f68107g;
        if (com.facebook.appevents.j.E(a4(), ((in.swiggy.android.dependencyconfig.d) this.E).a())) {
            String value = s4().getValue("address_share_info_card_enabled");
            if (value != null) {
                str = value;
            }
            if (com.facebook.appevents.j.O(str, false)) {
                String value2 = s4().getValue("address_share_info_card_line_1");
                if (value2 == null) {
                    value2 = "{Send exact address details} to anyone using smart links";
                }
                String value3 = s4().getValue("address_share_info_card_line_2");
                if (value3 == null) {
                    value3 = "{Add receiver’s phone number} while saving the address and forget delivery hassles";
                }
                String value4 = s4().getValue("address_share_info_card_title");
                if (value4 == null) {
                    value4 = "NOW, SHARE ADDRESSES WITH A TAP!";
                }
                String str2 = value4;
                SpannableString spannableStringP4 = p4(value2);
                SpannableString spannableStringP5 = p4(value3);
                String value5 = s4().getValue("address_share_info_card_additional_info");
                if (value5 == null) {
                    value5 = "Available on orders from restaurants. More coming soon.";
                }
                String str3 = value5;
                String value6 = s4().getValue("address_share_info_card_additional_info_visibility");
                n nVar = new n(str2, spannableStringP4, spannableStringP5, str3, com.facebook.appevents.j.O(value6 != null ? value6 : "true", true), in.swiggy.android.commonsui.ui.f.blackGrape0);
                this.W1 = nVar;
                nVar.C = value2;
                nVar.D = value3;
            }
        }
        v4();
    }

    @Override // in.swiggy.android.base.g
    public final void j4() {
        super.j4();
        q qVar = new q(f4().getString(in.swiggy.android.commonapp.m.v2_address__saved_address_lable));
        n nVar = this.W1;
        ObservableArrayList observableArrayList = this.c0;
        if (nVar != null) {
            observableArrayList.add(new in.swiggy.android.mvvm.c(n.class));
        }
        observableArrayList.add(qVar);
        if (!this.A && this.x != null) {
            this.A = true;
        }
        observableArrayList.addAll(this.x);
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
        in.swiggy.android.analytics.gtm.b.d("manage-address");
        b4().h("manage-address");
    }

    public final SpannableString p4(String str) {
        int i2;
        int length = str.length();
        int i3 = 0;
        while (true) {
            i2 = -1;
            if (i3 >= length) {
                i3 = -1;
                break;
            }
            if (str.charAt(i3) == '{') {
                break;
            }
            i3++;
        }
        int length2 = str.length() - 1;
        if (length2 >= 0) {
            while (true) {
                int i4 = length2 - 1;
                if (str.charAt(length2) == '}') {
                    i2 = length2;
                    break;
                }
                if (i4 < 0) {
                    break;
                }
                length2 = i4;
            }
        }
        boolean z = i3 < 0 || i3 > str.length() || i2 < 0 || i2 > str.length() || i3 > i2;
        String string = (z ? new StringBuilder(str) : StringsKt.Y(StringsKt.Y(new StringBuilder(str), i2, i2 + 1), i3, i3 + 1)).toString();
        string.getClass();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableString = new SpannableString(string);
        if (!z) {
            spannableString.setSpan(new androidx.compose.ui.text.android.style.l(W3().a(Font.Bold)), i3, i2 - 1, 33);
        }
        SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) spannableString);
        spannableStringBuilderAppend.getClass();
        return SpannableString.valueOf(spannableStringBuilderAppend);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r19v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v72 */
    /* JADX WARN: Type inference failed for: r4v79, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v84 */
    /* JADX WARN: Type inference failed for: r4v85 */
    /* JADX WARN: Type inference failed for: r4v86 */
    /* JADX WARN: Type inference failed for: r7v5 */
    public final void q4(String str) {
        SnapshotStateList snapshotStateList = this.p0;
        snapshotStateList.clear();
        ObservableArrayList observableArrayList = this.c0;
        observableArrayList.clear();
        Boolean bool = Boolean.FALSE;
        MutableLiveData mutableLiveData = this.p1;
        mutableLiveData.setValue(bool);
        ObservableField observableField = this.V1;
        observableField.f(bool);
        n nVar = this.W1;
        if (nVar != null) {
            snapshotStateList.add(nVar);
            observableArrayList.add(nVar);
        }
        q qVar = new q(f4().getString(in.swiggy.android.commonapp.m.v2_address__saved_address_lable));
        snapshotStateList.add(qVar);
        observableArrayList.add(qVar);
        ?? P = (str == null || str.length() == 0) ? ((in.swiggy.android.repositories.saveablecontexts.f) d4()).p() : ((in.swiggy.android.repositories.saveablecontexts.f) d4()).x(str);
        int i2 = 1;
        if (com.facebook.appevents.j.O(s4().getValue("unified_customer_address_sorting_logic"), false)) {
            androidx.camera.core.imagecapture.k kVar = this.L;
            if (kVar == null) {
                Intrinsics.l("addressSortingMapper");
                throw null;
            }
            in.swiggy.android.repositories.interfaces.a aVar = (in.swiggy.android.repositories.interfaces.a) kVar.f1366d;
            in.swiggy.android.swiggylocation.base.a aVar2 = (in.swiggy.android.swiggylocation.base.a) kVar.f1368f;
            in.swiggy.koordinates.compass.core.b bVar = (in.swiggy.koordinates.compass.core.b) kVar.f1367e;
            List<Address> listP = (str == null || str.length() == 0) ? ((in.swiggy.android.repositories.saveablecontexts.f) aVar).p() : ((in.swiggy.android.repositories.saveablecontexts.f) aVar).x(str);
            in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) kVar.b;
            aVar3.getClass();
            aVar3.a(aVar3.f(9999, "address_sorting", "address_sorting_xp", "enabled", "manage_address"));
            in.swiggy.dls.do_component_kit.offerwidget.v3.d dVar = (in.swiggy.dls.do_component_kit.offerwidget.v3.d) kVar.f1365c;
            in.swiggy.koordinates.compass.impl.c cVar = (in.swiggy.koordinates.compass.impl.c) bVar;
            q0 q0Var = cVar.f85010f;
            q0 q0Var2 = cVar.f85010f;
            in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).f84864a;
            listP.getClass();
            ArrayList arrayListN = s.n(listP);
            eVar.getClass();
            ArrayList<in.swiggy.koordinates.core.a> arrayList = new ArrayList(arrayListN);
            ArrayList<String> arrayList2 = new ArrayList();
            if (arrayList.size() > 1) {
                e0.t(arrayList, new androidx.camera.core.impl.utils.a(dVar, eVar, i2));
            }
            for (in.swiggy.koordinates.core.a aVar4 : arrayList) {
                if (aVar4.f85045f == AddressAnnotations.HOME) {
                    arrayList2.add(aVar4.f85041a);
                }
            }
            for (in.swiggy.koordinates.core.a aVar5 : arrayList) {
                if (aVar5.f85045f == AddressAnnotations.WORK) {
                    arrayList2.add(aVar5.f85041a);
                }
            }
            for (in.swiggy.koordinates.core.a aVar6 : arrayList) {
                AddressAnnotations addressAnnotations = aVar6.f85045f;
                if (addressAnnotations != AddressAnnotations.HOME && addressAnnotations != AddressAnnotations.WORK) {
                    arrayList2.add(aVar6.f85041a);
                }
            }
            P = new ArrayList();
            for (String str2 : arrayList2) {
                for (Address address : listP) {
                    String id = address.getId();
                    if (id != null && id.equals(str2)) {
                        P.add(address);
                    }
                }
            }
            if (((in.swiggy.koordinates.compass.core.dataModels.j) q0Var2.getValue()).b instanceof in.swiggy.koordinates.compass.core.dataModels.l) {
                Address address2 = null;
                for (Address address3 : P) {
                    if (Intrinsics.e(address3.getId(), ((in.swiggy.koordinates.compass.core.dataModels.l) ((in.swiggy.koordinates.compass.core.dataModels.j) q0Var2.getValue()).b).f84868a)) {
                        address2 = address3;
                    }
                }
                if (address2 != null) {
                    ((in.swiggy.address.utils.c) aVar2).getClass();
                    int iA = address2.A();
                    P.remove(address2);
                    if (iA != 1) {
                        int i3 = 2;
                        if (iA != 2) {
                            int size = P.size();
                            int i4 = 0;
                            while (true) {
                                if (i4 >= size) {
                                    i4 = 0;
                                    break;
                                }
                                Address address4 = (Address) P.get(i4);
                                address4.getClass();
                                int iA2 = address4.A();
                                if (iA2 != 1 && iA2 != i3) {
                                    break;
                                }
                                i4++;
                                i3 = 2;
                            }
                            P.add(i4, address2);
                        } else {
                            int size2 = P.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 >= size2) {
                                    i5 = 0;
                                    break;
                                }
                                Address address5 = (Address) P.get(i5);
                                address5.getClass();
                                if (address5.A() != 1) {
                                    break;
                                } else {
                                    i5++;
                                }
                            }
                            P.add(i5, address2);
                        }
                    } else {
                        P.add(0, address2);
                    }
                }
            }
        }
        if (P != 0) {
            int size3 = ((Collection) P).size();
            int i6 = 0;
            ?? r4 = P;
            while (i6 < size3) {
                Object obj = r4.get(i6);
                obj.getClass();
                Boolean bool2 = this.X1;
                boolean zS = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).S();
                in.swiggy.android.swiggylocation.base.a aVarR4 = r4();
                k kVar2 = new k();
                kVar2.z = new MutableLiveData("");
                kVar2.A = new MutableLiveData("");
                kVar2.B = new MutableLiveData("");
                kVar2.C = new MutableLiveData(Icon.LOCATION_OUTLINED_20DP);
                kVar2.D = new MutableLiveData(new in.swiggy.android.dls.icon.compose.b(in.swiggy.android.dls.i.dls_location_outlined_20dp));
                MutableLiveData mutableLiveData2 = new MutableLiveData(Boolean.TRUE);
                kVar2.E = mutableLiveData2;
                Boolean bool3 = Boolean.FALSE;
                kVar2.F = new MutableLiveData(bool3);
                kVar2.G = new MutableLiveData(bool3);
                ?? r19 = r4;
                kVar2.I = new j(kVar2, 1);
                kVar2.J = new j(kVar2, 2);
                kVar2.K = new j(kVar2, 0);
                kVar2.v = (Address) obj;
                kVar2.H = bool2;
                kVar2.x = zS;
                kVar2.y = aVarR4;
                if (i6 >= r19.size() - 1) {
                    mutableLiveData2.setValue(bool3);
                }
                kVar2.w = new com.google.android.gms.dynamic.d(this, 29);
                w1 w1Var = (w1) t4().f57536a;
                kVar2.f30499g = (in.swiggy.koordinates.compass.core.b) w1Var.v.get();
                w1Var.B();
                kVar2.f30500h = (in.swiggy.android.compass.defaulting.d) w1Var.x1.get();
                kVar2.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) w1Var.I5.get();
                kVar2.f30502j = (in.swiggy.android.repositories.interfaces.a) w1Var.o.get();
                kVar2.f30503k = (SharedPreferences) w1Var.f40459d.get();
                kVar2.f30504l = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                kVar2.f30505m = (in.swiggy.android.mvvm.services.k) w1Var.r.get();
                kVar2.n = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
                kVar2.o = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                kVar2.p = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
                kVar2.q = (in.swiggy.android.repositories.interfaces.b) w1Var.f40466k.get();
                kVar2.r = (in.swiggy.android.analytics.impl.a) w1Var.Q.get();
                kVar2.s = (in.swiggy.android.analytics.newrelic.b) w1Var.f40465j.get();
                kVar2.t = (in.swiggy.android.commonsui.view.fonts.d) w1Var.u5.get();
                kVar2.L = (in.swiggy.android.commons.utils.a) w1Var.f40467l.get();
                if (this.U) {
                    kVar2.init();
                }
                snapshotStateList.add(kVar2);
                observableArrayList.add(kVar2);
                i6++;
                r4 = r19;
            }
            ?? r110 = r4;
            int size4 = r110.size();
            MutableLiveData mutableLiveData3 = this.y1;
            f fVar = this.T1;
            ObservableBoolean observableBoolean = this.O;
            in.swiggy.android.commons.utils.a aVar7 = this.E;
            if (size4 == 0 && com.google.android.play.core.appupdate.b.v0(str)) {
                mutableLiveData3.setValue(Boolean.TRUE);
                observableBoolean.f(false);
                ((in.swiggy.android.dependencyconfig.d) aVar7).a();
                c cVar2 = new c(fVar);
                t4().j(cVar2);
                snapshotStateList.add(cVar2);
                observableArrayList.add(cVar2);
                this.F = r110.size() + 1;
            } else if (r110.size() == 0) {
                Boolean bool4 = Boolean.FALSE;
                mutableLiveData3.setValue(bool4);
                observableBoolean.f(false);
                snapshotStateList.clear();
                observableArrayList.clear();
                o4(false);
                if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
                    mutableLiveData.setValue(bool4);
                } else {
                    mutableLiveData.postValue(bool4);
                }
                boolean zH0 = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar7).a());
                in.swiggy.android.viewmodelfactoryutils.f fVar2 = this.W;
                if (zH0) {
                    this.Q = true;
                    U3(210);
                    in.swiggy.android.viewmodelfactoryutils.error.e.f((in.swiggy.android.viewmodelfactoryutils.error.l) this.d2.getF87262a(), new in.swiggy.android.tejas.commons.error.k(), null, null, false, 14);
                } else {
                    this.P = true;
                    U3(87);
                    fVar2.Y3(new in.swiggy.android.commonsui.model.c(in.swiggy.android.commonapp.g.illustration_addresses), f4().getString(in.swiggy.android.commonapp.m.activity_profile_no_saved_addresses_text), f4().getString(in.swiggy.android.commonapp.m.activity_profile_no_address_info_text), f4().getString(in.swiggy.android.commonapp.m.add_an_address), fVar);
                }
                snapshotStateList.add(fVar2);
            } else {
                Boolean bool5 = Boolean.FALSE;
                mutableLiveData3.setValue(bool5);
                in.swiggy.android.dependencyconfig.d dVar2 = (in.swiggy.android.dependencyconfig.d) aVar7;
                if (com.bumptech.glide.d.h0(dVar2.a())) {
                    this.Q = false;
                    U3(210);
                } else {
                    this.P = false;
                    U3(87);
                }
                observableBoolean.f(true);
                dVar2.a();
                c cVar3 = new c(fVar);
                t4().j(cVar3);
                snapshotStateList.add(cVar3);
                observableArrayList.add(cVar3);
                this.F = r110.size() + 1;
                o4(false);
                mutableLiveData.setValue(bool5);
            }
        }
        observableField.f(Boolean.TRUE);
    }

    public final in.swiggy.android.swiggylocation.base.a r4() {
        in.swiggy.android.swiggylocation.base.a aVar = this.N;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("addressPresentation");
        throw null;
    }

    public final IFeatureFlags s4() {
        IFeatureFlags iFeatureFlags = this.K;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final in.swiggy.android.mvvm.e t4() {
        in.swiggy.android.mvvm.e eVar = this.H;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.l("injectService");
        throw null;
    }

    public final void u4(String str, String str2, String str3) {
        in.swiggy.android.analytics.interfaces.a aVarB4 = b4();
        aVarB4.d(aVarB4.f(9999, "manage-address", str, str2, str3));
    }

    public final void v4() {
        String strT = ((in.swiggy.android.repositories.saveablecontexts.f) d4()).t();
        q0 q0Var = this.Y1;
        q0Var.getClass();
        q0Var.l(null, "");
        if (com.google.android.play.core.appupdate.b.v0(strT)) {
            in.swiggy.android.tejas.feature.address.v2.usecase.e eVar = this.I;
            if (eVar == null) {
                Intrinsics.l("getAllAddressUseCase");
                throw null;
            }
            strT.getClass();
            kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.q(new kotlinx.coroutines.flow.q(new AddressFragmentViewModel$reloadData$1(this, null), eVar.b(strT)), new AddressFragmentViewModel$reloadData$2(this, null), 3), ViewModelKt.getViewModelScope(this));
        }
    }
}
