package in.swiggy.address.formV2;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.address.formV2.data.ImageSourceType;
import in.swiggy.address.formV2.data.PoiLabellingXpVariant;
import in.swiggy.address.formV2.statemanagers.buildingPhoto.LoadState;
import in.swiggy.address.formV2.statemanagers.common.UpdateSource;
import in.swiggy.address.formV2.statemanagers.o;
import in.swiggy.address.formV2.statemanagers.p;
import in.swiggy.address.formV2.statemanagers.r;
import in.swiggy.address.formV2.utils.AddressFromAnalyticsActions;
import in.swiggy.android.addresskit.models.AddressFormConfig;
import in.swiggy.android.addresskit.models.AddressFormConfiguration;
import in.swiggy.android.addresskit.models.AddressFormFocusField;
import in.swiggy.android.addresskit.models.AddressTag;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.koordinates.compass.core.dataModels.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes5.dex */
public final class m extends ViewModel {
    public final j0 A;
    public final d0 B;
    public final Lazy C;
    public p0 D;
    public in.swiggy.address.formV2.statemanagers.i E;
    public in.swiggy.address.formV2.statemanagers.f F;
    public p G;
    public in.swiggy.address.formV2.statemanagers.c H;
    public final Lazy I;
    public final Lazy J;
    public boolean K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.address.formV2.statemanagers.b f27861a;
    public final in.swiggy.address.formV2.statemanagers.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.address.formV2.statemanagers.h f27862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f27863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.address.formV2.statemanagers.e f27864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o f27865f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.address.formV2.statemanagers.buildingPhoto.g f27866g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.address.formV2.statemanagers.voiceDirections.a f27867h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.address.formV2.analytics.b f27868i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final PoiLabellingXpVariant f27869j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j0 f27870k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d0 f27871l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final j0 f27872m;
    public final d0 n;
    public final j0 o;
    public final d0 p;
    public final j0 q;
    public final d0 r;
    public final q0 s;
    public final e0 t;
    public final j0 u;
    public final d0 v;
    public final q0 w;
    public final e0 x;
    public final q0 y;
    public final e0 z;

