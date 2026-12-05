package in.swiggy.address.formV2.statemanagers;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;
import in.swiggy.address.formV2.data.PoiLabellingXpVariant;
import in.swiggy.address.formV2.statemanagers.common.UpdateSource;
import in.swiggy.address.formV2.statemanagers.common.x;
import in.swiggy.address.formV2.statemanagers.common.y;
import in.swiggy.android.addresskit.models.AddressFormConfig;
import in.swiggy.android.addresskit.models.AddressFormConfiguration;
import in.swiggy.android.addresskit.models.AddressFormFocusField;
import in.swiggy.android.addresskit.models.AddressTag;
import in.swiggy.android.addresskit.models.POIType;
import in.swiggy.android.addresskit.models.PoiConfiguration;
import in.swiggy.android.commons.utils.s;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.timeline.model.Destination;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Address f28019a;
    public final p0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PoiConfiguration f28020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.address.formV2.analytics.b f28021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f28022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final PoiLabellingXpVariant f28023f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f28024g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q0 f28025h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q0 f28026i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final q0 f28027j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q0 f28028k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final q0 f28029l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q0 f28030m;
    public final f n;
    public u1 o;

    public h(Address address, p0 p0Var, PoiConfiguration poiConfiguration, in.swiggy.android.swiggylocation.base.a aVar, in.swiggy.address.formV2.analytics.b bVar, s sVar, PoiLabellingXpVariant poiLabellingXpVariant) {
        address.getClass();
        this.f28019a = address;
        this.b = p0Var;
        this.f28020c = poiConfiguration;
        this.f28021d = bVar;
        this.f28022e = sVar;
        this.f28023f = poiLabellingXpVariant;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(new in.swiggy.address.formV2.statemanagers.common.a(100, 477, null, "House / Flat number *"));
        this.f28024g = q0VarA;
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(new in.swiggy.address.formV2.statemanagers.common.a(100, 477, null, "Apartment name, area"));
        this.f28025h = q0VarA2;
        q0 q0VarA3 = kotlinx.coroutines.flow.i.a(new in.swiggy.address.formV2.statemanagers.common.a(100, 477, null, "Floor Number * "));
        this.f28026i = q0VarA3;
        q0 q0VarA4 = kotlinx.coroutines.flow.i.a(new in.swiggy.address.formV2.statemanagers.common.a(0, 493, null, "Area/Locality"));
        this.f28027j = q0VarA4;
        q0 q0VarA5 = kotlinx.coroutines.flow.i.a(AddressTag.HOUSE);
        this.f28028k = q0VarA5;
        q0 q0VarA6 = kotlinx.coroutines.flow.i.a(Boolean.TRUE);
        this.f28029l = q0VarA6;
        q0 q0VarA7 = kotlinx.coroutines.flow.i.a(address.getTowerInfo());
        this.f28030m = q0VarA7;
        this.n = new f(kotlinx.coroutines.flow.i.d(q0VarA), kotlinx.coroutines.flow.i.d(q0VarA2), kotlinx.coroutines.flow.i.d(q0VarA3), kotlinx.coroutines.flow.i.d(q0VarA4), kotlinx.coroutines.flow.i.d(q0VarA6), kotlinx.coroutines.flow.i.d(q0VarA5), kotlinx.coroutines.flow.m.a(q0VarA, q0VarA2, q0VarA3, new LocationDetailsStateManager$_isValidState$1(poiLabellingXpVariant, null)), kotlinx.coroutines.flow.i.d(q0VarA7));
    }

    public static com.facebook.appevents.ml.g O3(String str) {
        String str2;
        int i2 = 0;
        if (str.length() != 0 && str.length() <= 100) {
            int length = str.length();
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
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
        if (str.length() != 0) {
            if (str.length() <= 100) {
                int length2 = str.length();
                while (true) {
                    if (i2 >= length2) {
                        if (!in.swiggy.address.formV2.utils.a.f28364a.f(str)) {
                            break;
                        }
                        str2 = "Invalid address";
                        break;
                    }
                    Character.UnicodeBlock unicodeBlockOf2 = Character.UnicodeBlock.of(str.charAt(i2));
                    if (!Intrinsics.e(unicodeBlockOf2, Character.UnicodeBlock.EMOTICONS) && !Intrinsics.e(unicodeBlockOf2, Character.UnicodeBlock.HIGH_SURROGATES)) {
                        i2++;
                    }
                    str2 = "Only alphabets, numbers and , - ' / ( ) # are allowed";
                    break;
                }
            } else {
                str2 = "Max 100 characters allowed.";
            }
        } else {
            str2 = "This field is mandatory";
        }
        return new x(str2);
    }

    public static com.facebook.appevents.ml.g P3(String str) {
        String str2;
        int i2 = 0;
        if (str.length() <= 100) {
            int length = str.length();
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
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
        if (str.length() <= 100) {
            int length2 = str.length();
            while (true) {
                if (i2 >= length2) {
                    if (!in.swiggy.address.formV2.utils.a.f28364a.f(str)) {
                        break;
                    }
                    str2 = "Invalid address";
                    break;
                }
                Character.UnicodeBlock unicodeBlockOf2 = Character.UnicodeBlock.of(str.charAt(i2));
                if (!Intrinsics.e(unicodeBlockOf2, Character.UnicodeBlock.EMOTICONS) && !Intrinsics.e(unicodeBlockOf2, Character.UnicodeBlock.HIGH_SURROGATES)) {
                    i2++;
                }
                str2 = "Only alphabets, numbers and , - ' / ( ) # are allowed";
                break;
            }
        } else {
            str2 = "Max 100 characters allowed.";
        }
        return new x(str2);
    }

    public static com.facebook.appevents.ml.g Q3(String str) {
        String str2;
        int i2 = 0;
        if (str.length() != 0 && str.length() <= 100) {
            int length = str.length();
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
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
        if (str.length() != 0) {
            if (str.length() <= 100) {
                int length2 = str.length();
                while (true) {
                    if (i2 >= length2) {
                        if (!in.swiggy.address.formV2.utils.a.f28364a.f(str)) {
                            break;
                        }
                        str2 = "Invalid floor";
                        break;
                    }
                    Character.UnicodeBlock unicodeBlockOf2 = Character.UnicodeBlock.of(str.charAt(i2));
                    if (!Intrinsics.e(unicodeBlockOf2, Character.UnicodeBlock.EMOTICONS) && !Intrinsics.e(unicodeBlockOf2, Character.UnicodeBlock.HIGH_SURROGATES)) {
                        i2++;
                    }
                    str2 = "Only alphabets, numbers and , - ' / ( ) # are allowed";
                    break;
                }
            } else {
                str2 = "Max 100 characters allowed.";
            }
        } else {
            str2 = "This field is mandatory";
        }
        return new x(str2);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007b  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f0  */
    public final void J3() {
        AddressTag addressTag;
        com.facebook.appevents.ml.g gVarQ3;
        POIType poiType = this.f28020c.getPoiType();
        int i2 = poiType == null ? -1 : g.b[poiType.ordinal()];
        Address address = this.f28019a;
        if (i2 == -1) {
            String userIntentAddressCategory = address.getUserIntentAddressCategory();
            if (userIntentAddressCategory != null) {
                String lowerCase = userIntentAddressCategory.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                int iHashCode = lowerCase.hashCode();
                if (iHashCode != 3208415) {
                    if (iHashCode != 3655441) {
                        if (iHashCode == 106069776 && lowerCase.equals("other")) {
                            addressTag = AddressTag.OTHER;
                        } else {
                            addressTag = AddressTag.HOUSE;
                        }
                    } else if (lowerCase.equals(Destination.CUSTOMER_WORK)) {
                        addressTag = AddressTag.OFFICE;
                    } else {
                        addressTag = AddressTag.HOUSE;
                    }
                } else if (lowerCase.equals("home")) {
                    addressTag = AddressTag.HOUSE;
                } else {
                    addressTag = AddressTag.HOUSE;
                }
            } else {
                String addressCategory = address.getAddressCategory();
                if (addressCategory != null) {
                    String lowerCase2 = addressCategory.toLowerCase(Locale.ROOT);
                    lowerCase2.getClass();
                    int iHashCode2 = lowerCase2.hashCode();
                    if (iHashCode2 != 3208415) {
                        if (iHashCode2 != 3655441) {
                            if (iHashCode2 == 106069776 && lowerCase2.equals("other")) {
                                addressTag = AddressTag.OTHER;
                            } else {
                                addressTag = AddressTag.HOUSE;
                            }
                        } else if (lowerCase2.equals(Destination.CUSTOMER_WORK)) {
                            addressTag = AddressTag.OFFICE;
                        } else {
                            addressTag = AddressTag.HOUSE;
                        }
                    } else if (lowerCase2.equals("home")) {
                        addressTag = AddressTag.HOUSE;
                    } else {
                        addressTag = AddressTag.HOUSE;
                    }
                } else {
                    String annotationString = address.getAnnotationString();
                    if (annotationString != null) {
                        String lowerCase3 = annotationString.toLowerCase(Locale.ROOT);
                        lowerCase3.getClass();
                        int iHashCode3 = lowerCase3.hashCode();
                        if (iHashCode3 != 3208415) {
                            if (iHashCode3 != 3655441) {
                                if (iHashCode3 == 106069776 && lowerCase3.equals("other")) {
                                    addressTag = AddressTag.OTHER;
                                } else {
                                    addressTag = AddressTag.HOUSE;
                                }
                            } else if (lowerCase3.equals(Destination.CUSTOMER_WORK)) {
                                addressTag = AddressTag.OFFICE;
                            } else {
                                addressTag = AddressTag.HOUSE;
                            }
                        } else if (lowerCase3.equals("home")) {
                            addressTag = AddressTag.HOUSE;
                        } else {
                            addressTag = AddressTag.HOUSE;
                        }
                    } else {
                        addressTag = AddressTag.HOUSE;
                    }
                }
            }
        } else if (i2 == 1) {
            addressTag = AddressTag.HOUSE;
        } else if (i2 == 2) {
            addressTag = AddressTag.OFFICE;
        } else {
            if (i2 != 3) {
                androidx.work.impl.model.p.j();
                return;
            }
            addressTag = AddressTag.OTHER;
        }
        p0 p0Var = this.b;
        AddressFormConfiguration formConfiguration = ((AddressFormConfig) p0Var.getValue()).getFormConfiguration();
        Boolean boolValueOf = Boolean.valueOf(formConfiguration.getShowChangeButton());
        q0 q0Var = this.f28029l;
        q0Var.getClass();
        q0Var.l(null, boolValueOf);
        this.f28028k.k(addressTag);
        q0 q0Var2 = this.f28024g;
        in.swiggy.address.formV2.statemanagers.common.a aVarA = in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue(), null, null, ((AddressFormConfig) p0Var.getValue()).getInitialFocusField() == AddressFormFocusField.ADDRESS_LINE_1, formConfiguration.getEnableAddressLine1(), null, null, null, 487);
        q0Var2.getClass();
        q0Var2.l(null, aVarA);
        q0 q0Var3 = this.f28025h;
        in.swiggy.address.formV2.statemanagers.common.a aVarA2 = in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var3.getValue(), null, null, false, formConfiguration.getEnableAddressLine2(), null, null, null, 495);
        q0Var3.getClass();
        q0Var3.l(null, aVarA2);
        String flatNo = address.getFlatNo();
        if (flatNo != null) {
            in.swiggy.address.formV2.statemanagers.common.a aVarA3 = in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue(), flatNo, null, false, false, UpdateSource.USER_INPUT, O3(flatNo), null, 318);
            q0Var2.getClass();
            q0Var2.l(null, aVarA3);
        }
        String addressLine2 = address.getAddressLine2();
        if (addressLine2 != null) {
            in.swiggy.address.formV2.statemanagers.common.a aVarA4 = in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var3.getValue(), addressLine2, null, false, false, UpdateSource.USER_INPUT, P3(addressLine2), null, 318);
            q0Var3.getClass();
            q0Var3.l(null, aVarA4);
        }
        String floor = address.getFloor();
        if (floor == null) {
            floor = "";
        }
        String str = floor;
        q0 q0Var4 = this.f28026i;
        in.swiggy.address.formV2.statemanagers.common.a aVar = (in.swiggy.address.formV2.statemanagers.common.a) q0Var4.getValue();
        UpdateSource updateSource = UpdateSource.USER_INPUT;
        if (str.length() == 0 && ((AddressFormConfig) p0Var.getValue()).isEditMode() && this.f28023f != PoiLabellingXpVariant.CONTROL) {
            gVarQ3 = Q3(str);
        } else {
            String floor2 = address.getFloor();
            gVarQ3 = floor2 != null ? Q3(floor2) : y.f27998a;
        }
        in.swiggy.address.formV2.statemanagers.common.a aVarA5 = in.swiggy.address.formV2.statemanagers.common.a.a(aVar, str, null, false, false, updateSource, gVarQ3, null, 318);
        q0Var4.getClass();
        q0Var4.l(null, aVarA5);
        if (this.f28030m.getValue() != null) {
            K3();
        }
        u1 u1Var = this.o;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.o = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), this.f28022e.getDefault(), null, new LocationDetailsStateManager$initialize$4(this, null), 2);
        N3(addressTag);
    }

    public final void K3() {
        if (this.f28023f == PoiLabellingXpVariant.CONTROL) {
            return;
        }
        String string = StringsKt.u0(((in.swiggy.address.formV2.statemanagers.common.a) this.f28025h.getValue()).f27961a).toString();
        if (string.length() == 0) {
            return;
        }
        String string2 = StringsKt.u0(((in.swiggy.address.formV2.statemanagers.common.a) this.f28024g.getValue()).f27961a).toString();
        if (string2.length() != 0) {
            string = w.m(string2, ", ", string);
        }
        L3(string);
        M3("");
    }

    public final void L3(String str) {
        str.getClass();
        com.facebook.appevents.ml.g gVarO3 = O3(str);
        q0 q0Var = this.f28024g;
        in.swiggy.address.formV2.statemanagers.common.a aVarA = in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), str, null, false, false, UpdateSource.USER_INPUT, gVarO3, null, 318);
        q0Var.getClass();
        q0Var.l(null, aVarA);
    }

    public final void M3(String str) {
        str.getClass();
        com.facebook.appevents.ml.g gVarP3 = P3(str);
        q0 q0Var = this.f28025h;
        in.swiggy.address.formV2.statemanagers.common.a aVarA = in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), str, null, false, false, UpdateSource.USER_INPUT, gVarP3, null, 318);
        q0Var.getClass();
        q0Var.l(null, aVarA);
    }

    public final void N3(AddressTag addressTag) {
        AddressTag addressTag2;
        String strD;
        PoiLabellingXpVariant poiLabellingXpVariant = PoiLabellingXpVariant.CONTROL;
        PoiLabellingXpVariant poiLabellingXpVariant2 = this.f28023f;
        String str = poiLabellingXpVariant2 == poiLabellingXpVariant ? "/ Floor " : "";
        if (str.length() == 0) {
            addressTag2 = addressTag;
            if (addressTag2 == AddressTag.HOUSE) {
                str = "Number ";
            }
        } else {
            addressTag2 = addressTag;
        }
        int[] iArr = g.f28018a;
        int i2 = iArr[addressTag2.ordinal()];
        if (i2 == 1) {
            strD = w.D("House / Flat ", str, ComposeSessionReplayConstants.Masking.MASK_CHARACTER);
        } else if (i2 == 2) {
            strD = w.D("Office name ", str, ComposeSessionReplayConstants.Masking.MASK_CHARACTER);
        } else {
            if (i2 != 3) {
                androidx.work.impl.model.p.j();
                return;
            }
            strD = poiLabellingXpVariant2 == poiLabellingXpVariant ? w.D("Building ", str, ComposeSessionReplayConstants.Masking.MASK_CHARACTER) : "House / Flat Number *";
        }
        String str2 = strD;
        int i3 = iArr[addressTag2.ordinal()];
        String str3 = "Building / Street (Recommended)";
        if (i3 != 1 && i3 != 2) {
            if (i3 != 3) {
                androidx.work.impl.model.p.j();
                return;
            } else if (poiLabellingXpVariant2 == poiLabellingXpVariant) {
                str3 = "Street (Recommended)";
            }
        }
        q0 q0Var = this.f28024g;
        in.swiggy.address.formV2.statemanagers.common.a aVarA = in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var.getValue(), null, str2, false, false, null, null, null, 509);
        q0Var.getClass();
        q0Var.l(null, aVarA);
        q0 q0Var2 = this.f28025h;
        in.swiggy.address.formV2.statemanagers.common.a aVarA2 = in.swiggy.address.formV2.statemanagers.common.a.a((in.swiggy.address.formV2.statemanagers.common.a) q0Var2.getValue(), null, str3, false, false, null, null, null, 509);
        q0Var2.getClass();
        q0Var2.l(null, aVarA2);
    }
}
