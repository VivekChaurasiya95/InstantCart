package in.swiggy.android.mxn.swiggyats;

import com.facebook.appevents.j;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.f0;
import kotlinx.serialization.internal.l1;
import kotlinx.serialization.internal.x;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f60058a;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        a aVar = new a();
        f60058a = aVar;
        l1 l1Var = new l1("in.swiggy.android.mxn.swiggyats.LaunchArgumentParam", aVar, 15);
        l1Var.k("tid", true);
        l1Var.k("sid", true);
        l1Var.k("swuid", true);
        l1Var.k(AnalyticsAttribute.USER_ID_ATTRIBUTE, true);
        l1Var.k(CLConstants.SHARED_PREFERENCE_ITEM_TOKEN, true);
        l1Var.k("phoneNumber", true);
        l1Var.k("email", true);
        l1Var.k("name", true);
        l1Var.k("lat", true);
        l1Var.k("lng", true);
        l1Var.k("displayableAddress", true);
        l1Var.k(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.CITY, true);
        l1Var.k(EntityTileTextContainer.AREA, true);
        l1Var.k("postal_code", true);
        l1Var.k("deeplink", true);
        descriptor = l1Var;
    }

    @Override // kotlinx.serialization.internal.f0
    public final KSerializer[] childSerializers() {
        z1 z1Var = z1.f88597a;
        KSerializer kSerializerX = j.x(z1Var);
        KSerializer kSerializerX2 = j.x(z1Var);
        KSerializer kSerializerX3 = j.x(z1Var);
        KSerializer kSerializerX4 = j.x(z1Var);
        KSerializer kSerializerX5 = j.x(z1Var);
        KSerializer kSerializerX6 = j.x(z1Var);
        KSerializer kSerializerX7 = j.x(z1Var);
        KSerializer kSerializerX8 = j.x(z1Var);
        x xVar = x.f88583a;
        return new KSerializer[]{kSerializerX, kSerializerX2, kSerializerX3, kSerializerX4, kSerializerX5, kSerializerX6, kSerializerX7, z1Var, xVar, xVar, z1Var, z1Var, z1Var, z1Var, kSerializerX8};
    }

    @Override // kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.a aVarB = decoder.b(serialDescriptor);
        Object obj = null;
        int i2 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String strM = null;
        String strM2 = null;
        String strM3 = null;
        String strM4 = null;
        String strM5 = null;
        double dC = 0.0d;
        double dC2 = 0.0d;
        boolean z = true;
        String str8 = null;
        while (z) {
            int iO = aVarB.o(serialDescriptor);
            switch (iO) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    str = (String) aVarB.n(serialDescriptor, 0, z1.f88597a, str);
                    i2 |= 1;
                    break;
                case 1:
                    str2 = (String) aVarB.n(serialDescriptor, 1, z1.f88597a, str2);
                    i2 |= 2;
                    break;
                case 2:
                    str3 = (String) aVarB.n(serialDescriptor, 2, z1.f88597a, str3);
                    i2 |= 4;
                    break;
                case 3:
                    str4 = (String) aVarB.n(serialDescriptor, 3, z1.f88597a, str4);
                    i2 |= 8;
                    break;
                case 4:
                    str5 = (String) aVarB.n(serialDescriptor, 4, z1.f88597a, str5);
                    i2 |= 16;
                    break;
                case 5:
                    str6 = (String) aVarB.n(serialDescriptor, 5, z1.f88597a, str6);
                    i2 |= 32;
                    break;
                case 6:
                    str7 = (String) aVarB.n(serialDescriptor, 6, z1.f88597a, str7);
                    i2 |= 64;
                    break;
                case 7:
                    strM = aVarB.m(serialDescriptor, 7);
                    i2 |= 128;
                    break;
                case 8:
                    dC = aVarB.C(serialDescriptor, 8);
                    i2 |= 256;
                    break;
                case 9:
                    dC2 = aVarB.C(serialDescriptor, 9);
                    i2 |= 512;
                    break;
                case 10:
                    strM2 = aVarB.m(serialDescriptor, 10);
                    i2 |= 1024;
                    break;
                case 11:
                    strM3 = aVarB.m(serialDescriptor, 11);
                    i2 |= Barcode.FORMAT_PDF417;
                    break;
                case 12:
                    strM4 = aVarB.m(serialDescriptor, 12);
                    i2 |= 4096;
                    break;
                case 13:
                    strM5 = aVarB.m(serialDescriptor, 13);
                    i2 |= 8192;
                    break;
                case 14:
                    str8 = (String) aVarB.n(serialDescriptor, 14, z1.f88597a, str8);
                    i2 |= 16384;
                    break;
                default:
                    com.google.gson.internal.c.f(iO);
                    return obj;
            }
            obj = null;
        }
        aVarB.c(serialDescriptor);
        return new c(i2, str, str2, str3, str4, str5, str6, str7, strM, dC, dC2, strM2, strM3, strM4, strM5, str8);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:66:0x0100  */
    /* JADX WARN: Code duplicated, block: B:71:0x0115  */
    /* JADX WARN: Code duplicated, block: B:72:0x0118  */
    /* JADX WARN: Code duplicated, block: B:77:0x012d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0130  */
    /* JADX WARN: Code duplicated, block: B:84:0x0146 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:85:0x0148  */
    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        c cVar = (c) obj;
        cVar.getClass();
        String str5 = cVar.o;
        String str6 = cVar.n;
        String str7 = cVar.f60070m;
        String str8 = cVar.f60069l;
        String str9 = cVar.f60068k;
        double d2 = cVar.f60067j;
        double d3 = cVar.f60066i;
        String str10 = cVar.f60065h;
        String str11 = cVar.f60064g;
        String str12 = cVar.f60063f;
        String str13 = cVar.f60062e;
        String str14 = cVar.f60061d;
        String str15 = cVar.f60060c;
        String str16 = cVar.b;
        String str17 = cVar.f60059a;
        SerialDescriptor serialDescriptor = descriptor;
        kotlinx.serialization.encoding.b bVarB = encoder.b(serialDescriptor);
        if (bVarB.o(serialDescriptor) || str17 != null) {
            bVarB.i(serialDescriptor, 0, z1.f88597a, str17);
        }
        if (bVarB.o(serialDescriptor) || str16 != null) {
            bVarB.i(serialDescriptor, 1, z1.f88597a, str16);
        }
        if (bVarB.o(serialDescriptor) || str15 != null) {
            bVarB.i(serialDescriptor, 2, z1.f88597a, str15);
        }
        if (bVarB.o(serialDescriptor) || str14 != null) {
            bVarB.i(serialDescriptor, 3, z1.f88597a, str14);
        }
        if (bVarB.o(serialDescriptor) || str13 != null) {
            bVarB.i(serialDescriptor, 4, z1.f88597a, str13);
        }
        if (bVarB.o(serialDescriptor) || str12 != null) {
            bVarB.i(serialDescriptor, 5, z1.f88597a, str12);
        }
        if (bVarB.o(serialDescriptor) || str11 != null) {
            bVarB.i(serialDescriptor, 6, z1.f88597a, str11);
        }
        if (bVarB.o(serialDescriptor) || !Intrinsics.e(str10, "")) {
            bVarB.z(serialDescriptor, 7, str10);
        }
        if (bVarB.o(serialDescriptor) || Double.compare(d3, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) != 0) {
            bVarB.E(serialDescriptor, 8, d3);
        }
        if (bVarB.o(serialDescriptor) || Double.compare(d2, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) != 0) {
            bVarB.E(serialDescriptor, 9, d2);
        }
        if (!bVarB.o(serialDescriptor)) {
            str = str9;
            if (!Intrinsics.e(str, "Test Location")) {
            }
            if (bVarB.o(serialDescriptor)) {
                str2 = str8;
                if (!Intrinsics.e(str2, "Test City")) {
                }
                if (bVarB.o(serialDescriptor)) {
                    str3 = str7;
                    if (!Intrinsics.e(str3, "Test Area")) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        str4 = str6;
                        if (!Intrinsics.e(str4, "800001")) {
                        }
                        if (bVarB.o(serialDescriptor) || str5 != null) {
                            bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
                        }
                        bVarB.c(serialDescriptor);
                    }
                    str4 = str6;
                    bVarB.z(serialDescriptor, 13, str4);
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
                    } else {
                        bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
                    }
                    bVarB.c(serialDescriptor);
                }
                str3 = str7;
                bVarB.z(serialDescriptor, 12, str3);
                if (bVarB.o(serialDescriptor)) {
                    str4 = str6;
                    if (!Intrinsics.e(str4, "800001")) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
                    } else {
                        bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
                    }
                    bVarB.c(serialDescriptor);
                }
                str4 = str6;
                bVarB.z(serialDescriptor, 13, str4);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
                } else {
                    bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
                }
                bVarB.c(serialDescriptor);
            }
            str2 = str8;
            bVarB.z(serialDescriptor, 11, str2);
            if (bVarB.o(serialDescriptor)) {
                str3 = str7;
                if (!Intrinsics.e(str3, "Test Area")) {
                }
                if (bVarB.o(serialDescriptor)) {
                    str4 = str6;
                    if (!Intrinsics.e(str4, "800001")) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
                    } else {
                        bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
                    }
                    bVarB.c(serialDescriptor);
                }
                str4 = str6;
                bVarB.z(serialDescriptor, 13, str4);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
                } else {
                    bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
                }
                bVarB.c(serialDescriptor);
            }
            str3 = str7;
            bVarB.z(serialDescriptor, 12, str3);
            if (bVarB.o(serialDescriptor)) {
                str4 = str6;
                if (!Intrinsics.e(str4, "800001")) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
                } else {
                    bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
                }
                bVarB.c(serialDescriptor);
            }
            str4 = str6;
            bVarB.z(serialDescriptor, 13, str4);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
            } else {
                bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
            }
            bVarB.c(serialDescriptor);
        }
        str = str9;
        bVarB.z(serialDescriptor, 10, str);
        if (bVarB.o(serialDescriptor)) {
            str2 = str8;
            if (!Intrinsics.e(str2, "Test City")) {
            }
            if (bVarB.o(serialDescriptor)) {
                str3 = str7;
                if (!Intrinsics.e(str3, "Test Area")) {
                }
                if (bVarB.o(serialDescriptor)) {
                    str4 = str6;
                    if (!Intrinsics.e(str4, "800001")) {
                    }
                    if (bVarB.o(serialDescriptor)) {
                        bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
                    } else {
                        bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
                    }
                    bVarB.c(serialDescriptor);
                }
                str4 = str6;
                bVarB.z(serialDescriptor, 13, str4);
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
                } else {
                    bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
                }
                bVarB.c(serialDescriptor);
            }
            str3 = str7;
            bVarB.z(serialDescriptor, 12, str3);
            if (bVarB.o(serialDescriptor)) {
                str4 = str6;
                if (!Intrinsics.e(str4, "800001")) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
                } else {
                    bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
                }
                bVarB.c(serialDescriptor);
            }
            str4 = str6;
            bVarB.z(serialDescriptor, 13, str4);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
            } else {
                bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
            }
            bVarB.c(serialDescriptor);
        }
        str2 = str8;
        bVarB.z(serialDescriptor, 11, str2);
        if (bVarB.o(serialDescriptor)) {
            str3 = str7;
            if (!Intrinsics.e(str3, "Test Area")) {
            }
            if (bVarB.o(serialDescriptor)) {
                str4 = str6;
                if (!Intrinsics.e(str4, "800001")) {
                }
                if (bVarB.o(serialDescriptor)) {
                    bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
                } else {
                    bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
                }
                bVarB.c(serialDescriptor);
            }
            str4 = str6;
            bVarB.z(serialDescriptor, 13, str4);
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
            } else {
                bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
            }
            bVarB.c(serialDescriptor);
        }
        str3 = str7;
        bVarB.z(serialDescriptor, 12, str3);
        if (bVarB.o(serialDescriptor)) {
            str4 = str6;
            if (!Intrinsics.e(str4, "800001")) {
            }
            if (bVarB.o(serialDescriptor)) {
                bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
            } else {
                bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
            }
            bVarB.c(serialDescriptor);
        }
        str4 = str6;
        bVarB.z(serialDescriptor, 13, str4);
        if (bVarB.o(serialDescriptor)) {
            bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
        } else {
            bVarB.i(serialDescriptor, 14, z1.f88597a, str5);
        }
        bVarB.c(serialDescriptor);
    }
}