    public m(in.swiggy.address.formV2.statemanagers.b bVar, in.swiggy.address.formV2.statemanagers.j jVar, in.swiggy.address.formV2.statemanagers.h hVar, r rVar, in.swiggy.address.formV2.statemanagers.e eVar, o oVar, in.swiggy.address.formV2.statemanagers.buildingPhoto.g gVar, in.swiggy.address.formV2.statemanagers.voiceDirections.a aVar, in.swiggy.address.formV2.analytics.b bVar2, PoiLabellingXpVariant poiLabellingXpVariant) {
        bVar.getClass();
        jVar.getClass();
        hVar.getClass();
        rVar.getClass();
        eVar.getClass();
        gVar.getClass();
        aVar.getClass();
        bVar2.getClass();
        poiLabellingXpVariant.getClass();
        this.f27861a = bVar;
        this.b = jVar;
        this.f27862c = hVar;
        this.f27863d = rVar;
        this.f27864e = eVar;
        this.f27865f = oVar;
        this.f27866g = gVar;
        this.f27867h = aVar;
        this.f27868i = bVar2;
        this.f27869j = poiLabellingXpVariant;
        Boolean bool = Boolean.FALSE;
        kotlinx.coroutines.flow.i.a(bool);
        final int i2 = 0;
        j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.f27870k = j0VarB;
        this.f27871l = kotlinx.coroutines.flow.i.c(j0VarB);
        j0 j0VarB2 = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.f27872m = j0VarB2;
        this.n = kotlinx.coroutines.flow.i.c(j0VarB2);
        final int i3 = 1;
        j0 j0VarB3 = kotlinx.coroutines.flow.k.b(1, 0, null, 6);
        this.o = j0VarB3;
        this.p = kotlinx.coroutines.flow.i.c(j0VarB3);
        j0 j0VarB4 = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.q = j0VarB4;
        this.r = kotlinx.coroutines.flow.i.c(j0VarB4);
        q0 q0VarA = kotlinx.coroutines.flow.i.a(bool);
        this.s = q0VarA;
        this.t = kotlinx.coroutines.flow.i.d(q0VarA);
        j0 j0VarB5 = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.u = j0VarB5;
        this.v = kotlinx.coroutines.flow.i.c(j0VarB5);
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(bool);
        this.w = q0VarA2;
        this.x = kotlinx.coroutines.flow.i.d(q0VarA2);
        q0 q0VarA3 = kotlinx.coroutines.flow.i.a(bool);
        this.y = q0VarA3;
        this.z = kotlinx.coroutines.flow.i.d(q0VarA3);
        j0 j0VarB6 = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.A = j0VarB6;
        this.B = kotlinx.coroutines.flow.i.c(j0VarB6);
        this.C = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.address.formV2.j
            public final /* synthetic */ m b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                m mVar = this.b;
                switch (i4) {
                    case 0:
                        return mVar.f27861a.f27914e;
                    case 1:
                        return mVar.f27865f.x;
                    default:
                        return mVar.f27866g.u;
                }
            }
        });
        this.I = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.address.formV2.j
            public final /* synthetic */ m b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                m mVar = this.b;
                switch (i4) {
                    case 0:
                        return mVar.f27861a.f27914e;
                    case 1:
                        return mVar.f27865f.x;
                    default:
                        return mVar.f27866g.u;
                }
            }
        });
        final int i4 = 2;
        this.J = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.address.formV2.j
            public final /* synthetic */ m b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                m mVar = this.b;
                switch (i5) {
                    case 0:
                        return mVar.f27861a.f27914e;
                    case 1:
                        return mVar.f27865f.x;
                    default:
                        return mVar.f27866g.u;
                }
            }
        });
    }

    public static void T3(m mVar, boolean z, boolean z2, int i2) {
        if ((i2 & 1) != 0) {
            z = false;
        }
        if ((i2 & 2) != 0) {
            z2 = false;
        }
        boolean z3 = (i2 & 4) == 0;
        in.swiggy.address.formV2.analytics.b bVar = mVar.f27868i;
        if (z2) {
            bVar.getClass();
            in.swiggy.address.formV2.analytics.b.i(bVar, "click-audio-permission-card", "setting", null, 12);
        } else if (z) {
            bVar.getClass();
            in.swiggy.address.formV2.analytics.b.i(bVar, "click-contact-permission-card", "setting", null, 12);
        } else if (z3) {
            bVar.getClass();
            in.swiggy.address.formV2.analytics.b.i(bVar, "click-grant-permission-camera", "open settings", null, 12);
        }
        mVar.K3(new in.swiggy.address.formV2.data.g(z, z2, z3));
    }

    public final void J3(in.swiggy.address.formV2.data.c cVar) {
        n.w(ViewModelKt.getViewModelScope(this), null, null, new AddressFormViewModelV2$emitActionEvent$1(this, cVar, null), 3);
    }

    public final void K3(in.swiggy.address.formV2.data.h hVar) {
        n.w(ViewModelKt.getViewModelScope(this), null, null, new AddressFormViewModelV2$emitNavigationEvent$1(this, hVar, null), 3);
    }

    public final in.swiggy.address.formV2.statemanagers.buildingPhoto.d L3() {
        return (in.swiggy.address.formV2.statemanagers.buildingPhoto.d) this.J.getF87262a();
    }

    public final void M3() {
        p0 p0Var = this.D;
        if (p0Var == null) {
            Intrinsics.l("formConfig");
            throw null;
        }
        Address address = ((AddressFormConfig) p0Var.getValue()).getAddress();
        in.swiggy.address.formV2.statemanagers.i iVar = this.E;
        if (iVar == null) {
            Intrinsics.l("receiverDetailsComponentState");
            throw null;
        }
        in.swiggy.address.formV2.statemanagers.f fVar = this.F;
        if (fVar == null) {
            Intrinsics.l("locationDetailsComponentState");
            throw null;
        }
        p pVar = this.G;
        if (pVar == null) {
            Intrinsics.l("saveAsComponentState");
            throw null;
        }
        in.swiggy.address.formV2.statemanagers.c cVar = this.H;
        if (cVar == null) {
            Intrinsics.l("directionsComponentState");
            throw null;
        }
        int size = ((List) this.f27866g.f27953m.f87960a.getValue()).size();
        in.swiggy.address.formV2.analytics.b bVar = this.f27868i;
        p0 p0Var2 = bVar.f27836d;
        in.swiggy.address.formV2.statemanagers.b bVar2 = bVar.f27837e;
        address.getClass();
        String string = StringsKt.u0(((in.swiggy.address.formV2.statemanagers.common.a) iVar.b.f87960a.getValue()).f27961a).toString();
        String strF = bVar.f(iVar);
        boolean z = !((Boolean) iVar.f28033d.f87960a.getValue()).booleanValue();
        String strName = ((AddressTag) fVar.f28015f.f87960a.getValue()).name();
        String str = ((in.swiggy.address.formV2.statemanagers.common.a) fVar.f28011a.f87960a.getValue()).f27961a;
        String str2 = ((in.swiggy.address.formV2.statemanagers.common.a) fVar.b.f87960a.getValue()).f27961a;
        String str3 = ((in.swiggy.address.formV2.statemanagers.common.a) fVar.f28012c.f87960a.getValue()).f27961a;
        String str4 = ((in.swiggy.address.formV2.statemanagers.common.a) pVar.f28069a.f87960a.getValue()).f27961a;
        String strK = in.swiggy.address.formV2.analytics.b.k(((in.swiggy.address.formV2.statemanagers.common.a) cVar.f27956a.f87960a.getValue()).f27961a);
        String strK2 = in.swiggy.address.formV2.analytics.b.k(address.getVoiceDirectionsUri());
        String id = address.getId();
        double latitude = address.getLatitude();
        double longitude = address.getLongitude();
        in.swiggy.koordinates.compass.impl.c cVar2 = (in.swiggy.koordinates.compass.impl.c) bVar.b;
        in.swiggy.koordinates.compass.core.dataModels.a aVar = (in.swiggy.koordinates.compass.core.dataModels.a) cVar2.f85012h.getValue();
        in.swiggy.koordinates.core.e eVar = aVar != null ? aVar.f84847a : null;
        Double dValueOf = eVar != null ? Double.valueOf(eVar.f85061a) : null;
        Double dValueOf2 = eVar != null ? Double.valueOf(eVar.b) : null;
        in.swiggy.koordinates.compass.core.dataModels.j jVar = (in.swiggy.koordinates.compass.core.dataModels.j) cVar2.f85010f.getValue();
        q qVar = jVar.b;
        Double d2 = dValueOf2;
        String str5 = qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a : "";
        in.swiggy.koordinates.core.e eVar2 = jVar.f84864a;
        String strD = in.swiggy.address.formV2.analytics.b.d(string, strF, z, strName, str, str2, str3, str4, strK2.toString(), strK, dValueOf, d2, Double.valueOf(latitude), Double.valueOf(longitude), strName, id, str5, Double.valueOf(eVar2.f85061a), Double.valueOf(eVar2.b), null, size);
        String string2 = ((String) bVar2.f27914e.f27910a.f87960a.getValue()).toString();
        String string3 = ((String) bVar2.f27914e.b.f87960a.getValue()).toString();
        boolean zIsEditMode = ((AddressFormConfig) p0Var2.getValue()).isEditMode();
        ArrayList arrayList = new ArrayList();
        AddressFormConfiguration formConfiguration = ((AddressFormConfig) p0Var2.getValue()).getFormConfiguration();
        if (!formConfiguration.getEnableAddressLine1()) {
            arrayList.add("address_line1");
        }
        if (!formConfiguration.getEnableAddressLine2()) {
            arrayList.add("address_line2");
        }
        ArrayList arrayList2 = !arrayList.isEmpty() ? arrayList : null;
        in.swiggy.address.formV2.analytics.b.j(bVar, "impression-address-form", strD, in.swiggy.address.formV2.analytics.b.b(string2, string3, arrayList2 != null ? CollectionsKt.b0(arrayList2, ",", null, null, null, 62) : "-", zIsEditMode), 8);
    }

    public final void N3(in.swiggy.android.permission.j jVar) {
        jVar.getClass();
        if (jVar.equals(in.swiggy.android.permission.g.f62162a)) {
            J3(in.swiggy.address.formV2.data.a.f27841a);
            return;
        }
        if ((jVar instanceof in.swiggy.android.permission.h) || (jVar instanceof in.swiggy.android.permission.i)) {
            Boolean bool = Boolean.TRUE;
            q0 q0Var = this.s;
            q0Var.getClass();
            q0Var.l(null, bool);
            in.swiggy.address.formV2.analytics.b bVar = this.f27868i;
            bVar.getClass();
            in.swiggy.address.formV2.analytics.b.j(bVar, "contact-permission-card", null, null, 12);
        }
    }

    public final void O3(boolean z, AddressFromAnalyticsActions addressFromAnalyticsActions) {
        addressFromAnalyticsActions.getClass();
        int i2 = k.f27859a[addressFromAnalyticsActions.ordinal()];
        in.swiggy.address.formV2.statemanagers.e eVar = this.f27864e;
        if (i2 == 1) {
            in.swiggy.address.formV2.analytics.b bVar = eVar.f28004e;
            bVar.getClass();
            in.swiggy.address.formV2.analytics.b.i(bVar, "click-vn-dialog", "no", null, 12);
        } else if (i2 == 2) {
            in.swiggy.address.formV2.analytics.b bVar2 = eVar.f28004e;
            bVar2.getClass();
            in.swiggy.address.formV2.analytics.b.j(bVar2, "impression-vn-delete-dialog", null, null, 14);
        }
        com.airbnb.lottie.compose.a.B(z, this.y, null);
    }

    /* JADX WARN: Code duplicated, block: B:116:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:118:0x02c4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:123:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:125:0x02fa A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:79:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22, types: [kotlin.coroutines.CoroutineContext, kotlin.coroutines.d, kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference failed for: r12v23 */
    public final void P3() {
        Object obj;
        Object obj2;
        ?? r12;
        List imageS3Uris;
        String str;
        String str2;
        if (this.K) {
            return;
        }
        this.K = true;
        this.f27861a.J3();
        in.swiggy.address.formV2.statemanagers.j jVar = this.b;
        q0 q0Var = jVar.f28047l;
        q0 q0Var2 = jVar.f28046k;
        q0 q0Var3 = jVar.f28048m;
        q0 q0Var4 = jVar.f28045j;
        in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) jVar.f28040e;
        boolean zS = fVar.S();
        String str3 = null;
        com.airbnb.lottie.compose.a.B(zS, jVar.n, null);
        Address address = jVar.f28037a;
        in.swiggy.android.dataencryption.userdetails.g gVar = jVar.f28039d;
        p0 p0Var = jVar.b;
        if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
            String strE = gVar.e();
            String strF = gVar.f();
            String name = address.getName();
            if (name != null) {
                if (name.length() == 0) {
                    name = null;
                }
                str = name;
            } else {
                str = null;
            }
            String contactNumber = address.getContactNumber();
            if (contactNumber != null) {
                if (contactNumber.length() == 0) {
                    contactNumber = null;
                }
                str3 = contactNumber;
            }
            if (str != null && str3 != null && !strE.equals(str) && !strF.equals(str3)) {
                String name2 = address.getName();
                if (name2 != null) {
                    if (name2.length() == 0) {
                        name2 = null;
                    }
                    str2 = name2;
                } else {
                    str2 = null;
                }
                String contactNumber2 = address.getContactNumber();
                if (contactNumber2 == null || contactNumber2.length() == 0) {
                    contactNumber2 = null;
                }
                if (str2 != null && contactNumber2 != null) {
                    Boolean bool = Boolean.TRUE;
                    q0Var3.getClass();
                    q0Var3.l(null, bool);
                    in.swiggy.address.formV2.statemanagers.common.a aVar = (in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue();
                    UpdateSource updateSource = UpdateSource.AUTO_POPULATION;
                    q0Var2.l(null, in.swiggy.address.formV2.statemanagers.common.a.a(aVar, str2, null, false, false, updateSource, null, null, 446));
                    q0Var.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), contactNumber2, null, false, false, updateSource, null, null, 446));
                } else if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                    if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                        if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                            if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                                String str4 = gVar.e() + ", " + gVar.f();
                                q0Var4.getClass();
                                q0Var4.l(null, str4);
                                jVar.K3();
                            }
                        } else if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                            String str5 = gVar.e() + ", " + gVar.f();
                            q0Var4.getClass();
                            q0Var4.l(null, str5);
                            jVar.K3();
                        }
                    } else if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                        if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                            String str6 = gVar.e() + ", " + gVar.f();
                            q0Var4.getClass();
                            q0Var4.l(null, str6);
                            jVar.K3();
                        }
                    } else if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                        String str7 = gVar.e() + ", " + gVar.f();
                        q0Var4.getClass();
                        q0Var4.l(null, str7);
                        jVar.K3();
                    }
                } else if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                    if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                        if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                            String str8 = gVar.e() + ", " + gVar.f();
                            q0Var4.getClass();
                            q0Var4.l(null, str8);
                            jVar.K3();
                        }
                    } else if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                        String str9 = gVar.e() + ", " + gVar.f();
                        q0Var4.getClass();
                        q0Var4.l(null, str9);
                        jVar.K3();
                    }
                } else if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                    if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                        String str10 = gVar.e() + ", " + gVar.f();
                        q0Var4.getClass();
                        q0Var4.l(null, str10);
                        jVar.K3();
                    }
                } else if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                    String str11 = gVar.e() + ", " + gVar.f();
                    q0Var4.getClass();
                    q0Var4.l(null, str11);
                    jVar.K3();
                }
            } else if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                    if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                        if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                            String str12 = gVar.e() + ", " + gVar.f();
                            q0Var4.getClass();
                            q0Var4.l(null, str12);
                            jVar.K3();
                        }
                    } else if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                        String str13 = gVar.e() + ", " + gVar.f();
                        q0Var4.getClass();
                        q0Var4.l(null, str13);
                        jVar.K3();
                    }
                } else if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                    if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                        String str14 = gVar.e() + ", " + gVar.f();
                        q0Var4.getClass();
                        q0Var4.l(null, str14);
                        jVar.K3();
                    }
                } else if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                    String str15 = gVar.e() + ", " + gVar.f();
                    q0Var4.getClass();
                    q0Var4.l(null, str15);
                    jVar.K3();
                }
            } else if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                    if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                        String str16 = gVar.e() + ", " + gVar.f();
                        q0Var4.getClass();
                        q0Var4.l(null, str16);
                        jVar.K3();
                    }
                } else if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                    String str17 = gVar.e() + ", " + gVar.f();
                    q0Var4.getClass();
                    q0Var4.l(null, str17);
                    jVar.K3();
                }
            } else if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                    String str18 = gVar.e() + ", " + gVar.f();
                    q0Var4.getClass();
                    q0Var4.l(null, str18);
                    jVar.K3();
                }
            } else if (!((AddressFormConfig) p0Var.getValue()).isEditMode()) {
                String str19 = gVar.e() + ", " + gVar.f();
                q0Var4.getClass();
                q0Var4.l(null, str19);
                jVar.K3();
            }
        } else if (!((AddressFormConfig) p0Var.getValue()).isEditMode() && !zS) {
            String strE2 = gVar.e();
            String strF2 = gVar.f();
            String name3 = address.getName();
            if (name3 == null) {
                name3 = "";
            }
            String contactNumber3 = address.getContactNumber();
            if (contactNumber3 == null) {
                contactNumber3 = "";
            }
            q0Var4.getClass();
            q0Var4.l(null, name3 + ", " + contactNumber3);
            boolean z = name3.equals(strE2) && contactNumber3.equals(strF2);
            String alternateNumber = address.getAlternateNumber();
            if (alternateNumber == null || alternateNumber.length() == 0) {
                alternateNumber = null;
            }
            if (z && alternateNumber == null) {
                in.swiggy.address.formV2.statemanagers.common.a aVar2 = (in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue();
                UpdateSource updateSource2 = UpdateSource.USER_INPUT;
                obj2 = null;
                q0Var2.l(null, in.swiggy.address.formV2.statemanagers.common.a.a(aVar2, name3, null, false, false, updateSource2, null, null, 446));
                q0Var.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), contactNumber3, null, false, false, updateSource2, null, null, 446));
            } else {
                String str20 = name3;
                com.facebook.appevents.ml.g gVarM3 = in.swiggy.address.formV2.statemanagers.j.M3(str20);
                in.swiggy.address.formV2.statemanagers.common.a aVar3 = (in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue();
                UpdateSource updateSource3 = UpdateSource.USER_INPUT;
                q0Var2.l(null, in.swiggy.address.formV2.statemanagers.common.a.a(aVar3, str20, null, false, false, updateSource3, gVarM3, null, 318));
                String str21 = alternateNumber == null ? contactNumber3 : alternateNumber;
                obj2 = null;
                q0Var.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), str21, null, false, false, updateSource3, in.swiggy.address.formV2.statemanagers.j.N3(str21), null, 318));
            }
            com.airbnb.lottie.compose.a.B((z && alternateNumber == null) ? false : true, q0Var3, obj2);
        } else if (!((AddressFormConfig) p0Var.getValue()).isEditMode() && zS) {
            String strE3 = gVar.e();
            String strZ = fVar.z();
            if (strZ == null) {
                strZ = "";
            }
            q0Var4.getClass();
            q0Var4.l(null, strE3 + ", " + strZ);
            String strF3 = gVar.f();
            String name4 = address.getName();
            if (name4 == null) {
                name4 = "";
            }
            String contactNumber4 = address.getContactNumber();
            if (contactNumber4 == null) {
                contactNumber4 = "";
            }
            boolean z2 = name4.equals(strE3) && contactNumber4.equals(strF3);
            String alternateNumber2 = address.getAlternateNumber();
            if (alternateNumber2 == null || alternateNumber2.length() == 0) {
                alternateNumber2 = null;
            }
            if (z2 && alternateNumber2 == null) {
                in.swiggy.address.formV2.statemanagers.common.a aVar4 = (in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue();
                UpdateSource updateSource4 = UpdateSource.USER_INPUT;
                obj = null;
                q0Var2.l(null, in.swiggy.address.formV2.statemanagers.common.a.a(aVar4, name4, null, false, false, updateSource4, null, null, 446));
                q0Var.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), strZ, null, false, false, updateSource4, null, null, 446));
            } else {
                String str22 = name4;
                com.facebook.appevents.ml.g gVarM4 = in.swiggy.address.formV2.statemanagers.j.M3(str22);
                in.swiggy.address.formV2.statemanagers.common.a aVar5 = (in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue();
                UpdateSource updateSource5 = UpdateSource.USER_INPUT;
                q0Var2.l(null, in.swiggy.address.formV2.statemanagers.common.a.a(aVar5, str22, null, false, false, updateSource5, gVarM4, null, 318));
                String str23 = alternateNumber2 == null ? contactNumber4 : alternateNumber2;
                obj = null;
                q0Var.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), str23, null, false, false, updateSource5, in.swiggy.address.formV2.statemanagers.j.N3(str23), null, 318));
            }
            com.airbnb.lottie.compose.a.B((z2 && alternateNumber2 == null) ? false : true, q0Var3, obj);
        } else if (!((AddressFormConfig) p0Var.getValue()).isEditMode() && zS) {
            String strE4 = gVar.e();
            String strZ2 = fVar.z();
            if (strZ2 == null) {
                strZ2 = "";
            }
            q0Var4.getClass();
            q0Var4.l(null, strE4 + ", " + strZ2);
            jVar.K3();
        } else if (!((AddressFormConfig) p0Var.getValue()).isEditMode() && !zS) {
            String str110 = gVar.e() + ", " + gVar.f();
            q0Var4.getClass();
            q0Var4.l(null, str110);
            jVar.K3();
        }
        this.f27862c.J3();
        r rVar = this.f27863d;
        p0 p0Var2 = rVar.b;
        boolean zIsPostOrderJourney = ((AddressFormConfig) p0Var2.getValue()).isPostOrderJourney();
        in.swiggy.address.formV2.statemanagers.common.d dVar = in.swiggy.address.formV2.statemanagers.common.d.f27974a;
        if (!zIsPostOrderJourney || ((AddressFormConfig) p0Var2.getValue()).isEditMode()) {
            Address address2 = rVar.f28071a;
            q0 q0Var5 = rVar.f28081l;
            if (((AddressFormConfig) p0Var2.getValue()).isEditMode()) {
                ((in.swiggy.address.utils.c) rVar.f28073d).getClass();
                address2.getClass();
                String strX = address2.x();
                q0Var5.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var5.getValue(), strX, null, false, false, UpdateSource.USER_INPUT, rVar.M3(strX), dVar, 62));
            } else if (((AddressFormConfig) p0Var2.getValue()).isMovieBeamFlow()) {
                String name5 = address2.getName();
                if (name5 == null) {
                    name5 = "";
                }
                if (name5.length() > 0) {
                    q0Var5.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var5.getValue(), name5, null, false, false, UpdateSource.AUTO_POPULATION, rVar.M3(name5), new in.swiggy.address.formV2.statemanagers.common.c("Edit", in.swiggy.address.formV2.statemanagers.common.f.f27981a), 62));
                } else {
                    rVar.J3(address2);
                }
            } else {
                rVar.J3(address2);
            }
        }
        in.swiggy.address.formV2.statemanagers.e eVar = this.f27864e;
        q0 q0Var6 = eVar.f28006g;
        q0 q0Var7 = eVar.f28005f;
        eVar.K3();
        boolean zIsEditMode = eVar.b.isEditMode();
        Address address3 = eVar.f28001a;
        if (zIsEditMode) {
            String directionsToReach = address3.getDirectionsToReach();
            String str24 = directionsToReach == null ? "" : directionsToReach;
            q0Var7.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var7.getValue(), str24, null, false, false, UpdateSource.USER_INPUT, in.swiggy.address.formV2.statemanagers.e.N3(str24), dVar, 62));
            Boolean bool2 = Boolean.FALSE;
            q0Var6.getClass();
            q0Var6.l(null, bool2);
        } else {
            String directionsToReach2 = address3.getDirectionsToReach();
            if (directionsToReach2 == null || directionsToReach2.length() == 0) {
                q0Var7.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var7.getValue(), "", null, false, false, UpdateSource.AUTO_POPULATION, null, new in.swiggy.address.formV2.statemanagers.common.c("Add", in.swiggy.address.formV2.statemanagers.common.g.f27982a), 190));
                Boolean bool3 = Boolean.TRUE;
                q0Var6.getClass();
                q0Var6.l(null, bool3);
            } else {
                String directionsToReach3 = address3.getDirectionsToReach();
                String str25 = directionsToReach3 == null ? "" : directionsToReach3;
                q0Var7.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var7.getValue(), str25, null, false, false, UpdateSource.AUTO_POPULATION, in.swiggy.address.formV2.statemanagers.e.N3(str25), dVar, 62));
                Boolean bool4 = Boolean.FALSE;
                q0Var6.getClass();
                q0Var6.l(null, bool4);
            }
        }
        this.f27865f.U3();
        in.swiggy.address.formV2.statemanagers.buildingPhoto.g gVar2 = this.f27866g;
        if (((Boolean) gVar2.f27950j.getF87262a()).booleanValue() && gVar2.b.isEditMode() && (imageS3Uris = gVar2.f27942a.getImageS3Uris()) != null) {
            List list = imageS3Uris;
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new in.swiggy.address.formV2.statemanagers.buildingPhoto.b((String) it.next(), LoadState.LOADING, null));
            }
            q0 q0Var8 = gVar2.f27952l;
            q0Var8.getClass();
            q0Var8.l(null, arrayList);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                gVar2.K3((String) it2.next());
            }
        }
        p0 p0Var3 = this.D;
        if (p0Var3 == null) {
            Intrinsics.l("formConfig");
            throw null;
        }
        AddressFormFocusField initialFocusField = ((AddressFormConfig) p0Var3.getValue()).getInitialFocusField();
        if (initialFocusField == null) {
            r12 = 0;
        } else {
            r12 = 0;
            n.w(ViewModelKt.getViewModelScope(this), null, null, new AddressFormViewModelV2$emitInitialScrollIfNeeded$1(this, initialFocusField, null), 3);
        }
        M3();
        n.w(ViewModelKt.getViewModelScope(this), r12, r12, new AddressFormViewModelV2$observeStateManagerActions$1(this, r12), 3);
        n.w(ViewModelKt.getViewModelScope(this), r12, r12, new AddressFormViewModelV2$observeStateManagerActions$2(this, r12), 3);
        n.w(ViewModelKt.getViewModelScope(this), r12, r12, new AddressFormViewModelV2$observeStateManagerActions$3(this, r12), 3);
        n.w(ViewModelKt.getViewModelScope(this), r12, r12, new AddressFormViewModelV2$observeStateManagerActions$4(this, r12), 3);
        n.w(ViewModelKt.getViewModelScope(this), in.swiggy.android.commons.utils.f.b().R0().plus(in.swiggy.android.commons.utils.f.b().L1()), r12, new AddressFormViewModelV2$observeVoiceNoteUiStateChange$1(this, r12), 2);
    }

    public final void Q3(ImageSourceType imageSourceType) {
        imageSourceType.getClass();
        int i2 = k.b[imageSourceType.ordinal()];
        in.swiggy.address.formV2.analytics.b bVar = this.f27868i;
        if (i2 == 1) {
            bVar.getClass();
            in.swiggy.address.formV2.analytics.b.i(bVar, "click-take-photo", null, null, 14);
        } else if (i2 != 2) {
            androidx.work.impl.model.p.j();
            return;
        } else {
            bVar.getClass();
            in.swiggy.address.formV2.analytics.b.i(bVar, "click-choose-from-gallery", null, null, 14);
        }
        n.w(ViewModelKt.getViewModelScope(this), null, null, new AddressFormViewModelV2$onCameraIconTap$1(this, imageSourceType, null), 3);
    }

    public final void R3(List list) {
        list.getClass();
        this.f27866g.M3(list);
    }

    public final void S3(in.swiggy.address.formV2.statemanagers.common.e eVar) {
        eVar.getClass();
        if (eVar.equals(in.swiggy.address.formV2.statemanagers.common.b.f27970a)) {
            n.w(ViewModelKt.getViewModelScope(this), null, null, new AddressFormViewModelV2$onRHSIconClick$1(this, null), 3);
            return;
        }
        boolean z = eVar instanceof in.swiggy.address.formV2.statemanagers.common.c;
        in.swiggy.address.formV2.statemanagers.common.d dVar = in.swiggy.address.formV2.statemanagers.common.d.f27974a;
        if (!z) {
            if (eVar.equals(dVar)) {
                return;
            }
            androidx.work.impl.model.p.j();
            return;
        }
        r rVar = this.f27863d;
        rVar.getClass();
        com.payu.crashlogger.e eVar2 = ((in.swiggy.address.formV2.statemanagers.common.c) eVar).b;
        if (eVar2 instanceof in.swiggy.address.formV2.statemanagers.common.f) {
            q0 q0Var = rVar.f28081l;
            q0Var.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), null, null, true, false, UpdateSource.USER_INPUT, null, dVar, 183));
        }
        in.swiggy.address.formV2.statemanagers.e eVar3 = this.f27864e;
        eVar3.getClass();
        if (eVar2 instanceof in.swiggy.address.formV2.statemanagers.common.g) {
            q0 q0Var2 = eVar3.f28006g;
            Boolean bool = Boolean.FALSE;
            q0Var2.getClass();
            q0Var2.l(null, bool);
            q0 q0Var3 = eVar3.f28005f;
            q0Var3.l(null, in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var3.getValue(), null, null, true, false, UpdateSource.USER_INPUT, null, dVar, 183));
        }
    }

    public final void U3() {
        n.w(ViewModelKt.getViewModelScope(this), null, null, new AddressFormViewModelV2$startRecording$1(this, null), 3);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.b.onCleared();
        this.f27862c.onCleared();
        this.f27863d.onCleared();
        in.swiggy.address.formV2.statemanagers.e eVar = this.f27864e;
        u1 u1Var = eVar.f28008i;
        if (u1Var != null) {
            u1Var.e(null);
        }
        eVar.J3();
        eVar.onCleared();
        o oVar = this.f27865f;
        u1 u1Var2 = oVar.s;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        oVar.onCleared();
        in.swiggy.address.formV2.statemanagers.b bVar = this.f27861a;
        u1 u1Var3 = bVar.f27915f;
        if (u1Var3 != null) {
            u1Var3.e(null);
        }
        bVar.onCleared();
        in.swiggy.address.formV2.statemanagers.buildingPhoto.g gVar = this.f27866g;
        Iterator it = gVar.v.values().iterator();
        while (it.hasNext()) {
            ((g1) it.next()).e(null);
        }
        Iterator it2 = gVar.w.values().iterator();
        while (it2.hasNext()) {
            ((g1) it2.next()).e(null);
        }
        gVar.onCleared();
        ((in.swiggy.address.formV2.statemanagers.voiceDirections.f) this.f27867h).j();
        super.onCleared();
    }
}
