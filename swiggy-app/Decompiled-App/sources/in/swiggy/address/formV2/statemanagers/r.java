package in.swiggy.address.formV2.statemanagers;

import androidx.lifecycle.ViewModel;
import in.swiggy.address.formV2.statemanagers.common.UpdateSource;
import in.swiggy.address.formV2.statemanagers.common.x;
import in.swiggy.address.formV2.statemanagers.common.y;
import in.swiggy.android.addresskit.models.AddressFormConfig;
import in.swiggy.android.addresskit.models.AddressTag;
import in.swiggy.android.addresskit.models.POIType;
import in.swiggy.android.addresskit.models.PoiConfiguration;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.feature.address.model.Address;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes5.dex */
public final class r extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Address f28071a;
    public final p0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PoiConfiguration f28072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.swiggylocation.base.a f28073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f28074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dataencryption.userdetails.g f28075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p0 f28076g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p0 f28077h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.address.formV2.analytics.b f28078i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final IFeatureFlags f28079j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f28080k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final q0 f28081l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p f28082m;
    public final ArrayList n;
    public final boolean o;
    public final boolean p;

    public r(Address address, p0 p0Var, PoiConfiguration poiConfiguration, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.swiggylocation.base.a aVar2, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.dataencryption.userdetails.g gVar, p0 p0Var2, p0 p0Var3, in.swiggy.address.formV2.analytics.b bVar2, IFeatureFlags iFeatureFlags) {
        boolean z;
        address.getClass();
        this.f28071a = address;
        this.b = p0Var;
        this.f28072c = poiConfiguration;
        this.f28073d = aVar2;
        this.f28074e = bVar;
        this.f28075f = gVar;
        this.f28076g = p0Var2;
        this.f28077h = p0Var3;
        this.f28078i = bVar2;
        this.f28079j = iFeatureFlags;
        this.f28080k = LazyKt.lazy(new com.moengage.richnotification.internal.builder.e(this, 19));
        q0 q0VarA = kotlinx.coroutines.flow.i.a(new in.swiggy.address.formV2.statemanagers.common.a(35, 477, null, "Save address as *"));
        this.f28081l = q0VarA;
        boolean z2 = false;
        this.f28082m = new p(kotlinx.coroutines.flow.i.d(q0VarA), new q(q0VarA, 0));
        in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) aVar;
        List listP = fVar.p();
        listP.getClass();
        ArrayList<Address> arrayList = new ArrayList();
        for (Object obj : listP) {
            if (!Intrinsics.e(((Address) obj).getId(), this.f28071a.getId())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        for (Address address2 : arrayList) {
            in.swiggy.android.swiggylocation.base.a aVar3 = this.f28073d;
            address2.getClass();
            ((in.swiggy.address.utils.c) aVar3).getClass();
            String lowerCase = address2.x().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            arrayList2.add(lowerCase);
        }
        this.n = arrayList2;
        List listP2 = fVar.p();
        listP2.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listP2) {
            if (!Intrinsics.e(((Address) obj2).getId(), this.f28071a.getId())) {
                arrayList3.add(obj2);
            }
        }
        if (arrayList3.isEmpty()) {
            z = false;
            break;
        }
        Iterator it = arrayList3.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            Address address3 = (Address) it.next();
            in.swiggy.android.swiggylocation.base.a aVar4 = this.f28073d;
            address3.getClass();
            ((in.swiggy.address.utils.c) aVar4).getClass();
            String strX = address3.x();
            Locale locale = Locale.ROOT;
            String lowerCase2 = strX.toLowerCase(locale);
            lowerCase2.getClass();
            String lowerCase3 = "Home".toLowerCase(locale);
            lowerCase3.getClass();
            if (lowerCase2.equals(lowerCase3)) {
                z = true;
                break;
            }
        }
        this.o = z;
        List listP3 = fVar.p();
        listP3.getClass();
        ArrayList<Address> arrayList4 = new ArrayList();
        for (Object obj3 : listP3) {
            if (!Intrinsics.e(((Address) obj3).getId(), this.f28071a.getId())) {
                arrayList4.add(obj3);
            }
        }
        if (!arrayList4.isEmpty()) {
            for (Address address4 : arrayList4) {
                in.swiggy.android.swiggylocation.base.a aVar5 = this.f28073d;
                address4.getClass();
                ((in.swiggy.address.utils.c) aVar5).getClass();
                String strX2 = address4.x();
                Locale locale2 = Locale.ROOT;
                String lowerCase4 = strX2.toLowerCase(locale2);
                lowerCase4.getClass();
                String lowerCase5 = "Office".toLowerCase(locale2);
                lowerCase5.getClass();
                if (lowerCase4.equals(lowerCase5)) {
                    z2 = true;
                    break;
                }
            }
        }
        this.p = z2;
    }

    public final void J3(Address address) {
        boolean zD0 = in.swiggy.android.discovery.services.b0.d0(this.f28074e, address, ((Number) this.f28080k.getF87262a()).intValue());
        POIType poiType = this.f28072c.getPoiType();
        if (poiType == null) {
            poiType = POIType.HOME;
        }
        String str = "";
        if (!zD0) {
            if (!this.o && poiType == POIType.HOME) {
                str = "Home";
            } else if (!this.p && poiType == POIType.OFFICE) {
                str = "Office";
            }
        }
        String str2 = str;
        in.swiggy.address.formV2.statemanagers.common.e cVar = str2.length() == 0 ? in.swiggy.address.formV2.statemanagers.common.d.f27974a : new in.swiggy.address.formV2.statemanagers.common.c("Edit", in.swiggy.address.formV2.statemanagers.common.f.f27981a);
        q0 q0Var = this.f28081l;
        in.swiggy.address.formV2.statemanagers.common.a aVarA = in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), str2, null, false, false, UpdateSource.AUTO_POPULATION, null, cVar, 190);
        q0Var.getClass();
        q0Var.l(null, aVarA);
    }

    public final void K3(in.swiggy.address.formV2.statemanagers.common.o oVar, AddressTag addressTag) {
        String str;
        oVar.getClass();
        addressTag.getClass();
        if (!(oVar instanceof in.swiggy.address.formV2.statemanagers.common.m)) {
            if (oVar instanceof in.swiggy.address.formV2.statemanagers.common.k) {
                L3(addressTag);
                return;
            }
            return;
        }
        q0 q0Var = this.f28081l;
        com.facebook.appevents.ml.g gVarM3 = M3(StringsKt.u0(((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue()).f27961a).toString());
        UpdateSource updateSource = ((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue()).f27966g;
        String string = StringsKt.u0(((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue()).f27961a).toString();
        in.swiggy.address.formV2.analytics.b bVar = this.f28078i;
        bVar.getClass();
        string.getClass();
        updateSource.getClass();
        String strA = in.swiggy.address.formV2.analytics.b.a(gVarM3);
        int i2 = in.swiggy.address.formV2.analytics.a.f27833a[updateSource.ordinal()];
        if (i2 == 1) {
            str = "user input";
        } else {
            if (i2 != 2) {
                androidx.work.impl.model.p.j();
                return;
            }
            str = "auto populated";
        }
        in.swiggy.address.formV2.analytics.b.j(bVar, "filled-save-address-as", in.swiggy.address.formV2.analytics.b.e(string, strA), str, 8);
        in.swiggy.address.formV2.statemanagers.common.a aVarA = in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), null, null, false, false, null, gVarM3, null, 375);
        q0Var.getClass();
        q0Var.l(null, aVarA);
    }

    public final void L3(AddressTag addressTag) {
        String str;
        addressTag.getClass();
        p0 p0Var = this.b;
        if (((AddressFormConfig) p0Var.getValue()).isPostOrderJourney() || ((AddressFormConfig) p0Var.getValue()).isEditMode()) {
            return;
        }
        q0 q0Var = this.f28081l;
        UpdateSource updateSource = ((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue()).f27966g;
        UpdateSource updateSource2 = UpdateSource.AUTO_POPULATION;
        if (updateSource != updateSource2) {
            return;
        }
        String string = StringsKt.u0(((in.swiggy.address.formV2.statemanagers.common.a) this.f28076g.getValue()).f27961a).toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string.toLowerCase(locale);
        lowerCase.getClass();
        String lowerCase2 = this.f28075f.e().toLowerCase(locale);
        lowerCase2.getClass();
        boolean zEquals = lowerCase.equals(lowerCase2);
        if (string.length() != 0) {
            if (zEquals && !this.o && addressTag == AddressTag.HOUSE) {
                string = "Home";
            } else if (zEquals && !this.p && addressTag == AddressTag.OFFICE) {
                string = "Office";
            } else {
                if (!zEquals || addressTag != AddressTag.OTHER) {
                    if (!zEquals && addressTag == AddressTag.HOUSE) {
                        string = string.concat(" House");
                    } else if (!zEquals && addressTag == AddressTag.OFFICE) {
                        string = string.concat(" Office");
                    } else if (zEquals || addressTag != AddressTag.OTHER) {
                    }
                }
                str = "";
            }
            str = string;
        } else {
            str = "";
        }
        int length = str.length();
        in.swiggy.address.formV2.statemanagers.common.d dVar = in.swiggy.address.formV2.statemanagers.common.d.f27974a;
        y yVar = y.f27998a;
        if (length == 0) {
            in.swiggy.address.formV2.statemanagers.common.a aVarA = in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), str, null, false, false, updateSource2, yVar, dVar, 62);
            q0Var.getClass();
            q0Var.l(null, aVarA);
            return;
        }
        com.facebook.appevents.ml.g gVarM3 = M3(str);
        if (gVarM3 instanceof x) {
            in.swiggy.address.formV2.statemanagers.common.a aVarA2 = in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), "", null, false, false, updateSource2, yVar, dVar, 62);
            q0Var.getClass();
            q0Var.l(null, aVarA2);
        } else {
            in.swiggy.address.formV2.statemanagers.common.a aVarA3 = in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), str, null, false, false, updateSource2, gVarM3, new in.swiggy.address.formV2.statemanagers.common.c("Edit", in.swiggy.address.formV2.statemanagers.common.f.f27981a), 62);
            q0Var.getClass();
            q0Var.l(null, aVarA3);
        }
    }

    public final com.facebook.appevents.ml.g M3(String str) {
        String str2;
        int length = str.length();
        int i2 = 0;
        ArrayList arrayList = this.n;
        if (length != 0 && str.length() <= 35) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (!arrayList.contains(lowerCase)) {
                int length2 = str.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        if (!in.swiggy.address.formV2.utils.a.f28364a.f(str)) {
                            break;
                        }
                        return y.f27998a;
                    }
                    Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(str.charAt(i3));
                    if (Intrinsics.e(unicodeBlockOf, Character.UnicodeBlock.EMOTICONS) || Intrinsics.e(unicodeBlockOf, Character.UnicodeBlock.HIGH_SURROGATES)) {
                        break;
                    }
                    i3++;
                }
            }
        }
        if (str.length() == 0) {
            str2 = "This field is mandatory";
        } else if (str.length() > 35) {
            str2 = "Max 35 characters allowed.";
        } else {
            String lowerCase2 = str.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            if (arrayList.contains(lowerCase2)) {
                str2 = "Address name is already used. Please choose another.";
            } else {
                int length3 = str.length();
                while (true) {
                    if (i2 < length3) {
                        Character.UnicodeBlock unicodeBlockOf2 = Character.UnicodeBlock.of(str.charAt(i2));
                        if (Intrinsics.e(unicodeBlockOf2, Character.UnicodeBlock.EMOTICONS) || Intrinsics.e(unicodeBlockOf2, Character.UnicodeBlock.HIGH_SURROGATES)) {
                            break;
                        }
                        i2++;
                    } else {
                        if (!in.swiggy.address.formV2.utils.a.f28364a.f(str)) {
                            break;
                        }
                        str2 = "Invalid value";
                    }
                }
                str2 = "Only alphabets, numbers and , - ' / ( ) # are allowed";
            }
        }
        return new x(str2);
    }
}
