package in.swiggy.android.track.editreceiverdetails.viewmodel;

import android.telephony.PhoneNumberUtils;
import androidx.lifecycle.ViewModelKt;
import androidx.work.impl.model.p;
import com.amazon.identity.auth.device.authorization.RegionUtil;
import com.facebook.appevents.ml.g;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.ui.h;
import in.swiggy.android.composer.common.generictextfield.data.f;
import in.swiggy.android.deeplinks.processor.EditReceiverDetailsProcessor;
import in.swiggy.android.doutils.e;
import in.swiggy.android.permission.j;
import in.swiggy.android.tejas.deliveryInstructions.c;
import in.swiggy.android.track.editreceiverdetails.data.EditReceiverActionEvent;
import in.swiggy.android.track.editreceiverdetails.data.EditReceiverState;
import in.swiggy.android.track.editreceiverdetails.data.FieldUpdateState;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.d;
import kotlinx.coroutines.u1;
import kotlinx.serialization.json.m;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.track.editreceiverdetails.repository.a f66347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IFeatureFlags f66348e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public e f66349f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f66350g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f66351h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public u1 f66352i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public u1 f66353j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q0 f66354k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final q0 f66355l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final j0 f66356m;
    public final d0 n;
    public final j0 o;
    public final d0 p;
    public final q0 q;
    public final q0 r;
    public final q0 s;
    public final q0 t;
    public String u;
    public String v;
    public String w;
    public String x;
    public boolean y;

    public b(in.swiggy.android.track.editreceiverdetails.repository.a aVar, IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        this.f66347d = aVar;
        this.f66348e = iFeatureFlags;
        this.f66354k = i.a(null);
        Boolean bool = Boolean.FALSE;
        this.f66355l = i.a(bool);
        j0 j0VarB = k.b(0, 0, null, 7);
        this.f66356m = j0VarB;
        this.n = i.c(j0VarB);
        j0 j0VarB2 = k.b(0, 0, null, 7);
        this.o = j0VarB2;
        this.p = i.c(j0VarB2);
        this.q = i.a(new FieldUpdateState(new in.swiggy.android.composer.common.generictextfield.data.a("Receiver name *", 40, null, 213), false));
        this.r = i.a(new FieldUpdateState(new in.swiggy.android.composer.common.generictextfield.data.a("Receiver number *", 10, new in.swiggy.android.composer.common.generictextfield.data.b(h.ic_address_book_icon), 93), false));
        this.s = i.a(bool);
        this.t = i.a(bool);
        this.x = "track_v4";
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object R3(b bVar, String str, ContinuationImpl continuationImpl) {
        EditReceiverDetailsViewModel$showErrorSnack$1 editReceiverDetailsViewModel$showErrorSnack$1;
        bVar.getClass();
        if (continuationImpl instanceof EditReceiverDetailsViewModel$showErrorSnack$1) {
            editReceiverDetailsViewModel$showErrorSnack$1 = (EditReceiverDetailsViewModel$showErrorSnack$1) continuationImpl;
            int i2 = editReceiverDetailsViewModel$showErrorSnack$1.f66341c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                editReceiverDetailsViewModel$showErrorSnack$1.f66341c = i2 - Integer.MIN_VALUE;
            } else {
                editReceiverDetailsViewModel$showErrorSnack$1 = new EditReceiverDetailsViewModel$showErrorSnack$1(bVar, continuationImpl);
            }
        } else {
            editReceiverDetailsViewModel$showErrorSnack$1 = new EditReceiverDetailsViewModel$showErrorSnack$1(bVar, continuationImpl);
        }
        Object obj = editReceiverDetailsViewModel$showErrorSnack$1.f66340a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = editReceiverDetailsViewModel$showErrorSnack$1.f66341c;
        if (i3 == 0) {
            l.b(obj);
            j0 j0Var = bVar.f66356m;
            EditReceiverActionEvent.ShowSnackBar showSnackBar = new EditReceiverActionEvent.ShowSnackBar(str);
            editReceiverDetailsViewModel$showErrorSnack$1.f66341c = 1;
            if (j0Var.emit(showSnackBar, editReceiverDetailsViewModel$showErrorSnack$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        e eVarT3 = bVar.T3();
        String str2 = bVar.u;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strR = com.swiggy.gandalf.widgets.v2.h.r(linkedHashMap);
        String str3 = bVar.x;
        if (str3 == null) {
            str3 = "track_v4";
        }
        e.d(eVarT3, "toast-something-went-wrong", str2, strR, str3);
        return Unit.f87273a;
    }

    public static String U3(String str, in.swiggy.android.widget.list.label.di.a aVar) {
        String str2;
        if (aVar instanceof in.swiggy.android.composer.common.generictextfield.data.e) {
            str2 = ((in.swiggy.android.composer.common.generictextfield.data.e) aVar).f37699d;
        } else {
            if (!aVar.equals(f.f37700d)) {
                p.j();
                return null;
            }
            str2 = RegionUtil.REGION_STRING_NA;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        return com.swiggy.gandalf.widgets.v2.h.r(linkedHashMap);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0043  */
    public static void Y3(b bVar, String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        String string;
        String str7;
        q0 q0Var = bVar.r;
        q0 q0Var2 = bVar.q;
        bVar.u = str3;
        bVar.f66350g = str;
        String strStripSeparators = PhoneNumberUtils.stripSeparators(str2);
        if (strStripSeparators == null) {
            strStripSeparators = null;
        } else if (strStripSeparators.length() > 10) {
            strStripSeparators = strStripSeparators.substring(strStripSeparators.length() - 10);
        }
        if (strStripSeparators != null) {
            str2 = strStripSeparators;
        }
        bVar.f66351h = str2;
        bVar.v = str4;
        bVar.w = str5;
        if (str6 == null || (string = StringsKt.u0(str6).toString()) == null) {
            string = "track_v4";
        } else {
            if (string.length() <= 0) {
                string = null;
            }
            if (string == null) {
                string = "track_v4";
            }
        }
        bVar.x = string;
        com.airbnb.lottie.compose.a.B(z, bVar.t, null);
        String str8 = bVar.f66350g;
        if (str8 != null) {
            q0Var2.k(((FieldUpdateState) q0Var2.getValue()).copy(in.swiggy.android.composer.common.generictextfield.data.a.a(((FieldUpdateState) q0Var2.getValue()).getFieldState(), str8, null, 254), false));
        }
        String str9 = bVar.f66351h;
        if (str9 != null) {
            q0Var.k(((FieldUpdateState) q0Var.getValue()).copy(in.swiggy.android.composer.common.generictextfield.data.a.a(((FieldUpdateState) q0Var.getValue()).getFieldState(), str9, b4(str9), 190), false));
        }
        if (bVar.y || (str7 = bVar.u) == null) {
            return;
        }
        bVar.y = true;
        u1 u1Var = bVar.f66352i;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(bVar);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        bVar.f66352i = n.w(viewModelScope, d.f88225a, null, new EditReceiverDetailsViewModel$checkReceiverDetailsEligibility$1(bVar, str7, null), 2);
    }

    public static void Z3(b bVar) {
        bVar.getClass();
        e eVarT3 = bVar.T3();
        String str = bVar.u;
        String strV3 = bVar.V3();
        String str2 = bVar.x;
        if (str2 == null) {
            str2 = "track_v4";
        }
        e.c(eVarT3, "click-update-receiver-details", str, strV3, str2);
        String str3 = bVar.u;
        if (str3 == null) {
            return;
        }
        c cVar = new c(null, null, null, null, ((FieldUpdateState) bVar.q.getValue()).getFieldState().f37691a, ((FieldUpdateState) bVar.r.getValue()).getFieldState().f37691a, (Boolean) bVar.s.getValue(), 12);
        in.swiggy.android.commons.utils.p.c(bVar.f66353j);
        bVar.f66353j = n.w(ViewModelKt.getViewModelScope(bVar), null, null, new EditReceiverDetailsViewModel$updateReceiverDetails$1(bVar, str3, cVar, "receiver_details", null), 3);
    }

    public static in.swiggy.android.widget.list.label.di.a a4(String str) {
        String str2;
        int i2 = 0;
        if (str.length() != 0 && str.length() <= 40) {
            int length = str.length();
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    if (!in.swiggy.address.formV2.utils.a.b.f(str)) {
                        break;
                    }
                    return f.f37700d;
                }
                Character.UnicodeBlock unicodeBlockOf = Character.UnicodeBlock.of(str.charAt(i3));
                if (Intrinsics.e(unicodeBlockOf, Character.UnicodeBlock.EMOTICONS) || Intrinsics.e(unicodeBlockOf, Character.UnicodeBlock.HIGH_SURROGATES)) {
                    break;
                }
                i3++;
            }
        }
        if (str.length() != 0) {
            if (str.length() <= 40) {
                int length2 = str.length();
                while (true) {
                    if (i2 >= length2) {
                        if (!in.swiggy.address.formV2.utils.a.b.f(str)) {
                            break;
                        }
                        str2 = "Invalid name";
                        break;
                    }
                    Character.UnicodeBlock unicodeBlockOf2 = Character.UnicodeBlock.of(str.charAt(i2));
                    if (!Intrinsics.e(unicodeBlockOf2, Character.UnicodeBlock.EMOTICONS) && !Intrinsics.e(unicodeBlockOf2, Character.UnicodeBlock.HIGH_SURROGATES)) {
                        i2++;
                    }
                    str2 = "Only alphabets and - ' are allowed";
                    break;
                }
            } else {
                str2 = "Receiver name cannot exceed 40 characters";
            }
        } else {
            str2 = "This field is mandatory";
        }
        return new in.swiggy.android.composer.common.generictextfield.data.e(str2);
    }

    public static in.swiggy.android.widget.list.label.di.a b4(String str) {
        if (str.length() != 0 && g.F(str)) {
            return f.f37700d;
        }
        return new in.swiggy.android.composer.common.generictextfield.data.e(str.length() == 0 ? "This field is mandatory" : "Please enter a valid 10 digit phone number.");
    }

    public final void S3() {
        this.f66354k.k(EditReceiverState.EditReceiverHalfCardOpen.INSTANCE);
    }

    public final e T3() {
        e eVar = this.f66349f;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.l("analyticsHandler");
        throw null;
    }

    public final String V3() {
        com.moengage.core.internal.utils.f fVar = new com.moengage.core.internal.utils.f(8);
        in.swiggy.android.feature.logout.a.S(fVar, "receiver_name", ((FieldUpdateState) this.q.getValue()).getFieldState().f37691a);
        in.swiggy.android.feature.logout.a.S(fVar, "receiver_number", ((FieldUpdateState) this.r.getValue()).getFieldState().f37691a);
        in.swiggy.android.feature.logout.a.S(fVar, EditReceiverDetailsProcessor.KEY_ADDRESS_TAG, this.v);
        in.swiggy.android.feature.logout.a.S(fVar, EditReceiverDetailsProcessor.KEY_ADDRESS_ID, this.w);
        fVar.f("is_checked", m.a((Boolean) this.s.getValue()));
        return fVar.b().toString();
    }

    public final void W3(j jVar) {
        jVar.getClass();
        if (jVar.equals(in.swiggy.android.permission.g.f62162a)) {
            n.w(ViewModelKt.getViewModelScope(this), null, null, new EditReceiverDetailsViewModel$handlePhonePermissionsResults$1(this, null), 3);
        } else if ((jVar instanceof in.swiggy.android.permission.h) || (jVar instanceof in.swiggy.android.permission.i)) {
            this.f66354k.k(EditReceiverState.ShowPhonePermissionDialog.INSTANCE);
        }
    }

    public final void X3(in.swiggy.android.composer.common.generictextfield.data.d dVar) {
        dVar.getClass();
        if (dVar instanceof in.swiggy.android.composer.common.generictextfield.data.b) {
            e eVarT3 = T3();
            String str = this.u;
            String strV3 = V3();
            String str2 = this.x;
            if (str2 == null) {
                str2 = "track_v4";
            }
            e.c(eVarT3, "click-phone-book-receiver-number-ts", str, strV3, str2);
            n.w(ViewModelKt.getViewModelScope(this), null, null, new EditReceiverDetailsViewModel$onRHSIconClick$1(this, null), 3);
        }
    }
}
